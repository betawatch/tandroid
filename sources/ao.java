// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ReplacementSpan;
import android.util.SparseArray;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class ao extends Drawable {
    public static final float[] w = new float[0];
    public final TextPaint a;
    public TextPaint b;
    public StaticLayout c;
    public CharSequence d;
    public final ArrayList e;
    public final ArrayList f;
    private final Path g;
    public final RectF h;
    public short i;
    public byte j;
    public short k;
    public float l;
    public float m;
    public i63 n;
    public int o;
    public Object[] p;
    public int q;
    public float r;
    public boolean[] s;
    public final Rect t;
    public StaticLayout u;
    public final SparseArray v;

    public ao() {
        TextPaint textPaint = new TextPaint(1);
        this.a = textPaint;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = new Path();
        this.h = new RectF();
        this.i = (short) 260;
        this.j = (byte) 14;
        this.k = (short) 300;
        this.l = 0.18f;
        this.m = 0.18f;
        this.n = i63.h;
        this.o = ex7.d4;
        this.s = new boolean[0];
        this.t = new Rect();
        this.v = new SparseArray();
        textPaint.setTextSize(nm.M(16.0f));
    }

    public static float c(StaticLayout staticLayout, int i, float f) {
        return i == staticLayout.getLineCount() + (-1) ? f + nm.M(4.0f) : f;
    }

    public static boolean h(int i, int i2, CharSequence charSequence) {
        while (i < i2) {
            int codePointAt = Character.codePointAt(charSequence, i);
            byte directionality = Character.getDirectionality(codePointAt);
            if (directionality == 1 || directionality == 2) {
                return true;
            }
            i += Character.charCount(codePointAt);
        }
        return false;
    }

    public static float n(float f) {
        if (Math.abs(1.0f - f) < 0.001f) {
            return 1.0f;
        }
        return f;
    }

    public final void a(ArrayList arrayList, StaticLayout staticLayout, CharSequence charSequence, int i, int i2, Class cls, boolean z) {
        int lineForOffset = staticLayout.getLineForOffset(i);
        int lineForOffset2 = staticLayout.getLineForOffset(Math.max(i, i2 - 1));
        for (int i3 = lineForOffset; i3 <= lineForOffset2; i3++) {
            int max = Math.max(i, staticLayout.getLineStart(i3));
            int min = Math.min(i2, staticLayout.getLineEnd(i3));
            if (min > max) {
                RectF rectF = this.h;
                l(staticLayout, i3, max, min, rectF);
                if (rectF.width() <= 0.0f || rectF.height() <= 0.0f) {
                    float primaryHorizontal = staticLayout.getPrimaryHorizontal(max);
                    float lineRight = min >= staticLayout.getLineEnd(i3) ? staticLayout.getLineRight(i3) : staticLayout.getPrimaryHorizontal(min);
                    rectF.set(Math.min(primaryHorizontal, lineRight), staticLayout.getLineTop(i3), Math.max(primaryHorizontal, lineRight), staticLayout.getLineBottom(i3));
                }
                if (rectF.width() > 0.0f && rectF.height() > 0.0f) {
                    arrayList.add(new zn(charSequence.subSequence(max, min).toString(), cls, i3, max, min, new RectF((float) Math.floor(rectF.left), staticLayout.getLineTop(i3), (float) Math.ceil(rectF.right), staticLayout.getLineBottom(i3)), z));
                }
            }
        }
    }

    public final xn[] b(StaticLayout staticLayout, CharSequence charSequence, int i, int i2, int i3, float f, float f2, long j, int i4, float f3, long j2) {
        ArrayList arrayList = new ArrayList(i3 - i2);
        float lineTop = staticLayout.getLineTop(i);
        float lineBottom = staticLayout.getLineBottom(i);
        int i5 = i4;
        int i6 = i2;
        while (i6 < i3) {
            int charCount = Character.charCount(Character.codePointAt(charSequence, i6)) + i6;
            while (charCount < i3 && Character.getType(charSequence.charAt(charCount)) == 6) {
                charCount++;
            }
            RectF rectF = this.h;
            l(staticLayout, i, i6, charCount, rectF);
            if (rectF.width() <= 0.0f || rectF.height() <= 0.0f) {
                float primaryHorizontal = staticLayout.getPrimaryHorizontal(i6);
                float lineRight = charCount >= staticLayout.getLineEnd(i) ? staticLayout.getLineRight(i) : staticLayout.getPrimaryHorizontal(charCount);
                rectF.set(Math.min(primaryHorizontal, lineRight), lineTop, Math.max(primaryHorizontal, lineRight), lineBottom);
            }
            if (rectF.width() > 0.0f && rectF.height() > 0.0f) {
                float f4 = rectF.left;
                if (i6 == i2) {
                    f4 = (float) Math.floor(f4);
                }
                float f5 = rectF.right;
                if (charCount == i3) {
                    f5 = (float) Math.ceil(f5);
                }
                arrayList.add(new xn(i6, new RectF(f4, lineTop, f5, lineBottom), f, f2, j + Math.round(i5 * f3), j2));
                i5++;
            }
            i6 = charCount;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return (xn[]) arrayList.toArray(new xn[0]);
    }

    public final void d(Canvas canvas, RectF rectF, int i) {
        StaticLayout staticLayout = this.c;
        canvas.save();
        float f = rectF.left;
        float f2 = rectF.top;
        if (i == 0) {
            f2 -= nm.M(4.0f);
        }
        canvas.clipRect(f, f2, rectF.right, c(staticLayout, i, rectF.bottom));
        canvas.drawRenderNode(i(i));
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        ArrayList arrayList;
        int i;
        int i2;
        int i3;
        zn znVar;
        ArrayList arrayList2;
        float f;
        int i4;
        int i5;
        StaticLayout staticLayout;
        int i6;
        int i7;
        float f2;
        float f3;
        int i8;
        int i9;
        float f4;
        int i10;
        float f5;
        ArrayList arrayList3;
        float f6;
        ao aoVar = this;
        Canvas canvas2 = canvas;
        if (aoVar.c != null) {
            long uptimeMillis = SystemClock.uptimeMillis();
            int i11 = 0;
            int lineCount = aoVar.c.getLineCount();
            int i12 = 0;
            boolean z = false;
            while (true) {
                arrayList = aoVar.e;
                if (i12 >= arrayList.size()) {
                    break;
                }
                zn znVar2 = (zn) arrayList.get(i12);
                if (znVar2.a(uptimeMillis)) {
                    int i13 = znVar2.c;
                    if (i13 < lineCount) {
                        lineCount = i13;
                    }
                    z = true;
                }
                i12++;
            }
            int i14 = ex7.d4;
            float f7 = 0.0f;
            ArrayList arrayList4 = aoVar.f;
            if (!z && arrayList4.isEmpty()) {
                StaticLayout staticLayout2 = aoVar.c;
                int i15 = aoVar.o;
                if (i15 > 0) {
                    canvas2.save();
                    canvas2.translate(0.0f, 0.0f);
                    if (i15 >= 255) {
                        staticLayout2.draw(canvas2);
                    } else {
                        TextPaint paint = staticLayout2.getPaint();
                        int alpha = paint.getAlpha();
                        paint.setAlpha((i15 * alpha) / ex7.d4);
                        staticLayout2.draw(canvas2);
                        paint.setAlpha(alpha);
                    }
                    canvas2.restore();
                    return;
                }
                return;
            }
            float f8 = 1.0f;
            if (Build.VERSION.SDK_INT < 29 || !canvas2.isHardwareAccelerated() || aoVar.o < 255 || (staticLayout = aoVar.c) == null) {
                float f9 = 0.0f;
                ArrayList arrayList5 = arrayList4;
                float f10 = 1.0f;
                int size = arrayList5.size() - 1;
                while (size >= 0) {
                    ArrayList arrayList6 = arrayList5;
                    yn ynVar = (yn) arrayList6.get(size);
                    long j = ynVar.j;
                    long j2 = ynVar.k;
                    if (uptimeMillis >= j + j2) {
                        arrayList6.remove(size);
                    } else {
                        float f11 = aoVar.f(j2 > 0 ? zt6.z(uptimeMillis - j, j2, f10, f9) : f10);
                        float f12 = (f10 - f11) * ynVar.h;
                        if (f12 > 0.005f) {
                            float V1 = nm.V1(ynVar.f, ynVar.g, f11);
                            float n = n(nm.V1(ynVar.i, f10 - aoVar.m, f11));
                            StaticLayout staticLayout3 = ynVar.a;
                            int i16 = size;
                            RectF rectF = ynVar.c;
                            arrayList2 = arrayList6;
                            int i17 = ynVar.b;
                            f = f10;
                            float f13 = ynVar.e;
                            boolean z2 = ynVar.d;
                            i4 = i16;
                            i5 = ex7.d4;
                            aoVar.e(canvas2, staticLayout3, rectF, i17, f13, V1, n, f12, z2);
                            size = i4 - 1;
                            i14 = i5;
                            arrayList5 = arrayList2;
                            f10 = f;
                            f9 = 0.0f;
                        }
                    }
                    i4 = size;
                    arrayList2 = arrayList6;
                    f = f10;
                    i5 = i14;
                    size = i4 - 1;
                    i14 = i5;
                    arrayList5 = arrayList2;
                    f10 = f;
                    f9 = 0.0f;
                }
                float f14 = f10;
                ArrayList arrayList7 = arrayList5;
                int i18 = i14;
                if (lineCount > 0) {
                    int min = Math.min(lineCount, aoVar.c.getLineCount()) - 1;
                    canvas2.save();
                    canvas2.translate(0.0f, 0.0f);
                    int lineCount2 = aoVar.c.getLineCount() - 1;
                    StaticLayout staticLayout4 = aoVar.c;
                    canvas2.clipRect(-nm.M(4.0f), -nm.M(4.0f), nm.M(4.0f) + aoVar.c.getWidth(), min == lineCount2 ? nm.M(4.0f) + staticLayout4.getHeight() : staticLayout4.getLineBottom(min));
                    StaticLayout staticLayout5 = aoVar.c;
                    int i19 = aoVar.o;
                    if (i19 >= i18) {
                        staticLayout5.draw(canvas2);
                    } else {
                        TextPaint paint2 = staticLayout5.getPaint();
                        int alpha2 = paint2.getAlpha();
                        paint2.setAlpha((i19 * alpha2) / i18);
                        staticLayout5.draw(canvas2);
                        paint2.setAlpha(alpha2);
                    }
                    canvas2.restore();
                }
                int i20 = 0;
                while (i20 < arrayList.size()) {
                    zn znVar3 = (zn) arrayList.get(i20);
                    int i21 = znVar3.c;
                    RectF rectF2 = znVar3.f;
                    if (i21 >= lineCount) {
                        if (znVar3.a(uptimeMillis)) {
                            if (znVar3.q != null) {
                                int i22 = 0;
                                while (true) {
                                    xn[] xnVarArr = znVar3.q;
                                    if (i22 >= xnVarArr.length) {
                                        break;
                                    }
                                    xn xnVar = xnVarArr[i22];
                                    float a = xnVar.a(uptimeMillis);
                                    RectF rectF3 = xnVar.b;
                                    if (a <= 0.0f) {
                                        i2 = i22;
                                        i3 = i20;
                                        znVar = znVar3;
                                    } else if (a >= f14) {
                                        i3 = i20;
                                        znVar = znVar3;
                                        i2 = i22;
                                        aoVar.e(canvas, aoVar.c, rectF3, znVar3.c, xnVar.c, xnVar.d, 1.0f, 1.0f, znVar3.g);
                                    } else {
                                        i2 = i22;
                                        i3 = i20;
                                        znVar = znVar3;
                                        float f15 = aoVar.f(a);
                                        if (f15 > 0.005f) {
                                            aoVar.e(canvas, aoVar.c, rectF3, znVar.c, xnVar.c, nm.V1(xnVar.e, xnVar.d, f15), n(nm.V1(xnVar.f, f14, f15)), f15, znVar.g);
                                        }
                                    }
                                    i22 = i2 + 1;
                                    znVar3 = znVar;
                                    i20 = i3;
                                    f14 = 1.0f;
                                }
                                i = i20;
                            } else {
                                i = i20;
                                float c = znVar3.c(uptimeMillis);
                                if (c > 0.0f || znVar3.l > 0.005f) {
                                    float f16 = aoVar.f(c);
                                    float V12 = nm.V1(znVar3.l, 1.0f, f16);
                                    if (V12 <= 0.005f) {
                                        f14 = 1.0f;
                                    } else {
                                        f14 = 1.0f;
                                        aoVar.e(canvas, aoVar.c, rectF2, znVar3.c, nm.V1(znVar3.j, znVar3.h, f16), nm.V1(znVar3.k, znVar3.i, f16), n(nm.V1(znVar3.m, 1.0f, f16)), V12, znVar3.g);
                                    }
                                    i20 = i + 1;
                                    aoVar = this;
                                    canvas2 = canvas;
                                }
                            }
                            f14 = 1.0f;
                            i20 = i + 1;
                            aoVar = this;
                            canvas2 = canvas;
                        } else {
                            aoVar.e(canvas2, aoVar.c, rectF2, znVar3.c, znVar3.h, znVar3.i, 1.0f, 1.0f, znVar3.g);
                        }
                    }
                    i = i20;
                    i20 = i + 1;
                    aoVar = this;
                    canvas2 = canvas;
                }
                if (z || !arrayList7.isEmpty()) {
                    invalidateSelf();
                    return;
                }
                return;
            }
            TextPaint paint3 = staticLayout.getPaint();
            if (paint3.getColor() != aoVar.q || paint3.getTextSize() != aoVar.r) {
                aoVar.q = paint3.getColor();
                aoVar.r = paint3.getTextSize();
                Object[] objArr = aoVar.p;
                if (objArr != null) {
                    for (Object obj : objArr) {
                        if (obj != null && Build.VERSION.SDK_INT >= 29) {
                            pn0.h(obj).discardDisplayList();
                        }
                    }
                    aoVar.p = new Object[aoVar.c.getLineCount()];
                }
                int size2 = arrayList.size();
                int i23 = 0;
                while (i23 < size2) {
                    Object obj2 = arrayList.get(i23);
                    i23++;
                    zn znVar4 = (zn) obj2;
                    znVar4.r = null;
                    xn[] xnVarArr2 = znVar4.q;
                    if (xnVarArr2 != null) {
                        for (xn xnVar2 : xnVarArr2) {
                            xnVar2.i = null;
                        }
                    }
                }
            }
            int size3 = arrayList4.size() - 1;
            while (size3 >= 0) {
                yn ynVar2 = (yn) arrayList4.get(size3);
                long j3 = ynVar2.j;
                long j4 = ynVar2.k;
                if (uptimeMillis >= j3 + j4) {
                    arrayList4.remove(size3);
                } else {
                    float f17 = aoVar.f(j4 > 0 ? zt6.z(uptimeMillis - j3, j4, f8, f7) : f8);
                    float f18 = (f8 - f17) * ynVar2.h;
                    if (f18 > 0.005f) {
                        f5 = f7;
                        arrayList3 = arrayList4;
                        f6 = f8;
                        aoVar.e(canvas2, ynVar2.a, ynVar2.c, ynVar2.b, ynVar2.e, nm.V1(ynVar2.f, ynVar2.g, f17), n(nm.V1(ynVar2.i, f8 - aoVar.m, f17)), f18, ynVar2.d);
                        size3--;
                        f7 = f5;
                        arrayList4 = arrayList3;
                        f8 = f6;
                    }
                }
                f5 = f7;
                arrayList3 = arrayList4;
                f6 = f8;
                size3--;
                f7 = f5;
                arrayList4 = arrayList3;
                f8 = f6;
            }
            float f19 = f7;
            float f20 = f8;
            int lineCount3 = aoVar.c.getLineCount();
            boolean[] zArr = aoVar.s;
            if (zArr.length < lineCount3) {
                zArr = new boolean[lineCount3];
                aoVar.s = zArr;
            }
            Arrays.fill(zArr, 0, lineCount3, false);
            for (int i24 = 0; i24 < arrayList.size(); i24++) {
                zn znVar5 = (zn) arrayList.get(i24);
                if (znVar5.a(uptimeMillis) && (i10 = znVar5.c) < lineCount3) {
                    aoVar.s[i10] = true;
                }
            }
            canvas2.save();
            canvas2.translate(f19, f19);
            for (int i25 = 0; i25 < lineCount3; i25++) {
                if (!aoVar.s[i25]) {
                    canvas2.drawRenderNode(aoVar.i(i25));
                }
            }
            int i26 = 0;
            while (i26 < arrayList.size()) {
                zn znVar6 = (zn) arrayList.get(i26);
                int i27 = znVar6.c;
                float f21 = znVar6.i;
                float f22 = znVar6.h;
                boolean z3 = znVar6.g;
                RectF rectF4 = znVar6.f;
                if (i27 < lineCount3 && aoVar.s[i27]) {
                    if (znVar6.a(uptimeMillis)) {
                        if (znVar6.q != null) {
                            int i28 = i11;
                            while (true) {
                                xn[] xnVarArr3 = znVar6.q;
                                if (i28 >= xnVarArr3.length) {
                                    break;
                                }
                                xn xnVar3 = xnVarArr3[i28];
                                float a2 = xnVar3.a(uptimeMillis);
                                RectF rectF5 = xnVar3.b;
                                if (a2 > f19) {
                                    if (a2 >= f20) {
                                        aoVar.d(canvas2, rectF5, i27);
                                    } else {
                                        float f23 = aoVar.f(a2);
                                        if (f23 > 0.005f) {
                                            RenderNode j5 = aoVar.j(xnVar3.i, rectF5, i27, z3);
                                            xnVar3.i = j5;
                                            f4 = f19;
                                            i8 = lineCount3;
                                            float f24 = (xnVar3.c - f4) - rectF5.left;
                                            i9 = i26;
                                            float V13 = nm.V1(xnVar3.e, xnVar3.d, f23) - rectF5.top;
                                            float n2 = n(nm.V1(xnVar3.f, f20, f23));
                                            j5.setTranslationX(f24);
                                            j5.setTranslationY(V13);
                                            j5.setScaleX(n2);
                                            j5.setScaleY(n2);
                                            j5.setAlpha(f23);
                                            canvas2.drawRenderNode(j5);
                                            i28++;
                                            i26 = i9;
                                            lineCount3 = i8;
                                            f19 = f4;
                                            f20 = 1.0f;
                                        }
                                    }
                                }
                                i8 = lineCount3;
                                i9 = i26;
                                f4 = f19;
                                i28++;
                                i26 = i9;
                                lineCount3 = i8;
                                f19 = f4;
                                f20 = 1.0f;
                            }
                            i6 = lineCount3;
                            i7 = i26;
                            f2 = f19;
                        } else {
                            i6 = lineCount3;
                            i7 = i26;
                            f2 = f19;
                            float c2 = znVar6.c(uptimeMillis);
                            if (c2 > f2 || znVar6.l > 0.005f) {
                                float f25 = aoVar.f(c2);
                                float V14 = nm.V1(znVar6.l, 1.0f, f25);
                                if (V14 > 0.005f) {
                                    RenderNode j6 = aoVar.j(znVar6.r, rectF4, i27, z3);
                                    znVar6.r = j6;
                                    float V15 = nm.V1(znVar6.j, f22, f25) - f22;
                                    float V16 = nm.V1(znVar6.k, f21, f25) - f21;
                                    f3 = 1.0f;
                                    float n3 = n(nm.V1(znVar6.m, 1.0f, f25));
                                    j6.setTranslationX(V15);
                                    j6.setTranslationY(V16);
                                    j6.setScaleX(n3);
                                    j6.setScaleY(n3);
                                    j6.setAlpha(V14);
                                    canvas2.drawRenderNode(j6);
                                    i26 = i7 + 1;
                                    f20 = f3;
                                    lineCount3 = i6;
                                    f19 = f2;
                                    i11 = 0;
                                }
                            }
                        }
                        f3 = 1.0f;
                        i26 = i7 + 1;
                        f20 = f3;
                        lineCount3 = i6;
                        f19 = f2;
                        i11 = 0;
                    } else {
                        aoVar.d(canvas2, rectF4, i27);
                    }
                }
                i6 = lineCount3;
                i7 = i26;
                f2 = f19;
                f3 = f20;
                i26 = i7 + 1;
                f20 = f3;
                lineCount3 = i6;
                f19 = f2;
                i11 = 0;
            }
            canvas2.restore();
            aoVar.invalidateSelf();
        }
    }

    public final void e(Canvas canvas, StaticLayout staticLayout, RectF rectF, int i, float f, float f2, float f3, float f4, boolean z) {
        int max = Math.max(0, Math.min(ex7.d4, Math.round(this.o * f4)));
        if (max <= 0) {
            return;
        }
        float f5 = f - (rectF.left + 0.0f);
        float f6 = rectF.top;
        float f7 = f2 - f6;
        if (i == 0) {
            f6 -= nm.M(4.0f);
        }
        int lineCount = staticLayout.getLineCount() - 1;
        float f8 = rectF.bottom;
        if (i == lineCount) {
            f8 += nm.M(4.0f);
        }
        canvas.save();
        canvas.translate(f5, f7);
        if (f3 != 1.0f) {
            canvas.scale(f3, f3, rectF.centerX() + 0.0f, rectF.centerY());
        }
        canvas.translate(0.0f, 0.0f);
        canvas.clipRect(rectF.left, f6, rectF.right, f8);
        if (max >= 255) {
            staticLayout.draw(canvas);
        } else if (z) {
            int saveLayerAlpha = canvas.saveLayerAlpha(rectF.left, f6, rectF.right, f8, max, 31);
            staticLayout.draw(canvas);
            canvas.restoreToCount(saveLayerAlpha);
        } else {
            TextPaint paint = staticLayout.getPaint();
            int alpha = paint.getAlpha();
            paint.setAlpha((max * alpha) / ex7.d4);
            staticLayout.draw(canvas);
            paint.setAlpha(alpha);
        }
        canvas.restore();
    }

    public final float f(float f) {
        if (f <= 0.0f) {
            return 0.0f;
        }
        if (f >= 1.0f) {
            return 1.0f;
        }
        i63 i63Var = this.n;
        return i63Var == null ? f : i63Var.getInterpolation(f);
    }

    public final boolean g() {
        if (!this.f.isEmpty()) {
            return true;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.e;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((zn) arrayList.get(i)).a(uptimeMillis)) {
                return true;
            }
            i++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.o;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    public final RenderNode i(int i) {
        StaticLayout staticLayout = this.c;
        Object[] objArr = this.p;
        if (objArr == null || objArr.length != staticLayout.getLineCount()) {
            this.p = new Object[staticLayout.getLineCount()];
        }
        RenderNode h = pn0.h(this.p[i]);
        if (h != null) {
            return h;
        }
        int M = nm.M(4.0f);
        float lineTop = staticLayout.getLineTop(i);
        if (i == 0) {
            lineTop -= nm.M(4.0f);
        }
        int floor = (int) Math.floor(lineTop);
        int ceil = (int) Math.ceil(c(staticLayout, i, staticLayout.getLineBottom(i)));
        RenderNode renderNode = new RenderNode("line");
        int i2 = -M;
        renderNode.setPosition(i2, floor, staticLayout.getWidth() + M, ceil);
        RecordingCanvas beginRecording = renderNode.beginRecording();
        beginRecording.translate(M, -floor);
        beginRecording.clipRect(i2, floor, staticLayout.getWidth() + M, ceil);
        staticLayout.draw(beginRecording);
        renderNode.endRecording();
        this.p[i] = renderNode;
        return renderNode;
    }

    public final RenderNode j(Object obj, RectF rectF, int i, boolean z) {
        if (obj != null) {
            return pn0.h(obj);
        }
        StaticLayout staticLayout = this.c;
        float f = rectF.top;
        if (i == 0) {
            f -= nm.M(4.0f);
        }
        float c = c(staticLayout, i, rectF.bottom);
        int floor = (int) Math.floor(rectF.left);
        int floor2 = (int) Math.floor(f);
        int ceil = (int) Math.ceil(rectF.right);
        int ceil2 = (int) Math.ceil(c);
        RenderNode renderNode = new RenderNode("part");
        renderNode.setPosition(floor, floor2, Math.max(floor + 1, ceil), Math.max(floor2 + 1, ceil2));
        renderNode.setHasOverlappingRendering(z);
        renderNode.setPivotX(rectF.centerX() - floor);
        renderNode.setPivotY(rectF.centerY() - floor2);
        RecordingCanvas beginRecording = renderNode.beginRecording();
        beginRecording.translate(-floor, -floor2);
        beginRecording.clipRect(rectF.left, f, rectF.right, c);
        beginRecording.drawRenderNode(i(i));
        renderNode.endRecording();
        return renderNode;
    }

    public final void k() {
        Object[] objArr = this.p;
        if (objArr != null) {
            for (Object obj : objArr) {
                if (obj != null && Build.VERSION.SDK_INT >= 29) {
                    pn0.h(obj).discardDisplayList();
                }
            }
        }
        this.p = null;
        this.c = null;
        this.d = null;
        this.e.clear();
        this.f.clear();
    }

    public final void l(StaticLayout staticLayout, int i, int i2, int i3, RectF rectF) {
        if (i3 >= staticLayout.getLineEnd(i) && i < staticLayout.getLineCount() - 1) {
            float primaryHorizontal = staticLayout.getPrimaryHorizontal(i2);
            boolean z = staticLayout.getParagraphDirection(i) == -1;
            float lineLeft = z ? staticLayout.getLineLeft(i) : primaryHorizontal;
            float lineTop = staticLayout.getLineTop(i);
            if (!z) {
                primaryHorizontal = staticLayout.getLineRight(i);
            }
            rectF.set(lineLeft, lineTop, primaryHorizontal, staticLayout.getLineBottom(i));
            o(staticLayout, i, i2, i3, rectF);
            return;
        }
        CharSequence text = staticLayout.getText();
        if (staticLayout.getParagraphDirection(i) != 1 || h(i2, i3, text) || ((i3 < text.length() && h(i3, Math.min(text.length(), i3 + 1), text)) || (i2 > 0 && h(i2 - 1, i2, text)))) {
            this.g.reset();
            staticLayout.getSelectionPath(i2, i3, this.g);
            this.g.computeBounds(rectF, true);
            o(staticLayout, i, i2, i3, rectF);
            return;
        }
        if (Build.VERSION.SDK_INT >= 34) {
            StaticLayout staticLayout2 = this.u;
            SparseArray sparseArray = this.v;
            if (staticLayout2 != staticLayout) {
                this.u = staticLayout;
                sparseArray.clear();
            }
            int lineStart = staticLayout.getLineStart(i);
            float[] fArr = (float[]) sparseArray.get(i);
            if (fArr == null) {
                int lineEnd = staticLayout.getLineEnd(i);
                if (lineEnd > lineStart) {
                    try {
                        float[] fArr2 = new float[(lineEnd - lineStart) << 2];
                        staticLayout.fillCharacterBounds(lineStart, lineEnd, fArr2, 0);
                        fArr = fArr2;
                    } catch (Exception e) {
                        ug4.g(e, true);
                    }
                    sparseArray.put(i, fArr);
                }
                fArr = w;
                sparseArray.put(i, fArr);
            }
            if (i2 >= lineStart && i3 > i2 && ((i3 - lineStart) << 2) <= fArr.length) {
                float f = Float.MAX_VALUE;
                float f2 = -3.4028235E38f;
                for (int i4 = i2; i4 < i3; i4++) {
                    int i5 = (i4 - lineStart) << 2;
                    float f3 = fArr[i5];
                    float f4 = fArr[i5 + 2];
                    if (f4 > f3) {
                        if (f3 < f) {
                            f = f3;
                        }
                        if (f4 > f2) {
                            f2 = f4;
                        }
                    }
                }
                if (f2 > f) {
                    rectF.set(f, staticLayout.getLineTop(i), f2, staticLayout.getLineBottom(i));
                    o(staticLayout, i, i2, i3, rectF);
                    return;
                }
            }
        }
        rectF.set(staticLayout.getPrimaryHorizontal(i2), staticLayout.getLineTop(i), staticLayout.getPrimaryHorizontal(i3), staticLayout.getLineBottom(i));
        float f5 = rectF.right;
        float f6 = rectF.left;
        if (f5 < f6) {
            rectF.left = f5;
            rectF.right = f6;
        }
        o(staticLayout, i, i2, i3, rectF);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0514  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0572  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0599  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x05bd  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x05fc  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0642  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0662  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x088e  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0891  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x099b  */
    /* JADX WARN: Removed duplicated region for block: B:453:0x0a1c  */
    /* JADX WARN: Removed duplicated region for block: B:467:0x0638  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x0583  */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v12 */
    /* JADX WARN: Type inference failed for: r7v41 */
    /* JADX WARN: Type inference failed for: r7v42 */
    /* JADX WARN: Type inference failed for: r7v46, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(StaticLayout staticLayout, boolean z) {
        int i;
        int i2;
        ArrayList arrayList;
        StaticLayout staticLayout2;
        int i3;
        long j;
        long j2;
        int i4;
        long j3;
        int[] iArr;
        int[] iArr2;
        int i5;
        int i6;
        int i7;
        StaticLayout staticLayout3;
        int i8;
        ArrayList arrayList2;
        long j4;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int i9;
        ArrayList arrayList5;
        int[] iArr3;
        int i10;
        CharSequence charSequence;
        long j5;
        StaticLayout staticLayout4;
        float f;
        int[] iArr4;
        int i11;
        int i12;
        ArrayList arrayList6;
        long j6;
        float f2;
        long j7;
        int i13;
        float f3;
        Class cls;
        float f4;
        float f5;
        ArrayList arrayList7;
        int i14;
        long j8;
        ArrayList arrayList8;
        int i15;
        int i16;
        long j9;
        float f6;
        float f7;
        long j10;
        float f8;
        zn znVar;
        long j11;
        int i17;
        int i18;
        float f9;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        zn znVar2;
        int max;
        ArrayList arrayList9;
        List list;
        List list2;
        List list3;
        List list4;
        ArrayList arrayList10;
        int i24;
        List list5;
        int charCount;
        List list6;
        ?? r7;
        List list7;
        boolean z2;
        boolean z3;
        int i25;
        Object[] spans;
        CharSequence charSequence2;
        Object[] objArr;
        CharSequence charSequence3;
        ReplacementSpan[] replacementSpanArr;
        int i26;
        ao aoVar = this;
        StaticLayout staticLayout5 = staticLayout;
        if (staticLayout5 == null) {
            aoVar.k();
            aoVar.invalidateSelf();
            return;
        }
        CharSequence text = staticLayout5.getText();
        if (aoVar.c != null && TextUtils.equals(aoVar.d, text) && aoVar.c.getWidth() == staticLayout5.getWidth()) {
            CharSequence charSequence4 = aoVar.d;
            boolean z4 = text instanceof Spanned;
            if (!(charSequence4 instanceof Spanned)) {
                if (z4) {
                    replacementSpanArr = null;
                }
                aoVar.c = staticLayout5;
                aoVar.d = text;
                return;
            }
            replacementSpanArr = (ReplacementSpan[]) ((Spanned) charSequence4).getSpans(0, charSequence4.length(), ReplacementSpan.class);
            ReplacementSpan[] replacementSpanArr2 = z4 ? (ReplacementSpan[]) ((Spanned) text).getSpans(0, text.length(), ReplacementSpan.class) : null;
            int length = replacementSpanArr != null ? replacementSpanArr.length : 0;
            if (length == (replacementSpanArr2 != null ? replacementSpanArr2.length : 0)) {
                for (0; i26 < length; i26 + 1) {
                    if (replacementSpanArr[i26].getClass() == replacementSpanArr2[i26].getClass()) {
                        Spanned spanned = (Spanned) charSequence4;
                        Spanned spanned2 = (Spanned) text;
                        i26 = (spanned.getSpanStart(replacementSpanArr[i26]) == spanned2.getSpanStart(replacementSpanArr2[i26]) && spanned.getSpanEnd(replacementSpanArr[i26]) == spanned2.getSpanEnd(replacementSpanArr2[i26])) ? i26 + 1 : 0;
                    }
                }
                aoVar.c = staticLayout5;
                aoVar.d = text;
                return;
            }
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        StaticLayout staticLayout6 = aoVar.c;
        boolean z5 = true;
        if (staticLayout6 != null && staticLayout6.getWidth() == staticLayout5.getWidth() && staticLayout6.getPaint() == staticLayout5.getPaint()) {
            CharSequence text2 = staticLayout6.getText();
            CharSequence text3 = staticLayout5.getText();
            int min = Math.min(staticLayout6.getLineCount(), staticLayout5.getLineCount()) - 1;
            int min2 = Math.min(text2.length(), text3.length());
            int i27 = 0;
            while (true) {
                if (i27 >= min2) {
                    z2 = z5;
                    break;
                }
                z2 = z5;
                if (text2.charAt(i27) != text3.charAt(i27)) {
                    break;
                }
                i27++;
                z5 = z2 ? 1 : 0;
            }
            int i28 = 0;
            loop2: while (i28 < min) {
                int lineEnd = staticLayout6.getLineEnd(i28);
                if (lineEnd > i27 || staticLayout5.getLineEnd(i28) != lineEnd || staticLayout5.getLineStart(i28) != staticLayout6.getLineStart(i28) || staticLayout5.getLineTop(i28) != staticLayout6.getLineTop(i28) || staticLayout5.getLineBottom(i28) != staticLayout6.getLineBottom(i28)) {
                    break;
                }
                int lineStart = staticLayout6.getLineStart(i28);
                StaticLayout staticLayout7 = staticLayout6;
                boolean z6 = text3 instanceof Spanned;
                if (text2 instanceof Spanned) {
                    z3 = z6;
                    i25 = 0;
                    spans = ((Spanned) text2).getSpans(lineStart, lineEnd, Object.class);
                } else if (z6) {
                    z3 = z6;
                    i25 = 0;
                    spans = new Object[0];
                } else {
                    charSequence2 = text2;
                    charSequence3 = text3;
                    i28++;
                    staticLayout6 = staticLayout7;
                    text2 = charSequence2;
                    text3 = charSequence3;
                    min = min;
                }
                if (z3) {
                    objArr = ((Spanned) text3).getSpans(lineStart, lineEnd, Object.class);
                    charSequence2 = text2;
                } else {
                    charSequence2 = text2;
                    objArr = new Object[i25];
                }
                charSequence3 = text3;
                if (spans.length != objArr.length) {
                    break;
                }
                int i29 = 0;
                while (i29 < spans.length) {
                    Object[] objArr2 = spans;
                    if (spans[i29].getClass() != objArr[i29].getClass()) {
                        break loop2;
                    }
                    Spanned spanned3 = (Spanned) charSequence2;
                    Spanned spanned4 = (Spanned) charSequence3;
                    int i30 = i29;
                    int i31 = min;
                    if (Math.max(lineStart, spanned3.getSpanStart(objArr2[i30])) != Math.max(lineStart, spanned4.getSpanStart(objArr[i30])) || Math.min(lineEnd, spanned3.getSpanEnd(objArr2[i30])) != Math.min(lineEnd, spanned4.getSpanEnd(objArr[i30]))) {
                        break loop2;
                    }
                    i29 = i30 + 1;
                    spans = objArr2;
                    min = i31;
                }
                i28++;
                staticLayout6 = staticLayout7;
                text2 = charSequence2;
                text3 = charSequence3;
                min = min;
            }
            i2 = i28;
            i = z2;
        } else {
            i = 1;
            i2 = 0;
        }
        ArrayList arrayList11 = new ArrayList();
        CharSequence text4 = staticLayout5.getText();
        int length2 = text4.length();
        ArrayList arrayList12 = aoVar.e;
        if (length2 != 0) {
            int i32 = 0;
            if (i2 > 0) {
                while (i32 < arrayList12.size()) {
                    zn znVar3 = (zn) arrayList12.get(i32);
                    if (znVar3.c < i2) {
                        arrayList11.add(znVar3);
                    }
                    i32++;
                }
                i32 = staticLayout5.getLineStart(i2);
            }
            Spanned spanned5 = text4 instanceof Spanned ? (Spanned) text4 : null;
            if (spanned5 != null) {
                ReplacementSpan[] replacementSpanArr3 = (ReplacementSpan[]) spanned5.getSpans(0, length2, ReplacementSpan.class);
                if (replacementSpanArr3 == null || replacementSpanArr3.length <= 0) {
                    arrayList9 = arrayList11;
                    List list8 = Collections.EMPTY_LIST;
                    r7 = list8;
                    list7 = list8;
                } else {
                    Arrays.sort(replacementSpanArr3, new wn(spanned5, (byte) 0));
                    ArrayList arrayList13 = new ArrayList(replacementSpanArr3.length);
                    r7 = new ArrayList(replacementSpanArr3.length);
                    int length3 = replacementSpanArr3.length;
                    int i33 = 0;
                    while (i33 < length3) {
                        int i34 = length3;
                        ReplacementSpan replacementSpan = replacementSpanArr3[i33];
                        int i35 = i33;
                        int spanStart = spanned5.getSpanStart(replacementSpan);
                        ArrayList arrayList14 = arrayList11;
                        int spanEnd = spanned5.getSpanEnd(replacementSpan);
                        if (spanStart >= 0 && spanEnd > spanStart) {
                            arrayList13.add(new int[]{spanStart, spanEnd});
                            r7.add(replacementSpan.getClass());
                        }
                        i33 = i35 + 1;
                        length3 = i34;
                        arrayList11 = arrayList14;
                    }
                    arrayList9 = arrayList11;
                    list7 = arrayList13;
                }
                list = list7;
                list2 = r7;
            } else {
                arrayList9 = arrayList11;
                list = Collections.EMPTY_LIST;
                list2 = list;
            }
            int i36 = 0;
            while (i32 < length2) {
                while (i36 < list.size() && ((int[]) list.get(i36))[i] <= i32) {
                    i36++;
                }
                if (i36 >= list.size() || ((int[]) list.get(i36))[0] != i32) {
                    list3 = list;
                    list4 = list2;
                    CharSequence charSequence5 = text4;
                    arrayList10 = arrayList9;
                    i24 = length2;
                    int i37 = i36;
                    if (Character.isWhitespace(charSequence5.charAt(i32))) {
                        i32++;
                        text4 = charSequence5;
                        i36 = i37;
                    } else {
                        int codePointAt = Character.codePointAt(charSequence5, i32);
                        if (!Character.isIdeographic(codePointAt)) {
                            switch (codePointAt) {
                                case 33:
                                case 44:
                                case 46:
                                case ex7.u0 /* 58 */:
                                case ex7.v0 /* 59 */:
                                case ex7.z0 /* 63 */:
                                case ex7.A2 /* 171 */:
                                case ex7.Q2 /* 187 */:
                                case 1548:
                                case 1563:
                                case 1567:
                                case 8230:
                                case 12290:
                                case 65292:
                                    break;
                                default:
                                    list5 = list3;
                                    int i38 = i37 < list3.size() ? ((int[]) list5.get(i37))[0] : i24;
                                    charCount = i32;
                                    while (charCount < i38 && !Character.isWhitespace(charSequence5.charAt(charCount))) {
                                        int codePointAt2 = Character.codePointAt(charSequence5, charCount);
                                        if (charCount > i32) {
                                            if (Character.isIdeographic(codePointAt2)) {
                                                break;
                                            } else {
                                                switch (codePointAt2) {
                                                    case 33:
                                                    case 44:
                                                    case 46:
                                                    case ex7.u0 /* 58 */:
                                                    case ex7.v0 /* 59 */:
                                                    case ex7.z0 /* 63 */:
                                                    case ex7.A2 /* 171 */:
                                                    case ex7.Q2 /* 187 */:
                                                    case 1548:
                                                    case 1563:
                                                    case 1567:
                                                    case 8230:
                                                    case 12290:
                                                    case 65292:
                                                        break;
                                                }
                                            }
                                        }
                                        charCount += Character.charCount(codePointAt2);
                                    }
                                    break;
                            }
                            if (charCount <= i32) {
                                boolean z7 = (spanned5 == null || spanned5.getSpans(i32, charCount, Object.class).length <= 0) ? false : i;
                                int i39 = i32;
                                i32 = charCount;
                                list6 = list5;
                                a(arrayList10, staticLayout, charSequence5, i39, i32, null, z7);
                            } else {
                                list6 = list5;
                                i32 = charCount;
                            }
                            arrayList9 = arrayList10;
                            i36 = i37;
                            length2 = i24;
                            text4 = charSequence5;
                            list = list6;
                            list2 = list4;
                        }
                        list5 = list3;
                        charCount = Character.charCount(codePointAt) + i32;
                        if (charCount <= i32) {
                        }
                        arrayList9 = arrayList10;
                        i36 = i37;
                        length2 = i24;
                        text4 = charSequence5;
                        list = list6;
                        list2 = list4;
                    }
                } else {
                    int i40 = ((int[]) list.get(i36))[0];
                    i32 = ((int[]) list.get(i36))[i];
                    Class cls2 = (Class) list2.get(i36);
                    CharSequence charSequence6 = text4;
                    list3 = list;
                    list4 = list2;
                    arrayList10 = arrayList9;
                    i24 = length2;
                    a(arrayList10, staticLayout, charSequence6, i40, i32, cls2, true);
                    i36++;
                    text4 = charSequence6;
                }
                list = list3;
                length2 = i24;
                arrayList9 = arrayList10;
                list2 = list4;
            }
            aoVar = this;
            staticLayout5 = staticLayout;
            arrayList11 = arrayList9;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            Object[] objArr3 = aoVar.p;
            int lineCount = staticLayout5.getLineCount();
            Object[] objArr4 = new Object[lineCount];
            if (objArr3 != null) {
                for (int i41 = 0; i41 < Math.min(i2, Math.min(objArr3.length, lineCount)); i41++) {
                    objArr4[i41] = objArr3[i41];
                }
                for (int i42 = i2; i42 < objArr3.length; i42++) {
                    Object obj = objArr3[i42];
                    if (obj != null && Build.VERSION.SDK_INT >= 29) {
                        ((RenderNode) obj).discardDisplayList();
                    }
                }
            }
            aoVar.p = objArr4;
        }
        ArrayList arrayList15 = aoVar.f;
        if (!z) {
            aoVar.c = staticLayout5;
            aoVar.d = text;
            arrayList12.clear();
            arrayList12.addAll(arrayList11);
            arrayList15.clear();
            aoVar.invalidateSelf();
            return;
        }
        StaticLayout staticLayout8 = aoVar.c;
        ArrayList arrayList16 = new ArrayList(arrayList12);
        int size = arrayList16.size();
        int size2 = arrayList11.size();
        int[] iArr5 = new int[size];
        int[] iArr6 = new int[size2];
        Arrays.fill(iArr5, -1);
        Arrays.fill(iArr6, -1);
        if (size <= 0 || size2 <= 0) {
            arrayList = arrayList15;
        } else {
            int size3 = arrayList16.size();
            int size4 = arrayList11.size();
            arrayList = arrayList15;
            int min3 = Math.min(size3, size4);
            int i43 = 0;
            while (true) {
                if (i43 < min3) {
                    i22 = min3;
                    i21 = i43;
                    if (((zn) arrayList16.get(i43)).b((zn) arrayList11.get(i43))) {
                        iArr5[i21] = i21;
                        iArr6[i21] = i21;
                        i43 = i21 + 1;
                        min3 = i22;
                    }
                } else {
                    i21 = i43;
                    i22 = min3;
                }
            }
            int i44 = 0;
            while (true) {
                if (i44 < i22 - i21) {
                    int i45 = (size3 - 1) - i44;
                    i23 = i44;
                    zn znVar4 = (zn) arrayList16.get(i45);
                    int i46 = (size4 - 1) - i23;
                    if (znVar4.b((zn) arrayList11.get(i46))) {
                        iArr5[i45] = i46;
                        iArr6[i46] = i45;
                        i44 = i23 + 1;
                    }
                } else {
                    i23 = i44;
                }
            }
            int i47 = (size3 - i21) - i23;
            int i48 = (size4 - i21) - i23;
            if (i47 > 0 && i48 > 0) {
                staticLayout2 = staticLayout8;
                if (i48 * i47 <= 250000) {
                    int[] iArr7 = new int[2];
                    iArr7[i] = i48 + 1;
                    iArr7[0] = i47 + 1;
                    int[][] iArr8 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, iArr7);
                    int i49 = i47 - 1;
                    while (true) {
                        int[][] iArr9 = iArr8;
                        if (i49 >= 0) {
                            zn znVar5 = (zn) arrayList16.get(i21 + i49);
                            int i50 = i48 - 1;
                            while (i50 >= 0) {
                                int[] iArr10 = iArr9[i49];
                                int i51 = i49;
                                if (znVar5.b((zn) arrayList11.get(i21 + i50))) {
                                    max = iArr9[i51 + 1][i50 + 1] + 1;
                                    znVar2 = znVar5;
                                } else {
                                    znVar2 = znVar5;
                                    max = Math.max(iArr9[i51 + 1][i50], iArr9[i51][i50 + 1]);
                                }
                                iArr10[i50] = max;
                                i50--;
                                i49 = i51;
                                znVar5 = znVar2;
                            }
                            i49--;
                            iArr8 = iArr9;
                        } else {
                            int i52 = 0;
                            int i53 = 0;
                            while (i52 < i47 && i53 < i48) {
                                int i54 = i48;
                                int i55 = i21 + i52;
                                int i56 = i52;
                                int i57 = i21 + i53;
                                if (((zn) arrayList16.get(i55)).b((zn) arrayList11.get(i57))) {
                                    iArr5[i55] = i57;
                                    iArr6[i57] = i55;
                                    i52 = i56 + 1;
                                    i53++;
                                    i48 = i54;
                                } else {
                                    int i58 = i56 + 1;
                                    int i59 = i53 + 1;
                                    if (iArr9[i58][i53] >= iArr9[i56][i59]) {
                                        i48 = i54;
                                        i52 = i58;
                                    } else {
                                        i48 = i54;
                                        i52 = i56;
                                        i53 = i59;
                                    }
                                }
                            }
                        }
                    }
                }
                float textSize = staticLayout.getPaint().getTextSize() * aoVar.l * 1.0f;
                int i60 = i2;
                i3 = 0;
                int i61 = 0;
                while (i3 < size2) {
                    if (iArr6[i3] < 0) {
                        zn znVar6 = (zn) arrayList11.get(i3);
                        Class cls3 = znVar6.b;
                        f9 = textSize;
                        int i62 = znVar6.e;
                        int i63 = znVar6.d;
                        if (cls3 != null || h(i63, i62, text)) {
                            i61++;
                        } else {
                            int i64 = 0;
                            while (i63 < i62) {
                                int charCount2 = Character.charCount(Character.codePointAt(text, i63)) + i63;
                                while (true) {
                                    if (charCount2 < i62) {
                                        i19 = i62;
                                        i20 = charCount2;
                                        if (Character.getType(text.charAt(charCount2)) == 6) {
                                            charCount2 = i20 + 1;
                                            i62 = i19;
                                        }
                                    } else {
                                        i19 = i62;
                                        i20 = charCount2;
                                    }
                                }
                                i64++;
                                i63 = i20;
                                i62 = i19;
                            }
                            i61 += i64;
                        }
                    } else {
                        f9 = textSize;
                    }
                    i3++;
                    textSize = f9;
                }
                float f10 = textSize;
                float min4 = i61 <= i ? Math.min(aoVar.j, aoVar.k / (i61 - 1)) : 0.0f;
                long max2 = Math.max(110L, (long) (aoVar.i * 0.45f));
                if (staticLayout2 != null) {
                    for (int i65 = 0; i65 < size; i65++) {
                        if (iArr5[i65] < 0 && ((zn) arrayList16.get(i65)).b == null) {
                            j = (long) (max2 * 0.7f);
                            long j12 = j;
                            j2 = uptimeMillis;
                            i4 = 0;
                            while (i4 < size2) {
                                int i66 = iArr6[i4];
                                if (i66 >= 0) {
                                    zn znVar7 = (zn) arrayList16.get(i66);
                                    if (znVar7.a(uptimeMillis)) {
                                        i17 = i4;
                                        xn[] xnVarArr = znVar7.q;
                                        i18 = size;
                                        long j13 = (xnVarArr == null || xnVarArr.length <= 0) ? znVar7.n : xnVarArr[xnVarArr.length - 1].g;
                                        if (j13 > j2) {
                                            j2 = j13;
                                        }
                                        i4 = i17 + 1;
                                        size = i18;
                                    }
                                }
                                i17 = i4;
                                i18 = size;
                                i4 = i17 + 1;
                                size = i18;
                            }
                            int i67 = size;
                            long j14 = uptimeMillis + j12;
                            if (j2 > uptimeMillis) {
                                j3 = uptimeMillis;
                                iArr = iArr5;
                                iArr2 = iArr6;
                                long max3 = Math.max(1L, Math.round(min4)) + j2;
                                j14 = Math.max(j14, max3);
                                if (i61 > 1) {
                                    if (max3 - j3 > aoVar.k) {
                                        min4 = Math.min(min4, Math.max(0.0f, ((j3 + (r11 << 1)) - max3) / (i61 - 1)));
                                    }
                                }
                            } else {
                                j3 = uptimeMillis;
                                iArr = iArr5;
                                iArr2 = iArr6;
                            }
                            float f11 = min4;
                            long j15 = j14;
                            int i68 = 0;
                            for (i5 = 0; i5 < size2; i5++) {
                                int i69 = iArr2[i5];
                                if (i69 >= 0 && ((zn) arrayList16.get(i69)).c != ((zn) arrayList11.get(i5)).c) {
                                    i68++;
                                }
                            }
                            i6 = 0;
                            int i70 = 0;
                            while (i6 < size2) {
                                zn znVar8 = (zn) arrayList11.get(i6);
                                int i71 = iArr2[i6];
                                if (i71 >= 0) {
                                    zn znVar9 = (zn) arrayList16.get(i71);
                                    int i72 = znVar9.c;
                                    float f12 = znVar9.i;
                                    float f13 = znVar9.h;
                                    int i73 = znVar8.c;
                                    int i74 = i68;
                                    Class cls4 = znVar8.b;
                                    j5 = max2;
                                    float f14 = znVar8.i;
                                    float f15 = znVar8.h;
                                    boolean z8 = i72 == i73;
                                    boolean z9 = Math.abs(f15 - f13) > 0.5f || Math.abs(f14 - f12) > 0.5f;
                                    if (z9 && cls4 == null) {
                                        cls = cls4;
                                        xn[] xnVarArr2 = znVar9.q;
                                        ArrayList arrayList17 = arrayList11;
                                        if (xnVarArr2 == null || xnVarArr2.length <= 0) {
                                            i16 = i6;
                                            j9 = znVar9.n;
                                        } else {
                                            i16 = i6;
                                            j9 = xnVarArr2[0].g;
                                        }
                                        if (j9 > j3) {
                                            long j16 = j9;
                                            if (znVar9.l <= 0.01f) {
                                                if (xnVarArr2 != null && xnVarArr2.length > 1) {
                                                    int i75 = znVar8.e;
                                                    int i76 = znVar8.d;
                                                    if (i75 - i76 > 1 && !h(i76, i75, text)) {
                                                        xn[] xnVarArr3 = znVar9.q;
                                                        float length4 = (xnVarArr3[xnVarArr3.length - 1].g - j16) / (xnVarArr3.length - 1);
                                                        arrayList5 = arrayList16;
                                                        f6 = f14;
                                                        f7 = f15;
                                                        i10 = size2;
                                                        arrayList7 = arrayList;
                                                        staticLayout4 = staticLayout2;
                                                        i14 = i74;
                                                        arrayList4 = arrayList17;
                                                        i9 = i16;
                                                        i11 = i67;
                                                        j10 = j3;
                                                        znVar = znVar8;
                                                        charSequence = text;
                                                        j11 = j16;
                                                        iArr3 = iArr;
                                                        f = f10;
                                                        iArr4 = iArr2;
                                                        xn[] b = aoVar.b(staticLayout, charSequence, znVar8.c, znVar8.d, znVar8.e, f, aoVar.m, j11, 0, length4, aoVar.i);
                                                        if (b == null || b.length <= 0) {
                                                            f8 = 0.0f;
                                                            znVar.j = f7;
                                                            znVar.k = f6 + f;
                                                            znVar.l = f8;
                                                            znVar.m = 1.0f - aoVar.m;
                                                            znVar.n = j11;
                                                            long j17 = aoVar.i;
                                                            znVar.o = j17;
                                                            znVar.p = j17 + j11;
                                                            j8 = j10;
                                                            i15 = i14;
                                                            arrayList8 = arrayList7;
                                                            i12 = i15;
                                                            arrayList6 = arrayList8;
                                                            j6 = j8;
                                                            f2 = f11;
                                                            j7 = j15;
                                                        } else {
                                                            znVar.q = b;
                                                            long j18 = b[0].g;
                                                            znVar.n = j18;
                                                            long j19 = b[b.length - 1].g + b[b.length - 1].h;
                                                            znVar.p = j19;
                                                            znVar.o = j19 - j18;
                                                            znVar.l = 0.0f;
                                                            j8 = j10;
                                                            i15 = i14;
                                                            arrayList8 = arrayList7;
                                                            i12 = i15;
                                                            arrayList6 = arrayList8;
                                                            j6 = j8;
                                                            f2 = f11;
                                                            j7 = j15;
                                                        }
                                                    }
                                                }
                                                arrayList5 = arrayList16;
                                                i10 = size2;
                                                charSequence = text;
                                                f6 = f14;
                                                f7 = f15;
                                                arrayList7 = arrayList;
                                                staticLayout4 = staticLayout2;
                                                i14 = i74;
                                                arrayList4 = arrayList17;
                                                i9 = i16;
                                                i11 = i67;
                                                j10 = j3;
                                                f8 = 0.0f;
                                                znVar = znVar8;
                                                j11 = j16;
                                                iArr3 = iArr;
                                                f = f10;
                                                iArr4 = iArr2;
                                                znVar.j = f7;
                                                znVar.k = f6 + f;
                                                znVar.l = f8;
                                                znVar.m = 1.0f - aoVar.m;
                                                znVar.n = j11;
                                                long j172 = aoVar.i;
                                                znVar.o = j172;
                                                znVar.p = j172 + j11;
                                                j8 = j10;
                                                i15 = i14;
                                                arrayList8 = arrayList7;
                                                i12 = i15;
                                                arrayList6 = arrayList8;
                                                j6 = j8;
                                                f2 = f11;
                                                j7 = j15;
                                            }
                                        }
                                        arrayList5 = arrayList16;
                                        iArr3 = iArr;
                                        i10 = size2;
                                        charSequence = text;
                                        f4 = f14;
                                        f5 = f15;
                                        arrayList7 = arrayList;
                                        staticLayout4 = staticLayout2;
                                        f = f10;
                                        iArr4 = iArr2;
                                        i14 = i74;
                                        arrayList4 = arrayList17;
                                        i9 = i16;
                                    } else {
                                        cls = cls4;
                                        arrayList4 = arrayList11;
                                        i9 = i6;
                                        arrayList5 = arrayList16;
                                        iArr3 = iArr;
                                        i10 = size2;
                                        charSequence = text;
                                        f4 = f14;
                                        f5 = f15;
                                        arrayList7 = arrayList;
                                        staticLayout4 = staticLayout2;
                                        f = f10;
                                        iArr4 = iArr2;
                                        i14 = i74;
                                    }
                                    i11 = i67;
                                    long j20 = j3;
                                    if (z9) {
                                        if (z8 && cls == null) {
                                            float f16 = aoVar.f(znVar9.c(j20));
                                            znVar8.j = nm.V1(znVar9.j, f13, f16);
                                            znVar8.k = nm.V1(znVar9.k, f12, f16);
                                            znVar8.l = nm.V1(znVar9.l, 1.0f, f16);
                                            znVar8.m = nm.V1(znVar9.m, 1.0f, f16);
                                            znVar8.n = j20;
                                            long j21 = aoVar.i;
                                            znVar8.o = j21;
                                            znVar8.p = j20 + j21;
                                        } else {
                                            if (staticLayout4 != null) {
                                                float f17 = aoVar.f(znVar9.c(j20));
                                                float V1 = nm.V1(znVar9.l, 1.0f, f17);
                                                if (V1 > 0.01f) {
                                                    float V12 = nm.V1(znVar9.j, f13, f17);
                                                    float V13 = nm.V1(znVar9.k, f12, f17);
                                                    j8 = j20;
                                                    arrayList8 = arrayList7;
                                                    arrayList8.add(new yn(staticLayout4, znVar9.c, znVar9.f, znVar9.g, V12, V13, V13, V1, nm.V1(znVar9.m, 1.0f, f17), j8, j5));
                                                    znVar8.j = f5;
                                                    znVar8.k = f4;
                                                    znVar8.l = 0.0f;
                                                    znVar8.m = 1.0f;
                                                    i15 = i14;
                                                    long j22 = j8 + (i15 <= 6 ? 0L : j5);
                                                    znVar8.n = j22;
                                                    long j23 = aoVar.i;
                                                    znVar8.o = j23;
                                                    znVar8.p = j22 + j23;
                                                    i12 = i15;
                                                    arrayList6 = arrayList8;
                                                    j6 = j8;
                                                    f2 = f11;
                                                    j7 = j15;
                                                }
                                            }
                                            j8 = j20;
                                            arrayList8 = arrayList7;
                                            znVar8.j = f5;
                                            znVar8.k = f4;
                                            znVar8.l = 0.0f;
                                            znVar8.m = 1.0f;
                                            i15 = i14;
                                            long j222 = j8 + (i15 <= 6 ? 0L : j5);
                                            znVar8.n = j222;
                                            long j232 = aoVar.i;
                                            znVar8.o = j232;
                                            znVar8.p = j222 + j232;
                                            i12 = i15;
                                            arrayList6 = arrayList8;
                                            j6 = j8;
                                            f2 = f11;
                                            j7 = j15;
                                        }
                                    } else if (znVar9.a(j20)) {
                                        znVar8.j = znVar9.j;
                                        znVar8.k = znVar9.k;
                                        znVar8.l = znVar9.l;
                                        znVar8.m = znVar9.m;
                                        znVar8.n = znVar9.n;
                                        znVar8.o = znVar9.o;
                                        znVar8.p = znVar9.p;
                                        znVar8.q = znVar9.q;
                                    }
                                    j8 = j20;
                                    i15 = i14;
                                    arrayList8 = arrayList7;
                                    i12 = i15;
                                    arrayList6 = arrayList8;
                                    j6 = j8;
                                    f2 = f11;
                                    j7 = j15;
                                } else {
                                    arrayList4 = arrayList11;
                                    i9 = i6;
                                    arrayList5 = arrayList16;
                                    iArr3 = iArr;
                                    i10 = size2;
                                    charSequence = text;
                                    j5 = max2;
                                    ArrayList arrayList18 = arrayList;
                                    staticLayout4 = staticLayout2;
                                    f = f10;
                                    iArr4 = iArr2;
                                    i11 = i67;
                                    if (znVar8.b == null) {
                                        int i77 = znVar8.e;
                                        int i78 = znVar8.d;
                                        if (i77 - i78 > 1 && !h(i78, i77, charSequence)) {
                                            arrayList6 = arrayList18;
                                            i12 = i68;
                                            j6 = j3;
                                            f2 = f11;
                                            j7 = j15;
                                            i13 = i70;
                                            f3 = 1.0f;
                                            xn[] b2 = aoVar.b(staticLayout, charSequence, znVar8.c, znVar8.d, znVar8.e, f, aoVar.m, j7, i13, f2, aoVar.i);
                                            if (b2 != null && b2.length > 0) {
                                                znVar8.q = b2;
                                                long j24 = b2[0].g;
                                                znVar8.n = j24;
                                                long j25 = b2[b2.length - 1].g + b2[b2.length - 1].h;
                                                znVar8.p = j25;
                                                znVar8.o = j25 - j24;
                                                znVar8.l = 0.0f;
                                                i70 = i13 + b2.length;
                                            }
                                            znVar8.j = znVar8.h;
                                            znVar8.k = znVar8.i + f;
                                            znVar8.l = 0.0f;
                                            znVar8.m = f3 - aoVar.m;
                                            long round = Math.round(i13 * f2) + j7;
                                            znVar8.n = round;
                                            long j26 = aoVar.i;
                                            znVar8.o = j26;
                                            znVar8.p = round + j26;
                                            i70 = i13 + 1;
                                        }
                                    }
                                    i12 = i68;
                                    arrayList6 = arrayList18;
                                    j6 = j3;
                                    f2 = f11;
                                    j7 = j15;
                                    i13 = i70;
                                    f3 = 1.0f;
                                    znVar8.j = znVar8.h;
                                    znVar8.k = znVar8.i + f;
                                    znVar8.l = 0.0f;
                                    znVar8.m = f3 - aoVar.m;
                                    long round2 = Math.round(i13 * f2) + j7;
                                    znVar8.n = round2;
                                    long j262 = aoVar.i;
                                    znVar8.o = j262;
                                    znVar8.p = round2 + j262;
                                    i70 = i13 + 1;
                                }
                                i6 = i9 + 1;
                                f10 = f;
                                j15 = j7;
                                f11 = f2;
                                staticLayout2 = staticLayout4;
                                max2 = j5;
                                iArr = iArr3;
                                iArr2 = iArr4;
                                arrayList16 = arrayList5;
                                i67 = i11;
                                size2 = i10;
                                i68 = i12;
                                arrayList = arrayList6;
                                j3 = j6;
                                text = charSequence;
                                arrayList11 = arrayList4;
                            }
                            ArrayList arrayList19 = arrayList11;
                            ArrayList arrayList20 = arrayList16;
                            int[] iArr11 = iArr;
                            i7 = size2;
                            CharSequence charSequence7 = text;
                            long j27 = max2;
                            ArrayList arrayList21 = arrayList;
                            staticLayout3 = staticLayout2;
                            int i79 = i67;
                            long j28 = j3;
                            if (staticLayout3 != null) {
                                int i80 = 0;
                                while (i80 < i79) {
                                    if (iArr11[i80] >= 0) {
                                        arrayList2 = arrayList20;
                                        arrayList3 = arrayList21;
                                        j4 = j28;
                                    } else {
                                        arrayList2 = arrayList20;
                                        zn znVar10 = (zn) arrayList2.get(i80);
                                        long j29 = j28;
                                        float f18 = aoVar.f(znVar10.c(j29));
                                        float V14 = nm.V1(znVar10.l, 1.0f, f18);
                                        if (V14 <= 0.01f) {
                                            j4 = j29;
                                            arrayList3 = arrayList21;
                                        } else {
                                            float V15 = nm.V1(znVar10.j, znVar10.h, f18);
                                            float V16 = nm.V1(znVar10.k, znVar10.i, f18);
                                            j4 = j29;
                                            arrayList3 = arrayList21;
                                            arrayList3.add(new yn(staticLayout3, znVar10.c, znVar10.f, znVar10.g, V15, V16, V16, V14, nm.V1(znVar10.m, 1.0f, f18), j4, j27));
                                        }
                                    }
                                    i80++;
                                    arrayList20 = arrayList2;
                                    arrayList21 = arrayList3;
                                    j28 = j4;
                                }
                            }
                            aoVar.c = staticLayout;
                            aoVar.d = charSequence7;
                            arrayList12.clear();
                            arrayList12.addAll(arrayList19);
                            i8 = 0;
                            while (i8 < i7) {
                                zn znVar11 = (zn) arrayList19.get(i8);
                                int i81 = i60;
                                if (znVar11.c >= i81) {
                                    znVar11.r = null;
                                    xn[] xnVarArr4 = znVar11.q;
                                    if (xnVarArr4 != null) {
                                        for (xn xnVar : xnVarArr4) {
                                            xnVar.i = null;
                                        }
                                    }
                                }
                                i8++;
                                i60 = i81;
                            }
                            aoVar.invalidateSelf();
                        }
                    }
                }
                j = 0;
                long j122 = j;
                j2 = uptimeMillis;
                i4 = 0;
                while (i4 < size2) {
                }
                int i672 = size;
                long j142 = uptimeMillis + j122;
                if (j2 > uptimeMillis) {
                }
                float f112 = min4;
                long j152 = j142;
                int i682 = 0;
                while (i5 < size2) {
                }
                i6 = 0;
                int i702 = 0;
                while (i6 < size2) {
                }
                ArrayList arrayList192 = arrayList11;
                ArrayList arrayList202 = arrayList16;
                int[] iArr112 = iArr;
                i7 = size2;
                CharSequence charSequence72 = text;
                long j272 = max2;
                ArrayList arrayList212 = arrayList;
                staticLayout3 = staticLayout2;
                int i792 = i672;
                long j282 = j3;
                if (staticLayout3 != null) {
                }
                aoVar.c = staticLayout;
                aoVar.d = charSequence72;
                arrayList12.clear();
                arrayList12.addAll(arrayList192);
                i8 = 0;
                while (i8 < i7) {
                }
                aoVar.invalidateSelf();
            }
        }
        staticLayout2 = staticLayout8;
        float textSize2 = staticLayout.getPaint().getTextSize() * aoVar.l * 1.0f;
        int i602 = i2;
        i3 = 0;
        int i612 = 0;
        while (i3 < size2) {
        }
        float f102 = textSize2;
        if (i612 <= i) {
        }
        long max22 = Math.max(110L, (long) (aoVar.i * 0.45f));
        if (staticLayout2 != null) {
        }
        j = 0;
        long j1222 = j;
        j2 = uptimeMillis;
        i4 = 0;
        while (i4 < size2) {
        }
        int i6722 = size;
        long j1422 = uptimeMillis + j1222;
        if (j2 > uptimeMillis) {
        }
        float f1122 = min4;
        long j1522 = j1422;
        int i6822 = 0;
        while (i5 < size2) {
        }
        i6 = 0;
        int i7022 = 0;
        while (i6 < size2) {
        }
        ArrayList arrayList1922 = arrayList11;
        ArrayList arrayList2022 = arrayList16;
        int[] iArr1122 = iArr;
        i7 = size2;
        CharSequence charSequence722 = text;
        long j2722 = max22;
        ArrayList arrayList2122 = arrayList;
        staticLayout3 = staticLayout2;
        int i7922 = i6722;
        long j2822 = j3;
        if (staticLayout3 != null) {
        }
        aoVar.c = staticLayout;
        aoVar.d = charSequence722;
        arrayList12.clear();
        arrayList12.addAll(arrayList1922);
        i8 = 0;
        while (i8 < i7) {
        }
        aoVar.invalidateSelf();
    }

    public final void o(StaticLayout staticLayout, int i, int i2, int i3, RectF rectF) {
        try {
            CharSequence text = staticLayout.getText();
            int lineStart = staticLayout.getLineStart(i);
            int lineEnd = staticLayout.getLineEnd(i);
            boolean z = true;
            boolean z2 = i2 <= lineStart || Character.isWhitespace(text.charAt(i2 + (-1)));
            if (i3 < lineEnd && i3 < text.length() && !Character.isWhitespace(text.charAt(i3))) {
                z = false;
            }
            if (z2 || z) {
                int i4 = Build.VERSION.SDK_INT;
                Rect rect = this.t;
                if (i4 >= 29) {
                    staticLayout.getPaint().getTextBounds(text, i2, i3, rect);
                } else {
                    staticLayout.getPaint().getTextBounds(text.subSequence(i2, i3).toString(), 0, i3 - i2, rect);
                }
                if (rect.isEmpty()) {
                    return;
                }
                float textSize = staticLayout.getPaint().getTextSize() * 0.05f;
                float f = rectF.left;
                float f2 = (rect.left + f) - textSize;
                float f3 = f + rect.right + textSize;
                if (!staticLayout.isRtlCharAt(i2)) {
                    boolean z3 = z;
                    z = z2;
                    z2 = z3;
                }
                if (z && f2 < rectF.left) {
                    rectF.left = f2;
                }
                if (!z2 || f3 <= rectF.right) {
                    return;
                }
                rectF.right = f3;
            }
        } catch (Exception unused) {
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.o = Math.max(0, Math.min(ex7.d4, i));
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.a.setColorFilter(colorFilter);
    }
}
