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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public abstract class c4b {
    public static k45 b;
    public static k45 c;
    public static k45 d;
    public static Paint e;
    public static RectF f;
    public static Paint g;
    public static Paint h;
    public static tre i;
    public static int j;
    public static BitmapDrawable m;
    public static final k45[] a = new k45[2];
    public static final Paint[] k = new Paint[2];
    public static final int[] l = new int[2];
    public static final RectF n = new RectF();
    public static final yw o = new yw((byte) 10);
    public static final RectF p = new RectF();
    private static final Path q = new Path();
    public static final Matrix r = new Matrix();
    public static final PathMeasure s = new PathMeasure();
    private static final Path t = new Path();

    public static void a(nka nkaVar) {
        String M0 = md6.M0(2131743151, null);
        if (M0.indexOf("…") <= 0) {
            nkaVar.l(M0, false);
            return;
        }
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(M0);
        phf phfVar = new phf();
        valueOf.setSpan(phfVar, valueOf.length() - 1, valueOf.length(), 0);
        phfVar.a = nkaVar;
        phfVar.n = true;
        nkaVar.l(valueOf, false);
    }

    public static void b(i0d i0dVar, w8d w8dVar) {
        if (w8dVar == null || i0dVar.dialogId != yhf.h(yhf.w0).n || v(i0dVar)) {
            return;
        }
        c1d c1dVar = i0dVar.views;
        if (c1dVar == null) {
            c1dVar = new d1d();
            i0dVar.views = c1dVar;
        }
        if (c1dVar.views_count == 0) {
            c1dVar.views_count = 1;
            c1dVar.recent_viewers.add(Long.valueOf(w8dVar.id));
        }
    }

    public static void c(ave aveVar) {
        if (e == null) {
            Paint paint = new Paint(1);
            e = paint;
            paint.setStyle(Paint.Style.STROKE);
            e.setStrokeWidth(pm.O(1.3f));
            e.setStrokeCap(Paint.Cap.ROUND);
        }
        int u0 = eve.u0(eve.X5, aveVar);
        if (j != u0) {
            j = u0;
            float B = pm.B(u0);
            if (B >= 0.721f) {
                e.setColor(im2.f(0.2f, u0, -16777216));
                return;
            }
            Paint paint2 = e;
            if (B < 0.25f) {
                paint2.setColor(im2.f(0.2f, u0, -1));
            } else {
                paint2.setColor(im2.f(0.44f, u0, -1));
            }
        }
    }

    public static void d(ave aveVar, boolean z) {
        Paint[] paintArr = k;
        if (paintArr[z ? 1 : 0] == null) {
            Paint paint = new Paint(1);
            paintArr[z ? 1 : 0] = paint;
            paint.setStyle(Paint.Style.STROKE);
            paintArr[z ? 1 : 0].setStrokeWidth(pm.O(1.3f));
            paintArr[z ? 1 : 0].setStrokeCap(Paint.Cap.ROUND);
        }
        int u0 = eve.u0(!z ? eve.m8 : eve.G8, aveVar);
        int[] iArr = l;
        if (iArr[z ? 1 : 0] != u0) {
            iArr[z ? 1 : 0] = u0;
            float B = pm.B(u0);
            if (B >= 0.721f) {
                paintArr[z ? 1 : 0].setColor(im2.f(0.2f, u0, -16777216));
            } else if (B < 0.25f) {
                paintArr[z ? 1 : 0].setColor(im2.f(0.2f, u0, -1));
            } else {
                paintArr[z ? 1 : 0].setColor(im2.f(0.44f, u0, -1));
            }
        }
    }

    public static SpannableStringBuilder e(Object[] objArr, int i2, boolean z) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").append((CharSequence) md6.a0(null, null, i2, objArr));
        jm2 jm2Var = new jm2(R.drawable.msg_mini_bomb, 0);
        if (z) {
            jm2Var.L = 0.8f;
            jm2Var.M = 0.8f;
        } else {
            jm2Var.n = -1;
        }
        spannableStringBuilder.setSpan(jm2Var, 0, 1, 0);
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder f() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").append((CharSequence) md6.M0(2131744118, null));
        spannableStringBuilder.setSpan(new jm2(R.drawable.msg_mini_replystory2, 0), 0, 1, 0);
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

    public static void h(long j2, Canvas canvas, ImageReceiver imageReceiver, a4b a4bVar) {
        i(j2, canvas, imageReceiver, yhf.h(yhf.w0).e() != j2 && rd7.w1(yhf.w0).S1().J(j2), a4bVar);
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
    public static void i(long j2, Canvas canvas, ImageReceiver imageReceiver, boolean z, a4b a4bVar) {
        int r2;
        int i2;
        float Y1;
        float f2;
        int i3;
        o3b o3bVar;
        float f3;
        float f4;
        float f5;
        int i4;
        Canvas canvas2;
        RectF rectF;
        int i5;
        float f6;
        ImageReceiver imageReceiver2;
        a4b a4bVar2;
        boolean z2;
        float f7;
        o3b o3bVar2;
        ImageReceiver imageReceiver3;
        a4b a4bVar3;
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
        k45 k45Var;
        float A3;
        o3b S1 = rd7.w1(yhf.w0).S1();
        boolean z7 = a4bVar.b;
        boolean z8 = a4bVar.E;
        RectF rectF3 = a4bVar.F;
        if (a4bVar.x != j2) {
            a4bVar.x = j2;
            a4bVar.g();
            z7 = false;
        }
        boolean z9 = S1.j.get(j2, 0) == 1;
        boolean z10 = lc2.b0(yhf.w0, j2) && !a4bVar.D;
        boolean z11 = a4bVar.r ? !S1.h.isEmpty() : z;
        if (a4bVar.d != null) {
            S1.D(a4bVar.c, j2);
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
            if (a4bVar.a) {
                r2 = 2;
            } else {
                r2 = S1.D(a4bVar.c, j2);
                if (r2 != 0) {
                    i2 = 1;
                }
            }
            i2 = 2;
        } else {
            r2 = r(S1, j2);
            i2 = r2;
        }
        int i6 = a4bVar.z;
        if (i6 != 0) {
            r2 = i6;
            i2 = r2;
        }
        int i7 = a4bVar.y;
        if (i7 != i2) {
            if (i7 == 3) {
                z7 = true;
            }
            if (i2 == 3) {
                a4bVar.q = r2;
                a4bVar.t = 0.0f;
            }
            if (z7) {
                a4bVar.A = i7;
                a4bVar.y = i2;
                a4bVar.B = 0.0f;
            } else {
                a4bVar.y = i2;
                a4bVar.B = 1.0f;
            }
        }
        u51 u51Var = a4bVar.H;
        float a2 = u51Var != null ? u51Var.a(0.08f) : 1.0f;
        if (a4bVar.C != z9 && z9) {
            a4bVar.K = 1.0f;
            a4bVar.L = false;
        }
        a4bVar.C = z9;
        if (a4bVar.y == 0 && a4bVar.B == 1.0f) {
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
        float f13 = S1.G(a4bVar.x) ? a4bVar.e : 0.0f;
        float f14 = a4bVar.B;
        if (f14 != 1.0f) {
            f14 = q33.f.getInterpolation(f14);
        }
        float f15 = f14;
        if (!z8 || a4bVar.v) {
            int i8 = a4bVar.A;
            int i9 = a4bVar.q;
            if (i8 == 3) {
                i8 = i9;
            }
            int M = i8 == 2 ? pm.M(3.0f) : i8 == 1 ? pm.M(4.0f) : 0;
            int i10 = a4bVar.y;
            int i11 = a4bVar.q;
            if (i10 == 3) {
                i10 = i11;
            }
            Y1 = pm.Y1(a4bVar.B, M, i10 == 2 ? pm.M(3.0f) : i10 == 1 ? pm.M(4.0f) : 0);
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
            o3bVar = S1;
            rectF = rectF4;
            f2 = Y1;
            i3 = save;
            f3 = f13;
            i4 = r2;
            i5 = 3;
            f5 = 0.08f;
            canvas2 = canvas;
            canvas2.saveLayerAlpha(rectF4.left - pm.M(15.0f), rectF4.top - pm.M(15.0f), rectF4.right + pm.M(15.0f), rectF4.bottom + pm.M(15.0f), jq7.d4, 31);
        } else {
            f2 = Y1;
            i3 = save;
            o3bVar = S1;
            f3 = f13;
            f4 = 1.0f;
            f5 = 0.08f;
            i4 = r2;
            canvas2 = canvas;
            rectF = rectF4;
            i5 = 3;
        }
        int i12 = a4bVar.A;
        k45[] k45VarArr = a;
        if ((i12 == 1 && a4bVar.B != f4) || a4bVar.y == 1) {
            if (i4 == 2) {
                o(imageReceiver);
                k45Var = b;
            } else if (i4 == i5) {
                q(imageReceiver);
                k45Var = c;
            } else {
                t(imageReceiver, z8);
                k45Var = k45VarArr[z8 ? 1 : 0];
            }
            boolean z12 = a4bVar.A == 1 && a4bVar.B != f4;
            float f16 = (!z8 || a4bVar.v) ? 0.0f : -pm.M(4.0f);
            if (z12) {
                A3 = (pm.M(5.0f) * f15) + f16;
                k45Var.c.setAlpha((int) ((f4 - f15) * a4bVar.u * 255.0f));
            } else {
                k45Var.c.setAlpha((int) (a4bVar.u * 255.0f * f15));
                A3 = vd4.A(f4, f15, pm.M(5.0f), f16);
            }
            float f17 = A3 + a4bVar.G;
            rectF.set(rectF3);
            rectF.inset(f17, f17);
            View view = imageReceiver.e;
            j(canvas2, a4bVar, k45Var.c, z10);
        }
        int i13 = a4bVar.A;
        Paint[] paintArr = k;
        if (i13 == 2) {
            f6 = 1.0f;
        } else {
            f6 = 1.0f;
        }
        if (a4bVar.y != 2) {
            imageReceiver2 = imageReceiver;
            a4bVar2 = a4bVar;
            z2 = z10;
            f7 = 2.7f;
            o3bVar2 = o3bVar;
            if ((a4bVar2.A == i5 || a4bVar2.B == 1.0f) && a4bVar2.y != i5) {
                imageReceiver3 = imageReceiver2;
                a4bVar3 = a4bVar2;
            } else {
                if (a4bVar2.q == 1) {
                    t(imageReceiver2, z8);
                    paint = k45VarArr[z8 ? 1 : 0].c;
                } else if (z8) {
                    d(a4bVar2.J, a4bVar2.o);
                    paint = paintArr[a4bVar2.o ? 1 : 0];
                } else {
                    c(a4bVar2.J);
                    paint = e;
                }
                paint.setAlpha((int) (f15 * 255.0f));
                if (a4bVar2.a) {
                    paint2 = t(imageReceiver2, z8);
                    paint2.setAlpha((int) (a4bVar2.u * 255.0f));
                    Paint o2 = o(imageReceiver2);
                    o2.setAlpha((int) (a4bVar2.u * 255.0f));
                    Paint q2 = q(imageReceiver2);
                    q2.setAlpha((int) (a4bVar2.u * 255.0f));
                    c(a4bVar2.J);
                    paint4 = o2;
                    paint3 = q2;
                } else {
                    paint2 = null;
                    paint3 = null;
                    paint4 = null;
                }
                if (a4bVar2.a) {
                    if (z8 && !a4bVar2.v) {
                        O = pm.O(3.5f);
                        f9 = -O;
                    }
                    f9 = 0.0f;
                } else {
                    if (z8 && !a4bVar2.v) {
                        O = pm.O(f7);
                        f9 = -O;
                    }
                    f9 = 0.0f;
                }
                if (a4bVar2.A != i5 || a4bVar2.B == 1.0f) {
                    paint.setAlpha((int) (a4bVar2.u * 255.0f * f15));
                    f10 = 1.0f;
                    A = vd4.A(1.0f, f15, pm.M(5.0f), f9);
                } else {
                    A = (pm.M(7.0f) * f15) + f9;
                    paint.setAlpha((int) ((1.0f - f15) * a4bVar2.u * 255.0f));
                    f10 = 1.0f;
                }
                float f18 = A + a4bVar2.G;
                rectF.set(rectF3);
                rectF.inset(f18, f18);
                boolean z13 = a4bVar2.a;
                if (z13 && a4bVar2.y == i5) {
                    float f19 = a4bVar2.t;
                    if (f19 != f10) {
                        float f20 = f19 + f5;
                        a4bVar2.t = f20;
                        if (f20 > f10) {
                            a4bVar2.t = f10;
                            f11 = f10;
                        } else {
                            f11 = f20;
                        }
                        float f21 = a4bVar2.e;
                        a4bVar2.e = f10 - f11;
                        m(canvas2, o3bVar2, imageReceiver2, a4bVar2, paint, paint2, paint3, paint4, z2);
                        imageReceiver3 = imageReceiver2;
                        a4bVar3 = a4bVar2;
                        a4bVar3.e = f21;
                        if (imageReceiver3.e != null) {
                            imageReceiver3.invalidate();
                            imageReceiver3.e.invalidate();
                        }
                        canvas2 = canvas;
                    }
                }
                a4bVar3 = a4bVar2;
                Paint paint9 = paint4;
                imageReceiver3 = imageReceiver2;
                if (z13) {
                    int D = o3bVar2.D(0, a4bVar3.x);
                    if (D == 2) {
                        paint2 = paint9;
                    } else if (D == i5) {
                        paint2 = paint3;
                    }
                    View view2 = imageReceiver3.e;
                    z5 = a4bVar3.L;
                    float f22 = a4bVar3.K;
                    if (z5) {
                        z4 = false;
                        float f23 = f22 - 0.016f;
                        a4bVar3.K = f23;
                        if (f23 < 0.0f) {
                            a4bVar3.K = 0.0f;
                            z3 = true;
                            a4bVar3.L = true;
                            a4bVar3.M += 1.152f;
                            view2.invalidate();
                            z6 = a4bVar3.L;
                            float f24 = a4bVar3.M;
                            float f25 = a4bVar3.K;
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
                                canvas.drawArc(rectF2, a4bVar3.M + f28, ((22.5f + f28) - 10.0f) - f28, false, paint2);
                            }
                            canvas2 = canvas;
                            imageReceiver3.g(canvas2);
                            a4bVar3.w = f3 > 0.5f ? z3 : z4;
                            if (f13 > 0.0f) {
                                float f29 = f2 + a4bVar3.G;
                                rectF2.set(rectF3);
                                rectF2.inset(f29, f29);
                                k(f3, 0.0f, canvas2, rectF2, imageReceiver3.U0);
                            }
                            f8 = a4bVar3.B;
                            if (f8 != 1.0f) {
                                float f30 = (pm.t / 250.0f) + f8;
                                a4bVar3.B = f30;
                                if (f30 > 1.0f) {
                                    a4bVar3.B = 1.0f;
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
                        a4bVar3.K = f31;
                        if (f31 >= 1.0f) {
                            a4bVar3.K = 1.0f;
                            z4 = false;
                            a4bVar3.L = false;
                        } else {
                            z4 = false;
                        }
                    }
                    z3 = true;
                    a4bVar3.M += 1.152f;
                    view2.invalidate();
                    z6 = a4bVar3.L;
                    float f242 = a4bVar3.M;
                    float f252 = a4bVar3.K;
                    if (z6) {
                    }
                    while (r9 < 16) {
                    }
                    canvas2 = canvas;
                    imageReceiver3.g(canvas2);
                    a4bVar3.w = f3 > 0.5f ? z3 : z4;
                    if (f13 > 0.0f) {
                    }
                    f8 = a4bVar3.B;
                    if (f8 != 1.0f) {
                    }
                    if (i3 != 0) {
                    }
                }
                paint2 = paint;
                View view22 = imageReceiver3.e;
                z5 = a4bVar3.L;
                float f222 = a4bVar3.K;
                if (z5) {
                }
                z3 = true;
                a4bVar3.M += 1.152f;
                view22.invalidate();
                z6 = a4bVar3.L;
                float f2422 = a4bVar3.M;
                float f2522 = a4bVar3.K;
                if (z6) {
                }
                while (r9 < 16) {
                }
                canvas2 = canvas;
                imageReceiver3.g(canvas2);
                a4bVar3.w = f3 > 0.5f ? z3 : z4;
                if (f13 > 0.0f) {
                }
                f8 = a4bVar3.B;
                if (f8 != 1.0f) {
                }
                if (i3 != 0) {
                }
            }
            rectF2 = rectF;
            z4 = false;
            z3 = true;
            imageReceiver3.g(canvas2);
            a4bVar3.w = f3 > 0.5f ? z3 : z4;
            if (f13 > 0.0f) {
            }
            f8 = a4bVar3.B;
            if (f8 != 1.0f) {
            }
            if (i3 != 0) {
            }
        }
        boolean z14 = i13 == 2 && a4bVar.B != f6;
        if (z8) {
            d(a4bVar.J, a4bVar.o);
            paint5 = paintArr[a4bVar.o ? 1 : 0];
        } else {
            c(a4bVar.J);
            paint5 = e;
        }
        Paint paint10 = paint5;
        if (a4bVar.a) {
            Paint t2 = t(imageReceiver, z8);
            t2.setAlpha((int) (a4bVar.u * 255.0f));
            paint6 = o(imageReceiver);
            paint6.setAlpha((int) (a4bVar.u * 255.0f));
            Paint q3 = q(imageReceiver);
            q3.setAlpha((int) (a4bVar.u * 255.0f));
            c(a4bVar.J);
            paint8 = q3;
            paint7 = t2;
        } else {
            paint6 = null;
            paint7 = null;
            paint8 = null;
        }
        if (a4bVar.a) {
            if (z8 && !a4bVar.v) {
                O2 = pm.O(3.5f);
                f12 = -O2;
            }
            f12 = 0.0f;
        } else {
            if (z8 && !a4bVar.v) {
                O2 = pm.O(2.7f);
                f12 = -O2;
            }
            f12 = 0.0f;
        }
        if (z14) {
            A2 = (pm.M(5.0f) * f15) + f12;
            paint10.setAlpha((int) (a4bVar.u * 255.0f * (1.0f - f15)));
            f7 = 2.7f;
        } else {
            paint10.setAlpha((int) (a4bVar.u * 255.0f * f15));
            f7 = 2.7f;
            A2 = vd4.A(1.0f, f15, pm.M(5.0f), f12);
        }
        float f32 = A2 + a4bVar.G;
        rectF.set(rectF3);
        rectF.inset(f32, f32);
        imageReceiver2 = imageReceiver;
        if (a4bVar.a) {
            o3bVar2 = o3bVar;
            Paint paint11 = paint6;
            a4bVar2 = a4bVar;
            z2 = z10;
            m(canvas2, o3bVar2, imageReceiver2, a4bVar2, paint10, paint7, paint8, paint11, z2);
        } else {
            a4bVar2 = a4bVar;
            z2 = z10;
            o3bVar2 = o3bVar;
            View view3 = imageReceiver2.e;
            j(canvas2, a4bVar2, paint10, z2);
        }
        if (a4bVar2.A == i5) {
        }
        imageReceiver3 = imageReceiver2;
        a4bVar3 = a4bVar2;
        rectF2 = rectF;
        z4 = false;
        z3 = true;
        imageReceiver3.g(canvas2);
        a4bVar3.w = f3 > 0.5f ? z3 : z4;
        if (f13 > 0.0f) {
        }
        f8 = a4bVar3.B;
        if (f8 != 1.0f) {
        }
        if (i3 != 0) {
        }
    }

    public static void j(Canvas canvas, a4b a4bVar, Paint paint, boolean z) {
        RectF rectF = n;
        if (z) {
            RectF rectF2 = p;
            rectF2.set(rectF);
            rectF2.inset(pm.M(0.5f), pm.M(0.5f));
            canvas.drawRoundRect(rectF2, pm.M(18.0f), pm.M(18.0f), paint);
            return;
        }
        float f2 = a4bVar.f;
        if (f2 == 0.0f) {
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, paint);
        } else {
            canvas.drawArc(rectF, (f2 / 2.0f) + 360.0f, 360.0f - f2, false, paint);
        }
    }

    public static void k(float f2, float f3, Canvas canvas, RectF rectF, boolean z) {
        Canvas canvas2;
        if (i == null) {
            i = new tre(md6.M0(2131748461, null), 9.66f, pm.o());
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
        h.setColor(eve.q1(f2, eve.v0(null, eve.Xk, false)));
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
            tre treVar = i;
            RectF rectF5 = f;
            canvas2 = canvas;
            treVar.c(rectF5.left + Y1, rectF5.centerY(), f2, -1, canvas2);
        } else {
            canvas2 = canvas;
        }
        canvas2.restore();
    }

    public static void l(Canvas canvas, RectF rectF, Paint paint, float f2, float f3, a4b a4bVar, boolean z) {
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
        if (!a4bVar.k) {
            if (a4bVar.l) {
                float f6 = a4bVar.f;
                g(canvas, rectF, paint, f2, f3, ((-f6) / 2.0f) + 180.0f, (f6 / 2.0f) + 180.0f);
                return;
            } else if (f2 < 90.0f) {
                g(canvas, rectF, paint, f2, f3, a4bVar.g, a4bVar.h);
                return;
            } else {
                g(canvas, rectF, paint, f2, f3, -a4bVar.i, a4bVar.j);
                return;
            }
        }
        boolean z2 = a4bVar.m;
        if (!z2 && !a4bVar.l) {
            float f7 = a4bVar.f;
            if (f2 < 90.0f) {
                g(canvas, rectF, paint, f2, f3, (-f7) / 2.0f, f7 / 2.0f);
                return;
            } else {
                g(canvas, rectF, paint, f2, f3, ((-f7) / 2.0f) + 180.0f, (f7 / 2.0f) + 180.0f);
                return;
            }
        }
        if (a4bVar.l) {
            float f8 = a4bVar.f;
            g(canvas, rectF, paint, f2, f3, ((-f8) / 2.0f) + 180.0f, (f8 / 2.0f) + 180.0f);
        } else if (!z2) {
            canvas.drawArc(rectF, f2, f3 - f2, false, paint);
        } else {
            float f9 = a4bVar.f;
            g(canvas, rectF, paint, f2, f3, (-f9) / 2.0f, f9 / 2.0f);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x01dc, code lost:
    
        if (r13.stories.get(r3).close_friends != false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x019c, code lost:
    
        if (r4 == 1) goto L105;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m(Canvas canvas, o3b o3bVar, ImageReceiver imageReceiver, a4b a4bVar, Paint paint, Paint paint2, Paint paint3, Paint paint4, boolean z) {
        Paint paint5;
        RectF rectF;
        int max;
        Paint paint6;
        a4b a4bVar2 = a4bVar;
        ave aveVar = a4bVar2.J;
        boolean z2 = a4bVar2.E;
        c(aveVar);
        d(a4bVar2.J, a4bVar2.o);
        long j2 = a4bVar2.s;
        int i2 = 0;
        int D = j2 != 0 ? o3bVar.D(0, j2) : o3bVar.D(0, a4bVar2.x);
        int i3 = 2;
        a4bVar2.n = D == 0 ? (byte) 2 : (byte) 1;
        nmc x = o3bVar.x(a4bVar2.x);
        ArrayList arrayList = o3bVar.h;
        if (x == null) {
            x = o3bVar.y(a4bVar2.x);
        }
        nmc nmcVar = x;
        int size = a4bVar2.r ? arrayList.size() : (nmcVar == null || nmcVar.stories.size() == 1) ? 1 : nmcVar.stories.size();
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
            paint5 = z2 ? paintArr[a4bVar2.o ? 1 : 0] : e;
        }
        Paint paint7 = paint5;
        RectF rectF2 = n;
        if (size <= 1) {
            long j3 = a4bVar2.x;
            nmc nmcVar2 = (nmc) o3bVar.i.f(j3);
            if (nmcVar2 == null) {
                nmcVar2 = o3bVar.y(j3);
            }
            if (nmcVar2 != null) {
                if (j3 != yhf.h(o3bVar.a).e() || Utilities.y((Collection) o3bVar.b.f(j3))) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= nmcVar2.stories.size()) {
                            break;
                        }
                        i0d i0dVar = nmcVar2.stories.get(i4);
                        if (i0dVar != null) {
                            if (kdi.a(i0dVar) instanceof hfc) {
                                i2 = 2;
                                break;
                            } else if (i0dVar.id > nmcVar2.max_read_id) {
                                break;
                            }
                        }
                        i4++;
                    }
                }
                i2 = 1;
            }
            Paint paint8 = i2 == 2 ? paint3 : paint7 == b.c ? paint4 : i2 == 1 ? paint2 : paint;
            l(canvas, rectF2, paint8, -90.0f, 90.0f, a4bVar2, z);
            l(canvas, rectF2, paint8, 90.0f, 270.0f, a4bVar, z);
            float f2 = a4bVar.e;
            if (f2 == 1.0f || paint8 == paint7) {
                return;
            }
            paint7.setAlpha((int) ((1.0f - f2) * 255.0f));
            l(canvas, rectF2, paint7, -90.0f, 90.0f, a4bVar, z);
            l(canvas, rectF2, paint7, 90.0f, 270.0f, a4bVar, z);
            paint7.setAlpha(jq7.d4);
            return;
        }
        Paint paint9 = paint7;
        float f3 = 360.0f / size;
        float f4 = (size > 20 ? 3 : 5) * a4bVar2.e;
        if (f4 > f3) {
            f4 = 0.0f;
        }
        float f5 = f4;
        if (a4bVar2.r) {
            rectF = rectF2;
            max = 0;
        } else {
            rectF = rectF2;
            max = Math.max(nmcVar.max_read_id, o3bVar.f.get(a4bVar2.x, 0));
        }
        int i5 = 0;
        while (i5 < size) {
            Paint paint10 = z2 ? paintArr[a4bVar2.o ? 1 : 0] : e;
            if (a4bVar2.r) {
                int D2 = o3bVar.D(i2, pth.n(((nmc) arrayList.get((size - 1) - i5)).peer));
                if (D2 != i3) {
                    if (D2 != 3) {
                    }
                    paint10 = paint3;
                }
                paint10 = paint4;
            } else {
                if (i5 < nmcVar.stories.size()) {
                    if (nmcVar.stories.get(i5).justUploaded || nmcVar.stories.get(i5).id > max) {
                        if (!(kdi.a(nmcVar.stories.get(i5)) instanceof hfc)) {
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
            l(canvas, rectF3, paint12, f8, f9, a4bVar, z);
            RectF rectF4 = rectF3;
            if (a4bVar.e == 1.0f || paint12 == paint11) {
                paint6 = paint11;
            } else {
                paint11.getStrokeWidth();
                paint11.setAlpha((int) ((1.0f - a4bVar.e) * 255.0f));
                l(canvas, rectF4, paint11, f8, f9, a4bVar, z);
                rectF4 = rectF4;
                paint6 = paint11;
                paint6.setAlpha(jq7.d4);
            }
            i5 = i7 + 1;
            a4bVar2 = a4bVar;
            rectF = rectF4;
            paint9 = paint6;
            max = i6;
            i2 = 0;
            i3 = 2;
        }
    }

    public static qw0 n(nmc nmcVar, Runnable runnable) {
        i0d i0dVar;
        ArrayList<qnc> arrayList;
        ArrayList<qnc> arrayList2;
        if (nmcVar == null || nmcVar.stories.isEmpty() || pth.n(nmcVar.peer) == yhf.h(yhf.w0).n) {
            runnable.run();
            return null;
        }
        o3b o3bVar = rd7.w1(yhf.w0).j0;
        int i2 = o3bVar.f.get(pth.n(nmcVar.peer));
        int i3 = 0;
        while (true) {
            if (i3 >= nmcVar.stories.size()) {
                i0dVar = null;
                break;
            }
            if (nmcVar.stories.get(i3).id > i2) {
                i0dVar = nmcVar.stories.get(i3);
                break;
            }
            i3++;
        }
        if (i0dVar == null) {
            i0dVar = nmcVar.stories.get(0);
        }
        i0d i0dVar2 = i0dVar;
        if (kdi.a(i0dVar2) == null || kdi.a(i0dVar2).document == null) {
            TLRPC.Photo photo = kdi.a(i0dVar2) != null ? kdi.a(i0dVar2).photo : null;
            if (photo == null || (arrayList = photo.sizes) == null) {
                runnable.run();
                return null;
            }
            qnc y = sc4.y(arrayList, ConnectionsManager.DEFAULT_DATACENTER_ID, false, null, false);
            sc4.I(yhf.w0);
            File M = sc4.M(y, "", false, true);
            if (M != null && M.exists()) {
                runnable.run();
                return null;
            }
        } else {
            sc4.I(yhf.w0);
            File M2 = sc4.M(kdi.a(i0dVar2).document, "", false, true);
            if (M2 != null && M2.exists()) {
                runnable.run();
                return null;
            }
            sc4.I(yhf.w0);
            File M3 = sc4.M(kdi.a(i0dVar2).document, "", true, true);
            if (M3 != null) {
                try {
                    int lastIndexOf = M3.getName().lastIndexOf(".");
                    if (lastIndexOf > 0) {
                        File file = new File(M3.getParentFile(), M3.getName().substring(0, lastIndexOf) + ".temp");
                        if (file.exists() && file.length() > 0) {
                            runnable.run();
                            return null;
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
        long n2 = pth.n(nmcVar.peer);
        qw0 qw0Var = new qw0();
        qw0Var.b = false;
        qw0Var.a = n2;
        qw0Var.c = o3bVar;
        qw0Var.d = new l3b(qw0Var, runnable, (byte) 9);
        Runnable[] runnableArr = {r2};
        l3b l3bVar = new l3b(runnableArr, qw0Var, (byte) 10);
        pm.i3(l3bVar, 3000L);
        o0b o0bVar = new o0b(runnableArr, qw0Var);
        qw0Var.e = o0bVar;
        o0bVar.C1 = true;
        o0bVar.H();
        String s2 = s();
        if (kdi.a(i0dVar2) == null || kdi.a(i0dVar2).document == null) {
            TLRPC.Photo photo2 = kdi.a(i0dVar2) != null ? kdi.a(i0dVar2).photo : null;
            if (photo2 == null || (arrayList2 = photo2.sizes) == null) {
                ((l3b) qw0Var.d).run();
                return null;
            }
            ((o0b) qw0Var.e).W(null, null, vo5.h(sc4.y(arrayList2, ConnectionsManager.DEFAULT_DATACENTER_ID, false, null, false), photo2), s2, null, null, null, 0L, null, i0dVar2, 0);
        } else {
            ((o0b) qw0Var.e).X(vo5.b(kdi.a(i0dVar2).document), s2.concat("_pframe"), null, null, null, 0L, null, i0dVar2, 0);
        }
        return qw0Var;
    }

    public static Paint o(ImageReceiver imageReceiver) {
        if (b == null) {
            k45 k45Var = new k45();
            b = k45Var;
            k45Var.a = true;
            k45Var.b = true;
            k45Var.d(eve.v0(null, eve.Uk, false), eve.v0(null, eve.Vk, false), 0, 0);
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
        Bitmap createBitmap = Bitmap.createBitmap(360, jq7.J2, Bitmap.Config.ARGB_8888);
        createBitmap.eraseColor(-7829368);
        Canvas canvas = new Canvas(createBitmap);
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(15.0f);
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setColor(im2.p(-16777216, 100));
        canvas.drawText("expired", 180.0f, 86.0f, textPaint);
        canvas.drawText("story", 180.0f, 106.0f, textPaint);
        BitmapDrawable bitmapDrawable2 = new BitmapDrawable(createBitmap);
        m = bitmapDrawable2;
        return bitmapDrawable2;
    }

    public static Paint q(ImageReceiver imageReceiver) {
        if (c == null) {
            k45 k45Var = new k45();
            c = k45Var;
            k45Var.a = true;
            k45Var.b = true;
            k45Var.d(eve.v0(null, eve.Wk, false), eve.v0(null, eve.Xk, false), 0, 0);
            c.c.setStrokeWidth(pm.O(2.0f));
            c.c.setStyle(Paint.Style.STROKE);
            c.c.setStrokeCap(Paint.Cap.ROUND);
        }
        c.b(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), imageReceiver.w());
        return c.c;
    }

    public static int r(o3b o3bVar, long j2) {
        pqc pqcVar;
        pqc pqcVar2;
        if (j2 == 0) {
            return 0;
        }
        int i2 = yhf.w0;
        if (j2 <= 0) {
            jlb O0 = rd7.w1(i2).O0(Long.valueOf(-j2));
            if (O0 == null || (pqcVar = O0.stories_max_id) == null || pqcVar.max_id <= 0 || O0.stories_unavailable) {
                return 0;
            }
            int i3 = o3bVar.f.get(j2, 0);
            pqc pqcVar3 = O0.stories_max_id;
            if (pqcVar3.live) {
                return 3;
            }
            return pqcVar3.max_id > i3 ? 1 : 2;
        }
        w8d b2 = rd7.w1(i2).b2(Long.valueOf(j2));
        if (j2 == yhf.h(yhf.w0).n || b2 == null || (pqcVar2 = b2.stories_max_id) == null || pqcVar2.max_id <= 0 || b2.stories_unavailable) {
            return 0;
        }
        int i4 = o3bVar.f.get(j2, 0);
        pqc pqcVar4 = b2.stories_max_id;
        if (pqcVar4.live) {
            return 3;
        }
        return pqcVar4.max_id > i4 ? 1 : 2;
    }

    public static String s() {
        int max = (int) (Math.max(pm.f1().x, pm.f1().y) / pm.p);
        return vd4.p(max, max, "_");
    }

    public static Paint t(ImageReceiver imageReceiver, boolean z) {
        k45[] k45VarArr = a;
        if (k45VarArr[z ? 1 : 0] == null) {
            k45 k45Var = new k45();
            k45VarArr[z ? 1 : 0] = k45Var;
            k45Var.a = true;
            k45Var.b = true;
            if (z) {
                k45Var.d(eve.v0(null, eve.Sk, false), eve.v0(null, eve.Tk, false), 0, 0);
            } else {
                k45Var.d(eve.v0(null, eve.Qk, false), eve.v0(null, eve.Rk, false), 0, 0);
            }
            k45VarArr[z ? 1 : 0].c.setStrokeWidth(pm.O(2.0f));
            k45VarArr[z ? 1 : 0].c.setStyle(Paint.Style.STROKE);
            k45VarArr[z ? 1 : 0].c.setStrokeCap(Paint.Cap.ROUND);
        }
        k45VarArr[z ? 1 : 0].b(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), imageReceiver.w());
        return k45VarArr[z ? 1 : 0].c;
    }

    public static CharSequence u(TextView textView, boolean z) {
        String M0 = z ? md6.M0(2131744051, null) : md6.M0(2131743151, null);
        if (M0.indexOf("…") <= 0) {
            return M0;
        }
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(M0);
        phf phfVar = new phf();
        valueOf.setSpan(phfVar, valueOf.length() - 1, valueOf.length(), 0);
        phfVar.a = textView;
        phfVar.n = false;
        return valueOf;
    }

    public static boolean v(i0d i0dVar) {
        return i0dVar != null && ConnectionsManager.getInstance(yhf.w0).getCurrentTime() > i0dVar.expire_date + 86400;
    }

    public static boolean w(int i2, i0d i0dVar) {
        return ConnectionsManager.getInstance(i2).getCurrentTime() > i0dVar.expire_date;
    }

    public static void x(ImageReceiver imageReceiver, i0d i0dVar) {
        ArrayList<qnc> arrayList;
        if (i0dVar == null) {
            return;
        }
        if (kdi.a(i0dVar) != null && kdi.a(i0dVar).document != null) {
            imageReceiver.X(vo5.c(sc4.y(kdi.a(i0dVar).document.thumbs, ConnectionsManager.DEFAULT_DATACENTER_ID, false, null, false), kdi.a(i0dVar).document), "320_320", null, null, uo5.i(kdi.a(i0dVar).document.thumbs), 0L, null, i0dVar, 0);
            imageReceiver.a(new y9b(i0dVar));
            return;
        }
        TLRPC.Photo photo = kdi.a(i0dVar) != null ? kdi.a(i0dVar).photo : null;
        if (kdi.a(i0dVar) instanceof ffc) {
            Bitmap createBitmap = Bitmap.createBitmap(10, 10, Bitmap.Config.ARGB_8888);
            createBitmap.eraseColor(im2.f(0.2f, -16777216, -1));
            imageReceiver.d0(createBitmap);
            imageReceiver.a(new y9b(i0dVar));
            return;
        }
        if (photo == null || (arrayList = photo.sizes) == null) {
            imageReceiver.f();
        } else {
            imageReceiver.W(null, null, vo5.h(sc4.y(arrayList, ConnectionsManager.DEFAULT_DATACENTER_ID, false, null, false), photo), "320_320", null, null, uo5.i(photo.sizes), 0L, null, i0dVar, 0);
            imageReceiver.a(new y9b(i0dVar));
        }
    }

    public static void y(ImageReceiver imageReceiver, i0d i0dVar) {
        ArrayList<qnc> arrayList;
        if (i0dVar == null) {
            return;
        }
        if (kdi.a(i0dVar).document != null) {
            imageReceiver.X(vo5.c(sc4.y(kdi.a(i0dVar).document.thumbs, 1000, false, null, false), kdi.a(i0dVar).document), "100_100", null, null, uo5.i(kdi.a(i0dVar).document.thumbs), 0L, null, i0dVar, 0);
            return;
        }
        TLRPC.Photo photo = kdi.a(i0dVar) != null ? kdi.a(i0dVar).photo : null;
        if (photo == null || (arrayList = photo.sizes) == null) {
            imageReceiver.f();
        } else {
            imageReceiver.W(null, null, vo5.h(sc4.y(arrayList, 1000, false, null, false), photo), "100_100", null, null, uo5.i(photo.sizes), 0L, null, i0dVar, 0);
        }
    }
}
