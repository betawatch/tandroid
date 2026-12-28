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
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public abstract class teb {
    public static a95 b;
    public static a95 c;
    public static a95 d;
    public static Paint e;
    public static RectF f;
    public static Paint g;
    public static Paint h;
    public static qfe i;
    public static int j;
    public static BitmapDrawable m;
    public static final a95[] a = new a95[2];
    public static final Paint[] k = new Paint[2];
    public static final int[] l = new int[2];
    public static final RectF n = new RectF();
    public static final bx o = new bx((byte) 10);
    public static final RectF p = new RectF();
    private static final Path q = new Path();
    public static final Matrix r = new Matrix();
    public static final PathMeasure s = new PathMeasure();
    private static final Path t = new Path();

    public static void a(hua huaVar) {
        String M0 = ki6.M0(2131743249, null);
        if (M0.indexOf("…") <= 0) {
            huaVar.l(M0, false);
            return;
        }
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(M0);
        u5f u5fVar = new u5f();
        valueOf.setSpan(u5fVar, valueOf.length() - 1, valueOf.length(), 0);
        u5fVar.a = huaVar;
        u5fVar.n = true;
        huaVar.l(valueOf, false);
    }

    public static void b(TL_stories.StoryItem storyItem, qzc qzcVar) {
        if (qzcVar == null || storyItem.dialogId != b6f.h(b6f.w0).n || v(storyItem)) {
            return;
        }
        dsc dscVar = storyItem.views;
        if (dscVar == null) {
            dscVar = new esc();
            storyItem.views = dscVar;
        }
        if (dscVar.views_count == 0) {
            dscVar.views_count = 1;
            dscVar.recent_viewers.add(Long.valueOf(qzcVar.id));
        }
    }

    public static void c(wie wieVar) {
        if (e == null) {
            Paint paint = new Paint(1);
            e = paint;
            paint.setStyle(Paint.Style.STROKE);
            e.setStrokeWidth(nm.O(1.3f));
            e.setStrokeCap(Paint.Cap.ROUND);
        }
        int u0 = aje.u0(aje.X5, wieVar);
        if (j != u0) {
            j = u0;
            float B = nm.B(u0);
            if (B >= 0.721f) {
                e.setColor(ro2.f(0.2f, u0, -16777216));
                return;
            }
            Paint paint2 = e;
            if (B < 0.25f) {
                paint2.setColor(ro2.f(0.2f, u0, -1));
            } else {
                paint2.setColor(ro2.f(0.44f, u0, -1));
            }
        }
    }

    public static void d(wie wieVar, boolean z) {
        Paint[] paintArr = k;
        if (paintArr[z ? 1 : 0] == null) {
            Paint paint = new Paint(1);
            paintArr[z ? 1 : 0] = paint;
            paint.setStyle(Paint.Style.STROKE);
            paintArr[z ? 1 : 0].setStrokeWidth(nm.O(1.3f));
            paintArr[z ? 1 : 0].setStrokeCap(Paint.Cap.ROUND);
        }
        int u0 = aje.u0(!z ? aje.m8 : aje.G8, wieVar);
        int[] iArr = l;
        if (iArr[z ? 1 : 0] != u0) {
            iArr[z ? 1 : 0] = u0;
            float B = nm.B(u0);
            if (B >= 0.721f) {
                paintArr[z ? 1 : 0].setColor(ro2.f(0.2f, u0, -16777216));
            } else if (B < 0.25f) {
                paintArr[z ? 1 : 0].setColor(ro2.f(0.2f, u0, -1));
            } else {
                paintArr[z ? 1 : 0].setColor(ro2.f(0.44f, u0, -1));
            }
        }
    }

    public static SpannableStringBuilder e(Object[] objArr, int i2, boolean z) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").append((CharSequence) ki6.a0(null, null, i2, objArr));
        so2 so2Var = new so2(R.drawable.msg_mini_bomb, 0);
        if (z) {
            so2Var.L = 0.8f;
            so2Var.M = 0.8f;
        } else {
            so2Var.n = -1;
        }
        spannableStringBuilder.setSpan(so2Var, 0, 1, 0);
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder f() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").append((CharSequence) ki6.M0(2131744188, null));
        spannableStringBuilder.setSpan(new so2(R.drawable.msg_mini_replystory2, 0), 0, 1, 0);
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

    public static void h(long j2, Canvas canvas, ImageReceiver imageReceiver, qeb qebVar) {
        i(j2, canvas, imageReceiver, b6f.h(b6f.w0).e() != j2 && gj7.w1(b6f.w0).S1().J(j2), qebVar);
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
    public static void i(long j2, Canvas canvas, ImageReceiver imageReceiver, boolean z, qeb qebVar) {
        int r2;
        int i2;
        float Y1;
        float f2;
        int i3;
        deb debVar;
        float f3;
        float f4;
        float f5;
        int i4;
        Canvas canvas2;
        RectF rectF;
        int i5;
        float f6;
        ImageReceiver imageReceiver2;
        qeb qebVar2;
        boolean z2;
        float f7;
        deb debVar2;
        ImageReceiver imageReceiver3;
        qeb qebVar3;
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
        float z5;
        boolean z6;
        boolean z7;
        ?? r9;
        float f11;
        Paint paint5;
        Paint paint6;
        Paint paint7;
        Paint paint8;
        float O2;
        float f12;
        float z8;
        a95 a95Var;
        float z9;
        deb S1 = gj7.w1(b6f.w0).S1();
        boolean z10 = qebVar.b;
        boolean z11 = qebVar.E;
        RectF rectF3 = qebVar.F;
        if (qebVar.x != j2) {
            qebVar.x = j2;
            qebVar.g();
            z10 = false;
        }
        boolean z12 = S1.j.get(j2, 0) == 1;
        boolean z13 = pe2.b0(b6f.w0, j2) && !qebVar.D;
        boolean z14 = qebVar.r ? !S1.h.isEmpty() : z;
        if (qebVar.d != null) {
            S1.D(qebVar.c, j2);
            z12 = false;
        }
        if (z12) {
            if (S1.J(j2)) {
                i2 = 3;
                z10 = false;
                r2 = 2;
            } else {
                r2 = r(S1, j2);
                i2 = 3;
                z10 = false;
            }
        } else if (z14) {
            if (qebVar.a) {
                r2 = 2;
            } else {
                r2 = S1.D(qebVar.c, j2);
                if (r2 != 0) {
                    i2 = 1;
                }
            }
            i2 = 2;
        } else {
            r2 = r(S1, j2);
            i2 = r2;
        }
        int i6 = qebVar.z;
        if (i6 != 0) {
            r2 = i6;
            i2 = r2;
        }
        int i7 = qebVar.y;
        if (i7 != i2) {
            if (i7 == 3) {
                z10 = true;
            }
            if (i2 == 3) {
                qebVar.q = r2;
                qebVar.t = 0.0f;
            }
            if (z10) {
                qebVar.A = i7;
                qebVar.y = i2;
                qebVar.B = 0.0f;
            } else {
                qebVar.y = i2;
                qebVar.B = 1.0f;
            }
        }
        l61 l61Var = qebVar.H;
        float a2 = l61Var != null ? l61Var.a(0.08f) : 1.0f;
        if (qebVar.C != z12 && z12) {
            qebVar.K = 1.0f;
            qebVar.L = false;
        }
        qebVar.C = z12;
        if (qebVar.y == 0 && qebVar.B == 1.0f) {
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
        float f13 = S1.G(qebVar.x) ? qebVar.e : 0.0f;
        float f14 = qebVar.B;
        if (f14 != 1.0f) {
            f14 = h63.f.getInterpolation(f14);
        }
        float f15 = f14;
        if (!z11 || qebVar.v) {
            int i8 = qebVar.A;
            int i9 = qebVar.q;
            if (i8 == 3) {
                i8 = i9;
            }
            int M = i8 == 2 ? nm.M(3.0f) : i8 == 1 ? nm.M(4.0f) : 0;
            int i10 = qebVar.y;
            int i11 = qebVar.q;
            if (i10 == 3) {
                i10 = i11;
            }
            Y1 = nm.Y1(qebVar.B, M, i10 == 2 ? nm.M(3.0f) : i10 == 1 ? nm.M(4.0f) : 0);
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
            debVar = S1;
            rectF = rectF4;
            f2 = Y1;
            i3 = save;
            f3 = f13;
            i4 = r2;
            i5 = 3;
            f5 = 0.08f;
            canvas2 = canvas;
            canvas2.saveLayerAlpha(rectF4.left - nm.M(15.0f), rectF4.top - nm.M(15.0f), rectF4.right + nm.M(15.0f), rectF4.bottom + nm.M(15.0f), yv7.d4, 31);
        } else {
            f2 = Y1;
            i3 = save;
            debVar = S1;
            f3 = f13;
            f4 = 1.0f;
            f5 = 0.08f;
            i4 = r2;
            canvas2 = canvas;
            rectF = rectF4;
            i5 = 3;
        }
        int i12 = qebVar.A;
        a95[] a95VarArr = a;
        if ((i12 == 1 && qebVar.B != f4) || qebVar.y == 1) {
            if (i4 == 2) {
                o(imageReceiver);
                a95Var = b;
            } else if (i4 == i5) {
                q(imageReceiver);
                a95Var = c;
            } else {
                t(imageReceiver, z11);
                a95Var = a95VarArr[z11 ? 1 : 0];
            }
            boolean z15 = qebVar.A == 1 && qebVar.B != f4;
            float f16 = (!z11 || qebVar.v) ? 0.0f : -nm.M(4.0f);
            if (z15) {
                z9 = (nm.M(5.0f) * f15) + f16;
                a95Var.c.setAlpha((int) ((f4 - f15) * qebVar.u * 255.0f));
            } else {
                a95Var.c.setAlpha((int) (qebVar.u * 255.0f * f15));
                z9 = rh4.z(f4, f15, nm.M(5.0f), f16);
            }
            float f17 = z9 + qebVar.G;
            rectF.set(rectF3);
            rectF.inset(f17, f17);
            View view = imageReceiver.e;
            j(canvas2, qebVar, a95Var.c, z13);
        }
        int i13 = qebVar.A;
        Paint[] paintArr = k;
        if (i13 == 2) {
            f6 = 1.0f;
        } else {
            f6 = 1.0f;
        }
        if (qebVar.y != 2) {
            imageReceiver2 = imageReceiver;
            qebVar2 = qebVar;
            z2 = z13;
            f7 = 2.7f;
            debVar2 = debVar;
            if ((qebVar2.A == i5 || qebVar2.B == 1.0f) && qebVar2.y != i5) {
                imageReceiver3 = imageReceiver2;
                qebVar3 = qebVar2;
            } else {
                if (qebVar2.q == 1) {
                    t(imageReceiver2, z11);
                    paint = a95VarArr[z11 ? 1 : 0].c;
                } else if (z11) {
                    d(qebVar2.J, qebVar2.o);
                    paint = paintArr[qebVar2.o ? 1 : 0];
                } else {
                    c(qebVar2.J);
                    paint = e;
                }
                paint.setAlpha((int) (f15 * 255.0f));
                if (qebVar2.a) {
                    paint2 = t(imageReceiver2, z11);
                    paint2.setAlpha((int) (qebVar2.u * 255.0f));
                    Paint o2 = o(imageReceiver2);
                    o2.setAlpha((int) (qebVar2.u * 255.0f));
                    Paint q2 = q(imageReceiver2);
                    q2.setAlpha((int) (qebVar2.u * 255.0f));
                    c(qebVar2.J);
                    paint4 = o2;
                    paint3 = q2;
                } else {
                    paint2 = null;
                    paint3 = null;
                    paint4 = null;
                }
                if (qebVar2.a) {
                    if (z11 && !qebVar2.v) {
                        O = nm.O(3.5f);
                        f9 = -O;
                    }
                    f9 = 0.0f;
                } else {
                    if (z11 && !qebVar2.v) {
                        O = nm.O(f7);
                        f9 = -O;
                    }
                    f9 = 0.0f;
                }
                if (qebVar2.A != i5 || qebVar2.B == 1.0f) {
                    paint.setAlpha((int) (qebVar2.u * 255.0f * f15));
                    f10 = 1.0f;
                    z5 = rh4.z(1.0f, f15, nm.M(5.0f), f9);
                } else {
                    z5 = (nm.M(7.0f) * f15) + f9;
                    paint.setAlpha((int) ((1.0f - f15) * qebVar2.u * 255.0f));
                    f10 = 1.0f;
                }
                float f18 = z5 + qebVar2.G;
                rectF.set(rectF3);
                rectF.inset(f18, f18);
                boolean z16 = qebVar2.a;
                if (z16 && qebVar2.y == i5) {
                    float f19 = qebVar2.t;
                    if (f19 != f10) {
                        float f20 = f19 + f5;
                        qebVar2.t = f20;
                        if (f20 > f10) {
                            qebVar2.t = f10;
                            f11 = f10;
                        } else {
                            f11 = f20;
                        }
                        float f21 = qebVar2.e;
                        qebVar2.e = f10 - f11;
                        m(canvas2, debVar2, imageReceiver2, qebVar2, paint, paint2, paint3, paint4, z2);
                        imageReceiver3 = imageReceiver2;
                        qebVar3 = qebVar2;
                        qebVar3.e = f21;
                        if (imageReceiver3.e != null) {
                            imageReceiver3.invalidate();
                            imageReceiver3.e.invalidate();
                        }
                        canvas2 = canvas;
                    }
                }
                qebVar3 = qebVar2;
                Paint paint9 = paint4;
                imageReceiver3 = imageReceiver2;
                if (z16) {
                    int D = debVar2.D(0, qebVar3.x);
                    if (D == 2) {
                        paint2 = paint9;
                    } else if (D == i5) {
                        paint2 = paint3;
                    }
                    View view2 = imageReceiver3.e;
                    z6 = qebVar3.L;
                    float f22 = qebVar3.K;
                    if (z6) {
                        z4 = false;
                        float f23 = f22 - 0.016f;
                        qebVar3.K = f23;
                        if (f23 < 0.0f) {
                            qebVar3.K = 0.0f;
                            z3 = true;
                            qebVar3.L = true;
                            qebVar3.M += 1.152f;
                            view2.invalidate();
                            z7 = qebVar3.L;
                            float f24 = qebVar3.M;
                            float f25 = qebVar3.K;
                            if (z7) {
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
                                canvas.drawArc(rectF2, qebVar3.M + f28, ((22.5f + f28) - 10.0f) - f28, false, paint2);
                            }
                            canvas2 = canvas;
                            imageReceiver3.g(canvas2);
                            qebVar3.w = f3 > 0.5f ? z3 : z4;
                            if (f13 > 0.0f) {
                                float f29 = f2 + qebVar3.G;
                                rectF2.set(rectF3);
                                rectF2.inset(f29, f29);
                                k(f3, 0.0f, canvas2, rectF2, imageReceiver3.U0);
                            }
                            f8 = qebVar3.B;
                            if (f8 != 1.0f) {
                                float f30 = (nm.t / 250.0f) + f8;
                                qebVar3.B = f30;
                                if (f30 > 1.0f) {
                                    qebVar3.B = 1.0f;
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
                        qebVar3.K = f31;
                        if (f31 >= 1.0f) {
                            qebVar3.K = 1.0f;
                            z4 = false;
                            qebVar3.L = false;
                        } else {
                            z4 = false;
                        }
                    }
                    z3 = true;
                    qebVar3.M += 1.152f;
                    view2.invalidate();
                    z7 = qebVar3.L;
                    float f242 = qebVar3.M;
                    float f252 = qebVar3.K;
                    if (z7) {
                    }
                    while (r9 < 16) {
                    }
                    canvas2 = canvas;
                    imageReceiver3.g(canvas2);
                    qebVar3.w = f3 > 0.5f ? z3 : z4;
                    if (f13 > 0.0f) {
                    }
                    f8 = qebVar3.B;
                    if (f8 != 1.0f) {
                    }
                    if (i3 != 0) {
                    }
                }
                paint2 = paint;
                View view22 = imageReceiver3.e;
                z6 = qebVar3.L;
                float f222 = qebVar3.K;
                if (z6) {
                }
                z3 = true;
                qebVar3.M += 1.152f;
                view22.invalidate();
                z7 = qebVar3.L;
                float f2422 = qebVar3.M;
                float f2522 = qebVar3.K;
                if (z7) {
                }
                while (r9 < 16) {
                }
                canvas2 = canvas;
                imageReceiver3.g(canvas2);
                qebVar3.w = f3 > 0.5f ? z3 : z4;
                if (f13 > 0.0f) {
                }
                f8 = qebVar3.B;
                if (f8 != 1.0f) {
                }
                if (i3 != 0) {
                }
            }
            rectF2 = rectF;
            z4 = false;
            z3 = true;
            imageReceiver3.g(canvas2);
            qebVar3.w = f3 > 0.5f ? z3 : z4;
            if (f13 > 0.0f) {
            }
            f8 = qebVar3.B;
            if (f8 != 1.0f) {
            }
            if (i3 != 0) {
            }
        }
        boolean z17 = i13 == 2 && qebVar.B != f6;
        if (z11) {
            d(qebVar.J, qebVar.o);
            paint5 = paintArr[qebVar.o ? 1 : 0];
        } else {
            c(qebVar.J);
            paint5 = e;
        }
        Paint paint10 = paint5;
        if (qebVar.a) {
            Paint t2 = t(imageReceiver, z11);
            t2.setAlpha((int) (qebVar.u * 255.0f));
            paint6 = o(imageReceiver);
            paint6.setAlpha((int) (qebVar.u * 255.0f));
            Paint q3 = q(imageReceiver);
            q3.setAlpha((int) (qebVar.u * 255.0f));
            c(qebVar.J);
            paint8 = q3;
            paint7 = t2;
        } else {
            paint6 = null;
            paint7 = null;
            paint8 = null;
        }
        if (qebVar.a) {
            if (z11 && !qebVar.v) {
                O2 = nm.O(3.5f);
                f12 = -O2;
            }
            f12 = 0.0f;
        } else {
            if (z11 && !qebVar.v) {
                O2 = nm.O(2.7f);
                f12 = -O2;
            }
            f12 = 0.0f;
        }
        if (z17) {
            z8 = (nm.M(5.0f) * f15) + f12;
            paint10.setAlpha((int) (qebVar.u * 255.0f * (1.0f - f15)));
            f7 = 2.7f;
        } else {
            paint10.setAlpha((int) (qebVar.u * 255.0f * f15));
            f7 = 2.7f;
            z8 = rh4.z(1.0f, f15, nm.M(5.0f), f12);
        }
        float f32 = z8 + qebVar.G;
        rectF.set(rectF3);
        rectF.inset(f32, f32);
        imageReceiver2 = imageReceiver;
        if (qebVar.a) {
            debVar2 = debVar;
            Paint paint11 = paint6;
            qebVar2 = qebVar;
            z2 = z13;
            m(canvas2, debVar2, imageReceiver2, qebVar2, paint10, paint7, paint8, paint11, z2);
        } else {
            qebVar2 = qebVar;
            z2 = z13;
            debVar2 = debVar;
            View view3 = imageReceiver2.e;
            j(canvas2, qebVar2, paint10, z2);
        }
        if (qebVar2.A == i5) {
        }
        imageReceiver3 = imageReceiver2;
        qebVar3 = qebVar2;
        rectF2 = rectF;
        z4 = false;
        z3 = true;
        imageReceiver3.g(canvas2);
        qebVar3.w = f3 > 0.5f ? z3 : z4;
        if (f13 > 0.0f) {
        }
        f8 = qebVar3.B;
        if (f8 != 1.0f) {
        }
        if (i3 != 0) {
        }
    }

    public static void j(Canvas canvas, qeb qebVar, Paint paint, boolean z) {
        RectF rectF = n;
        if (z) {
            RectF rectF2 = p;
            rectF2.set(rectF);
            rectF2.inset(nm.M(0.5f), nm.M(0.5f));
            canvas.drawRoundRect(rectF2, nm.M(18.0f), nm.M(18.0f), paint);
            return;
        }
        float f2 = qebVar.f;
        if (f2 == 0.0f) {
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, paint);
        } else {
            canvas.drawArc(rectF, (f2 / 2.0f) + 360.0f, 360.0f - f2, false, paint);
        }
    }

    public static void k(float f2, float f3, Canvas canvas, RectF rectF, boolean z) {
        Canvas canvas2;
        if (i == null) {
            i = new qfe(ki6.M0(2131748464, null), 9.66f, nm.o());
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
        h.setColor(aje.q1(f2, aje.v0(null, aje.Xk, false)));
        float Y1 = nm.Y1(f3, nm.M(4.66f), nm.M(7.0f));
        float j2 = i.j() + Y1 + Y1;
        float Y12 = nm.Y1(f3, nm.M(15.0f), nm.M(18.0f));
        float M = nm.M(2.0f);
        canvas.save();
        float f4 = j2 / 2.0f;
        float f5 = 0.8f * Y12;
        float f6 = Y12 * 0.2f;
        f.set((rectF.centerX() - f4) - M, (rectF.bottom - f5) - M, rectF.centerX() + f4 + M, rectF.bottom + f6 + M);
        float V1 = nm.V1(0.7f, 1.0f, f2);
        canvas.scale(V1, V1, f.centerX(), f.centerY());
        RectF rectF2 = f;
        nm.j3(rectF2, f2, rectF2.centerX(), rectF2.centerY());
        RectF rectF3 = f;
        canvas.drawRoundRect(rectF3, rectF3.height() / 2.0f, f.height() / 2.0f, g);
        if (z) {
            f.set(rectF.centerX() - f4, rectF.bottom - f5, rectF.centerX() + f4, rectF.bottom + f6);
            RectF rectF4 = f;
            canvas.drawRoundRect(rectF4, rectF4.height() / 2.0f, f.height() / 2.0f, h);
            qfe qfeVar = i;
            RectF rectF5 = f;
            canvas2 = canvas;
            qfeVar.c(rectF5.left + Y1, rectF5.centerY(), f2, -1, canvas2);
        } else {
            canvas2 = canvas;
        }
        canvas2.restore();
    }

    public static void l(Canvas canvas, RectF rectF, Paint paint, float f2, float f3, qeb qebVar, boolean z) {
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
        if (!qebVar.k) {
            if (qebVar.l) {
                float f6 = qebVar.f;
                g(canvas, rectF, paint, f2, f3, ((-f6) / 2.0f) + 180.0f, (f6 / 2.0f) + 180.0f);
                return;
            } else if (f2 < 90.0f) {
                g(canvas, rectF, paint, f2, f3, qebVar.g, qebVar.h);
                return;
            } else {
                g(canvas, rectF, paint, f2, f3, -qebVar.i, qebVar.j);
                return;
            }
        }
        boolean z2 = qebVar.m;
        if (!z2 && !qebVar.l) {
            float f7 = qebVar.f;
            if (f2 < 90.0f) {
                g(canvas, rectF, paint, f2, f3, (-f7) / 2.0f, f7 / 2.0f);
                return;
            } else {
                g(canvas, rectF, paint, f2, f3, ((-f7) / 2.0f) + 180.0f, (f7 / 2.0f) + 180.0f);
                return;
            }
        }
        if (qebVar.l) {
            float f8 = qebVar.f;
            g(canvas, rectF, paint, f2, f3, ((-f8) / 2.0f) + 180.0f, (f8 / 2.0f) + 180.0f);
        } else if (!z2) {
            canvas.drawArc(rectF, f2, f3 - f2, false, paint);
        } else {
            float f9 = qebVar.f;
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
    public static void m(Canvas canvas, deb debVar, ImageReceiver imageReceiver, qeb qebVar, Paint paint, Paint paint2, Paint paint3, Paint paint4, boolean z) {
        Paint paint5;
        RectF rectF;
        int max;
        Paint paint6;
        qeb qebVar2 = qebVar;
        wie wieVar = qebVar2.J;
        boolean z2 = qebVar2.E;
        c(wieVar);
        d(qebVar2.J, qebVar2.o);
        long j2 = qebVar2.s;
        int i2 = 0;
        int D = j2 != 0 ? debVar.D(0, j2) : debVar.D(0, qebVar2.x);
        int i3 = 2;
        qebVar2.n = D == 0 ? (byte) 2 : (byte) 1;
        nic x = debVar.x(qebVar2.x);
        ArrayList arrayList = debVar.h;
        if (x == null) {
            x = debVar.y(qebVar2.x);
        }
        nic nicVar = x;
        int size = qebVar2.r ? arrayList.size() : (nicVar == null || nicVar.stories.size() == 1) ? 1 : nicVar.stories.size();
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
            paint5 = z2 ? paintArr[qebVar2.o ? 1 : 0] : e;
        }
        Paint paint7 = paint5;
        RectF rectF2 = n;
        if (size <= 1) {
            long j3 = qebVar2.x;
            nic nicVar2 = (nic) debVar.i.f(j3);
            if (nicVar2 == null) {
                nicVar2 = debVar.y(j3);
            }
            if (nicVar2 != null) {
                if (j3 != b6f.h(debVar.a).e() || Utilities.y((Collection) debVar.b.f(j3))) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= nicVar2.stories.size()) {
                            break;
                        }
                        TL_stories.StoryItem storyItem = nicVar2.stories.get(i4);
                        if (storyItem != null) {
                            if (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream) {
                                i2 = 2;
                                break;
                            } else if (storyItem.id > nicVar2.max_read_id) {
                                break;
                            }
                        }
                        i4++;
                    }
                }
                i2 = 1;
            }
            Paint paint8 = i2 == 2 ? paint3 : paint7 == b.c ? paint4 : i2 == 1 ? paint2 : paint;
            l(canvas, rectF2, paint8, -90.0f, 90.0f, qebVar2, z);
            l(canvas, rectF2, paint8, 90.0f, 270.0f, qebVar, z);
            float f2 = qebVar.e;
            if (f2 == 1.0f || paint8 == paint7) {
                return;
            }
            paint7.setAlpha((int) ((1.0f - f2) * 255.0f));
            l(canvas, rectF2, paint7, -90.0f, 90.0f, qebVar, z);
            l(canvas, rectF2, paint7, 90.0f, 270.0f, qebVar, z);
            paint7.setAlpha(yv7.d4);
            return;
        }
        Paint paint9 = paint7;
        float f3 = 360.0f / size;
        float f4 = (size > 20 ? 3 : 5) * qebVar2.e;
        if (f4 > f3) {
            f4 = 0.0f;
        }
        float f5 = f4;
        if (qebVar2.r) {
            rectF = rectF2;
            max = 0;
        } else {
            rectF = rectF2;
            max = Math.max(nicVar.max_read_id, debVar.f.get(qebVar2.x, 0));
        }
        int i5 = 0;
        while (i5 < size) {
            Paint paint10 = z2 ? paintArr[qebVar2.o ? 1 : 0] : e;
            if (qebVar2.r) {
                int D2 = debVar.D(i2, fj3.n(((nic) arrayList.get((size - 1) - i5)).peer));
                if (D2 != i3) {
                    if (D2 != 3) {
                    }
                    paint10 = paint3;
                }
                paint10 = paint4;
            } else {
                if (i5 < nicVar.stories.size()) {
                    if (nicVar.stories.get(i5).justUploaded || nicVar.stories.get(i5).id > max) {
                        if (!(nicVar.stories.get(i5).media instanceof TLRPC.TL_messageMediaVideoStream)) {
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
            l(canvas, rectF3, paint12, f8, f9, qebVar, z);
            RectF rectF4 = rectF3;
            if (qebVar.e == 1.0f || paint12 == paint11) {
                paint6 = paint11;
            } else {
                paint11.getStrokeWidth();
                paint11.setAlpha((int) ((1.0f - qebVar.e) * 255.0f));
                l(canvas, rectF4, paint11, f8, f9, qebVar, z);
                rectF4 = rectF4;
                paint6 = paint11;
                paint6.setAlpha(yv7.d4);
            }
            i5 = i7 + 1;
            qebVar2 = qebVar;
            rectF = rectF4;
            paint9 = paint6;
            max = i6;
            i2 = 0;
            i3 = 2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x015b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ex0 n(nic nicVar, Runnable runnable) {
        TL_stories.StoryItem storyItem;
        TLRPC.Photo photo;
        ArrayList<TLRPC.PhotoSize> arrayList;
        ex0 ex0Var;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Photo photo2;
        ArrayList<TLRPC.PhotoSize> arrayList2;
        if (nicVar == null || nicVar.stories.isEmpty() || fj3.n(nicVar.peer) == b6f.h(b6f.w0).n) {
            runnable.run();
            return null;
        }
        deb debVar = gj7.w1(b6f.w0).j0;
        int i2 = debVar.f.get(fj3.n(nicVar.peer));
        int i3 = 0;
        while (true) {
            if (i3 >= nicVar.stories.size()) {
                storyItem = null;
                break;
            }
            if (nicVar.stories.get(i3).id > i2) {
                storyItem = nicVar.stories.get(i3);
                break;
            }
            i3++;
        }
        if (storyItem == null) {
            storyItem = nicVar.stories.get(0);
        }
        TL_stories.StoryItem storyItem2 = storyItem;
        TLRPC.MessageMedia messageMedia2 = storyItem2.media;
        if (messageMedia2 == null) {
            photo = null;
        } else {
            if (messageMedia2.document != null) {
                og4.I(b6f.w0);
                File M = og4.M(storyItem2.media.document, "", false, true);
                if (M != null && M.exists()) {
                    runnable.run();
                    return null;
                }
                og4.I(b6f.w0);
                File M2 = og4.M(storyItem2.media.document, "", true, true);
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
                long n2 = fj3.n(nicVar.peer);
                ex0Var = new ex0();
                ex0Var.b = false;
                ex0Var.a = n2;
                ex0Var.c = debVar;
                ex0Var.d = new oeb(ex0Var, runnable, (byte) 4);
                Runnable[] runnableArr = {r2};
                oeb oebVar = new oeb(runnableArr, ex0Var, (byte) 5);
                nm.i3(oebVar, 3000L);
                wab wabVar = new wab(runnableArr, ex0Var);
                ex0Var.e = wabVar;
                wabVar.C1 = true;
                wabVar.H();
                String s2 = s();
                messageMedia = storyItem2.media;
                if (messageMedia == null) {
                    TLRPC.Document document = messageMedia.document;
                    if (document != null) {
                        ((wab) ex0Var.e).X(yt5.b(document), s2.concat("_pframe"), null, null, null, 0L, null, storyItem2, 0);
                        return ex0Var;
                    }
                    photo2 = messageMedia.photo;
                } else {
                    photo2 = null;
                }
                if (photo2 != null || (arrayList2 = photo2.sizes) == null) {
                    ((oeb) ex0Var.d).run();
                    return null;
                }
                ((wab) ex0Var.e).W(null, null, yt5.i(og4.y(arrayList2, ConnectionsManager.DEFAULT_DATACENTER_ID, false, null, false), photo2), s2, null, null, null, 0L, null, storyItem2, 0);
                return ex0Var;
            }
            photo = messageMedia2.photo;
        }
        if (photo == null || (arrayList = photo.sizes) == null) {
            runnable.run();
            return null;
        }
        TLRPC.PhotoSize y = og4.y(arrayList, ConnectionsManager.DEFAULT_DATACENTER_ID, false, null, false);
        og4.I(b6f.w0);
        File M3 = og4.M(y, "", false, true);
        if (M3 != null && M3.exists()) {
            runnable.run();
            return null;
        }
        long n22 = fj3.n(nicVar.peer);
        ex0Var = new ex0();
        ex0Var.b = false;
        ex0Var.a = n22;
        ex0Var.c = debVar;
        ex0Var.d = new oeb(ex0Var, runnable, (byte) 4);
        Runnable[] runnableArr2 = {oebVar};
        oeb oebVar2 = new oeb(runnableArr2, ex0Var, (byte) 5);
        nm.i3(oebVar2, 3000L);
        wab wabVar2 = new wab(runnableArr2, ex0Var);
        ex0Var.e = wabVar2;
        wabVar2.C1 = true;
        wabVar2.H();
        String s22 = s();
        messageMedia = storyItem2.media;
        if (messageMedia == null) {
        }
        if (photo2 != null) {
        }
        ((oeb) ex0Var.d).run();
        return null;
    }

    public static Paint o(ImageReceiver imageReceiver) {
        if (b == null) {
            a95 a95Var = new a95();
            b = a95Var;
            a95Var.a = true;
            a95Var.b = true;
            a95Var.d(aje.v0(null, aje.Uk, false), aje.v0(null, aje.Vk, false), 0, 0);
            b.c.setStrokeWidth(nm.O(2.0f));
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
        Bitmap createBitmap = Bitmap.createBitmap(360, yv7.J2, Bitmap.Config.ARGB_8888);
        createBitmap.eraseColor(-7829368);
        Canvas canvas = new Canvas(createBitmap);
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(15.0f);
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setColor(ro2.p(-16777216, 100));
        canvas.drawText("expired", 180.0f, 86.0f, textPaint);
        canvas.drawText("story", 180.0f, 106.0f, textPaint);
        BitmapDrawable bitmapDrawable2 = new BitmapDrawable(createBitmap);
        m = bitmapDrawable2;
        return bitmapDrawable2;
    }

    public static Paint q(ImageReceiver imageReceiver) {
        if (c == null) {
            a95 a95Var = new a95();
            c = a95Var;
            a95Var.a = true;
            a95Var.b = true;
            a95Var.d(aje.v0(null, aje.Wk, false), aje.v0(null, aje.Xk, false), 0, 0);
            c.c.setStrokeWidth(nm.O(2.0f));
            c.c.setStyle(Paint.Style.STROKE);
            c.c.setStrokeCap(Paint.Cap.ROUND);
        }
        c.b(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), imageReceiver.w());
        return c.c;
    }

    public static int r(deb debVar, long j2) {
        llc llcVar;
        llc llcVar2;
        if (j2 == 0) {
            return 0;
        }
        int i2 = b6f.w0;
        if (j2 <= 0) {
            tub O0 = gj7.w1(i2).O0(Long.valueOf(-j2));
            if (O0 == null || (llcVar = O0.stories_max_id) == null || llcVar.max_id <= 0 || O0.stories_unavailable) {
                return 0;
            }
            int i3 = debVar.f.get(j2, 0);
            llc llcVar3 = O0.stories_max_id;
            if (llcVar3.live) {
                return 3;
            }
            return llcVar3.max_id > i3 ? 1 : 2;
        }
        qzc b2 = gj7.w1(i2).b2(Long.valueOf(j2));
        if (j2 == b6f.h(b6f.w0).n || b2 == null || (llcVar2 = b2.stories_max_id) == null || llcVar2.max_id <= 0 || b2.stories_unavailable) {
            return 0;
        }
        int i4 = debVar.f.get(j2, 0);
        llc llcVar4 = b2.stories_max_id;
        if (llcVar4.live) {
            return 3;
        }
        return llcVar4.max_id > i4 ? 1 : 2;
    }

    public static String s() {
        int max = (int) (Math.max(nm.f1().x, nm.f1().y) / nm.p);
        return rh4.o(max, max, "_");
    }

    public static Paint t(ImageReceiver imageReceiver, boolean z) {
        a95[] a95VarArr = a;
        if (a95VarArr[z ? 1 : 0] == null) {
            a95 a95Var = new a95();
            a95VarArr[z ? 1 : 0] = a95Var;
            a95Var.a = true;
            a95Var.b = true;
            if (z) {
                a95Var.d(aje.v0(null, aje.Sk, false), aje.v0(null, aje.Tk, false), 0, 0);
            } else {
                a95Var.d(aje.v0(null, aje.Qk, false), aje.v0(null, aje.Rk, false), 0, 0);
            }
            a95VarArr[z ? 1 : 0].c.setStrokeWidth(nm.O(2.0f));
            a95VarArr[z ? 1 : 0].c.setStyle(Paint.Style.STROKE);
            a95VarArr[z ? 1 : 0].c.setStrokeCap(Paint.Cap.ROUND);
        }
        a95VarArr[z ? 1 : 0].b(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), imageReceiver.w());
        return a95VarArr[z ? 1 : 0].c;
    }

    public static CharSequence u(TextView textView, boolean z) {
        String M0 = z ? ki6.M0(2131744122, null) : ki6.M0(2131743249, null);
        if (M0.indexOf("…") <= 0) {
            return M0;
        }
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(M0);
        u5f u5fVar = new u5f();
        valueOf.setSpan(u5fVar, valueOf.length() - 1, valueOf.length(), 0);
        u5fVar.a = textView;
        u5fVar.n = false;
        return valueOf;
    }

    public static boolean v(TL_stories.StoryItem storyItem) {
        return storyItem != null && ConnectionsManager.getInstance(b6f.w0).getCurrentTime() > storyItem.expire_date + 86400;
    }

    public static boolean w(int i2, TL_stories.StoryItem storyItem) {
        return ConnectionsManager.getInstance(i2).getCurrentTime() > storyItem.expire_date;
    }

    public static void x(ImageReceiver imageReceiver, TL_stories.StoryItem storyItem) {
        TL_stories.StoryItem storyItem2;
        TLRPC.Photo photo;
        ArrayList<TLRPC.PhotoSize> arrayList;
        if (storyItem == null) {
            return;
        }
        TLRPC.MessageMedia messageMedia = storyItem.media;
        if (messageMedia != null) {
            TLRPC.Document document = messageMedia.document;
            if (document != null) {
                imageReceiver.X(yt5.c(og4.y(document.thumbs, ConnectionsManager.DEFAULT_DATACENTER_ID, false, null, false), storyItem.media.document), "320_320", null, null, xt5.i(storyItem.media.document.thumbs), 0L, null, storyItem, 0);
                imageReceiver.a(new vkb(storyItem));
                return;
            } else {
                storyItem2 = storyItem;
                photo = messageMedia.photo;
            }
        } else {
            storyItem2 = storyItem;
            photo = null;
        }
        if (messageMedia instanceof TLRPC.TL_messageMediaUnsupported) {
            Bitmap createBitmap = Bitmap.createBitmap(10, 10, Bitmap.Config.ARGB_8888);
            createBitmap.eraseColor(ro2.f(0.2f, -16777216, -1));
            imageReceiver.d0(createBitmap);
            imageReceiver.a(new vkb(storyItem2));
            return;
        }
        if (photo == null || (arrayList = photo.sizes) == null) {
            imageReceiver.f();
            return;
        }
        TL_stories.StoryItem storyItem3 = storyItem2;
        imageReceiver.W(null, null, yt5.i(og4.y(arrayList, ConnectionsManager.DEFAULT_DATACENTER_ID, false, null, false), photo), "320_320", null, null, xt5.i(photo.sizes), 0L, null, storyItem3, 0);
        imageReceiver.a(new vkb(storyItem3));
    }

    public static void y(ImageReceiver imageReceiver, TL_stories.StoryItem storyItem) {
        ArrayList<TLRPC.PhotoSize> arrayList;
        if (storyItem == null) {
            return;
        }
        TLRPC.MessageMedia messageMedia = storyItem.media;
        TLRPC.Document document = messageMedia.document;
        if (document != null) {
            imageReceiver.X(yt5.c(og4.y(document.thumbs, 1000, false, null, false), storyItem.media.document), "100_100", null, null, xt5.i(storyItem.media.document.thumbs), 0L, null, storyItem, 0);
            return;
        }
        TLRPC.Photo photo = messageMedia.photo;
        if (photo == null || (arrayList = photo.sizes) == null) {
            imageReceiver.f();
        } else {
            imageReceiver.W(null, null, yt5.i(og4.y(arrayList, 1000, false, null, false), photo), "100_100", null, null, xt5.i(photo.sizes), 0L, null, storyItem, 0);
        }
    }
}
