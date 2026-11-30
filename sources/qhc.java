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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class qhc extends bq2 {
    public static final PorterDuff.Mode w = PorterDuff.Mode.SRC_IN;
    public ohc c;
    public PorterDuffColorFilter d;
    public ColorFilter e;
    public boolean f;
    public boolean h;
    public final float[] n;
    public final Matrix r;
    public final Rect s;

    public qhc() {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        ohc ohcVar = new ohc();
        ohcVar.c = null;
        ohcVar.d = w;
        ohcVar.b = new nhc();
        this.c = ohcVar;
    }

    public static qhc c(Resources resources, int i, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            qhc qhcVar = new qhc();
            ThreadLocal threadLocal = ph9.a;
            qhcVar.b = resources.getDrawable(i, theme);
            new phc(((Drawable) qhcVar.b).getConstantState());
            return qhcVar;
        }
        try {
            XmlResourceParser xml = resources.getXml(i);
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    qhc qhcVar2 = new qhc();
                    qhcVar2.inflate(resources, xml, asAttributeSet, theme);
                    return qhcVar2;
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
        ohc ohcVar = this.c;
        Bitmap bitmap = ohcVar.f;
        if (bitmap == null || min != bitmap.getWidth() || min2 != ohcVar.f.getHeight()) {
            ohcVar.f = Bitmap.createBitmap(min, min2, Bitmap.Config.ARGB_8888);
            ohcVar.k = true;
        }
        boolean z = this.h;
        ohc ohcVar2 = this.c;
        if (!z) {
            ohcVar2.f.eraseColor(0);
            Canvas canvas2 = new Canvas(ohcVar2.f);
            nhc nhcVar = ohcVar2.b;
            nhcVar.a(nhcVar.g, nhc.p, canvas2, min, min2);
        } else if (ohcVar2.k || ohcVar2.g != ohcVar2.c || ohcVar2.h != ohcVar2.d || ohcVar2.j != ohcVar2.e || ohcVar2.i != ohcVar2.b.getRootAlpha()) {
            ohc ohcVar3 = this.c;
            ohcVar3.f.eraseColor(0);
            Canvas canvas3 = new Canvas(ohcVar3.f);
            nhc nhcVar2 = ohcVar3.b;
            nhcVar2.a(nhcVar2.g, nhc.p, canvas3, min, min2);
            ohc ohcVar4 = this.c;
            ohcVar4.g = ohcVar4.c;
            ohcVar4.h = ohcVar4.d;
            ohcVar4.i = ohcVar4.b.getRootAlpha();
            ohcVar4.j = ohcVar4.e;
            ohcVar4.k = false;
        }
        ohc ohcVar5 = this.c;
        if (ohcVar5.b.getRootAlpha() < 255 || colorFilter != null) {
            if (ohcVar5.l == null) {
                Paint paint2 = new Paint();
                ohcVar5.l = paint2;
                paint2.setFilterBitmap(true);
            }
            ohcVar5.l.setAlpha(ohcVar5.b.getRootAlpha());
            ohcVar5.l.setColorFilter(colorFilter);
            paint = ohcVar5.l;
        } else {
            paint = null;
        }
        canvas.drawBitmap(ohcVar5.f, (Rect) null, rect, paint);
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
            return new phc(((Drawable) this.b).getConstantState());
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

    @Override // bq2, android.graphics.drawable.Drawable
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
        ohc ohcVar = this.c;
        ohcVar.b = new nhc();
        TypedArray d = g6f.d(resources, theme, attributeSet, rd0.b);
        ohc ohcVar2 = this.c;
        nhc nhcVar = ohcVar2.b;
        int i3 = !g6f.c(xmlPullParser, "tintMode") ? -1 : d.getInt(6, -1);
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
        ohcVar2.d = mode;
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
                ThreadLocal threadLocal = en2.a;
                try {
                    colorStateList = en2.a(resources2, resources2.getXml(resourceId), theme);
                } catch (Exception e) {
                    Log.e("CSLCompat", "Failed to inflate ColorStateList.", e);
                }
            } else {
                colorStateList = ColorStateList.valueOf(typedValue.data);
            }
        }
        ColorStateList colorStateList2 = colorStateList;
        if (colorStateList2 != null) {
            ohcVar2.c = colorStateList2;
        }
        boolean z = ohcVar2.e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z = d.getBoolean(5, z);
        }
        ohcVar2.e = z;
        float f = nhcVar.j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f = d.getFloat(7, f);
        }
        nhcVar.j = f;
        float f2 = nhcVar.k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f2 = d.getFloat(8, f2);
        }
        nhcVar.k = f2;
        if (nhcVar.j <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f2 <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        nhcVar.h = d.getDimension(3, nhcVar.h);
        float dimension = d.getDimension(2, nhcVar.i);
        nhcVar.i = dimension;
        if (nhcVar.h <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires height > 0");
        }
        float alpha = nhcVar.getAlpha();
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
            alpha = d.getFloat(4, alpha);
        }
        nhcVar.setAlpha(alpha);
        String string = d.getString(0);
        if (string != null) {
            nhcVar.m = string;
            nhcVar.o.put(string, nhcVar);
        }
        d.recycle();
        ohcVar.a = getChangingConfigurations();
        ohcVar.k = true;
        ohc ohcVar3 = this.c;
        nhc nhcVar2 = ohcVar3.b;
        ArrayDeque arrayDeque = new ArrayDeque();
        khc khcVar = nhcVar2.g;
        ps psVar = nhcVar2.o;
        arrayDeque.push(khcVar);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z2 = true;
        while (eventType != i4 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                khc khcVar2 = (khc) arrayDeque.peek();
                i = depth;
                if ("path".equals(name)) {
                    jhc jhcVar = new jhc();
                    jhcVar.e = 0.0f;
                    jhcVar.g = 1.0f;
                    jhcVar.h = 1.0f;
                    jhcVar.i = 0.0f;
                    jhcVar.j = 1.0f;
                    jhcVar.k = 0.0f;
                    Paint.Cap cap = Paint.Cap.BUTT;
                    jhcVar.l = cap;
                    Paint.Join join = Paint.Join.MITER;
                    jhcVar.m = join;
                    jhcVar.n = 4.0f;
                    TypedArray d2 = g6f.d(resources, theme, attributeSet, rd0.d);
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                        String string2 = d2.getString(0);
                        if (string2 != null) {
                            jhcVar.b = string2;
                        }
                        String string3 = d2.getString(2);
                        if (string3 != null) {
                            jhcVar.a = zze.c(string3);
                        }
                        jhcVar.f = g6f.a(d2, xmlPullParser, theme, "fillColor", 1);
                        float f3 = jhcVar.h;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                            f3 = d2.getFloat(12, f3);
                        }
                        jhcVar.h = f3;
                        int i6 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null ? d2.getInt(8, -1) : -1;
                        jhcVar.l = i6 != 0 ? i6 != 1 ? i6 != 2 ? jhcVar.l : Paint.Cap.SQUARE : Paint.Cap.ROUND : cap;
                        int i7 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null ? d2.getInt(9, -1) : -1;
                        jhcVar.m = i7 != 0 ? i7 != 1 ? i7 != 2 ? jhcVar.m : Paint.Join.BEVEL : Paint.Join.ROUND : join;
                        float f4 = jhcVar.n;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                            f4 = d2.getFloat(10, f4);
                        }
                        jhcVar.n = f4;
                        jhcVar.d = g6f.a(d2, xmlPullParser, theme, "strokeColor", 3);
                        float f5 = jhcVar.g;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                            f5 = d2.getFloat(11, f5);
                        }
                        jhcVar.g = f5;
                        float f6 = jhcVar.e;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                            f6 = d2.getFloat(4, f6);
                        }
                        jhcVar.e = f6;
                        float f7 = jhcVar.j;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                            f7 = d2.getFloat(6, f7);
                        }
                        jhcVar.j = f7;
                        float f8 = jhcVar.k;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                            f8 = d2.getFloat(7, f8);
                        }
                        jhcVar.k = f8;
                        float f9 = jhcVar.i;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                            f9 = d2.getFloat(5, f9);
                        }
                        jhcVar.i = f9;
                        int i8 = jhcVar.c;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                            i8 = d2.getInt(13, i8);
                        }
                        jhcVar.c = i8;
                    }
                    d2.recycle();
                    khcVar2.b.add(jhcVar);
                    if (jhcVar.getPathName() != null) {
                        psVar.put(jhcVar.getPathName(), jhcVar);
                    }
                    ohcVar3.a = ohcVar3.a;
                    z2 = false;
                } else if ("clip-path".equals(name)) {
                    ihc ihcVar = new ihc();
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                        TypedArray d3 = g6f.d(resources, theme, attributeSet, rd0.e);
                        String string4 = d3.getString(0);
                        if (string4 != null) {
                            ihcVar.b = string4;
                        }
                        String string5 = d3.getString(1);
                        if (string5 != null) {
                            ihcVar.a = zze.c(string5);
                        }
                        ihcVar.c = !g6f.c(xmlPullParser, "fillType") ? 0 : d3.getInt(2, 0);
                        d3.recycle();
                    }
                    khcVar2.b.add(ihcVar);
                    if (ihcVar.getPathName() != null) {
                        psVar.put(ihcVar.getPathName(), ihcVar);
                    }
                    ohcVar3.a = ohcVar3.a;
                } else if ("group".equals(name)) {
                    khc khcVar3 = new khc();
                    TypedArray d4 = g6f.d(resources, theme, attributeSet, rd0.c);
                    float f10 = khcVar3.c;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "rotation") != null) {
                        f10 = d4.getFloat(5, f10);
                    }
                    khcVar3.c = f10;
                    khcVar3.d = d4.getFloat(1, khcVar3.d);
                    khcVar3.e = d4.getFloat(2, khcVar3.e);
                    float f11 = khcVar3.f;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                        f11 = d4.getFloat(3, f11);
                    }
                    khcVar3.f = f11;
                    float f12 = khcVar3.g;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                        f12 = d4.getFloat(4, f12);
                    }
                    khcVar3.g = f12;
                    float f13 = khcVar3.h;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                        f13 = d4.getFloat(6, f13);
                    }
                    khcVar3.h = f13;
                    float f14 = khcVar3.i;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                        f14 = d4.getFloat(7, f14);
                    }
                    khcVar3.i = f14;
                    String string6 = d4.getString(0);
                    if (string6 != null) {
                        khcVar3.k = string6;
                    }
                    khcVar3.c();
                    d4.recycle();
                    khcVar2.b.add(khcVar3);
                    arrayDeque.push(khcVar3);
                    if (khcVar3.getGroupName() != null) {
                        psVar.put(khcVar3.getGroupName(), khcVar3);
                    }
                    ohcVar3.a = ohcVar3.a;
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
        this.d = d(ohcVar.c, ohcVar.d);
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
        ohc ohcVar = this.c;
        if (ohcVar == null) {
            return false;
        }
        nhc nhcVar = ohcVar.b;
        Boolean bool = nhcVar.n;
        if (bool == null) {
            bool = Boolean.valueOf(nhcVar.g.a());
            nhcVar.n = bool;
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
            ohc ohcVar = this.c;
            ohc ohcVar2 = new ohc();
            ohcVar2.c = null;
            ohcVar2.d = w;
            if (ohcVar != null) {
                ohcVar2.a = ohcVar.a;
                nhc nhcVar = new nhc(ohcVar.b);
                ohcVar2.b = nhcVar;
                if (ohcVar.b.e != null) {
                    nhcVar.e = new Paint(ohcVar.b.e);
                }
                if (ohcVar.b.d != null) {
                    ohcVar2.b.d = new Paint(ohcVar.b.d);
                }
                ohcVar2.c = ohcVar.c;
                ohcVar2.d = ohcVar.d;
                ohcVar2.e = ohcVar.e;
            }
            this.c = ohcVar2;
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
        ohc ohcVar = this.c;
        ColorStateList colorStateList = ohcVar.c;
        if (colorStateList == null || (mode = ohcVar.d) == null) {
            z = false;
        } else {
            this.d = d(colorStateList, mode);
            invalidateSelf();
            z = true;
        }
        nhc nhcVar = ohcVar.b;
        Boolean bool = nhcVar.n;
        if (bool == null) {
            bool = Boolean.valueOf(nhcVar.g.a());
            nhcVar.n = bool;
        }
        if (bool.booleanValue()) {
            boolean b = ohcVar.b.g.b(iArr);
            ohcVar.k |= b;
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

    @Override // bq2, android.graphics.drawable.Drawable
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

    @Override // bq2, android.graphics.drawable.Drawable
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
        ohc ohcVar = this.c;
        if (ohcVar.c != colorStateList) {
            ohcVar.c = colorStateList;
            this.d = d(colorStateList, ohcVar.d);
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
        ohc ohcVar = this.c;
        if (ohcVar.d != mode) {
            ohcVar.d = mode;
            this.d = d(ohcVar.c, mode);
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

    public qhc(ohc ohcVar) {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        this.c = ohcVar;
        this.d = d(ohcVar.c, ohcVar.d);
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
