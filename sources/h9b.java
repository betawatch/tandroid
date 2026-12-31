// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.View;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public abstract class h9b {
    public static g65 b;
    public static g65 c;
    public static g65 d;
    public static Paint e;
    public static RectF f;
    public static Paint g;
    public static Paint h;
    public static ore i;
    public static int j;
    public static BitmapDrawable m;
    public static final g65[] a = new g65[2];
    public static final Paint[] k = new Paint[2];
    public static final int[] l = new int[2];
    public static final RectF n = new RectF();
    public static final yw o = new yw((byte) 10);
    public static final RectF p = new RectF();
    private static final Path q = new Path();
    public static final Matrix r = new Matrix();
    public static final PathMeasure s = new PathMeasure();
    private static final Path t = new Path();

    public static void a(kpa kpaVar) {
        String M0 = rf6.M0(2131743213, null);
        if (M0.indexOf("…") <= 0) {
            kpaVar.l(M0, false);
            return;
        }
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(M0);
        qhf qhfVar = new qhf();
        valueOf.setSpan(qhfVar, valueOf.length() - 1, valueOf.length(), 0);
        qhfVar.a = kpaVar;
        qhfVar.n = true;
        kpaVar.l(valueOf, false);
    }

    public static void b(e0d e0dVar, s8d s8dVar) {
        if (s8dVar == null || e0dVar.dialogId != zhf.h(zhf.w0).n || v(e0dVar)) {
            return;
        }
        x0d x0dVar = e0dVar.views;
        if (x0dVar == null) {
            x0dVar = new y0d();
            e0dVar.views = x0dVar;
        }
        if (x0dVar.views_count == 0) {
            x0dVar.views_count = 1;
            x0dVar.recent_viewers.add(Long.valueOf(s8dVar.id));
        }
    }

    public static void c(wue wueVar) {
        if (e == null) {
            Paint paint = new Paint(1);
            e = paint;
            paint.setStyle(Paint.Style.STROKE);
            e.setStrokeWidth(pm.O(1.3f));
            e.setStrokeCap(Paint.Cap.ROUND);
        }
        int u0 = ave.u0(ave.X5, wueVar);
        if (j != u0) {
            j = u0;
            float B = pm.B(u0);
            if (B >= 0.721f) {
                e.setColor(en2.f(0.2f, u0, -16777216));
                return;
            }
            Paint paint2 = e;
            if (B < 0.25f) {
                paint2.setColor(en2.f(0.2f, u0, -1));
            } else {
                paint2.setColor(en2.f(0.44f, u0, -1));
            }
        }
    }

    public static void d(wue wueVar, boolean z) {
        Paint[] paintArr = k;
        if (paintArr[z ? 1 : 0] == null) {
            Paint paint = new Paint(1);
            paintArr[z ? 1 : 0] = paint;
            paint.setStyle(Paint.Style.STROKE);
            paintArr[z ? 1 : 0].setStrokeWidth(pm.O(1.3f));
            paintArr[z ? 1 : 0].setStrokeCap(Paint.Cap.ROUND);
        }
        int u0 = ave.u0(!z ? ave.m8 : ave.G8, wueVar);
        int[] iArr = l;
        if (iArr[z ? 1 : 0] != u0) {
            iArr[z ? 1 : 0] = u0;
            float B = pm.B(u0);
            if (B >= 0.721f) {
                paintArr[z ? 1 : 0].setColor(en2.f(0.2f, u0, -16777216));
            } else if (B < 0.25f) {
                paintArr[z ? 1 : 0].setColor(en2.f(0.2f, u0, -1));
            } else {
                paintArr[z ? 1 : 0].setColor(en2.f(0.44f, u0, -1));
            }
        }
    }

    public static SpannableStringBuilder e(Object[] objArr, int i2, boolean z) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").append((CharSequence) rf6.a0(null, null, i2, objArr));
        fn2 fn2Var = new fn2(R.drawable.msg_mini_bomb, 0);
        if (z) {
            fn2Var.L = 0.8f;
            fn2Var.M = 0.8f;
        } else {
            fn2Var.n = -1;
        }
        spannableStringBuilder.setSpan(fn2Var, 0, 1, 0);
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder f() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").append((CharSequence) rf6.M0(2131744153, null));
        spannableStringBuilder.setSpan(new fn2(R.drawable.msg_mini_replystory2, 0), 0, 1, 0);
        return spannableStringBuilder;
    }

    public static void g(Canvas canvas, RectF rectF, Paint paint, float f2, float f3, float f4, float f5) {
        float f6;
        boolean z;
        float f7 = f3 - f2;
        if (f2 >= f4 || f3 >= f4 + f7) {
            f6 = f2;
            z = false;
        } else {
            f6 = f2;
            canvas.drawArc(rectF, f6, Math.min(f3, f4) - f2, false, paint);
            z = true;
        }
        float max = Math.max(f6, f5);
        float min = Math.min(f3, f4 + 360.0f);
        if (min >= max) {
            canvas.drawArc(rectF, max, min - max, false, paint);
        } else {
            if (z) {
                return;
            }
            if (f6 <= f4 || f3 >= f5) {
                canvas.drawArc(rectF, f6, f7, false, paint);
            }
        }
    }

    public static void h(long j2, Canvas canvas, ImageReceiver imageReceiver, f9b f9bVar) {
        i(j2, canvas, imageReceiver, zhf.h(zhf.w0).e() != j2 && gg7.w1(zhf.w0).S1().J(j2), f9bVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:198:0x0459, code lost:
    
        if (r1 != 1) goto L233;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0264, code lost:
    
        if (r35.B == 1.0f) goto L140;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:152:0x04e1  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x04e8  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x051e  */
    /* JADX WARN: Removed duplicated region for block: B:167:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x04e3  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x049d  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x04ba A[LOOP:0: B:185:0x04b6->B:187:0x04ba, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0479  */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [int] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void i(long j2, Canvas canvas, ImageReceiver imageReceiver, boolean z, f9b f9bVar) {
        int r2;
        int i2;
        float Y1;
        float f2;
        int i3;
        t8b t8bVar;
        float f3;
        float f4;
        float f5;
        int i4;
        Canvas canvas2;
        RectF rectF;
        int i5;
        float f6;
        ImageReceiver imageReceiver2;
        f9b f9bVar2;
        boolean z2;
        float f7;
        t8b t8bVar2;
        ImageReceiver imageReceiver3;
        f9b f9bVar3;
        boolean z3;
        boolean z4;
        RectF rectF2;
        float f8;
        Paint paint;
        Paint paint2;
        Paint paint3;
        Paint paint4;
        float O;
        float f9;
        float f10;
        float A;
        boolean z5;
        boolean z6;
        ?? r9;
        float f11;
        Paint paint5;
        Paint paint6;
        Paint paint7;
        Paint paint8;
        float O2;
        float f12;
        float A2;
        g65 g65Var;
        float A3;
        t8b S1 = gg7.w1(zhf.w0).S1();
        boolean z7 = f9bVar.b;
        boolean z8 = f9bVar.E;
        RectF rectF3 = f9bVar.F;
        if (f9bVar.x != j2) {
            f9bVar.x = j2;
            f9bVar.g();
            z7 = false;
        }
        boolean z9 = S1.j.get(j2, 0) == 1;
        boolean z10 = gd2.b0(zhf.w0, j2) && !f9bVar.D;
        boolean z11 = f9bVar.r ? !S1.h.isEmpty() : z;
        if (f9bVar.d != null) {
            S1.D(f9bVar.c, j2);
            z9 = false;
        }
        if (z9) {
            if (S1.J(j2)) {
                i2 = 3;
                z7 = false;
                r2 = 2;
            } else {
                r2 = r(S1, j2);
                i2 = 3;
                z7 = false;
            }
        } else if (z11) {
            if (f9bVar.a) {
                r2 = 2;
            } else {
                r2 = S1.D(f9bVar.c, j2);
                if (r2 != 0) {
                    i2 = 1;
                }
            }
            i2 = 2;
        } else {
            r2 = r(S1, j2);
            i2 = r2;
        }
        int i6 = f9bVar.z;
        if (i6 != 0) {
            r2 = i6;
            i2 = r2;
        }
        int i7 = f9bVar.y;
        if (i7 != i2) {
            if (i7 == 3) {
                z7 = true;
            }
            if (i2 == 3) {
                f9bVar.q = r2;
                f9bVar.t = 0.0f;
            }
            if (z7) {
                f9bVar.A = i7;
                f9bVar.y = i2;
                f9bVar.B = 0.0f;
            } else {
                f9bVar.y = i2;
                f9bVar.B = 1.0f;
            }
        }
        a61 a61Var = f9bVar.H;
        float a2 = a61Var != null ? a61Var.a(0.08f) : 1.0f;
        if (f9bVar.C != z9 && z9) {
            f9bVar.K = 1.0f;
            f9bVar.L = false;
        }
        f9bVar.C = z9;
        if (f9bVar.y == 0 && f9bVar.B == 1.0f) {
            imageReceiver.i0(rectF3);
            canvas.save();
            canvas.scale(a2, a2, rectF3.centerX(), rectF3.centerY());
            imageReceiver.g(canvas);
            canvas.restore();
            return;
        }
        int save = canvas.save();
        if (a2 != 1.0f) {
            canvas.scale(a2, a2, rectF3.centerX(), rectF3.centerY());
        }
        float f13 = S1.G(f9bVar.x) ? f9bVar.e : 0.0f;
        float f14 = f9bVar.B;
        if (f14 != 1.0f) {
            f14 = t43.f.getInterpolation(f14);
        }
        float f15 = f14;
        if (!z8 || f9bVar.v) {
            int i8 = f9bVar.A;
            int i9 = f9bVar.q;
            if (i8 == 3) {
                i8 = i9;
            }
            int M = i8 == 2 ? pm.M(3.0f) : i8 == 1 ? pm.M(4.0f) : 0;
            int i10 = f9bVar.y;
            int i11 = f9bVar.q;
            if (i10 == 3) {
                i10 = i11;
            }
            Y1 = pm.Y1(f9bVar.B, M, i10 == 2 ? pm.M(3.0f) : i10 == 1 ? pm.M(4.0f) : 0);
        } else {
            Y1 = 0.0f;
        }
        RectF rectF4 = n;
        if (Y1 == 0.0f) {
            imageReceiver.i0(rectF3);
        } else {
            rectF4.set(rectF3);
            rectF4.inset(Y1, Y1);
            imageReceiver.i0(rectF4);
        }
        if (f13 > 0.0f) {
            f4 = 1.0f;
            t8bVar = S1;
            rectF = rectF4;
            f2 = Y1;
            i3 = save;
            f3 = f13;
            i4 = r2;
            i5 = 3;
            f5 = 0.08f;
            canvas2 = canvas;
            canvas2.saveLayerAlpha(rectF4.left - pm.M(15.0f), rectF4.top - pm.M(15.0f), rectF4.right + pm.M(15.0f), rectF4.bottom + pm.M(15.0f), ws7.d4, 31);
        } else {
            f2 = Y1;
            i3 = save;
            t8bVar = S1;
            f3 = f13;
            f4 = 1.0f;
            f5 = 0.08f;
            i4 = r2;
            canvas2 = canvas;
            rectF = rectF4;
            i5 = 3;
        }
        int i12 = f9bVar.A;
        g65[] g65VarArr = a;
        if ((i12 == 1 && f9bVar.B != f4) || f9bVar.y == 1) {
            if (i4 == 2) {
                o(imageReceiver);
                g65Var = b;
            } else if (i4 == i5) {
                q(imageReceiver);
                g65Var = c;
            } else {
                t(imageReceiver, z8);
                g65Var = g65VarArr[z8 ? 1 : 0];
            }
            boolean z12 = f9bVar.A == 1 && f9bVar.B != f4;
            float f16 = (!z8 || f9bVar.v) ? 0.0f : -pm.M(4.0f);
            if (z12) {
                A3 = (pm.M(5.0f) * f15) + f16;
                g65Var.c.setAlpha((int) ((f4 - f15) * f9bVar.u * 255.0f));
            } else {
                g65Var.c.setAlpha((int) (f9bVar.u * 255.0f * f15));
                A3 = of4.A(f4, f15, pm.M(5.0f), f16);
            }
            float f17 = A3 + f9bVar.G;
            rectF.set(rectF3);
            rectF.inset(f17, f17);
            View view = imageReceiver.e;
            j(canvas2, f9bVar, g65Var.c, z10);
        }
        int i13 = f9bVar.A;
        Paint[] paintArr = k;
        if (i13 == 2) {
            f6 = 1.0f;
        } else {
            f6 = 1.0f;
        }
        if (f9bVar.y != 2) {
            imageReceiver2 = imageReceiver;
            f9bVar2 = f9bVar;
            z2 = z10;
            f7 = 2.7f;
            t8bVar2 = t8bVar;
            if ((f9bVar2.A == i5 || f9bVar2.B == 1.0f) && f9bVar2.y != i5) {
                imageReceiver3 = imageReceiver2;
                f9bVar3 = f9bVar2;
            } else {
                if (f9bVar2.q == 1) {
                    t(imageReceiver2, z8);
                    paint = g65VarArr[z8 ? 1 : 0].c;
                } else if (z8) {
                    d(f9bVar2.J, f9bVar2.o);
                    paint = paintArr[f9bVar2.o ? 1 : 0];
                } else {
                    c(f9bVar2.J);
                    paint = e;
                }
                paint.setAlpha((int) (f15 * 255.0f));
                if (f9bVar2.a) {
                    paint2 = t(imageReceiver2, z8);
                    paint2.setAlpha((int) (f9bVar2.u * 255.0f));
                    Paint o2 = o(imageReceiver2);
                    o2.setAlpha((int) (f9bVar2.u * 255.0f));
                    Paint q2 = q(imageReceiver2);
                    q2.setAlpha((int) (f9bVar2.u * 255.0f));
                    c(f9bVar2.J);
                    paint4 = o2;
                    paint3 = q2;
                } else {
                    paint2 = null;
                    paint3 = null;
                    paint4 = null;
                }
                if (f9bVar2.a) {
                    if (z8 && !f9bVar2.v) {
                        O = pm.O(3.5f);
                        f9 = -O;
                    }
                    f9 = 0.0f;
                } else {
                    if (z8 && !f9bVar2.v) {
                        O = pm.O(f7);
                        f9 = -O;
                    }
                    f9 = 0.0f;
                }
                if (f9bVar2.A != i5 || f9bVar2.B == 1.0f) {
                    paint.setAlpha((int) (f9bVar2.u * 255.0f * f15));
                    f10 = 1.0f;
                    A = of4.A(1.0f, f15, pm.M(5.0f), f9);
                } else {
                    A = (pm.M(7.0f) * f15) + f9;
                    paint.setAlpha((int) ((1.0f - f15) * f9bVar2.u * 255.0f));
                    f10 = 1.0f;
                }
                float f18 = A + f9bVar2.G;
                rectF.set(rectF3);
                rectF.inset(f18, f18);
                boolean z13 = f9bVar2.a;
                if (z13 && f9bVar2.y == i5) {
                    float f19 = f9bVar2.t;
                    if (f19 != f10) {
                        float f20 = f19 + f5;
                        f9bVar2.t = f20;
                        if (f20 > f10) {
                            f9bVar2.t = f10;
                            f11 = f10;
                        } else {
                            f11 = f20;
                        }
                        float f21 = f9bVar2.e;
                        f9bVar2.e = f10 - f11;
                        m(canvas2, t8bVar2, imageReceiver2, f9bVar2, paint, paint2, paint3, paint4, z2);
                        imageReceiver3 = imageReceiver2;
                        f9bVar3 = f9bVar2;
                        f9bVar3.e = f21;
                        if (imageReceiver3.e != null) {
                            imageReceiver3.invalidate();
                            imageReceiver3.e.invalidate();
                        }
                        canvas2 = canvas;
                    }
                }
                f9bVar3 = f9bVar2;
                Paint paint9 = paint4;
                imageReceiver3 = imageReceiver2;
                if (z13) {
                    int D = t8bVar2.D(0, f9bVar3.x);
                    if (D == 2) {
                        paint2 = paint9;
                    } else if (D == i5) {
                        paint2 = paint3;
                    }
                    View view2 = imageReceiver3.e;
                    z5 = f9bVar3.L;
                    float f22 = f9bVar3.K;
                    if (z5) {
                        z4 = false;
                        float f23 = f22 - 0.016f;
                        f9bVar3.K = f23;
                        if (f23 < 0.0f) {
                            f9bVar3.K = 0.0f;
                            z3 = true;
                            f9bVar3.L = true;
                            f9bVar3.M += 1.152f;
                            view2.invalidate();
                            z6 = f9bVar3.L;
                            float f24 = f9bVar3.M;
                            float f25 = f9bVar3.K;
                            if (z6) {
                                float f26 = 360.0f * f25;
                                rectF2 = rectF;
                                canvas.drawArc(rectF2, f24, f26, false, paint2);
                            } else {
                                float f27 = f25 * (-360.0f);
                                rectF2 = rectF;
                                canvas.drawArc(rectF2, f24 + 360.0f, f27, false, paint2);
                            }
                            for (r9 = z4; r9 < 16; r9++) {
                                float f28 = (((float) r9) * 22.5f) + 10.0f;
                                canvas.drawArc(rectF2, f9bVar3.M + f28, ((22.5f + f28) - 10.0f) - f28, false, paint2);
                            }
                            canvas2 = canvas;
                            imageReceiver3.g(canvas2);
                            f9bVar3.w = f3 > 0.5f ? z3 : z4;
                            if (f13 > 0.0f) {
                                float f29 = f2 + f9bVar3.G;
                                rectF2.set(rectF3);
                                rectF2.inset(f29, f29);
                                k(f3, 0.0f, canvas2, rectF2, imageReceiver3.U0);
                            }
                            f8 = f9bVar3.B;
                            if (f8 != 1.0f) {
                                float f30 = (pm.t / 250.0f) + f8;
                                f9bVar3.B = f30;
                                if (f30 > 1.0f) {
                                    f9bVar3.B = 1.0f;
                                }
                                if (imageReceiver3.e != null) {
                                    imageReceiver3.invalidate();
                                    imageReceiver3.e.invalidate();
                                }
                            }
                            if (i3 != 0) {
                                canvas2.restoreToCount(i3);
                                return;
                            }
                            return;
                        }
                    } else {
                        float f31 = f22 + 0.016f;
                        f9bVar3.K = f31;
                        if (f31 >= 1.0f) {
                            f9bVar3.K = 1.0f;
                            z4 = false;
                            f9bVar3.L = false;
                        } else {
                            z4 = false;
                        }
                    }
                    z3 = true;
                    f9bVar3.M += 1.152f;
                    view2.invalidate();
                    z6 = f9bVar3.L;
                    float f242 = f9bVar3.M;
                    float f252 = f9bVar3.K;
                    if (z6) {
                    }
                    while (r9 < 16) {
                    }
                    canvas2 = canvas;
                    imageReceiver3.g(canvas2);
                    f9bVar3.w = f3 > 0.5f ? z3 : z4;
                    if (f13 > 0.0f) {
                    }
                    f8 = f9bVar3.B;
                    if (f8 != 1.0f) {
                    }
                    if (i3 != 0) {
                    }
                }
                paint2 = paint;
                View view22 = imageReceiver3.e;
                z5 = f9bVar3.L;
                float f222 = f9bVar3.K;
                if (z5) {
                }
                z3 = true;
                f9bVar3.M += 1.152f;
                view22.invalidate();
                z6 = f9bVar3.L;
                float f2422 = f9bVar3.M;
                float f2522 = f9bVar3.K;
                if (z6) {
                }
                while (r9 < 16) {
                }
                canvas2 = canvas;
                imageReceiver3.g(canvas2);
                f9bVar3.w = f3 > 0.5f ? z3 : z4;
                if (f13 > 0.0f) {
                }
                f8 = f9bVar3.B;
                if (f8 != 1.0f) {
                }
                if (i3 != 0) {
                }
            }
            rectF2 = rectF;
            z4 = false;
            z3 = true;
            imageReceiver3.g(canvas2);
            f9bVar3.w = f3 > 0.5f ? z3 : z4;
            if (f13 > 0.0f) {
            }
            f8 = f9bVar3.B;
            if (f8 != 1.0f) {
            }
            if (i3 != 0) {
            }
        }
        boolean z14 = i13 == 2 && f9bVar.B != f6;
        if (z8) {
            d(f9bVar.J, f9bVar.o);
            paint5 = paintArr[f9bVar.o ? 1 : 0];
        } else {
            c(f9bVar.J);
            paint5 = e;
        }
        Paint paint10 = paint5;
        if (f9bVar.a) {
            Paint t2 = t(imageReceiver, z8);
            t2.setAlpha((int) (f9bVar.u * 255.0f));
            paint6 = o(imageReceiver);
            paint6.setAlpha((int) (f9bVar.u * 255.0f));
            Paint q3 = q(imageReceiver);
            q3.setAlpha((int) (f9bVar.u * 255.0f));
            c(f9bVar.J);
            paint8 = q3;
            paint7 = t2;
        } else {
            paint6 = null;
            paint7 = null;
            paint8 = null;
        }
        if (f9bVar.a) {
            if (z8 && !f9bVar.v) {
                O2 = pm.O(3.5f);
                f12 = -O2;
            }
            f12 = 0.0f;
        } else {
            if (z8 && !f9bVar.v) {
                O2 = pm.O(2.7f);
                f12 = -O2;
            }
            f12 = 0.0f;
        }
        if (z14) {
            A2 = (pm.M(5.0f) * f15) + f12;
            paint10.setAlpha((int) (f9bVar.u * 255.0f * (1.0f - f15)));
            f7 = 2.7f;
        } else {
            paint10.setAlpha((int) (f9bVar.u * 255.0f * f15));
            f7 = 2.7f;
            A2 = of4.A(1.0f, f15, pm.M(5.0f), f12);
        }
        float f32 = A2 + f9bVar.G;
        rectF.set(rectF3);
        rectF.inset(f32, f32);
        imageReceiver2 = imageReceiver;
        if (f9bVar.a) {
            t8bVar2 = t8bVar;
            Paint paint11 = paint6;
            f9bVar2 = f9bVar;
            z2 = z10;
            m(canvas2, t8bVar2, imageReceiver2, f9bVar2, paint10, paint7, paint8, paint11, z2);
        } else {
            f9bVar2 = f9bVar;
            z2 = z10;
            t8bVar2 = t8bVar;
            View view3 = imageReceiver2.e;
            j(canvas2, f9bVar2, paint10, z2);
        }
        if (f9bVar2.A == i5) {
        }
        imageReceiver3 = imageReceiver2;
        f9bVar3 = f9bVar2;
        rectF2 = rectF;
        z4 = false;
        z3 = true;
        imageReceiver3.g(canvas2);
        f9bVar3.w = f3 > 0.5f ? z3 : z4;
        if (f13 > 0.0f) {
        }
        f8 = f9bVar3.B;
        if (f8 != 1.0f) {
        }
        if (i3 != 0) {
        }
    }

    public static void j(Canvas canvas, f9b f9bVar, Paint paint, boolean z) {
        RectF rectF = n;
        if (z) {
            RectF rectF2 = p;
            rectF2.set(rectF);
            rectF2.inset(pm.M(0.5f), pm.M(0.5f));
            canvas.drawRoundRect(rectF2, pm.M(18.0f), pm.M(18.0f), paint);
            return;
        }
        float f2 = f9bVar.f;
        if (f2 == 0.0f) {
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, paint);
        } else {
            canvas.drawArc(rectF, (f2 / 2.0f) + 360.0f, 360.0f - f2, false, paint);
        }
    }

    public static void k(float f2, float f3, Canvas canvas, RectF rectF, boolean z) {
        Canvas canvas2;
        if (i == null) {
            i = new ore(rf6.M0(2131748461, null), 9.66f, pm.o());
        }
        if (g == null) {
            Paint paint = new Paint(1);
            g = paint;
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        }
        if (h == null) {
            h = new Paint(1);
        }
        if (f == null) {
            f = new RectF();
        }
        h.setColor(ave.q1(f2, ave.v0(null, ave.Xk, false)));
        float Y1 = pm.Y1(f3, pm.M(4.66f), pm.M(7.0f));
        float j2 = i.j() + Y1 + Y1;
        float Y12 = pm.Y1(f3, pm.M(15.0f), pm.M(18.0f));
        float M = pm.M(2.0f);
        canvas.save();
        float f4 = j2 / 2.0f;
        float f5 = 0.8f * Y12;
        float f6 = Y12 * 0.2f;
        f.set((rectF.centerX() - f4) - M, (rectF.bottom - f5) - M, rectF.centerX() + f4 + M, rectF.bottom + f6 + M);
        float V1 = pm.V1(0.7f, 1.0f, f2);
        canvas.scale(V1, V1, f.centerX(), f.centerY());
        RectF rectF2 = f;
        pm.j3(rectF2, f2, rectF2.centerX(), rectF2.centerY());
        RectF rectF3 = f;
        canvas.drawRoundRect(rectF3, rectF3.height() / 2.0f, f.height() / 2.0f, g);
        if (z) {
            f.set(rectF.centerX() - f4, rectF.bottom - f5, rectF.centerX() + f4, rectF.bottom + f6);
            RectF rectF4 = f;
            canvas.drawRoundRect(rectF4, rectF4.height() / 2.0f, f.height() / 2.0f, h);
            ore oreVar = i;
            RectF rectF5 = f;
            canvas2 = canvas;
            oreVar.c(rectF5.left + Y1, rectF5.centerY(), f2, -1, canvas2);
        } else {
            canvas2 = canvas;
        }
        canvas2.restore();
    }

    public static void l(Canvas canvas, RectF rectF, Paint paint, float f2, float f3, f9b f9bVar, boolean z) {
        if (z) {
            float height = rectF.height() * 0.32f;
            float f4 = ((((int) f2) / 90) * 90) + 90;
            float f5 = (-199.0f) + f4;
            Path path = q;
            path.rewind();
            path.addRoundRect(rectF, height, height, Path.Direction.CW);
            Matrix matrix = r;
            matrix.reset();
            matrix.postRotate(f4, rectF.centerX(), rectF.centerY());
            path.transform(matrix);
            PathMeasure pathMeasure = s;
            pathMeasure.setPath(path, false);
            float length = pathMeasure.getLength();
            Path path2 = t;
            path2.reset();
            pathMeasure.getSegment(((f2 - f5) / 360.0f) * length, length * ((f3 - f5) / 360.0f), path2, true);
            path2.rLineTo(0.0f, 0.0f);
            canvas.drawPath(path2, paint);
            return;
        }
        if (!f9bVar.k) {
            if (f9bVar.l) {
                float f6 = f9bVar.f;
                g(canvas, rectF, paint, f2, f3, ((-f6) / 2.0f) + 180.0f, (f6 / 2.0f) + 180.0f);
                return;
            } else if (f2 < 90.0f) {
                g(canvas, rectF, paint, f2, f3, f9bVar.g, f9bVar.h);
                return;
            } else {
                g(canvas, rectF, paint, f2, f3, -f9bVar.i, f9bVar.j);
                return;
            }
        }
        boolean z2 = f9bVar.m;
        if (!z2 && !f9bVar.l) {
            float f7 = f9bVar.f;
            if (f2 < 90.0f) {
                g(canvas, rectF, paint, f2, f3, (-f7) / 2.0f, f7 / 2.0f);
                return;
            } else {
                g(canvas, rectF, paint, f2, f3, ((-f7) / 2.0f) + 180.0f, (f7 / 2.0f) + 180.0f);
                return;
            }
        }
        if (f9bVar.l) {
            float f8 = f9bVar.f;
            g(canvas, rectF, paint, f2, f3, ((-f8) / 2.0f) + 180.0f, (f8 / 2.0f) + 180.0f);
        } else if (!z2) {
            canvas.drawArc(rectF, f2, f3 - f2, false, paint);
        } else {
            float f9 = f9bVar.f;
            g(canvas, rectF, paint, f2, f3, (-f9) / 2.0f, f9 / 2.0f);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x01d8, code lost:
    
        if (r13.stories.get(r3).close_friends != false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x019a, code lost:
    
        if (r4 == 1) goto L105;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m(Canvas canvas, t8b t8bVar, ImageReceiver imageReceiver, f9b f9bVar, Paint paint, Paint paint2, Paint paint3, Paint paint4, boolean z) {
        Paint paint5;
        RectF rectF;
        int max;
        Paint paint6;
        f9b f9bVar2 = f9bVar;
        wue wueVar = f9bVar2.J;
        boolean z2 = f9bVar2.E;
        c(wueVar);
        d(f9bVar2.J, f9bVar2.o);
        long j2 = f9bVar2.s;
        int i2 = 0;
        int D = j2 != 0 ? t8bVar.D(0, j2) : t8bVar.D(0, f9bVar2.x);
        int i3 = 2;
        f9bVar2.n = D == 0 ? (byte) 2 : (byte) 1;
        qnc x = t8bVar.x(f9bVar2.x);
        ArrayList arrayList = t8bVar.h;
        if (x == null) {
            x = t8bVar.y(f9bVar2.x);
        }
        qnc qncVar = x;
        int size = f9bVar2.r ? arrayList.size() : (qncVar == null || qncVar.stories.size() == 1) ? 1 : qncVar.stories.size();
        Paint[] paintArr = k;
        if (D == 2) {
            o(imageReceiver);
            paint5 = b.c;
        } else if (D == 3) {
            q(imageReceiver);
            paint5 = c.c;
        } else if (D == 1) {
            t(imageReceiver, z2);
            paint5 = a[z2 ? 1 : 0].c;
        } else {
            paint5 = z2 ? paintArr[f9bVar2.o ? 1 : 0] : e;
        }
        Paint paint7 = paint5;
        RectF rectF2 = n;
        if (size <= 1) {
            long j3 = f9bVar2.x;
            qnc qncVar2 = (qnc) t8bVar.i.f(j3);
            if (qncVar2 == null) {
                qncVar2 = t8bVar.y(j3);
            }
            if (qncVar2 != null) {
                if (j3 != zhf.h(t8bVar.a).e() || Utilities.y((Collection) t8bVar.b.f(j3))) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= qncVar2.stories.size()) {
                            break;
                        }
                        e0d e0dVar = qncVar2.stories.get(i4);
                        if (e0dVar != null) {
                            if (e0dVar.media instanceof ngc) {
                                i2 = 2;
                                break;
                            } else if (e0dVar.id > qncVar2.max_read_id) {
                                break;
                            }
                        }
                        i4++;
                    }
                }
                i2 = 1;
            }
            Paint paint8 = i2 == 2 ? paint3 : paint7 == b.c ? paint4 : i2 == 1 ? paint2 : paint;
            l(canvas, rectF2, paint8, -90.0f, 90.0f, f9bVar2, z);
            l(canvas, rectF2, paint8, 90.0f, 270.0f, f9bVar, z);
            float f2 = f9bVar.e;
            if (f2 == 1.0f || paint8 == paint7) {
                return;
            }
            paint7.setAlpha((int) ((1.0f - f2) * 255.0f));
            l(canvas, rectF2, paint7, -90.0f, 90.0f, f9bVar, z);
            l(canvas, rectF2, paint7, 90.0f, 270.0f, f9bVar, z);
            paint7.setAlpha(ws7.d4);
            return;
        }
        Paint paint9 = paint7;
        float f3 = 360.0f / size;
        float f4 = (size > 20 ? 3 : 5) * f9bVar2.e;
        if (f4 > f3) {
            f4 = 0.0f;
        }
        float f5 = f4;
        if (f9bVar2.r) {
            rectF = rectF2;
            max = 0;
        } else {
            rectF = rectF2;
            max = Math.max(qncVar.max_read_id, t8bVar.f.get(f9bVar2.x, 0));
        }
        int i5 = 0;
        while (i5 < size) {
            Paint paint10 = z2 ? paintArr[f9bVar2.o ? 1 : 0] : e;
            if (f9bVar2.r) {
                int D2 = t8bVar.D(i2, nth.n(((qnc) arrayList.get((size - 1) - i5)).peer));
                if (D2 != i3) {
                    if (D2 != 3) {
                    }
                    paint10 = paint3;
                }
                paint10 = paint4;
            } else {
                if (i5 < qncVar.stories.size()) {
                    if (qncVar.stories.get(i5).justUploaded || qncVar.stories.get(i5).id > max) {
                        if (!(qncVar.stories.get(i5).media instanceof ngc)) {
                        }
                        paint10 = paint3;
                    }
                }
                paint10 = paint2;
            }
            float f6 = (i5 * f3) - 90.0f;
            float f7 = f6 + f3;
            float f8 = f6 + f5;
            float f9 = f7 - f5;
            Paint paint11 = paint9;
            int i6 = max;
            int i7 = i5;
            Paint paint12 = paint10;
            RectF rectF3 = rectF;
            l(canvas, rectF3, paint12, f8, f9, f9bVar, z);
            RectF rectF4 = rectF3;
            if (f9bVar.e == 1.0f || paint12 == paint11) {
                paint6 = paint11;
            } else {
                paint11.getStrokeWidth();
                paint11.setAlpha((int) ((1.0f - f9bVar.e) * 255.0f));
                l(canvas, rectF4, paint11, f8, f9, f9bVar, z);
                rectF4 = rectF4;
                paint6 = paint11;
                paint6.setAlpha(ws7.d4);
            }
            i5 = i7 + 1;
            f9bVar2 = f9bVar;
            rectF = rectF4;
            paint9 = paint6;
            max = i6;
            i2 = 0;
            i3 = 2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x015d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static uw0 n(qnc qncVar, Runnable runnable) {
        e0d e0dVar;
        TLRPC.Photo photo;
        ArrayList<TLRPC.PhotoSize> arrayList;
        uw0 uw0Var;
        mfc mfcVar;
        TLRPC.Photo photo2;
        ArrayList<TLRPC.PhotoSize> arrayList2;
        if (qncVar == null || qncVar.stories.isEmpty() || nth.n(qncVar.peer) == zhf.h(zhf.w0).n) {
            runnable.run();
            return null;
        }
        t8b t8bVar = gg7.w1(zhf.w0).j0;
        int i2 = t8bVar.f.get(nth.n(qncVar.peer));
        int i3 = 0;
        while (true) {
            if (i3 >= qncVar.stories.size()) {
                e0dVar = null;
                break;
            }
            if (qncVar.stories.get(i3).id > i2) {
                e0dVar = qncVar.stories.get(i3);
                break;
            }
            i3++;
        }
        if (e0dVar == null) {
            e0dVar = qncVar.stories.get(0);
        }
        e0d e0dVar2 = e0dVar;
        mfc mfcVar2 = e0dVar2.media;
        if (mfcVar2 == null) {
            photo = null;
        } else {
            if (mfcVar2.document != null) {
                le4.I(zhf.w0);
                File M = le4.M(e0dVar2.media.document, "", false, true);
                if (M != null && M.exists()) {
                    runnable.run();
                    return null;
                }
                le4.I(zhf.w0);
                File M2 = le4.M(e0dVar2.media.document, "", true, true);
                if (M2 != null) {
                    try {
                        int lastIndexOf = M2.getName().lastIndexOf(".");
                        if (lastIndexOf > 0) {
                            File file = new File(M2.getParentFile(), M2.getName().substring(0, lastIndexOf) + ".temp");
                            if (file.exists() && file.length() > 0) {
                                runnable.run();
                                return null;
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
                long n2 = nth.n(qncVar.peer);
                uw0Var = new uw0();
                uw0Var.b = false;
                uw0Var.a = n2;
                uw0Var.c = t8bVar;
                uw0Var.d = new q8b(uw0Var, runnable, (byte) 9);
                Runnable[] runnableArr = {r2};
                q8b q8bVar = new q8b(runnableArr, uw0Var, (byte) 10);
                pm.i3(q8bVar, 3000L);
                o5b o5bVar = new o5b(runnableArr, uw0Var);
                uw0Var.e = o5bVar;
                o5bVar.C1 = true;
                o5bVar.H();
                String s2 = s();
                mfcVar = e0dVar2.media;
                if (mfcVar == null) {
                    TLRPC.Document document = mfcVar.document;
                    if (document != null) {
                        ((o5b) uw0Var.e).X(tq5.c(document), s2.concat("_pframe"), null, null, null, 0L, null, e0dVar2, 0);
                        return uw0Var;
                    }
                    photo2 = mfcVar.photo;
                } else {
                    photo2 = null;
                }
                if (photo2 != null || (arrayList2 = photo2.sizes) == null) {
                    ((q8b) uw0Var.d).run();
                    return null;
                }
                ((o5b) uw0Var.e).W(null, null, tq5.j(le4.y(arrayList2, ConnectionsManager.DEFAULT_DATACENTER_ID, false, null, false), photo2), s2, null, null, null, 0L, null, e0dVar2, 0);
                return uw0Var;
            }
            photo = mfcVar2.photo;
        }
        if (photo == null || (arrayList = photo.sizes) == null) {
            runnable.run();
            return null;
        }
        TLRPC.PhotoSize y = le4.y(arrayList, ConnectionsManager.DEFAULT_DATACENTER_ID, false, null, false);
        le4.I(zhf.w0);
        File M3 = le4.M(y, "", false, true);
        if (M3 != null && M3.exists()) {
            runnable.run();
            return null;
        }
        long n22 = nth.n(qncVar.peer);
        uw0Var = new uw0();
        uw0Var.b = false;
        uw0Var.a = n22;
        uw0Var.c = t8bVar;
        uw0Var.d = new q8b(uw0Var, runnable, (byte) 9);
        Runnable[] runnableArr2 = {q8bVar};
        q8b q8bVar2 = new q8b(runnableArr2, uw0Var, (byte) 10);
        pm.i3(q8bVar2, 3000L);
        o5b o5bVar2 = new o5b(runnableArr2, uw0Var);
        uw0Var.e = o5bVar2;
        o5bVar2.C1 = true;
        o5bVar2.H();
        String s22 = s();
        mfcVar = e0dVar2.media;
        if (mfcVar == null) {
        }
        if (photo2 != null) {
        }
        ((q8b) uw0Var.d).run();
        return null;
    }

    public static Paint o(ImageReceiver imageReceiver) {
        if (b == null) {
            g65 g65Var = new g65();
            b = g65Var;
            g65Var.a = true;
            g65Var.b = true;
            g65Var.d(ave.v0(null, ave.Uk, false), ave.v0(null, ave.Vk, false), 0, 0);
            b.c.setStrokeWidth(pm.O(2.0f));
            b.c.setStyle(Paint.Style.STROKE);
            b.c.setStrokeCap(Paint.Cap.ROUND);
        }
        b.b(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), imageReceiver.w());
        return b.c;
    }

    public static Drawable p() {
        BitmapDrawable bitmapDrawable = m;
        if (bitmapDrawable != null) {
            return bitmapDrawable;
        }
        Bitmap createBitmap = Bitmap.createBitmap(360, ws7.J2, Bitmap.Config.ARGB_8888);
        createBitmap.eraseColor(-7829368);
        Canvas canvas = new Canvas(createBitmap);
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(15.0f);
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setColor(en2.p(-16777216, 100));
        canvas.drawText("expired", 180.0f, 86.0f, textPaint);
        canvas.drawText("story", 180.0f, 106.0f, textPaint);
        BitmapDrawable bitmapDrawable2 = new BitmapDrawable(createBitmap);
        m = bitmapDrawable2;
        return bitmapDrawable2;
    }

    public static Paint q(ImageReceiver imageReceiver) {
        if (c == null) {
            g65 g65Var = new g65();
            c = g65Var;
            g65Var.a = true;
            g65Var.b = true;
            g65Var.d(ave.v0(null, ave.Wk, false), ave.v0(null, ave.Xk, false), 0, 0);
            c.c.setStrokeWidth(pm.O(2.0f));
            c.c.setStyle(Paint.Style.STROKE);
            c.c.setStrokeCap(Paint.Cap.ROUND);
        }
        c.b(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), imageReceiver.w());
        return c.c;
    }

    public static int r(t8b t8bVar, long j2) {
        grc grcVar;
        grc grcVar2;
        if (j2 == 0) {
            return 0;
        }
        int i2 = zhf.w0;
        if (j2 <= 0) {
            iqb O0 = gg7.w1(i2).O0(Long.valueOf(-j2));
            if (O0 == null || (grcVar = O0.stories_max_id) == null || grcVar.max_id <= 0 || O0.stories_unavailable) {
                return 0;
            }
            int i3 = t8bVar.f.get(j2, 0);
            grc grcVar3 = O0.stories_max_id;
            if (grcVar3.live) {
                return 3;
            }
            return grcVar3.max_id > i3 ? 1 : 2;
        }
        s8d b2 = gg7.w1(i2).b2(Long.valueOf(j2));
        if (j2 == zhf.h(zhf.w0).n || b2 == null || (grcVar2 = b2.stories_max_id) == null || grcVar2.max_id <= 0 || b2.stories_unavailable) {
            return 0;
        }
        int i4 = t8bVar.f.get(j2, 0);
        grc grcVar4 = b2.stories_max_id;
        if (grcVar4.live) {
            return 3;
        }
        return grcVar4.max_id > i4 ? 1 : 2;
    }

    public static String s() {
        int max = (int) (Math.max(pm.f1().x, pm.f1().y) / pm.p);
        return of4.p(max, max, "_");
    }

    public static Paint t(ImageReceiver imageReceiver, boolean z) {
        g65[] g65VarArr = a;
        if (g65VarArr[z ? 1 : 0] == null) {
            g65 g65Var = new g65();
            g65VarArr[z ? 1 : 0] = g65Var;
            g65Var.a = true;
            g65Var.b = true;
            if (z) {
                g65Var.d(ave.v0(null, ave.Sk, false), ave.v0(null, ave.Tk, false), 0, 0);
            } else {
                g65Var.d(ave.v0(null, ave.Qk, false), ave.v0(null, ave.Rk, false), 0, 0);
            }
            g65VarArr[z ? 1 : 0].c.setStrokeWidth(pm.O(2.0f));
            g65VarArr[z ? 1 : 0].c.setStyle(Paint.Style.STROKE);
            g65VarArr[z ? 1 : 0].c.setStrokeCap(Paint.Cap.ROUND);
        }
        g65VarArr[z ? 1 : 0].b(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), imageReceiver.w());
        return g65VarArr[z ? 1 : 0].c;
    }

    public static CharSequence u(TextView textView, boolean z) {
        String M0 = z ? rf6.M0(2131744086, null) : rf6.M0(2131743213, null);
        if (M0.indexOf("…") <= 0) {
            return M0;
        }
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(M0);
        qhf qhfVar = new qhf();
        valueOf.setSpan(qhfVar, valueOf.length() - 1, valueOf.length(), 0);
        qhfVar.a = textView;
        qhfVar.n = false;
        return valueOf;
    }

    public static boolean v(e0d e0dVar) {
        return e0dVar != null && ConnectionsManager.getInstance(zhf.w0).getCurrentTime() > e0dVar.expire_date + 86400;
    }

    public static boolean w(int i2, e0d e0dVar) {
        return ConnectionsManager.getInstance(i2).getCurrentTime() > e0dVar.expire_date;
    }

    public static void x(ImageReceiver imageReceiver, e0d e0dVar) {
        e0d e0dVar2;
        TLRPC.Photo photo;
        ArrayList<TLRPC.PhotoSize> arrayList;
        if (e0dVar == null) {
            return;
        }
        mfc mfcVar = e0dVar.media;
        if (mfcVar != null) {
            TLRPC.Document document = mfcVar.document;
            if (document != null) {
                imageReceiver.X(tq5.d(le4.y(document.thumbs, ConnectionsManager.DEFAULT_DATACENTER_ID, false, null, false), e0dVar.media.document), "320_320", null, null, sq5.i(e0dVar.media.document.thumbs), 0L, null, e0dVar, 0);
                imageReceiver.a(new hfb(e0dVar));
                return;
            } else {
                e0dVar2 = e0dVar;
                photo = mfcVar.photo;
            }
        } else {
            e0dVar2 = e0dVar;
            photo = null;
        }
        if (mfcVar instanceof lgc) {
            Bitmap createBitmap = Bitmap.createBitmap(10, 10, Bitmap.Config.ARGB_8888);
            createBitmap.eraseColor(en2.f(0.2f, -16777216, -1));
            imageReceiver.d0(createBitmap);
            imageReceiver.a(new hfb(e0dVar2));
            return;
        }
        if (photo == null || (arrayList = photo.sizes) == null) {
            imageReceiver.f();
            return;
        }
        e0d e0dVar3 = e0dVar2;
        imageReceiver.W(null, null, tq5.j(le4.y(arrayList, ConnectionsManager.DEFAULT_DATACENTER_ID, false, null, false), photo), "320_320", null, null, sq5.i(photo.sizes), 0L, null, e0dVar3, 0);
        imageReceiver.a(new hfb(e0dVar3));
    }

    public static void y(ImageReceiver imageReceiver, e0d e0dVar) {
        ArrayList<TLRPC.PhotoSize> arrayList;
        if (e0dVar == null) {
            return;
        }
        mfc mfcVar = e0dVar.media;
        TLRPC.Document document = mfcVar.document;
        if (document != null) {
            imageReceiver.X(tq5.d(le4.y(document.thumbs, 1000, false, null, false), e0dVar.media.document), "100_100", null, null, sq5.i(e0dVar.media.document.thumbs), 0L, null, e0dVar, 0);
            return;
        }
        TLRPC.Photo photo = mfcVar.photo;
        if (photo == null || (arrayList = photo.sizes) == null) {
            imageReceiver.f();
        } else {
            imageReceiver.W(null, null, tq5.j(le4.y(arrayList, 1000, false, null, false), photo), "100_100", null, null, sq5.i(photo.sizes), 0L, null, e0dVar, 0);
        }
    }
}
