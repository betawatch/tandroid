// default package

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayDeque;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class sie extends cu2 {
    public static final PorterDuff.Mode w = PorterDuff.Mode.SRC_IN;
    public qie c;
    public PorterDuffColorFilter d;
    public ColorFilter e;
    public boolean f;
    public boolean h;
    public final float[] n;
    public final Matrix r;
    public final Rect s;

    public sie() {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        qie qieVar = new qie();
        qieVar.c = null;
        qieVar.d = w;
        qieVar.b = new pie();
        this.c = qieVar;
    }

    public static sie c(Resources resources, int i, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            sie sieVar = new sie();
            ThreadLocal threadLocal = fv9.a;
            sieVar.b = resources.getDrawable(i, theme);
            new rie(((Drawable) sieVar.b).getConstantState());
            return sieVar;
        }
        try {
            XmlResourceParser xml = resources.getXml(i);
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    sie sieVar2 = new sie();
                    sieVar2.inflate(resources, xml, asAttributeSet, theme);
                    return sieVar2;
                }
            } while (next != 1);
            throw new XmlPullParserException("No start tag found");
        } catch (IOException e) {
            Log.e("VectorDrawableCompat", "parser error", e);
            return null;
        } catch (XmlPullParserException e2) {
            Log.e("VectorDrawableCompat", "parser error", e2);
            return null;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = (Drawable) this.b;
        if (drawable == null) {
            return false;
        }
        drawable.canApplyTheme();
        return false;
    }

    public final PorterDuffColorFilter d(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint;
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        Rect rect = this.s;
        copyBounds(rect);
        if (rect.width() <= 0 || rect.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.e;
        if (colorFilter == null) {
            colorFilter = this.d;
        }
        Matrix matrix = this.r;
        canvas.getMatrix(matrix);
        float[] fArr = this.n;
        matrix.getValues(fArr);
        float abs = Math.abs(fArr[0]);
        float abs2 = Math.abs(fArr[4]);
        float abs3 = Math.abs(fArr[1]);
        float abs4 = Math.abs(fArr[3]);
        if (abs3 != 0.0f || abs4 != 0.0f) {
            abs = 1.0f;
            abs2 = 1.0f;
        }
        int width = (int) (rect.width() * abs);
        int min = Math.min(2048, width);
        int min2 = Math.min(2048, (int) (rect.height() * abs2));
        if (min <= 0 || min2 <= 0) {
            return;
        }
        int save = canvas.save();
        canvas.translate(rect.left, rect.top);
        if (isAutoMirrored() && getLayoutDirection() == 1) {
            canvas.translate(rect.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        rect.offsetTo(0, 0);
        qie qieVar = this.c;
        Bitmap bitmap = qieVar.f;
        if (bitmap == null || min != bitmap.getWidth() || min2 != qieVar.f.getHeight()) {
            qieVar.f = Bitmap.createBitmap(min, min2, Bitmap.Config.ARGB_8888);
            qieVar.k = true;
        }
        boolean z = this.h;
        qie qieVar2 = this.c;
        if (!z) {
            qieVar2.f.eraseColor(0);
            Canvas canvas2 = new Canvas(qieVar2.f);
            pie pieVar = qieVar2.b;
            pieVar.a(pieVar.g, pie.p, canvas2, min, min2);
        } else if (qieVar2.k || qieVar2.g != qieVar2.c || qieVar2.h != qieVar2.d || qieVar2.j != qieVar2.e || qieVar2.i != qieVar2.b.getRootAlpha()) {
            qie qieVar3 = this.c;
            qieVar3.f.eraseColor(0);
            Canvas canvas3 = new Canvas(qieVar3.f);
            pie pieVar2 = qieVar3.b;
            pieVar2.a(pieVar2.g, pie.p, canvas3, min, min2);
            qie qieVar4 = this.c;
            qieVar4.g = qieVar4.c;
            qieVar4.h = qieVar4.d;
            qieVar4.i = qieVar4.b.getRootAlpha();
            qieVar4.j = qieVar4.e;
            qieVar4.k = false;
        }
        qie qieVar5 = this.c;
        if (qieVar5.b.getRootAlpha() < 255 || colorFilter != null) {
            if (qieVar5.l == null) {
                Paint paint2 = new Paint();
                qieVar5.l = paint2;
                paint2.setFilterBitmap(true);
            }
            qieVar5.l.setAlpha(qieVar5.b.getRootAlpha());
            qieVar5.l.setColorFilter(colorFilter);
            paint = qieVar5.l;
        } else {
            paint = null;
        }
        canvas.drawBitmap(qieVar5.f, (Rect) null, rect, paint);
        canvas.restoreToCount(save);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = (Drawable) this.b;
        return drawable != null ? drawable.getAlpha() : this.c.b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = (Drawable) this.b;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.c.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = (Drawable) this.b;
        return drawable != null ? drawable.getColorFilter() : this.e;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (((Drawable) this.b) != null && Build.VERSION.SDK_INT >= 24) {
            return new rie(((Drawable) this.b).getConstantState());
        }
        this.c.a = getChangingConfigurations();
        return this.c;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = (Drawable) this.b;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.c.b.i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = (Drawable) this.b;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.c.b.h;
    }

    @Override // cu2, android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int i;
        int i2;
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        qie qieVar = this.c;
        qieVar.b = new pie();
        TypedArray d = bah.d(resources, theme, attributeSet, ig0.b);
        qie qieVar2 = this.c;
        pie pieVar = qieVar2.b;
        int i3 = !bah.c(xmlPullParser, "tintMode") ? -1 : d.getInt(6, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        if (i3 == 3) {
            mode = PorterDuff.Mode.SRC_OVER;
        } else if (i3 != 5) {
            if (i3 != 9) {
                switch (i3) {
                    case 14:
                        mode = PorterDuff.Mode.MULTIPLY;
                        break;
                    case 15:
                        mode = PorterDuff.Mode.SCREEN;
                        break;
                    case 16:
                        mode = PorterDuff.Mode.ADD;
                        break;
                }
            } else {
                mode = PorterDuff.Mode.SRC_ATOP;
            }
        }
        qieVar2.d = mode;
        ColorStateList colorStateList = null;
        int i4 = 1;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "tint") != null) {
            TypedValue typedValue = new TypedValue();
            d.getValue(1, typedValue);
            int i5 = typedValue.type;
            if (i5 == 2) {
                throw new UnsupportedOperationException("Failed to resolve attribute at index 1: " + typedValue);
            }
            if (i5 < 28 || i5 > 31) {
                Resources resources2 = d.getResources();
                int resourceId = d.getResourceId(1, 0);
                ThreadLocal threadLocal = fr2.a;
                try {
                    colorStateList = fr2.a(resources2, resources2.getXml(resourceId), theme);
                } catch (Exception e) {
                    Log.e("CSLCompat", "Failed to inflate ColorStateList.", e);
                }
            } else {
                colorStateList = ColorStateList.valueOf(typedValue.data);
            }
        }
        ColorStateList colorStateList2 = colorStateList;
        if (colorStateList2 != null) {
            qieVar2.c = colorStateList2;
        }
        boolean z = qieVar2.e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z = d.getBoolean(5, z);
        }
        qieVar2.e = z;
        float f = pieVar.j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f = d.getFloat(7, f);
        }
        pieVar.j = f;
        float f2 = pieVar.k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f2 = d.getFloat(8, f2);
        }
        pieVar.k = f2;
        if (pieVar.j <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f2 <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        pieVar.h = d.getDimension(3, pieVar.h);
        float dimension = d.getDimension(2, pieVar.i);
        pieVar.i = dimension;
        if (pieVar.h <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires height > 0");
        }
        float alpha = pieVar.getAlpha();
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
            alpha = d.getFloat(4, alpha);
        }
        pieVar.setAlpha(alpha);
        String string = d.getString(0);
        if (string != null) {
            pieVar.m = string;
            pieVar.o.put(string, pieVar);
        }
        d.recycle();
        qieVar.a = getChangingConfigurations();
        qieVar.k = true;
        qie qieVar3 = this.c;
        pie pieVar2 = qieVar3.b;
        ArrayDeque arrayDeque = new ArrayDeque();
        mie mieVar = pieVar2.g;
        pu puVar = pieVar2.o;
        arrayDeque.push(mieVar);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z2 = true;
        while (eventType != i4 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                mie mieVar2 = (mie) arrayDeque.peek();
                i = depth;
                if ("path".equals(name)) {
                    lie lieVar = new lie();
                    lieVar.e = 0.0f;
                    lieVar.g = 1.0f;
                    lieVar.h = 1.0f;
                    lieVar.i = 0.0f;
                    lieVar.j = 1.0f;
                    lieVar.k = 0.0f;
                    Paint.Cap cap = Paint.Cap.BUTT;
                    lieVar.l = cap;
                    Paint.Join join = Paint.Join.MITER;
                    lieVar.m = join;
                    lieVar.n = 4.0f;
                    TypedArray d2 = bah.d(resources, theme, attributeSet, ig0.d);
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                        String string2 = d2.getString(0);
                        if (string2 != null) {
                            lieVar.b = string2;
                        }
                        String string3 = d2.getString(2);
                        if (string3 != null) {
                            lieVar.a = m3h.c(string3);
                        }
                        lieVar.f = bah.a(d2, xmlPullParser, theme, "fillColor", 1);
                        float f3 = lieVar.h;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                            f3 = d2.getFloat(12, f3);
                        }
                        lieVar.h = f3;
                        int i6 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null ? d2.getInt(8, -1) : -1;
                        lieVar.l = i6 != 0 ? i6 != 1 ? i6 != 2 ? lieVar.l : Paint.Cap.SQUARE : Paint.Cap.ROUND : cap;
                        int i7 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null ? d2.getInt(9, -1) : -1;
                        lieVar.m = i7 != 0 ? i7 != 1 ? i7 != 2 ? lieVar.m : Paint.Join.BEVEL : Paint.Join.ROUND : join;
                        float f4 = lieVar.n;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                            f4 = d2.getFloat(10, f4);
                        }
                        lieVar.n = f4;
                        lieVar.d = bah.a(d2, xmlPullParser, theme, "strokeColor", 3);
                        float f5 = lieVar.g;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                            f5 = d2.getFloat(11, f5);
                        }
                        lieVar.g = f5;
                        float f6 = lieVar.e;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                            f6 = d2.getFloat(4, f6);
                        }
                        lieVar.e = f6;
                        float f7 = lieVar.j;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                            f7 = d2.getFloat(6, f7);
                        }
                        lieVar.j = f7;
                        float f8 = lieVar.k;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                            f8 = d2.getFloat(7, f8);
                        }
                        lieVar.k = f8;
                        float f9 = lieVar.i;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                            f9 = d2.getFloat(5, f9);
                        }
                        lieVar.i = f9;
                        int i8 = lieVar.c;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                            i8 = d2.getInt(13, i8);
                        }
                        lieVar.c = i8;
                    }
                    d2.recycle();
                    mieVar2.b.add(lieVar);
                    if (lieVar.getPathName() != null) {
                        puVar.put(lieVar.getPathName(), lieVar);
                    }
                    qieVar3.a = qieVar3.a;
                    z2 = false;
                } else if ("clip-path".equals(name)) {
                    kie kieVar = new kie();
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                        TypedArray d3 = bah.d(resources, theme, attributeSet, ig0.e);
                        String string4 = d3.getString(0);
                        if (string4 != null) {
                            kieVar.b = string4;
                        }
                        String string5 = d3.getString(1);
                        if (string5 != null) {
                            kieVar.a = m3h.c(string5);
                        }
                        kieVar.c = !bah.c(xmlPullParser, "fillType") ? 0 : d3.getInt(2, 0);
                        d3.recycle();
                    }
                    mieVar2.b.add(kieVar);
                    if (kieVar.getPathName() != null) {
                        puVar.put(kieVar.getPathName(), kieVar);
                    }
                    qieVar3.a = qieVar3.a;
                } else if ("group".equals(name)) {
                    mie mieVar3 = new mie();
                    TypedArray d4 = bah.d(resources, theme, attributeSet, ig0.c);
                    float f10 = mieVar3.c;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "rotation") != null) {
                        f10 = d4.getFloat(5, f10);
                    }
                    mieVar3.c = f10;
                    mieVar3.d = d4.getFloat(1, mieVar3.d);
                    mieVar3.e = d4.getFloat(2, mieVar3.e);
                    float f11 = mieVar3.f;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                        f11 = d4.getFloat(3, f11);
                    }
                    mieVar3.f = f11;
                    float f12 = mieVar3.g;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                        f12 = d4.getFloat(4, f12);
                    }
                    mieVar3.g = f12;
                    float f13 = mieVar3.h;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                        f13 = d4.getFloat(6, f13);
                    }
                    mieVar3.h = f13;
                    float f14 = mieVar3.i;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                        f14 = d4.getFloat(7, f14);
                    }
                    mieVar3.i = f14;
                    String string6 = d4.getString(0);
                    if (string6 != null) {
                        mieVar3.k = string6;
                    }
                    mieVar3.c();
                    d4.recycle();
                    mieVar2.b.add(mieVar3);
                    arrayDeque.push(mieVar3);
                    if (mieVar3.getGroupName() != null) {
                        puVar.put(mieVar3.getGroupName(), mieVar3);
                    }
                    qieVar3.a = qieVar3.a;
                }
                i2 = 1;
            } else {
                i = depth;
                i2 = 1;
                if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                    arrayDeque.pop();
                }
            }
            eventType = xmlPullParser.next();
            i4 = i2;
            depth = i;
        }
        if (z2) {
            throw new XmlPullParserException("no path defined");
        }
        this.d = d(qieVar.c, qieVar.d);
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = (Drawable) this.b;
        return drawable != null ? drawable.isAutoMirrored() : this.c.e;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful()) {
            return true;
        }
        qie qieVar = this.c;
        if (qieVar == null) {
            return false;
        }
        pie pieVar = qieVar.b;
        Boolean bool = pieVar.n;
        if (bool == null) {
            bool = Boolean.valueOf(pieVar.g.a());
            pieVar.n = bool;
        }
        if (bool.booleanValue()) {
            return true;
        }
        ColorStateList colorStateList = this.c.c;
        return colorStateList != null && colorStateList.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f && super.mutate() == this) {
            qie qieVar = this.c;
            qie qieVar2 = new qie();
            qieVar2.c = null;
            qieVar2.d = w;
            if (qieVar != null) {
                qieVar2.a = qieVar.a;
                pie pieVar = new pie(qieVar.b);
                qieVar2.b = pieVar;
                if (qieVar.b.e != null) {
                    pieVar.e = new Paint(qieVar.b.e);
                }
                if (qieVar.b.d != null) {
                    qieVar2.b.d = new Paint(qieVar.b.d);
                }
                qieVar2.c = qieVar.c;
                qieVar2.d = qieVar.d;
                qieVar2.e = qieVar.e;
            }
            this.c = qieVar2;
            this.f = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z;
        PorterDuff.Mode mode;
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        qie qieVar = this.c;
        ColorStateList colorStateList = qieVar.c;
        if (colorStateList == null || (mode = qieVar.d) == null) {
            z = false;
        } else {
            this.d = d(colorStateList, mode);
            invalidateSelf();
            z = true;
        }
        pie pieVar = qieVar.b;
        Boolean bool = pieVar.n;
        if (bool == null) {
            bool = Boolean.valueOf(pieVar.g.a());
            pieVar.n = bool;
        }
        if (bool.booleanValue()) {
            boolean b = qieVar.b.g.b(iArr);
            qieVar.k |= b;
            if (b) {
                invalidateSelf();
                return true;
            }
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public final void scheduleSelf(Runnable runnable, long j) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j);
        } else {
            super.scheduleSelf(runnable, j);
        }
    }

    @Override // cu2, android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else if (this.c.b.getRootAlpha() != i) {
            this.c.b.setRootAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.setAutoMirrored(z);
        } else {
            this.c.e = z;
        }
    }

    @Override // cu2, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.e = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.setTint(i);
        } else {
            setTintList(ColorStateList.valueOf(i));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
            return;
        }
        qie qieVar = this.c;
        if (qieVar.c != colorStateList) {
            qieVar.c = colorStateList;
            this.d = d(colorStateList, qieVar.d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.setTintMode(mode);
            return;
        }
        qie qieVar = this.c;
        if (qieVar.d != mode) {
            qieVar.d = mode;
            this.d = d(qieVar.c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = (Drawable) this.b;
        return drawable != null ? drawable.setVisible(z, z2) : super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void unscheduleSelf(Runnable runnable) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    public sie(qie qieVar) {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        this.c = qieVar;
        this.d = d(qieVar.c, qieVar.d);
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }
}
