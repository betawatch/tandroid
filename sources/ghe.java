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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ghe extends bu2 {
    public static final PorterDuff.Mode w = PorterDuff.Mode.SRC_IN;
    public ehe c;
    public PorterDuffColorFilter d;
    public ColorFilter e;
    public boolean f;
    public boolean h;
    public final float[] n;
    public final Matrix r;
    public final Rect s;

    public ghe() {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        ehe eheVar = new ehe();
        eheVar.c = null;
        eheVar.d = w;
        eheVar.b = new dhe();
        this.c = eheVar;
    }

    public static ghe c(Resources resources, int i, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            ghe gheVar = new ghe();
            ThreadLocal threadLocal = gu9.a;
            gheVar.b = resources.getDrawable(i, theme);
            new fhe(((Drawable) gheVar.b).getConstantState());
            return gheVar;
        }
        try {
            XmlResourceParser xml = resources.getXml(i);
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    ghe gheVar2 = new ghe();
                    gheVar2.inflate(resources, xml, asAttributeSet, theme);
                    return gheVar2;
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
        ehe eheVar = this.c;
        Bitmap bitmap = eheVar.f;
        if (bitmap == null || min != bitmap.getWidth() || min2 != eheVar.f.getHeight()) {
            eheVar.f = Bitmap.createBitmap(min, min2, Bitmap.Config.ARGB_8888);
            eheVar.k = true;
        }
        boolean z = this.h;
        ehe eheVar2 = this.c;
        if (!z) {
            eheVar2.f.eraseColor(0);
            Canvas canvas2 = new Canvas(eheVar2.f);
            dhe dheVar = eheVar2.b;
            dheVar.a(dheVar.g, dhe.p, canvas2, min, min2);
        } else if (eheVar2.k || eheVar2.g != eheVar2.c || eheVar2.h != eheVar2.d || eheVar2.j != eheVar2.e || eheVar2.i != eheVar2.b.getRootAlpha()) {
            ehe eheVar3 = this.c;
            eheVar3.f.eraseColor(0);
            Canvas canvas3 = new Canvas(eheVar3.f);
            dhe dheVar2 = eheVar3.b;
            dheVar2.a(dheVar2.g, dhe.p, canvas3, min, min2);
            ehe eheVar4 = this.c;
            eheVar4.g = eheVar4.c;
            eheVar4.h = eheVar4.d;
            eheVar4.i = eheVar4.b.getRootAlpha();
            eheVar4.j = eheVar4.e;
            eheVar4.k = false;
        }
        ehe eheVar5 = this.c;
        if (eheVar5.b.getRootAlpha() < 255 || colorFilter != null) {
            if (eheVar5.l == null) {
                Paint paint2 = new Paint();
                eheVar5.l = paint2;
                paint2.setFilterBitmap(true);
            }
            eheVar5.l.setAlpha(eheVar5.b.getRootAlpha());
            eheVar5.l.setColorFilter(colorFilter);
            paint = eheVar5.l;
        } else {
            paint = null;
        }
        canvas.drawBitmap(eheVar5.f, (Rect) null, rect, paint);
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
            return new fhe(((Drawable) this.b).getConstantState());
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

    @Override // bu2, android.graphics.drawable.Drawable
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
        ehe eheVar = this.c;
        eheVar.b = new dhe();
        TypedArray d = p8h.d(resources, theme, attributeSet, ig0.b);
        ehe eheVar2 = this.c;
        dhe dheVar = eheVar2.b;
        int i3 = !p8h.c(xmlPullParser, "tintMode") ? -1 : d.getInt(6, -1);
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
        eheVar2.d = mode;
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
                ThreadLocal threadLocal = er2.a;
                try {
                    colorStateList = er2.a(resources2, resources2.getXml(resourceId), theme);
                } catch (Exception e) {
                    Log.e("CSLCompat", "Failed to inflate ColorStateList.", e);
                }
            } else {
                colorStateList = ColorStateList.valueOf(typedValue.data);
            }
        }
        ColorStateList colorStateList2 = colorStateList;
        if (colorStateList2 != null) {
            eheVar2.c = colorStateList2;
        }
        boolean z = eheVar2.e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z = d.getBoolean(5, z);
        }
        eheVar2.e = z;
        float f = dheVar.j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f = d.getFloat(7, f);
        }
        dheVar.j = f;
        float f2 = dheVar.k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f2 = d.getFloat(8, f2);
        }
        dheVar.k = f2;
        if (dheVar.j <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f2 <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        dheVar.h = d.getDimension(3, dheVar.h);
        float dimension = d.getDimension(2, dheVar.i);
        dheVar.i = dimension;
        if (dheVar.h <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires height > 0");
        }
        float alpha = dheVar.getAlpha();
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
            alpha = d.getFloat(4, alpha);
        }
        dheVar.setAlpha(alpha);
        String string = d.getString(0);
        if (string != null) {
            dheVar.m = string;
            dheVar.o.put(string, dheVar);
        }
        d.recycle();
        eheVar.a = getChangingConfigurations();
        eheVar.k = true;
        ehe eheVar3 = this.c;
        dhe dheVar2 = eheVar3.b;
        ArrayDeque arrayDeque = new ArrayDeque();
        ahe aheVar = dheVar2.g;
        pu puVar = dheVar2.o;
        arrayDeque.push(aheVar);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z2 = true;
        while (eventType != i4 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                ahe aheVar2 = (ahe) arrayDeque.peek();
                i = depth;
                if ("path".equals(name)) {
                    zge zgeVar = new zge();
                    zgeVar.e = 0.0f;
                    zgeVar.g = 1.0f;
                    zgeVar.h = 1.0f;
                    zgeVar.i = 0.0f;
                    zgeVar.j = 1.0f;
                    zgeVar.k = 0.0f;
                    Paint.Cap cap = Paint.Cap.BUTT;
                    zgeVar.l = cap;
                    Paint.Join join = Paint.Join.MITER;
                    zgeVar.m = join;
                    zgeVar.n = 4.0f;
                    TypedArray d2 = p8h.d(resources, theme, attributeSet, ig0.d);
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                        String string2 = d2.getString(0);
                        if (string2 != null) {
                            zgeVar.b = string2;
                        }
                        String string3 = d2.getString(2);
                        if (string3 != null) {
                            zgeVar.a = y1h.c(string3);
                        }
                        zgeVar.f = p8h.a(d2, xmlPullParser, theme, "fillColor", 1);
                        float f3 = zgeVar.h;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                            f3 = d2.getFloat(12, f3);
                        }
                        zgeVar.h = f3;
                        int i6 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null ? d2.getInt(8, -1) : -1;
                        zgeVar.l = i6 != 0 ? i6 != 1 ? i6 != 2 ? zgeVar.l : Paint.Cap.SQUARE : Paint.Cap.ROUND : cap;
                        int i7 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null ? d2.getInt(9, -1) : -1;
                        zgeVar.m = i7 != 0 ? i7 != 1 ? i7 != 2 ? zgeVar.m : Paint.Join.BEVEL : Paint.Join.ROUND : join;
                        float f4 = zgeVar.n;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                            f4 = d2.getFloat(10, f4);
                        }
                        zgeVar.n = f4;
                        zgeVar.d = p8h.a(d2, xmlPullParser, theme, "strokeColor", 3);
                        float f5 = zgeVar.g;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                            f5 = d2.getFloat(11, f5);
                        }
                        zgeVar.g = f5;
                        float f6 = zgeVar.e;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                            f6 = d2.getFloat(4, f6);
                        }
                        zgeVar.e = f6;
                        float f7 = zgeVar.j;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                            f7 = d2.getFloat(6, f7);
                        }
                        zgeVar.j = f7;
                        float f8 = zgeVar.k;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                            f8 = d2.getFloat(7, f8);
                        }
                        zgeVar.k = f8;
                        float f9 = zgeVar.i;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                            f9 = d2.getFloat(5, f9);
                        }
                        zgeVar.i = f9;
                        int i8 = zgeVar.c;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                            i8 = d2.getInt(13, i8);
                        }
                        zgeVar.c = i8;
                    }
                    d2.recycle();
                    aheVar2.b.add(zgeVar);
                    if (zgeVar.getPathName() != null) {
                        puVar.put(zgeVar.getPathName(), zgeVar);
                    }
                    eheVar3.a = eheVar3.a;
                    z2 = false;
                } else if ("clip-path".equals(name)) {
                    yge ygeVar = new yge();
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                        TypedArray d3 = p8h.d(resources, theme, attributeSet, ig0.e);
                        String string4 = d3.getString(0);
                        if (string4 != null) {
                            ygeVar.b = string4;
                        }
                        String string5 = d3.getString(1);
                        if (string5 != null) {
                            ygeVar.a = y1h.c(string5);
                        }
                        ygeVar.c = !p8h.c(xmlPullParser, "fillType") ? 0 : d3.getInt(2, 0);
                        d3.recycle();
                    }
                    aheVar2.b.add(ygeVar);
                    if (ygeVar.getPathName() != null) {
                        puVar.put(ygeVar.getPathName(), ygeVar);
                    }
                    eheVar3.a = eheVar3.a;
                } else if ("group".equals(name)) {
                    ahe aheVar3 = new ahe();
                    TypedArray d4 = p8h.d(resources, theme, attributeSet, ig0.c);
                    float f10 = aheVar3.c;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "rotation") != null) {
                        f10 = d4.getFloat(5, f10);
                    }
                    aheVar3.c = f10;
                    aheVar3.d = d4.getFloat(1, aheVar3.d);
                    aheVar3.e = d4.getFloat(2, aheVar3.e);
                    float f11 = aheVar3.f;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                        f11 = d4.getFloat(3, f11);
                    }
                    aheVar3.f = f11;
                    float f12 = aheVar3.g;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                        f12 = d4.getFloat(4, f12);
                    }
                    aheVar3.g = f12;
                    float f13 = aheVar3.h;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                        f13 = d4.getFloat(6, f13);
                    }
                    aheVar3.h = f13;
                    float f14 = aheVar3.i;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                        f14 = d4.getFloat(7, f14);
                    }
                    aheVar3.i = f14;
                    String string6 = d4.getString(0);
                    if (string6 != null) {
                        aheVar3.k = string6;
                    }
                    aheVar3.c();
                    d4.recycle();
                    aheVar2.b.add(aheVar3);
                    arrayDeque.push(aheVar3);
                    if (aheVar3.getGroupName() != null) {
                        puVar.put(aheVar3.getGroupName(), aheVar3);
                    }
                    eheVar3.a = eheVar3.a;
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
        this.d = d(eheVar.c, eheVar.d);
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
        ehe eheVar = this.c;
        if (eheVar == null) {
            return false;
        }
        dhe dheVar = eheVar.b;
        Boolean bool = dheVar.n;
        if (bool == null) {
            bool = Boolean.valueOf(dheVar.g.a());
            dheVar.n = bool;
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
            ehe eheVar = this.c;
            ehe eheVar2 = new ehe();
            eheVar2.c = null;
            eheVar2.d = w;
            if (eheVar != null) {
                eheVar2.a = eheVar.a;
                dhe dheVar = new dhe(eheVar.b);
                eheVar2.b = dheVar;
                if (eheVar.b.e != null) {
                    dheVar.e = new Paint(eheVar.b.e);
                }
                if (eheVar.b.d != null) {
                    eheVar2.b.d = new Paint(eheVar.b.d);
                }
                eheVar2.c = eheVar.c;
                eheVar2.d = eheVar.d;
                eheVar2.e = eheVar.e;
            }
            this.c = eheVar2;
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
        ehe eheVar = this.c;
        ColorStateList colorStateList = eheVar.c;
        if (colorStateList == null || (mode = eheVar.d) == null) {
            z = false;
        } else {
            this.d = d(colorStateList, mode);
            invalidateSelf();
            z = true;
        }
        dhe dheVar = eheVar.b;
        Boolean bool = dheVar.n;
        if (bool == null) {
            bool = Boolean.valueOf(dheVar.g.a());
            dheVar.n = bool;
        }
        if (bool.booleanValue()) {
            boolean b = eheVar.b.g.b(iArr);
            eheVar.k |= b;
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

    @Override // bu2, android.graphics.drawable.Drawable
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

    @Override // bu2, android.graphics.drawable.Drawable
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
        ehe eheVar = this.c;
        if (eheVar.c != colorStateList) {
            eheVar.c = colorStateList;
            this.d = d(colorStateList, eheVar.d);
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
        ehe eheVar = this.c;
        if (eheVar.d != mode) {
            eheVar.d = mode;
            this.d = d(eheVar.c, mode);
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

    public ghe(ehe eheVar) {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        this.c = eheVar;
        this.d = d(eheVar.c, eheVar.d);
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
