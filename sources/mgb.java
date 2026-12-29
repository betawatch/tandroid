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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public abstract class mgb {
    public static b95 b;
    public static b95 c;
    public static b95 d;
    public static Paint e;
    public static RectF f;
    public static Paint g;
    public static Paint h;
    public static mie i;
    public static int j;
    public static BitmapDrawable m;
    public static final b95[] a = new b95[2];
    public static final Paint[] k = new Paint[2];
    public static final int[] l = new int[2];
    public static final RectF n = new RectF();
    public static final bx o = new bx((byte) 10);
    public static final RectF p = new RectF();
    private static final Path q = new Path();
    public static final Matrix r = new Matrix();
    public static final PathMeasure s = new PathMeasure();
    private static final Path t = new Path();

    public static void a(bwa bwaVar) {
        String M0 = fj6.M0(2131743215, null);
        if (M0.indexOf("…") <= 0) {
            bwaVar.l(M0, false);
            return;
        }
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(M0);
        m9f m9fVar = new m9f();
        valueOf.setSpan(m9fVar, valueOf.length() - 1, valueOf.length(), 0);
        m9fVar.a = bwaVar;
        m9fVar.n = true;
        bwaVar.l(valueOf, false);
    }

    public static void b(TL_stories.StoryItem storyItem, k2d k2dVar) {
        if (k2dVar == null || storyItem.dialogId != t9f.h(t9f.w0).n || v(storyItem)) {
            return;
        }
        vuc vucVar = storyItem.views;
        if (vucVar == null) {
            vucVar = new wuc();
            storyItem.views = vucVar;
        }
        if (vucVar.views_count == 0) {
            vucVar.views_count = 1;
            vucVar.recent_viewers.add(Long.valueOf(k2dVar.id));
        }
    }

    public static void c(ule uleVar) {
        if (e == null) {
            Paint paint = new Paint(1);
            e = paint;
            paint.setStyle(Paint.Style.STROKE);
            e.setStrokeWidth(nm.O(1.3f));
            e.setStrokeCap(Paint.Cap.ROUND);
        }
        int u0 = yle.u0(yle.X5, uleVar);
        if (j != u0) {
            j = u0;
            float B = nm.B(u0);
            if (B >= 0.721f) {
                e.setColor(so2.f(0.2f, u0, -16777216));
                return;
            }
            Paint paint2 = e;
            if (B < 0.25f) {
                paint2.setColor(so2.f(0.2f, u0, -1));
            } else {
                paint2.setColor(so2.f(0.44f, u0, -1));
            }
        }
    }

    public static void d(ule uleVar, boolean z) {
        Paint[] paintArr = k;
        if (paintArr[z ? 1 : 0] == null) {
            Paint paint = new Paint(1);
            paintArr[z ? 1 : 0] = paint;
            paint.setStyle(Paint.Style.STROKE);
            paintArr[z ? 1 : 0].setStrokeWidth(nm.O(1.3f));
            paintArr[z ? 1 : 0].setStrokeCap(Paint.Cap.ROUND);
        }
        int u0 = yle.u0(!z ? yle.m8 : yle.G8, uleVar);
        int[] iArr = l;
        if (iArr[z ? 1 : 0] != u0) {
            iArr[z ? 1 : 0] = u0;
            float B = nm.B(u0);
            if (B >= 0.721f) {
                paintArr[z ? 1 : 0].setColor(so2.f(0.2f, u0, -16777216));
            } else if (B < 0.25f) {
                paintArr[z ? 1 : 0].setColor(so2.f(0.2f, u0, -1));
            } else {
                paintArr[z ? 1 : 0].setColor(so2.f(0.44f, u0, -1));
            }
        }
    }

    public static SpannableStringBuilder e(Object[] objArr, int i2, boolean z) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").append((CharSequence) fj6.a0(null, null, i2, objArr));
        to2 to2Var = new to2(R.drawable.msg_mini_bomb, 0);
        if (z) {
            to2Var.L = 0.8f;
            to2Var.M = 0.8f;
        } else {
            to2Var.n = -1;
        }
        spannableStringBuilder.setSpan(to2Var, 0, 1, 0);
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder f() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").append((CharSequence) fj6.M0(2131744155, null));
        spannableStringBuilder.setSpan(new to2(R.drawable.msg_mini_replystory2, 0), 0, 1, 0);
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

    public static void h(long j2, Canvas canvas, ImageReceiver imageReceiver, jgb jgbVar) {
        i(j2, canvas, imageReceiver, t9f.h(t9f.w0).e() != j2 && mk7.w1(t9f.w0).S1().J(j2), jgbVar);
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
    public static void i(long j2, Canvas canvas, ImageReceiver imageReceiver, boolean z, jgb jgbVar) {
        int r2;
        int i2;
        float Y1;
        float f2;
        int i3;
        xfb xfbVar;
        float f3;
        float f4;
        float f5;
        int i4;
        Canvas canvas2;
        RectF rectF;
        int i5;
        float f6;
        ImageReceiver imageReceiver2;
        jgb jgbVar2;
        boolean z2;
        float f7;
        xfb xfbVar2;
        ImageReceiver imageReceiver3;
        jgb jgbVar3;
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
        b95 b95Var;
        float z9;
        xfb S1 = mk7.w1(t9f.w0).S1();
        boolean z10 = jgbVar.b;
        boolean z11 = jgbVar.E;
        RectF rectF3 = jgbVar.F;
        if (jgbVar.x != j2) {
            jgbVar.x = j2;
            jgbVar.g();
            z10 = false;
        }
        boolean z12 = S1.j.get(j2, 0) == 1;
        boolean z13 = qe2.b0(t9f.w0, j2) && !jgbVar.D;
        boolean z14 = jgbVar.r ? !S1.h.isEmpty() : z;
        if (jgbVar.d != null) {
            S1.D(jgbVar.c, j2);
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
            if (jgbVar.a) {
                r2 = 2;
            } else {
                r2 = S1.D(jgbVar.c, j2);
                if (r2 != 0) {
                    i2 = 1;
                }
            }
            i2 = 2;
        } else {
            r2 = r(S1, j2);
            i2 = r2;
        }
        int i6 = jgbVar.z;
        if (i6 != 0) {
            r2 = i6;
            i2 = r2;
        }
        int i7 = jgbVar.y;
        if (i7 != i2) {
            if (i7 == 3) {
                z10 = true;
            }
            if (i2 == 3) {
                jgbVar.q = r2;
                jgbVar.t = 0.0f;
            }
            if (z10) {
                jgbVar.A = i7;
                jgbVar.y = i2;
                jgbVar.B = 0.0f;
            } else {
                jgbVar.y = i2;
                jgbVar.B = 1.0f;
            }
        }
        m61 m61Var = jgbVar.H;
        float a2 = m61Var != null ? m61Var.a(0.08f) : 1.0f;
        if (jgbVar.C != z12 && z12) {
            jgbVar.K = 1.0f;
            jgbVar.L = false;
        }
        jgbVar.C = z12;
        if (jgbVar.y == 0 && jgbVar.B == 1.0f) {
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
        float f13 = S1.G(jgbVar.x) ? jgbVar.e : 0.0f;
        float f14 = jgbVar.B;
        if (f14 != 1.0f) {
            f14 = i63.f.getInterpolation(f14);
        }
        float f15 = f14;
        if (!z11 || jgbVar.v) {
            int i8 = jgbVar.A;
            int i9 = jgbVar.q;
            if (i8 == 3) {
                i8 = i9;
            }
            int M = i8 == 2 ? nm.M(3.0f) : i8 == 1 ? nm.M(4.0f) : 0;
            int i10 = jgbVar.y;
            int i11 = jgbVar.q;
            if (i10 == 3) {
                i10 = i11;
            }
            Y1 = nm.Y1(jgbVar.B, M, i10 == 2 ? nm.M(3.0f) : i10 == 1 ? nm.M(4.0f) : 0);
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
            xfbVar = S1;
            rectF = rectF4;
            f2 = Y1;
            i3 = save;
            f3 = f13;
            i4 = r2;
            i5 = 3;
            f5 = 0.08f;
            canvas2 = canvas;
            canvas2.saveLayerAlpha(rectF4.left - nm.M(15.0f), rectF4.top - nm.M(15.0f), rectF4.right + nm.M(15.0f), rectF4.bottom + nm.M(15.0f), ex7.d4, 31);
        } else {
            f2 = Y1;
            i3 = save;
            xfbVar = S1;
            f3 = f13;
            f4 = 1.0f;
            f5 = 0.08f;
            i4 = r2;
            canvas2 = canvas;
            rectF = rectF4;
            i5 = 3;
        }
        int i12 = jgbVar.A;
        b95[] b95VarArr = a;
        if ((i12 == 1 && jgbVar.B != f4) || jgbVar.y == 1) {
            if (i4 == 2) {
                o(imageReceiver);
                b95Var = b;
            } else if (i4 == i5) {
                q(imageReceiver);
                b95Var = c;
            } else {
                t(imageReceiver, z11);
                b95Var = b95VarArr[z11 ? 1 : 0];
            }
            boolean z15 = jgbVar.A == 1 && jgbVar.B != f4;
            float f16 = (!z11 || jgbVar.v) ? 0.0f : -nm.M(4.0f);
            if (z15) {
                z9 = (nm.M(5.0f) * f15) + f16;
                b95Var.c.setAlpha((int) ((f4 - f15) * jgbVar.u * 255.0f));
            } else {
                b95Var.c.setAlpha((int) (jgbVar.u * 255.0f * f15));
                z9 = sh4.z(f4, f15, nm.M(5.0f), f16);
            }
            float f17 = z9 + jgbVar.G;
            rectF.set(rectF3);
            rectF.inset(f17, f17);
            View view = imageReceiver.e;
            j(canvas2, jgbVar, b95Var.c, z13);
        }
        int i13 = jgbVar.A;
        Paint[] paintArr = k;
        if (i13 == 2) {
            f6 = 1.0f;
        } else {
            f6 = 1.0f;
        }
        if (jgbVar.y != 2) {
            imageReceiver2 = imageReceiver;
            jgbVar2 = jgbVar;
            z2 = z13;
            f7 = 2.7f;
            xfbVar2 = xfbVar;
            if ((jgbVar2.A == i5 || jgbVar2.B == 1.0f) && jgbVar2.y != i5) {
                imageReceiver3 = imageReceiver2;
                jgbVar3 = jgbVar2;
            } else {
                if (jgbVar2.q == 1) {
                    t(imageReceiver2, z11);
                    paint = b95VarArr[z11 ? 1 : 0].c;
                } else if (z11) {
                    d(jgbVar2.J, jgbVar2.o);
                    paint = paintArr[jgbVar2.o ? 1 : 0];
                } else {
                    c(jgbVar2.J);
                    paint = e;
                }
                paint.setAlpha((int) (f15 * 255.0f));
                if (jgbVar2.a) {
                    paint2 = t(imageReceiver2, z11);
                    paint2.setAlpha((int) (jgbVar2.u * 255.0f));
                    Paint o2 = o(imageReceiver2);
                    o2.setAlpha((int) (jgbVar2.u * 255.0f));
                    Paint q2 = q(imageReceiver2);
                    q2.setAlpha((int) (jgbVar2.u * 255.0f));
                    c(jgbVar2.J);
                    paint4 = o2;
                    paint3 = q2;
                } else {
                    paint2 = null;
                    paint3 = null;
                    paint4 = null;
                }
                if (jgbVar2.a) {
                    if (z11 && !jgbVar2.v) {
                        O = nm.O(3.5f);
                        f9 = -O;
                    }
                    f9 = 0.0f;
                } else {
                    if (z11 && !jgbVar2.v) {
                        O = nm.O(f7);
                        f9 = -O;
                    }
                    f9 = 0.0f;
                }
                if (jgbVar2.A != i5 || jgbVar2.B == 1.0f) {
                    paint.setAlpha((int) (jgbVar2.u * 255.0f * f15));
                    f10 = 1.0f;
                    z5 = sh4.z(1.0f, f15, nm.M(5.0f), f9);
                } else {
                    z5 = (nm.M(7.0f) * f15) + f9;
                    paint.setAlpha((int) ((1.0f - f15) * jgbVar2.u * 255.0f));
                    f10 = 1.0f;
                }
                float f18 = z5 + jgbVar2.G;
                rectF.set(rectF3);
                rectF.inset(f18, f18);
                boolean z16 = jgbVar2.a;
                if (z16 && jgbVar2.y == i5) {
                    float f19 = jgbVar2.t;
                    if (f19 != f10) {
                        float f20 = f19 + f5;
                        jgbVar2.t = f20;
                        if (f20 > f10) {
                            jgbVar2.t = f10;
                            f11 = f10;
                        } else {
                            f11 = f20;
                        }
                        float f21 = jgbVar2.e;
                        jgbVar2.e = f10 - f11;
                        m(canvas2, xfbVar2, imageReceiver2, jgbVar2, paint, paint2, paint3, paint4, z2);
                        imageReceiver3 = imageReceiver2;
                        jgbVar3 = jgbVar2;
                        jgbVar3.e = f21;
                        if (imageReceiver3.e != null) {
                            imageReceiver3.invalidate();
                            imageReceiver3.e.invalidate();
                        }
                        canvas2 = canvas;
                    }
                }
                jgbVar3 = jgbVar2;
                Paint paint9 = paint4;
                imageReceiver3 = imageReceiver2;
                if (z16) {
                    int D = xfbVar2.D(0, jgbVar3.x);
                    if (D == 2) {
                        paint2 = paint9;
                    } else if (D == i5) {
                        paint2 = paint3;
                    }
                    View view2 = imageReceiver3.e;
                    z6 = jgbVar3.L;
                    float f22 = jgbVar3.K;
                    if (z6) {
                        z4 = false;
                        float f23 = f22 - 0.016f;
                        jgbVar3.K = f23;
                        if (f23 < 0.0f) {
                            jgbVar3.K = 0.0f;
                            z3 = true;
                            jgbVar3.L = true;
                            jgbVar3.M += 1.152f;
                            view2.invalidate();
                            z7 = jgbVar3.L;
                            float f24 = jgbVar3.M;
                            float f25 = jgbVar3.K;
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
                                canvas.drawArc(rectF2, jgbVar3.M + f28, ((22.5f + f28) - 10.0f) - f28, false, paint2);
                            }
                            canvas2 = canvas;
                            imageReceiver3.g(canvas2);
                            jgbVar3.w = f3 > 0.5f ? z3 : z4;
                            if (f13 > 0.0f) {
                                float f29 = f2 + jgbVar3.G;
                                rectF2.set(rectF3);
                                rectF2.inset(f29, f29);
                                k(f3, 0.0f, canvas2, rectF2, imageReceiver3.U0);
                            }
                            f8 = jgbVar3.B;
                            if (f8 != 1.0f) {
                                float f30 = (nm.t / 250.0f) + f8;
                                jgbVar3.B = f30;
                                if (f30 > 1.0f) {
                                    jgbVar3.B = 1.0f;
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
                        jgbVar3.K = f31;
                        if (f31 >= 1.0f) {
                            jgbVar3.K = 1.0f;
                            z4 = false;
                            jgbVar3.L = false;
                        } else {
                            z4 = false;
                        }
                    }
                    z3 = true;
                    jgbVar3.M += 1.152f;
                    view2.invalidate();
                    z7 = jgbVar3.L;
                    float f242 = jgbVar3.M;
                    float f252 = jgbVar3.K;
                    if (z7) {
                    }
                    while (r9 < 16) {
                    }
                    canvas2 = canvas;
                    imageReceiver3.g(canvas2);
                    jgbVar3.w = f3 > 0.5f ? z3 : z4;
                    if (f13 > 0.0f) {
                    }
                    f8 = jgbVar3.B;
                    if (f8 != 1.0f) {
                    }
                    if (i3 != 0) {
                    }
                }
                paint2 = paint;
                View view22 = imageReceiver3.e;
                z6 = jgbVar3.L;
                float f222 = jgbVar3.K;
                if (z6) {
                }
                z3 = true;
                jgbVar3.M += 1.152f;
                view22.invalidate();
                z7 = jgbVar3.L;
                float f2422 = jgbVar3.M;
                float f2522 = jgbVar3.K;
                if (z7) {
                }
                while (r9 < 16) {
                }
                canvas2 = canvas;
                imageReceiver3.g(canvas2);
                jgbVar3.w = f3 > 0.5f ? z3 : z4;
                if (f13 > 0.0f) {
                }
                f8 = jgbVar3.B;
                if (f8 != 1.0f) {
                }
                if (i3 != 0) {
                }
            }
            rectF2 = rectF;
            z4 = false;
            z3 = true;
            imageReceiver3.g(canvas2);
            jgbVar3.w = f3 > 0.5f ? z3 : z4;
            if (f13 > 0.0f) {
            }
            f8 = jgbVar3.B;
            if (f8 != 1.0f) {
            }
            if (i3 != 0) {
            }
        }
        boolean z17 = i13 == 2 && jgbVar.B != f6;
        if (z11) {
            d(jgbVar.J, jgbVar.o);
            paint5 = paintArr[jgbVar.o ? 1 : 0];
        } else {
            c(jgbVar.J);
            paint5 = e;
        }
        Paint paint10 = paint5;
        if (jgbVar.a) {
            Paint t2 = t(imageReceiver, z11);
            t2.setAlpha((int) (jgbVar.u * 255.0f));
            paint6 = o(imageReceiver);
            paint6.setAlpha((int) (jgbVar.u * 255.0f));
            Paint q3 = q(imageReceiver);
            q3.setAlpha((int) (jgbVar.u * 255.0f));
            c(jgbVar.J);
            paint8 = q3;
            paint7 = t2;
        } else {
            paint6 = null;
            paint7 = null;
            paint8 = null;
        }
        if (jgbVar.a) {
            if (z11 && !jgbVar.v) {
                O2 = nm.O(3.5f);
                f12 = -O2;
            }
            f12 = 0.0f;
        } else {
            if (z11 && !jgbVar.v) {
                O2 = nm.O(2.7f);
                f12 = -O2;
            }
            f12 = 0.0f;
        }
        if (z17) {
            z8 = (nm.M(5.0f) * f15) + f12;
            paint10.setAlpha((int) (jgbVar.u * 255.0f * (1.0f - f15)));
            f7 = 2.7f;
        } else {
            paint10.setAlpha((int) (jgbVar.u * 255.0f * f15));
            f7 = 2.7f;
            z8 = sh4.z(1.0f, f15, nm.M(5.0f), f12);
        }
        float f32 = z8 + jgbVar.G;
        rectF.set(rectF3);
        rectF.inset(f32, f32);
        imageReceiver2 = imageReceiver;
        if (jgbVar.a) {
            xfbVar2 = xfbVar;
            Paint paint11 = paint6;
            jgbVar2 = jgbVar;
            z2 = z13;
            m(canvas2, xfbVar2, imageReceiver2, jgbVar2, paint10, paint7, paint8, paint11, z2);
        } else {
            jgbVar2 = jgbVar;
            z2 = z13;
            xfbVar2 = xfbVar;
            View view3 = imageReceiver2.e;
            j(canvas2, jgbVar2, paint10, z2);
        }
        if (jgbVar2.A == i5) {
        }
        imageReceiver3 = imageReceiver2;
        jgbVar3 = jgbVar2;
        rectF2 = rectF;
        z4 = false;
        z3 = true;
        imageReceiver3.g(canvas2);
        jgbVar3.w = f3 > 0.5f ? z3 : z4;
        if (f13 > 0.0f) {
        }
        f8 = jgbVar3.B;
        if (f8 != 1.0f) {
        }
        if (i3 != 0) {
        }
    }

    public static void j(Canvas canvas, jgb jgbVar, Paint paint, boolean z) {
        RectF rectF = n;
        if (z) {
            RectF rectF2 = p;
            rectF2.set(rectF);
            rectF2.inset(nm.M(0.5f), nm.M(0.5f));
            canvas.drawRoundRect(rectF2, nm.M(18.0f), nm.M(18.0f), paint);
            return;
        }
        float f2 = jgbVar.f;
        if (f2 == 0.0f) {
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, paint);
        } else {
            canvas.drawArc(rectF, (f2 / 2.0f) + 360.0f, 360.0f - f2, false, paint);
        }
    }

    public static void k(float f2, float f3, Canvas canvas, RectF rectF, boolean z) {
        Canvas canvas2;
        if (i == null) {
            i = new mie(fj6.M0(2131748461, null), 9.66f, nm.o());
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
        h.setColor(yle.q1(f2, yle.v0(null, yle.Xk, false)));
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
            mie mieVar = i;
            RectF rectF5 = f;
            canvas2 = canvas;
            mieVar.c(rectF5.left + Y1, rectF5.centerY(), f2, -1, canvas2);
        } else {
            canvas2 = canvas;
        }
        canvas2.restore();
    }

    public static void l(Canvas canvas, RectF rectF, Paint paint, float f2, float f3, jgb jgbVar, boolean z) {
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
        if (!jgbVar.k) {
            if (jgbVar.l) {
                float f6 = jgbVar.f;
                g(canvas, rectF, paint, f2, f3, ((-f6) / 2.0f) + 180.0f, (f6 / 2.0f) + 180.0f);
                return;
            } else if (f2 < 90.0f) {
                g(canvas, rectF, paint, f2, f3, jgbVar.g, jgbVar.h);
                return;
            } else {
                g(canvas, rectF, paint, f2, f3, -jgbVar.i, jgbVar.j);
                return;
            }
        }
        boolean z2 = jgbVar.m;
        if (!z2 && !jgbVar.l) {
            float f7 = jgbVar.f;
            if (f2 < 90.0f) {
                g(canvas, rectF, paint, f2, f3, (-f7) / 2.0f, f7 / 2.0f);
                return;
            } else {
                g(canvas, rectF, paint, f2, f3, ((-f7) / 2.0f) + 180.0f, (f7 / 2.0f) + 180.0f);
                return;
            }
        }
        if (jgbVar.l) {
            float f8 = jgbVar.f;
            g(canvas, rectF, paint, f2, f3, ((-f8) / 2.0f) + 180.0f, (f8 / 2.0f) + 180.0f);
        } else if (!z2) {
            canvas.drawArc(rectF, f2, f3 - f2, false, paint);
        } else {
            float f9 = jgbVar.f;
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
    public static void m(Canvas canvas, xfb xfbVar, ImageReceiver imageReceiver, jgb jgbVar, Paint paint, Paint paint2, Paint paint3, Paint paint4, boolean z) {
        Paint paint5;
        RectF rectF;
        int max;
        Paint paint6;
        jgb jgbVar2 = jgbVar;
        ule uleVar = jgbVar2.J;
        boolean z2 = jgbVar2.E;
        c(uleVar);
        d(jgbVar2.J, jgbVar2.o);
        long j2 = jgbVar2.s;
        int i2 = 0;
        int D = j2 != 0 ? xfbVar.D(0, j2) : xfbVar.D(0, jgbVar2.x);
        int i3 = 2;
        jgbVar2.n = D == 0 ? (byte) 2 : (byte) 1;
        flc x = xfbVar.x(jgbVar2.x);
        ArrayList arrayList = xfbVar.h;
        if (x == null) {
            x = xfbVar.y(jgbVar2.x);
        }
        flc flcVar = x;
        int size = jgbVar2.r ? arrayList.size() : (flcVar == null || flcVar.stories.size() == 1) ? 1 : flcVar.stories.size();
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
            paint5 = z2 ? paintArr[jgbVar2.o ? 1 : 0] : e;
        }
        Paint paint7 = paint5;
        RectF rectF2 = n;
        if (size <= 1) {
            long j3 = jgbVar2.x;
            flc flcVar2 = (flc) xfbVar.i.f(j3);
            if (flcVar2 == null) {
                flcVar2 = xfbVar.y(j3);
            }
            if (flcVar2 != null) {
                if (j3 != t9f.h(xfbVar.a).e() || Utilities.y((Collection) xfbVar.b.f(j3))) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= flcVar2.stories.size()) {
                            break;
                        }
                        TL_stories.StoryItem storyItem = flcVar2.stories.get(i4);
                        if (storyItem != null) {
                            if (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream) {
                                i2 = 2;
                                break;
                            } else if (storyItem.id > flcVar2.max_read_id) {
                                break;
                            }
                        }
                        i4++;
                    }
                }
                i2 = 1;
            }
            Paint paint8 = i2 == 2 ? paint3 : paint7 == b.c ? paint4 : i2 == 1 ? paint2 : paint;
            l(canvas, rectF2, paint8, -90.0f, 90.0f, jgbVar2, z);
            l(canvas, rectF2, paint8, 90.0f, 270.0f, jgbVar, z);
            float f2 = jgbVar.e;
            if (f2 == 1.0f || paint8 == paint7) {
                return;
            }
            paint7.setAlpha((int) ((1.0f - f2) * 255.0f));
            l(canvas, rectF2, paint7, -90.0f, 90.0f, jgbVar, z);
            l(canvas, rectF2, paint7, 90.0f, 270.0f, jgbVar, z);
            paint7.setAlpha(ex7.d4);
            return;
        }
        Paint paint9 = paint7;
        float f3 = 360.0f / size;
        float f4 = (size > 20 ? 3 : 5) * jgbVar2.e;
        if (f4 > f3) {
            f4 = 0.0f;
        }
        float f5 = f4;
        if (jgbVar2.r) {
            rectF = rectF2;
            max = 0;
        } else {
            rectF = rectF2;
            max = Math.max(flcVar.max_read_id, xfbVar.f.get(jgbVar2.x, 0));
        }
        int i5 = 0;
        while (i5 < size) {
            Paint paint10 = z2 ? paintArr[jgbVar2.o ? 1 : 0] : e;
            if (jgbVar2.r) {
                int D2 = xfbVar.D(i2, gj3.n(((flc) arrayList.get((size - 1) - i5)).peer));
                if (D2 != i3) {
                    if (D2 != 3) {
                    }
                    paint10 = paint3;
                }
                paint10 = paint4;
            } else {
                if (i5 < flcVar.stories.size()) {
                    if (flcVar.stories.get(i5).justUploaded || flcVar.stories.get(i5).id > max) {
                        if (!(flcVar.stories.get(i5).media instanceof TLRPC.TL_messageMediaVideoStream)) {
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
            l(canvas, rectF3, paint12, f8, f9, jgbVar, z);
            RectF rectF4 = rectF3;
            if (jgbVar.e == 1.0f || paint12 == paint11) {
                paint6 = paint11;
            } else {
                paint11.getStrokeWidth();
                paint11.setAlpha((int) ((1.0f - jgbVar.e) * 255.0f));
                l(canvas, rectF4, paint11, f8, f9, jgbVar, z);
                rectF4 = rectF4;
                paint6 = paint11;
                paint6.setAlpha(ex7.d4);
            }
            i5 = i7 + 1;
            jgbVar2 = jgbVar;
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
    public static fx0 n(flc flcVar, Runnable runnable) {
        TL_stories.StoryItem storyItem;
        TLRPC.Photo photo;
        ArrayList<TLRPC.PhotoSize> arrayList;
        fx0 fx0Var;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Photo photo2;
        ArrayList<TLRPC.PhotoSize> arrayList2;
        if (flcVar == null || flcVar.stories.isEmpty() || gj3.n(flcVar.peer) == t9f.h(t9f.w0).n) {
            runnable.run();
            return null;
        }
        xfb xfbVar = mk7.w1(t9f.w0).j0;
        int i2 = xfbVar.f.get(gj3.n(flcVar.peer));
        int i3 = 0;
        while (true) {
            if (i3 >= flcVar.stories.size()) {
                storyItem = null;
                break;
            }
            if (flcVar.stories.get(i3).id > i2) {
                storyItem = flcVar.stories.get(i3);
                break;
            }
            i3++;
        }
        if (storyItem == null) {
            storyItem = flcVar.stories.get(0);
        }
        TL_stories.StoryItem storyItem2 = storyItem;
        TLRPC.MessageMedia messageMedia2 = storyItem2.media;
        if (messageMedia2 == null) {
            photo = null;
        } else {
            if (messageMedia2.document != null) {
                pg4.I(t9f.w0);
                File M = pg4.M(storyItem2.media.document, "", false, true);
                if (M != null && M.exists()) {
                    runnable.run();
                    return null;
                }
                pg4.I(t9f.w0);
                File M2 = pg4.M(storyItem2.media.document, "", true, true);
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
                long n2 = gj3.n(flcVar.peer);
                fx0Var = new fx0();
                fx0Var.b = false;
                fx0Var.a = n2;
                fx0Var.c = xfbVar;
                fx0Var.d = new ufb(fx0Var, runnable, (byte) 9);
                Runnable[] runnableArr = {r2};
                ufb ufbVar = new ufb(runnableArr, fx0Var, (byte) 10);
                nm.i3(ufbVar, 3000L);
                pcb pcbVar = new pcb(runnableArr, fx0Var);
                fx0Var.e = pcbVar;
                pcbVar.C1 = true;
                pcbVar.H();
                String s2 = s();
                messageMedia = storyItem2.media;
                if (messageMedia == null) {
                    TLRPC.Document document = messageMedia.document;
                    if (document != null) {
                        ((pcb) fx0Var.e).X(au5.b(document), s2.concat("_pframe"), null, null, null, 0L, null, storyItem2, 0);
                        return fx0Var;
                    }
                    photo2 = messageMedia.photo;
                } else {
                    photo2 = null;
                }
                if (photo2 != null || (arrayList2 = photo2.sizes) == null) {
                    ((ufb) fx0Var.d).run();
                    return null;
                }
                ((pcb) fx0Var.e).W(null, null, au5.i(pg4.y(arrayList2, ConnectionsManager.DEFAULT_DATACENTER_ID, false, null, false), photo2), s2, null, null, null, 0L, null, storyItem2, 0);
                return fx0Var;
            }
            photo = messageMedia2.photo;
        }
        if (photo == null || (arrayList = photo.sizes) == null) {
            runnable.run();
            return null;
        }
        TLRPC.PhotoSize y = pg4.y(arrayList, ConnectionsManager.DEFAULT_DATACENTER_ID, false, null, false);
        pg4.I(t9f.w0);
        File M3 = pg4.M(y, "", false, true);
        if (M3 != null && M3.exists()) {
            runnable.run();
            return null;
        }
        long n22 = gj3.n(flcVar.peer);
        fx0Var = new fx0();
        fx0Var.b = false;
        fx0Var.a = n22;
        fx0Var.c = xfbVar;
        fx0Var.d = new ufb(fx0Var, runnable, (byte) 9);
        Runnable[] runnableArr2 = {ufbVar};
        ufb ufbVar2 = new ufb(runnableArr2, fx0Var, (byte) 10);
        nm.i3(ufbVar2, 3000L);
        pcb pcbVar2 = new pcb(runnableArr2, fx0Var);
        fx0Var.e = pcbVar2;
        pcbVar2.C1 = true;
        pcbVar2.H();
        String s22 = s();
        messageMedia = storyItem2.media;
        if (messageMedia == null) {
        }
        if (photo2 != null) {
        }
        ((ufb) fx0Var.d).run();
        return null;
    }

    public static Paint o(ImageReceiver imageReceiver) {
        if (b == null) {
            b95 b95Var = new b95();
            b = b95Var;
            b95Var.a = true;
            b95Var.b = true;
            b95Var.d(yle.v0(null, yle.Uk, false), yle.v0(null, yle.Vk, false), 0, 0);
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
        Bitmap createBitmap = Bitmap.createBitmap(360, ex7.J2, Bitmap.Config.ARGB_8888);
        createBitmap.eraseColor(-7829368);
        Canvas canvas = new Canvas(createBitmap);
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(15.0f);
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setColor(so2.p(-16777216, 100));
        canvas.drawText("expired", 180.0f, 86.0f, textPaint);
        canvas.drawText("story", 180.0f, 106.0f, textPaint);
        BitmapDrawable bitmapDrawable2 = new BitmapDrawable(createBitmap);
        m = bitmapDrawable2;
        return bitmapDrawable2;
    }

    public static Paint q(ImageReceiver imageReceiver) {
        if (c == null) {
            b95 b95Var = new b95();
            c = b95Var;
            b95Var.a = true;
            b95Var.b = true;
            b95Var.d(yle.v0(null, yle.Wk, false), yle.v0(null, yle.Xk, false), 0, 0);
            c.c.setStrokeWidth(nm.O(2.0f));
            c.c.setStyle(Paint.Style.STROKE);
            c.c.setStrokeCap(Paint.Cap.ROUND);
        }
        c.b(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), imageReceiver.w());
        return c.c;
    }

    public static int r(xfb xfbVar, long j2) {
        doc docVar;
        doc docVar2;
        if (j2 == 0) {
            return 0;
        }
        int i2 = t9f.w0;
        if (j2 <= 0) {
            bxb O0 = mk7.w1(i2).O0(Long.valueOf(-j2));
            if (O0 == null || (docVar = O0.stories_max_id) == null || docVar.max_id <= 0 || O0.stories_unavailable) {
                return 0;
            }
            int i3 = xfbVar.f.get(j2, 0);
            doc docVar3 = O0.stories_max_id;
            if (docVar3.live) {
                return 3;
            }
            return docVar3.max_id > i3 ? 1 : 2;
        }
        k2d b2 = mk7.w1(i2).b2(Long.valueOf(j2));
        if (j2 == t9f.h(t9f.w0).n || b2 == null || (docVar2 = b2.stories_max_id) == null || docVar2.max_id <= 0 || b2.stories_unavailable) {
            return 0;
        }
        int i4 = xfbVar.f.get(j2, 0);
        doc docVar4 = b2.stories_max_id;
        if (docVar4.live) {
            return 3;
        }
        return docVar4.max_id > i4 ? 1 : 2;
    }

    public static String s() {
        int max = (int) (Math.max(nm.f1().x, nm.f1().y) / nm.p);
        return sh4.o(max, max, "_");
    }

    public static Paint t(ImageReceiver imageReceiver, boolean z) {
        b95[] b95VarArr = a;
        if (b95VarArr[z ? 1 : 0] == null) {
            b95 b95Var = new b95();
            b95VarArr[z ? 1 : 0] = b95Var;
            b95Var.a = true;
            b95Var.b = true;
            if (z) {
                b95Var.d(yle.v0(null, yle.Sk, false), yle.v0(null, yle.Tk, false), 0, 0);
            } else {
                b95Var.d(yle.v0(null, yle.Qk, false), yle.v0(null, yle.Rk, false), 0, 0);
            }
            b95VarArr[z ? 1 : 0].c.setStrokeWidth(nm.O(2.0f));
            b95VarArr[z ? 1 : 0].c.setStyle(Paint.Style.STROKE);
            b95VarArr[z ? 1 : 0].c.setStrokeCap(Paint.Cap.ROUND);
        }
        b95VarArr[z ? 1 : 0].b(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), imageReceiver.w());
        return b95VarArr[z ? 1 : 0].c;
    }

    public static CharSequence u(TextView textView, boolean z) {
        String M0 = z ? fj6.M0(2131744088, null) : fj6.M0(2131743215, null);
        if (M0.indexOf("…") <= 0) {
            return M0;
        }
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(M0);
        m9f m9fVar = new m9f();
        valueOf.setSpan(m9fVar, valueOf.length() - 1, valueOf.length(), 0);
        m9fVar.a = textView;
        m9fVar.n = false;
        return valueOf;
    }

    public static boolean v(TL_stories.StoryItem storyItem) {
        return storyItem != null && ConnectionsManager.getInstance(t9f.w0).getCurrentTime() > storyItem.expire_date + 86400;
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
                imageReceiver.X(au5.c(pg4.y(document.thumbs, ConnectionsManager.DEFAULT_DATACENTER_ID, false, null, false), storyItem.media.document), "320_320", null, null, zt5.i(storyItem.media.document.thumbs), 0L, null, storyItem, 0);
                imageReceiver.a(new qmb(storyItem));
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
            createBitmap.eraseColor(so2.f(0.2f, -16777216, -1));
            imageReceiver.d0(createBitmap);
            imageReceiver.a(new qmb(storyItem2));
            return;
        }
        if (photo == null || (arrayList = photo.sizes) == null) {
            imageReceiver.f();
            return;
        }
        TL_stories.StoryItem storyItem3 = storyItem2;
        imageReceiver.W(null, null, au5.i(pg4.y(arrayList, ConnectionsManager.DEFAULT_DATACENTER_ID, false, null, false), photo), "320_320", null, null, zt5.i(photo.sizes), 0L, null, storyItem3, 0);
        imageReceiver.a(new qmb(storyItem3));
    }

    public static void y(ImageReceiver imageReceiver, TL_stories.StoryItem storyItem) {
        ArrayList<TLRPC.PhotoSize> arrayList;
        if (storyItem == null) {
            return;
        }
        TLRPC.MessageMedia messageMedia = storyItem.media;
        TLRPC.Document document = messageMedia.document;
        if (document != null) {
            imageReceiver.X(au5.c(pg4.y(document.thumbs, 1000, false, null, false), storyItem.media.document), "100_100", null, null, zt5.i(storyItem.media.document.thumbs), 0L, null, storyItem, 0);
            return;
        }
        TLRPC.Photo photo = messageMedia.photo;
        if (photo == null || (arrayList = photo.sizes) == null) {
            imageReceiver.f();
        } else {
            imageReceiver.W(null, null, au5.i(pg4.y(arrayList, 1000, false, null, false), photo), "100_100", null, null, zt5.i(photo.sizes), 0L, null, storyItem, 0);
        }
    }
}
