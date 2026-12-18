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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class axc extends ht2 {
    public static final PorterDuff.Mode w = PorterDuff.Mode.SRC_IN;
    public ywc c;
    public PorterDuffColorFilter d;
    public ColorFilter e;
    public boolean f;
    public boolean h;
    public final float[] n;
    public final Matrix r;
    public final Rect s;

    public axc() {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        ywc ywcVar = new ywc();
        ywcVar.c = null;
        ywcVar.d = w;
        ywcVar.b = new xwc();
        this.c = ywcVar;
    }

    public static axc c(Resources resources, int i, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            axc axcVar = new axc();
            ThreadLocal threadLocal = tt9.a;
            axcVar.b = resources.getDrawable(i, theme);
            new zwc(((Drawable) axcVar.b).getConstantState());
            return axcVar;
        }
        try {
            XmlResourceParser xml = resources.getXml(i);
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    axc axcVar2 = new axc();
                    axcVar2.inflate(resources, xml, asAttributeSet, theme);
                    return axcVar2;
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
        ywc ywcVar = this.c;
        Bitmap bitmap = ywcVar.f;
        if (bitmap == null || min != bitmap.getWidth() || min2 != ywcVar.f.getHeight()) {
            ywcVar.f = Bitmap.createBitmap(min, min2, Bitmap.Config.ARGB_8888);
            ywcVar.k = true;
        }
        boolean z = this.h;
        ywc ywcVar2 = this.c;
        if (!z) {
            ywcVar2.f.eraseColor(0);
            Canvas canvas2 = new Canvas(ywcVar2.f);
            xwc xwcVar = ywcVar2.b;
            xwcVar.a(xwcVar.g, xwc.p, canvas2, min, min2);
        } else if (ywcVar2.k || ywcVar2.g != ywcVar2.c || ywcVar2.h != ywcVar2.d || ywcVar2.j != ywcVar2.e || ywcVar2.i != ywcVar2.b.getRootAlpha()) {
            ywc ywcVar3 = this.c;
            ywcVar3.f.eraseColor(0);
            Canvas canvas3 = new Canvas(ywcVar3.f);
            xwc xwcVar2 = ywcVar3.b;
            xwcVar2.a(xwcVar2.g, xwc.p, canvas3, min, min2);
            ywc ywcVar4 = this.c;
            ywcVar4.g = ywcVar4.c;
            ywcVar4.h = ywcVar4.d;
            ywcVar4.i = ywcVar4.b.getRootAlpha();
            ywcVar4.j = ywcVar4.e;
            ywcVar4.k = false;
        }
        ywc ywcVar5 = this.c;
        if (ywcVar5.b.getRootAlpha() < 255 || colorFilter != null) {
            if (ywcVar5.l == null) {
                Paint paint2 = new Paint();
                ywcVar5.l = paint2;
                paint2.setFilterBitmap(true);
            }
            ywcVar5.l.setAlpha(ywcVar5.b.getRootAlpha());
            ywcVar5.l.setColorFilter(colorFilter);
            paint = ywcVar5.l;
        } else {
            paint = null;
        }
        canvas.drawBitmap(ywcVar5.f, (Rect) null, rect, paint);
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
            return new zwc(((Drawable) this.b).getConstantState());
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

    @Override // ht2, android.graphics.drawable.Drawable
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
        ywc ywcVar = this.c;
        ywcVar.b = new xwc();
        TypedArray d = cof.d(resources, theme, attributeSet, lf0.b);
        ywc ywcVar2 = this.c;
        xwc xwcVar = ywcVar2.b;
        int i3 = !cof.c(xmlPullParser, "tintMode") ? -1 : d.getInt(6, -1);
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
        ywcVar2.d = mode;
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
                ThreadLocal threadLocal = kq2.a;
                try {
                    colorStateList = kq2.a(resources2, resources2.getXml(resourceId), theme);
                } catch (Exception e) {
                    Log.e("CSLCompat", "Failed to inflate ColorStateList.", e);
                }
            } else {
                colorStateList = ColorStateList.valueOf(typedValue.data);
            }
        }
        ColorStateList colorStateList2 = colorStateList;
        if (colorStateList2 != null) {
            ywcVar2.c = colorStateList2;
        }
        boolean z = ywcVar2.e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z = d.getBoolean(5, z);
        }
        ywcVar2.e = z;
        float f = xwcVar.j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f = d.getFloat(7, f);
        }
        xwcVar.j = f;
        float f2 = xwcVar.k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f2 = d.getFloat(8, f2);
        }
        xwcVar.k = f2;
        if (xwcVar.j <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f2 <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        xwcVar.h = d.getDimension(3, xwcVar.h);
        float dimension = d.getDimension(2, xwcVar.i);
        xwcVar.i = dimension;
        if (xwcVar.h <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires height > 0");
        }
        float alpha = xwcVar.getAlpha();
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
            alpha = d.getFloat(4, alpha);
        }
        xwcVar.setAlpha(alpha);
        String string = d.getString(0);
        if (string != null) {
            xwcVar.m = string;
            xwcVar.o.put(string, xwcVar);
        }
        d.recycle();
        ywcVar.a = getChangingConfigurations();
        ywcVar.k = true;
        ywc ywcVar3 = this.c;
        xwc xwcVar2 = ywcVar3.b;
        ArrayDeque arrayDeque = new ArrayDeque();
        uwc uwcVar = xwcVar2.g;
        rt rtVar = xwcVar2.o;
        arrayDeque.push(uwcVar);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z2 = true;
        while (eventType != i4 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                uwc uwcVar2 = (uwc) arrayDeque.peek();
                i = depth;
                if ("path".equals(name)) {
                    twc twcVar = new twc();
                    twcVar.e = 0.0f;
                    twcVar.g = 1.0f;
                    twcVar.h = 1.0f;
                    twcVar.i = 0.0f;
                    twcVar.j = 1.0f;
                    twcVar.k = 0.0f;
                    Paint.Cap cap = Paint.Cap.BUTT;
                    twcVar.l = cap;
                    Paint.Join join = Paint.Join.MITER;
                    twcVar.m = join;
                    twcVar.n = 4.0f;
                    TypedArray d2 = cof.d(resources, theme, attributeSet, lf0.d);
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                        String string2 = d2.getString(0);
                        if (string2 != null) {
                            twcVar.b = string2;
                        }
                        String string3 = d2.getString(2);
                        if (string3 != null) {
                            twcVar.a = qhf.c(string3);
                        }
                        twcVar.f = cof.a(d2, xmlPullParser, theme, "fillColor", 1);
                        float f3 = twcVar.h;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                            f3 = d2.getFloat(12, f3);
                        }
                        twcVar.h = f3;
                        int i6 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null ? d2.getInt(8, -1) : -1;
                        twcVar.l = i6 != 0 ? i6 != 1 ? i6 != 2 ? twcVar.l : Paint.Cap.SQUARE : Paint.Cap.ROUND : cap;
                        int i7 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null ? d2.getInt(9, -1) : -1;
                        twcVar.m = i7 != 0 ? i7 != 1 ? i7 != 2 ? twcVar.m : Paint.Join.BEVEL : Paint.Join.ROUND : join;
                        float f4 = twcVar.n;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                            f4 = d2.getFloat(10, f4);
                        }
                        twcVar.n = f4;
                        twcVar.d = cof.a(d2, xmlPullParser, theme, "strokeColor", 3);
                        float f5 = twcVar.g;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                            f5 = d2.getFloat(11, f5);
                        }
                        twcVar.g = f5;
                        float f6 = twcVar.e;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                            f6 = d2.getFloat(4, f6);
                        }
                        twcVar.e = f6;
                        float f7 = twcVar.j;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                            f7 = d2.getFloat(6, f7);
                        }
                        twcVar.j = f7;
                        float f8 = twcVar.k;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                            f8 = d2.getFloat(7, f8);
                        }
                        twcVar.k = f8;
                        float f9 = twcVar.i;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                            f9 = d2.getFloat(5, f9);
                        }
                        twcVar.i = f9;
                        int i8 = twcVar.c;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                            i8 = d2.getInt(13, i8);
                        }
                        twcVar.c = i8;
                    }
                    d2.recycle();
                    uwcVar2.b.add(twcVar);
                    if (twcVar.getPathName() != null) {
                        rtVar.put(twcVar.getPathName(), twcVar);
                    }
                    ywcVar3.a = ywcVar3.a;
                    z2 = false;
                } else if ("clip-path".equals(name)) {
                    swc swcVar = new swc();
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                        TypedArray d3 = cof.d(resources, theme, attributeSet, lf0.e);
                        String string4 = d3.getString(0);
                        if (string4 != null) {
                            swcVar.b = string4;
                        }
                        String string5 = d3.getString(1);
                        if (string5 != null) {
                            swcVar.a = qhf.c(string5);
                        }
                        swcVar.c = !cof.c(xmlPullParser, "fillType") ? 0 : d3.getInt(2, 0);
                        d3.recycle();
                    }
                    uwcVar2.b.add(swcVar);
                    if (swcVar.getPathName() != null) {
                        rtVar.put(swcVar.getPathName(), swcVar);
                    }
                    ywcVar3.a = ywcVar3.a;
                } else if ("group".equals(name)) {
                    uwc uwcVar3 = new uwc();
                    TypedArray d4 = cof.d(resources, theme, attributeSet, lf0.c);
                    float f10 = uwcVar3.c;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "rotation") != null) {
                        f10 = d4.getFloat(5, f10);
                    }
                    uwcVar3.c = f10;
                    uwcVar3.d = d4.getFloat(1, uwcVar3.d);
                    uwcVar3.e = d4.getFloat(2, uwcVar3.e);
                    float f11 = uwcVar3.f;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                        f11 = d4.getFloat(3, f11);
                    }
                    uwcVar3.f = f11;
                    float f12 = uwcVar3.g;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                        f12 = d4.getFloat(4, f12);
                    }
                    uwcVar3.g = f12;
                    float f13 = uwcVar3.h;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                        f13 = d4.getFloat(6, f13);
                    }
                    uwcVar3.h = f13;
                    float f14 = uwcVar3.i;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                        f14 = d4.getFloat(7, f14);
                    }
                    uwcVar3.i = f14;
                    String string6 = d4.getString(0);
                    if (string6 != null) {
                        uwcVar3.k = string6;
                    }
                    uwcVar3.c();
                    d4.recycle();
                    uwcVar2.b.add(uwcVar3);
                    arrayDeque.push(uwcVar3);
                    if (uwcVar3.getGroupName() != null) {
                        rtVar.put(uwcVar3.getGroupName(), uwcVar3);
                    }
                    ywcVar3.a = ywcVar3.a;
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
        this.d = d(ywcVar.c, ywcVar.d);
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
        ywc ywcVar = this.c;
        if (ywcVar == null) {
            return false;
        }
        xwc xwcVar = ywcVar.b;
        Boolean bool = xwcVar.n;
        if (bool == null) {
            bool = Boolean.valueOf(xwcVar.g.a());
            xwcVar.n = bool;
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
            ywc ywcVar = this.c;
            ywc ywcVar2 = new ywc();
            ywcVar2.c = null;
            ywcVar2.d = w;
            if (ywcVar != null) {
                ywcVar2.a = ywcVar.a;
                xwc xwcVar = new xwc(ywcVar.b);
                ywcVar2.b = xwcVar;
                if (ywcVar.b.e != null) {
                    xwcVar.e = new Paint(ywcVar.b.e);
                }
                if (ywcVar.b.d != null) {
                    ywcVar2.b.d = new Paint(ywcVar.b.d);
                }
                ywcVar2.c = ywcVar.c;
                ywcVar2.d = ywcVar.d;
                ywcVar2.e = ywcVar.e;
            }
            this.c = ywcVar2;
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
        ywc ywcVar = this.c;
        ColorStateList colorStateList = ywcVar.c;
        if (colorStateList == null || (mode = ywcVar.d) == null) {
            z = false;
        } else {
            this.d = d(colorStateList, mode);
            invalidateSelf();
            z = true;
        }
        xwc xwcVar = ywcVar.b;
        Boolean bool = xwcVar.n;
        if (bool == null) {
            bool = Boolean.valueOf(xwcVar.g.a());
            xwcVar.n = bool;
        }
        if (bool.booleanValue()) {
            boolean b = ywcVar.b.g.b(iArr);
            ywcVar.k |= b;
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

    @Override // ht2, android.graphics.drawable.Drawable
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

    @Override // ht2, android.graphics.drawable.Drawable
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
        ywc ywcVar = this.c;
        if (ywcVar.c != colorStateList) {
            ywcVar.c = colorStateList;
            this.d = d(colorStateList, ywcVar.d);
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
        ywc ywcVar = this.c;
        if (ywcVar.d != mode) {
            ywcVar.d = mode;
            this.d = d(ywcVar.c, mode);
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

    public axc(ywc ywcVar) {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        this.c = ywcVar;
        this.d = d(ywcVar.c, ywcVar.d);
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
