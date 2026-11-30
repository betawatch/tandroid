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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class igc extends aq2 {
    public static final PorterDuff.Mode w = PorterDuff.Mode.SRC_IN;
    public ggc c;
    public PorterDuffColorFilter d;
    public ColorFilter e;
    public boolean f;
    public boolean h;
    public final float[] n;
    public final Matrix r;
    public final Rect s;

    public igc() {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        ggc ggcVar = new ggc();
        ggcVar.c = null;
        ggcVar.d = w;
        ggcVar.b = new fgc();
        this.c = ggcVar;
    }

    public static igc c(Resources resources, int i, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            igc igcVar = new igc();
            ThreadLocal threadLocal = ig9.a;
            igcVar.b = resources.getDrawable(i, theme);
            new hgc(((Drawable) igcVar.b).getConstantState());
            return igcVar;
        }
        try {
            XmlResourceParser xml = resources.getXml(i);
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    igc igcVar2 = new igc();
                    igcVar2.inflate(resources, xml, asAttributeSet, theme);
                    return igcVar2;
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
        ggc ggcVar = this.c;
        Bitmap bitmap = ggcVar.f;
        if (bitmap == null || min != bitmap.getWidth() || min2 != ggcVar.f.getHeight()) {
            ggcVar.f = Bitmap.createBitmap(min, min2, Bitmap.Config.ARGB_8888);
            ggcVar.k = true;
        }
        boolean z = this.h;
        ggc ggcVar2 = this.c;
        if (!z) {
            ggcVar2.f.eraseColor(0);
            Canvas canvas2 = new Canvas(ggcVar2.f);
            fgc fgcVar = ggcVar2.b;
            fgcVar.a(fgcVar.g, fgc.p, canvas2, min, min2);
        } else if (ggcVar2.k || ggcVar2.g != ggcVar2.c || ggcVar2.h != ggcVar2.d || ggcVar2.j != ggcVar2.e || ggcVar2.i != ggcVar2.b.getRootAlpha()) {
            ggc ggcVar3 = this.c;
            ggcVar3.f.eraseColor(0);
            Canvas canvas3 = new Canvas(ggcVar3.f);
            fgc fgcVar2 = ggcVar3.b;
            fgcVar2.a(fgcVar2.g, fgc.p, canvas3, min, min2);
            ggc ggcVar4 = this.c;
            ggcVar4.g = ggcVar4.c;
            ggcVar4.h = ggcVar4.d;
            ggcVar4.i = ggcVar4.b.getRootAlpha();
            ggcVar4.j = ggcVar4.e;
            ggcVar4.k = false;
        }
        ggc ggcVar5 = this.c;
        if (ggcVar5.b.getRootAlpha() < 255 || colorFilter != null) {
            if (ggcVar5.l == null) {
                Paint paint2 = new Paint();
                ggcVar5.l = paint2;
                paint2.setFilterBitmap(true);
            }
            ggcVar5.l.setAlpha(ggcVar5.b.getRootAlpha());
            ggcVar5.l.setColorFilter(colorFilter);
            paint = ggcVar5.l;
        } else {
            paint = null;
        }
        canvas.drawBitmap(ggcVar5.f, (Rect) null, rect, paint);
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
            return new hgc(((Drawable) this.b).getConstantState());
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

    @Override // aq2, android.graphics.drawable.Drawable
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
        ggc ggcVar = this.c;
        ggcVar.b = new fgc();
        TypedArray d = m4f.d(resources, theme, attributeSet, rd0.b);
        ggc ggcVar2 = this.c;
        fgc fgcVar = ggcVar2.b;
        int i3 = !m4f.c(xmlPullParser, "tintMode") ? -1 : d.getInt(6, -1);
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
        ggcVar2.d = mode;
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
                ThreadLocal threadLocal = dn2.a;
                try {
                    colorStateList = dn2.a(resources2, resources2.getXml(resourceId), theme);
                } catch (Exception e) {
                    Log.e("CSLCompat", "Failed to inflate ColorStateList.", e);
                }
            } else {
                colorStateList = ColorStateList.valueOf(typedValue.data);
            }
        }
        ColorStateList colorStateList2 = colorStateList;
        if (colorStateList2 != null) {
            ggcVar2.c = colorStateList2;
        }
        boolean z = ggcVar2.e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z = d.getBoolean(5, z);
        }
        ggcVar2.e = z;
        float f = fgcVar.j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f = d.getFloat(7, f);
        }
        fgcVar.j = f;
        float f2 = fgcVar.k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f2 = d.getFloat(8, f2);
        }
        fgcVar.k = f2;
        if (fgcVar.j <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f2 <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        fgcVar.h = d.getDimension(3, fgcVar.h);
        float dimension = d.getDimension(2, fgcVar.i);
        fgcVar.i = dimension;
        if (fgcVar.h <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires height > 0");
        }
        float alpha = fgcVar.getAlpha();
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
            alpha = d.getFloat(4, alpha);
        }
        fgcVar.setAlpha(alpha);
        String string = d.getString(0);
        if (string != null) {
            fgcVar.m = string;
            fgcVar.o.put(string, fgcVar);
        }
        d.recycle();
        ggcVar.a = getChangingConfigurations();
        ggcVar.k = true;
        ggc ggcVar3 = this.c;
        fgc fgcVar2 = ggcVar3.b;
        ArrayDeque arrayDeque = new ArrayDeque();
        cgc cgcVar = fgcVar2.g;
        ps psVar = fgcVar2.o;
        arrayDeque.push(cgcVar);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z2 = true;
        while (eventType != i4 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                cgc cgcVar2 = (cgc) arrayDeque.peek();
                i = depth;
                if ("path".equals(name)) {
                    bgc bgcVar = new bgc();
                    bgcVar.e = 0.0f;
                    bgcVar.g = 1.0f;
                    bgcVar.h = 1.0f;
                    bgcVar.i = 0.0f;
                    bgcVar.j = 1.0f;
                    bgcVar.k = 0.0f;
                    Paint.Cap cap = Paint.Cap.BUTT;
                    bgcVar.l = cap;
                    Paint.Join join = Paint.Join.MITER;
                    bgcVar.m = join;
                    bgcVar.n = 4.0f;
                    TypedArray d2 = m4f.d(resources, theme, attributeSet, rd0.d);
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                        String string2 = d2.getString(0);
                        if (string2 != null) {
                            bgcVar.b = string2;
                        }
                        String string3 = d2.getString(2);
                        if (string3 != null) {
                            bgcVar.a = fye.c(string3);
                        }
                        bgcVar.f = m4f.a(d2, xmlPullParser, theme, "fillColor", 1);
                        float f3 = bgcVar.h;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                            f3 = d2.getFloat(12, f3);
                        }
                        bgcVar.h = f3;
                        int i6 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null ? d2.getInt(8, -1) : -1;
                        bgcVar.l = i6 != 0 ? i6 != 1 ? i6 != 2 ? bgcVar.l : Paint.Cap.SQUARE : Paint.Cap.ROUND : cap;
                        int i7 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null ? d2.getInt(9, -1) : -1;
                        bgcVar.m = i7 != 0 ? i7 != 1 ? i7 != 2 ? bgcVar.m : Paint.Join.BEVEL : Paint.Join.ROUND : join;
                        float f4 = bgcVar.n;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                            f4 = d2.getFloat(10, f4);
                        }
                        bgcVar.n = f4;
                        bgcVar.d = m4f.a(d2, xmlPullParser, theme, "strokeColor", 3);
                        float f5 = bgcVar.g;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                            f5 = d2.getFloat(11, f5);
                        }
                        bgcVar.g = f5;
                        float f6 = bgcVar.e;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                            f6 = d2.getFloat(4, f6);
                        }
                        bgcVar.e = f6;
                        float f7 = bgcVar.j;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                            f7 = d2.getFloat(6, f7);
                        }
                        bgcVar.j = f7;
                        float f8 = bgcVar.k;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                            f8 = d2.getFloat(7, f8);
                        }
                        bgcVar.k = f8;
                        float f9 = bgcVar.i;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                            f9 = d2.getFloat(5, f9);
                        }
                        bgcVar.i = f9;
                        int i8 = bgcVar.c;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                            i8 = d2.getInt(13, i8);
                        }
                        bgcVar.c = i8;
                    }
                    d2.recycle();
                    cgcVar2.b.add(bgcVar);
                    if (bgcVar.getPathName() != null) {
                        psVar.put(bgcVar.getPathName(), bgcVar);
                    }
                    ggcVar3.a = ggcVar3.a;
                    z2 = false;
                } else if ("clip-path".equals(name)) {
                    agc agcVar = new agc();
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                        TypedArray d3 = m4f.d(resources, theme, attributeSet, rd0.e);
                        String string4 = d3.getString(0);
                        if (string4 != null) {
                            agcVar.b = string4;
                        }
                        String string5 = d3.getString(1);
                        if (string5 != null) {
                            agcVar.a = fye.c(string5);
                        }
                        agcVar.c = !m4f.c(xmlPullParser, "fillType") ? 0 : d3.getInt(2, 0);
                        d3.recycle();
                    }
                    cgcVar2.b.add(agcVar);
                    if (agcVar.getPathName() != null) {
                        psVar.put(agcVar.getPathName(), agcVar);
                    }
                    ggcVar3.a = ggcVar3.a;
                } else if ("group".equals(name)) {
                    cgc cgcVar3 = new cgc();
                    TypedArray d4 = m4f.d(resources, theme, attributeSet, rd0.c);
                    float f10 = cgcVar3.c;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "rotation") != null) {
                        f10 = d4.getFloat(5, f10);
                    }
                    cgcVar3.c = f10;
                    cgcVar3.d = d4.getFloat(1, cgcVar3.d);
                    cgcVar3.e = d4.getFloat(2, cgcVar3.e);
                    float f11 = cgcVar3.f;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                        f11 = d4.getFloat(3, f11);
                    }
                    cgcVar3.f = f11;
                    float f12 = cgcVar3.g;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                        f12 = d4.getFloat(4, f12);
                    }
                    cgcVar3.g = f12;
                    float f13 = cgcVar3.h;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                        f13 = d4.getFloat(6, f13);
                    }
                    cgcVar3.h = f13;
                    float f14 = cgcVar3.i;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                        f14 = d4.getFloat(7, f14);
                    }
                    cgcVar3.i = f14;
                    String string6 = d4.getString(0);
                    if (string6 != null) {
                        cgcVar3.k = string6;
                    }
                    cgcVar3.c();
                    d4.recycle();
                    cgcVar2.b.add(cgcVar3);
                    arrayDeque.push(cgcVar3);
                    if (cgcVar3.getGroupName() != null) {
                        psVar.put(cgcVar3.getGroupName(), cgcVar3);
                    }
                    ggcVar3.a = ggcVar3.a;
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
        this.d = d(ggcVar.c, ggcVar.d);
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
        ggc ggcVar = this.c;
        if (ggcVar == null) {
            return false;
        }
        fgc fgcVar = ggcVar.b;
        Boolean bool = fgcVar.n;
        if (bool == null) {
            bool = Boolean.valueOf(fgcVar.g.a());
            fgcVar.n = bool;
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
            ggc ggcVar = this.c;
            ggc ggcVar2 = new ggc();
            ggcVar2.c = null;
            ggcVar2.d = w;
            if (ggcVar != null) {
                ggcVar2.a = ggcVar.a;
                fgc fgcVar = new fgc(ggcVar.b);
                ggcVar2.b = fgcVar;
                if (ggcVar.b.e != null) {
                    fgcVar.e = new Paint(ggcVar.b.e);
                }
                if (ggcVar.b.d != null) {
                    ggcVar2.b.d = new Paint(ggcVar.b.d);
                }
                ggcVar2.c = ggcVar.c;
                ggcVar2.d = ggcVar.d;
                ggcVar2.e = ggcVar.e;
            }
            this.c = ggcVar2;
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
        ggc ggcVar = this.c;
        ColorStateList colorStateList = ggcVar.c;
        if (colorStateList == null || (mode = ggcVar.d) == null) {
            z = false;
        } else {
            this.d = d(colorStateList, mode);
            invalidateSelf();
            z = true;
        }
        fgc fgcVar = ggcVar.b;
        Boolean bool = fgcVar.n;
        if (bool == null) {
            bool = Boolean.valueOf(fgcVar.g.a());
            fgcVar.n = bool;
        }
        if (bool.booleanValue()) {
            boolean b = ggcVar.b.g.b(iArr);
            ggcVar.k |= b;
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

    @Override // aq2, android.graphics.drawable.Drawable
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

    @Override // aq2, android.graphics.drawable.Drawable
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
        ggc ggcVar = this.c;
        if (ggcVar.c != colorStateList) {
            ggcVar.c = colorStateList;
            this.d = d(colorStateList, ggcVar.d);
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
        ggc ggcVar = this.c;
        if (ggcVar.d != mode) {
            ggcVar.d = mode;
            this.d = d(ggcVar.c, mode);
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

    public igc(ggc ggcVar) {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        this.c = ggcVar;
        this.d = d(ggcVar.c, ggcVar.d);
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
