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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public abstract class epb {
    public static cd5 b;
    public static cd5 c;
    public static cd5 d;
    public static Paint e;
    public static RectF f;
    public static Paint g;
    public static Paint h;
    public static vmd i;
    public static int j;
    public static BitmapDrawable m;
    public static final cd5[] a = new cd5[2];
    public static final Paint[] k = new Paint[2];
    public static final int[] l = new int[2];
    public static final RectF n = new RectF();
    public static final px o = new px((byte) 10);
    public static final RectF p = new RectF();
    private static final Path q = new Path();
    public static final Matrix r = new Matrix();
    public static final PathMeasure s = new PathMeasure();
    private static final Path t = new Path();

    public static void a(j4b j4bVar) {
        String M0 = oo6.M0(2131743249, null);
        if (M0.indexOf("…") <= 0) {
            j4bVar.l(M0, false);
            return;
        }
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(M0);
        sde sdeVar = new sde();
        valueOf.setSpan(sdeVar, valueOf.length() - 1, valueOf.length(), 0);
        sdeVar.a = j4bVar;
        sdeVar.n = true;
        j4bVar.l(valueOf, false);
    }

    public static void b(TL_stories.StoryItem storyItem, TLRPC.User user) {
        if (user == null || storyItem.dialogId != aee.h(aee.w0).n || v(storyItem)) {
            return;
        }
        TL_stories.StoryViews storyViews = storyItem.views;
        if (storyViews == null) {
            storyViews = new TL_stories.TL_storyViews();
            storyItem.views = storyViews;
        }
        if (storyViews.views_count == 0) {
            storyViews.views_count = 1;
            storyViews.recent_viewers.add(Long.valueOf(user.id));
        }
    }

    public static void c(bqd bqdVar) {
        if (e == null) {
            Paint paint = new Paint(1);
            e = paint;
            paint.setStyle(Paint.Style.STROKE);
            e.setStrokeWidth(an.O(1.3f));
            e.setStrokeCap(Paint.Cap.ROUND);
        }
        int u0 = fqd.u0(fqd.X5, bqdVar);
        if (j != u0) {
            j = u0;
            float B = an.B(u0);
            if (B >= 0.721f) {
                e.setColor(fr2.f(0.2f, u0, -16777216));
                return;
            }
            Paint paint2 = e;
            if (B < 0.25f) {
                paint2.setColor(fr2.f(0.2f, u0, -1));
            } else {
                paint2.setColor(fr2.f(0.44f, u0, -1));
            }
        }
    }

    public static void d(bqd bqdVar, boolean z) {
        Paint[] paintArr = k;
        if (paintArr[z ? 1 : 0] == null) {
            Paint paint = new Paint(1);
            paintArr[z ? 1 : 0] = paint;
            paint.setStyle(Paint.Style.STROKE);
            paintArr[z ? 1 : 0].setStrokeWidth(an.O(1.3f));
            paintArr[z ? 1 : 0].setStrokeCap(Paint.Cap.ROUND);
        }
        int u0 = fqd.u0(!z ? fqd.m8 : fqd.G8, bqdVar);
        int[] iArr = l;
        if (iArr[z ? 1 : 0] != u0) {
            iArr[z ? 1 : 0] = u0;
            float B = an.B(u0);
            if (B >= 0.721f) {
                paintArr[z ? 1 : 0].setColor(fr2.f(0.2f, u0, -16777216));
            } else if (B < 0.25f) {
                paintArr[z ? 1 : 0].setColor(fr2.f(0.2f, u0, -1));
            } else {
                paintArr[z ? 1 : 0].setColor(fr2.f(0.44f, u0, -1));
            }
        }
    }

    public static SpannableStringBuilder e(Object[] objArr, int i2, boolean z) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").append((CharSequence) oo6.a0(null, null, i2, objArr));
        gr2 gr2Var = new gr2(R.drawable.msg_mini_bomb, 0);
        if (z) {
            gr2Var.L = 0.8f;
            gr2Var.M = 0.8f;
        } else {
            gr2Var.n = -1;
        }
        spannableStringBuilder.setSpan(gr2Var, 0, 1, 0);
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder f() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").append((CharSequence) oo6.M0(2131744188, null));
        spannableStringBuilder.setSpan(new gr2(R.drawable.msg_mini_replystory2, 0), 0, 1, 0);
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

    public static void h(long j2, Canvas canvas, ImageReceiver imageReceiver, bpb bpbVar) {
        i(j2, canvas, imageReceiver, aee.h(aee.w0).e() != j2 && wp7.w1(aee.w0).S1().J(j2), bpbVar);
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
    public static void i(long j2, Canvas canvas, ImageReceiver imageReceiver, boolean z, bpb bpbVar) {
        int r2;
        int i2;
        float Y1;
        float f2;
        int i3;
        nob nobVar;
        float f3;
        float f4;
        float f5;
        int i4;
        Canvas canvas2;
        RectF rectF;
        int i5;
        float f6;
        ImageReceiver imageReceiver2;
        bpb bpbVar2;
        boolean z2;
        float f7;
        nob nobVar2;
        ImageReceiver imageReceiver3;
        bpb bpbVar3;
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
        cd5 cd5Var;
        float z9;
        nob S1 = wp7.w1(aee.w0).S1();
        boolean z10 = bpbVar.b;
        boolean z11 = bpbVar.E;
        RectF rectF3 = bpbVar.F;
        if (bpbVar.x != j2) {
            bpbVar.x = j2;
            bpbVar.g();
            z10 = false;
        }
        boolean z12 = S1.j.get(j2, 0) == 1;
        boolean z13 = xg2.b0(aee.w0, j2) && !bpbVar.D;
        boolean z14 = bpbVar.r ? !S1.h.isEmpty() : z;
        if (bpbVar.d != null) {
            S1.D(bpbVar.c, j2);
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
            if (bpbVar.a) {
                r2 = 2;
            } else {
                r2 = S1.D(bpbVar.c, j2);
                if (r2 != 0) {
                    i2 = 1;
                }
            }
            i2 = 2;
        } else {
            r2 = r(S1, j2);
            i2 = r2;
        }
        int i6 = bpbVar.z;
        if (i6 != 0) {
            r2 = i6;
            i2 = r2;
        }
        int i7 = bpbVar.y;
        if (i7 != i2) {
            if (i7 == 3) {
                z10 = true;
            }
            if (i2 == 3) {
                bpbVar.q = r2;
                bpbVar.t = 0.0f;
            }
            if (z10) {
                bpbVar.A = i7;
                bpbVar.y = i2;
                bpbVar.B = 0.0f;
            } else {
                bpbVar.y = i2;
                bpbVar.B = 1.0f;
            }
        }
        o71 o71Var = bpbVar.H;
        float a2 = o71Var != null ? o71Var.a(0.08f) : 1.0f;
        if (bpbVar.C != z12 && z12) {
            bpbVar.K = 1.0f;
            bpbVar.L = false;
        }
        bpbVar.C = z12;
        if (bpbVar.y == 0 && bpbVar.B == 1.0f) {
            imageReceiver.j0(rectF3);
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
        float f13 = S1.G(bpbVar.x) ? bpbVar.e : 0.0f;
        float f14 = bpbVar.B;
        if (f14 != 1.0f) {
            f14 = c93.f.getInterpolation(f14);
        }
        float f15 = f14;
        if (!z11 || bpbVar.v) {
            int i8 = bpbVar.A;
            int i9 = bpbVar.q;
            if (i8 == 3) {
                i8 = i9;
            }
            int M = i8 == 2 ? an.M(3.0f) : i8 == 1 ? an.M(4.0f) : 0;
            int i10 = bpbVar.y;
            int i11 = bpbVar.q;
            if (i10 == 3) {
                i10 = i11;
            }
            Y1 = an.Y1(bpbVar.B, M, i10 == 2 ? an.M(3.0f) : i10 == 1 ? an.M(4.0f) : 0);
        } else {
            Y1 = 0.0f;
        }
        RectF rectF4 = n;
        if (Y1 == 0.0f) {
            imageReceiver.j0(rectF3);
        } else {
            rectF4.set(rectF3);
            rectF4.inset(Y1, Y1);
            imageReceiver.j0(rectF4);
        }
        if (f13 > 0.0f) {
            f4 = 1.0f;
            nobVar = S1;
            rectF = rectF4;
            f2 = Y1;
            i3 = save;
            f3 = f13;
            i4 = r2;
            i5 = 3;
            f5 = 0.08f;
            canvas2 = canvas;
            canvas2.saveLayerAlpha(rectF4.left - an.M(15.0f), rectF4.top - an.M(15.0f), rectF4.right + an.M(15.0f), rectF4.bottom + an.M(15.0f), q28.d4, 31);
        } else {
            f2 = Y1;
            i3 = save;
            nobVar = S1;
            f3 = f13;
            f4 = 1.0f;
            f5 = 0.08f;
            i4 = r2;
            canvas2 = canvas;
            rectF = rectF4;
            i5 = 3;
        }
        int i12 = bpbVar.A;
        cd5[] cd5VarArr = a;
        if ((i12 == 1 && bpbVar.B != f4) || bpbVar.y == 1) {
            if (i4 == 2) {
                o(imageReceiver);
                cd5Var = b;
            } else if (i4 == i5) {
                q(imageReceiver);
                cd5Var = c;
            } else {
                t(imageReceiver, z11);
                cd5Var = cd5VarArr[z11 ? 1 : 0];
            }
            boolean z15 = bpbVar.A == 1 && bpbVar.B != f4;
            float f16 = (!z11 || bpbVar.v) ? 0.0f : -an.M(4.0f);
            if (z15) {
                z9 = (an.M(5.0f) * f15) + f16;
                cd5Var.c.setAlpha((int) ((f4 - f15) * bpbVar.u * 255.0f));
            } else {
                cd5Var.c.setAlpha((int) (bpbVar.u * 255.0f * f15));
                z9 = jl4.z(f4, f15, an.M(5.0f), f16);
            }
            float f17 = z9 + bpbVar.G;
            rectF.set(rectF3);
            rectF.inset(f17, f17);
            View view = imageReceiver.e;
            j(canvas2, bpbVar, cd5Var.c, z13);
        }
        int i13 = bpbVar.A;
        Paint[] paintArr = k;
        if (i13 == 2) {
            f6 = 1.0f;
        } else {
            f6 = 1.0f;
        }
        if (bpbVar.y != 2) {
            imageReceiver2 = imageReceiver;
            bpbVar2 = bpbVar;
            z2 = z13;
            f7 = 2.7f;
            nobVar2 = nobVar;
            if ((bpbVar2.A == i5 || bpbVar2.B == 1.0f) && bpbVar2.y != i5) {
                imageReceiver3 = imageReceiver2;
                bpbVar3 = bpbVar2;
            } else {
                if (bpbVar2.q == 1) {
                    t(imageReceiver2, z11);
                    paint = cd5VarArr[z11 ? 1 : 0].c;
                } else if (z11) {
                    d(bpbVar2.J, bpbVar2.o);
                    paint = paintArr[bpbVar2.o ? 1 : 0];
                } else {
                    c(bpbVar2.J);
                    paint = e;
                }
                paint.setAlpha((int) (f15 * 255.0f));
                if (bpbVar2.a) {
                    paint2 = t(imageReceiver2, z11);
                    paint2.setAlpha((int) (bpbVar2.u * 255.0f));
                    Paint o2 = o(imageReceiver2);
                    o2.setAlpha((int) (bpbVar2.u * 255.0f));
                    Paint q2 = q(imageReceiver2);
                    q2.setAlpha((int) (bpbVar2.u * 255.0f));
                    c(bpbVar2.J);
                    paint4 = o2;
                    paint3 = q2;
                } else {
                    paint2 = null;
                    paint3 = null;
                    paint4 = null;
                }
                if (bpbVar2.a) {
                    if (z11 && !bpbVar2.v) {
                        O = an.O(3.5f);
                        f9 = -O;
                    }
                    f9 = 0.0f;
                } else {
                    if (z11 && !bpbVar2.v) {
                        O = an.O(f7);
                        f9 = -O;
                    }
                    f9 = 0.0f;
                }
                if (bpbVar2.A != i5 || bpbVar2.B == 1.0f) {
                    paint.setAlpha((int) (bpbVar2.u * 255.0f * f15));
                    f10 = 1.0f;
                    z5 = jl4.z(1.0f, f15, an.M(5.0f), f9);
                } else {
                    z5 = (an.M(7.0f) * f15) + f9;
                    paint.setAlpha((int) ((1.0f - f15) * bpbVar2.u * 255.0f));
                    f10 = 1.0f;
                }
                float f18 = z5 + bpbVar2.G;
                rectF.set(rectF3);
                rectF.inset(f18, f18);
                boolean z16 = bpbVar2.a;
                if (z16 && bpbVar2.y == i5) {
                    float f19 = bpbVar2.t;
                    if (f19 != f10) {
                        float f20 = f19 + f5;
                        bpbVar2.t = f20;
                        if (f20 > f10) {
                            bpbVar2.t = f10;
                            f11 = f10;
                        } else {
                            f11 = f20;
                        }
                        float f21 = bpbVar2.e;
                        bpbVar2.e = f10 - f11;
                        m(canvas2, nobVar2, imageReceiver2, bpbVar2, paint, paint2, paint3, paint4, z2);
                        imageReceiver3 = imageReceiver2;
                        bpbVar3 = bpbVar2;
                        bpbVar3.e = f21;
                        if (imageReceiver3.e != null) {
                            imageReceiver3.invalidate();
                            imageReceiver3.e.invalidate();
                        }
                        canvas2 = canvas;
                    }
                }
                bpbVar3 = bpbVar2;
                Paint paint9 = paint4;
                imageReceiver3 = imageReceiver2;
                if (z16) {
                    int D = nobVar2.D(0, bpbVar3.x);
                    if (D == 2) {
                        paint2 = paint9;
                    } else if (D == i5) {
                        paint2 = paint3;
                    }
                    View view2 = imageReceiver3.e;
                    z6 = bpbVar3.L;
                    float f22 = bpbVar3.K;
                    if (z6) {
                        z4 = false;
                        float f23 = f22 - 0.016f;
                        bpbVar3.K = f23;
                        if (f23 < 0.0f) {
                            bpbVar3.K = 0.0f;
                            z3 = true;
                            bpbVar3.L = true;
                            bpbVar3.M += 1.152f;
                            view2.invalidate();
                            z7 = bpbVar3.L;
                            float f24 = bpbVar3.M;
                            float f25 = bpbVar3.K;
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
                                canvas.drawArc(rectF2, bpbVar3.M + f28, ((22.5f + f28) - 10.0f) - f28, false, paint2);
                            }
                            canvas2 = canvas;
                            imageReceiver3.g(canvas2);
                            bpbVar3.w = f3 > 0.5f ? z3 : z4;
                            if (f13 > 0.0f) {
                                float f29 = f2 + bpbVar3.G;
                                rectF2.set(rectF3);
                                rectF2.inset(f29, f29);
                                k(f3, 0.0f, canvas2, rectF2, imageReceiver3.U0);
                            }
                            f8 = bpbVar3.B;
                            if (f8 != 1.0f) {
                                float f30 = (an.t / 250.0f) + f8;
                                bpbVar3.B = f30;
                                if (f30 > 1.0f) {
                                    bpbVar3.B = 1.0f;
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
                        bpbVar3.K = f31;
                        if (f31 >= 1.0f) {
                            bpbVar3.K = 1.0f;
                            z4 = false;
                            bpbVar3.L = false;
                        } else {
                            z4 = false;
                        }
                    }
                    z3 = true;
                    bpbVar3.M += 1.152f;
                    view2.invalidate();
                    z7 = bpbVar3.L;
                    float f242 = bpbVar3.M;
                    float f252 = bpbVar3.K;
                    if (z7) {
                    }
                    while (r9 < 16) {
                    }
                    canvas2 = canvas;
                    imageReceiver3.g(canvas2);
                    bpbVar3.w = f3 > 0.5f ? z3 : z4;
                    if (f13 > 0.0f) {
                    }
                    f8 = bpbVar3.B;
                    if (f8 != 1.0f) {
                    }
                    if (i3 != 0) {
                    }
                }
                paint2 = paint;
                View view22 = imageReceiver3.e;
                z6 = bpbVar3.L;
                float f222 = bpbVar3.K;
                if (z6) {
                }
                z3 = true;
                bpbVar3.M += 1.152f;
                view22.invalidate();
                z7 = bpbVar3.L;
                float f2422 = bpbVar3.M;
                float f2522 = bpbVar3.K;
                if (z7) {
                }
                while (r9 < 16) {
                }
                canvas2 = canvas;
                imageReceiver3.g(canvas2);
                bpbVar3.w = f3 > 0.5f ? z3 : z4;
                if (f13 > 0.0f) {
                }
                f8 = bpbVar3.B;
                if (f8 != 1.0f) {
                }
                if (i3 != 0) {
                }
            }
            rectF2 = rectF;
            z4 = false;
            z3 = true;
            imageReceiver3.g(canvas2);
            bpbVar3.w = f3 > 0.5f ? z3 : z4;
            if (f13 > 0.0f) {
            }
            f8 = bpbVar3.B;
            if (f8 != 1.0f) {
            }
            if (i3 != 0) {
            }
        }
        boolean z17 = i13 == 2 && bpbVar.B != f6;
        if (z11) {
            d(bpbVar.J, bpbVar.o);
            paint5 = paintArr[bpbVar.o ? 1 : 0];
        } else {
            c(bpbVar.J);
            paint5 = e;
        }
        Paint paint10 = paint5;
        if (bpbVar.a) {
            Paint t2 = t(imageReceiver, z11);
            t2.setAlpha((int) (bpbVar.u * 255.0f));
            paint6 = o(imageReceiver);
            paint6.setAlpha((int) (bpbVar.u * 255.0f));
            Paint q3 = q(imageReceiver);
            q3.setAlpha((int) (bpbVar.u * 255.0f));
            c(bpbVar.J);
            paint8 = q3;
            paint7 = t2;
        } else {
            paint6 = null;
            paint7 = null;
            paint8 = null;
        }
        if (bpbVar.a) {
            if (z11 && !bpbVar.v) {
                O2 = an.O(3.5f);
                f12 = -O2;
            }
            f12 = 0.0f;
        } else {
            if (z11 && !bpbVar.v) {
                O2 = an.O(2.7f);
                f12 = -O2;
            }
            f12 = 0.0f;
        }
        if (z17) {
            z8 = (an.M(5.0f) * f15) + f12;
            paint10.setAlpha((int) (bpbVar.u * 255.0f * (1.0f - f15)));
            f7 = 2.7f;
        } else {
            paint10.setAlpha((int) (bpbVar.u * 255.0f * f15));
            f7 = 2.7f;
            z8 = jl4.z(1.0f, f15, an.M(5.0f), f12);
        }
        float f32 = z8 + bpbVar.G;
        rectF.set(rectF3);
        rectF.inset(f32, f32);
        imageReceiver2 = imageReceiver;
        if (bpbVar.a) {
            nobVar2 = nobVar;
            Paint paint11 = paint6;
            bpbVar2 = bpbVar;
            z2 = z13;
            m(canvas2, nobVar2, imageReceiver2, bpbVar2, paint10, paint7, paint8, paint11, z2);
        } else {
            bpbVar2 = bpbVar;
            z2 = z13;
            nobVar2 = nobVar;
            View view3 = imageReceiver2.e;
            j(canvas2, bpbVar2, paint10, z2);
        }
        if (bpbVar2.A == i5) {
        }
        imageReceiver3 = imageReceiver2;
        bpbVar3 = bpbVar2;
        rectF2 = rectF;
        z4 = false;
        z3 = true;
        imageReceiver3.g(canvas2);
        bpbVar3.w = f3 > 0.5f ? z3 : z4;
        if (f13 > 0.0f) {
        }
        f8 = bpbVar3.B;
        if (f8 != 1.0f) {
        }
        if (i3 != 0) {
        }
    }

    public static void j(Canvas canvas, bpb bpbVar, Paint paint, boolean z) {
        RectF rectF = n;
        if (z) {
            RectF rectF2 = p;
            rectF2.set(rectF);
            rectF2.inset(an.M(0.5f), an.M(0.5f));
            canvas.drawRoundRect(rectF2, an.M(18.0f), an.M(18.0f), paint);
            return;
        }
        float f2 = bpbVar.f;
        if (f2 == 0.0f) {
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, paint);
        } else {
            canvas.drawArc(rectF, (f2 / 2.0f) + 360.0f, 360.0f - f2, false, paint);
        }
    }

    public static void k(float f2, float f3, Canvas canvas, RectF rectF, boolean z) {
        Canvas canvas2;
        if (i == null) {
            i = new vmd(oo6.M0(2131748464, null), 9.66f, an.o());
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
        h.setColor(fqd.q1(f2, fqd.v0(null, fqd.Xk, false)));
        float Y1 = an.Y1(f3, an.M(4.66f), an.M(7.0f));
        float j2 = i.j() + Y1 + Y1;
        float Y12 = an.Y1(f3, an.M(15.0f), an.M(18.0f));
        float M = an.M(2.0f);
        canvas.save();
        float f4 = j2 / 2.0f;
        float f5 = 0.8f * Y12;
        float f6 = Y12 * 0.2f;
        f.set((rectF.centerX() - f4) - M, (rectF.bottom - f5) - M, rectF.centerX() + f4 + M, rectF.bottom + f6 + M);
        float V1 = an.V1(0.7f, 1.0f, f2);
        canvas.scale(V1, V1, f.centerX(), f.centerY());
        RectF rectF2 = f;
        an.j3(rectF2, f2, rectF2.centerX(), rectF2.centerY());
        RectF rectF3 = f;
        canvas.drawRoundRect(rectF3, rectF3.height() / 2.0f, f.height() / 2.0f, g);
        if (z) {
            f.set(rectF.centerX() - f4, rectF.bottom - f5, rectF.centerX() + f4, rectF.bottom + f6);
            RectF rectF4 = f;
            canvas.drawRoundRect(rectF4, rectF4.height() / 2.0f, f.height() / 2.0f, h);
            vmd vmdVar = i;
            RectF rectF5 = f;
            canvas2 = canvas;
            vmdVar.c(rectF5.left + Y1, rectF5.centerY(), f2, -1, canvas2);
        } else {
            canvas2 = canvas;
        }
        canvas2.restore();
    }

    public static void l(Canvas canvas, RectF rectF, Paint paint, float f2, float f3, bpb bpbVar, boolean z) {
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
        if (!bpbVar.k) {
            if (bpbVar.l) {
                float f6 = bpbVar.f;
                g(canvas, rectF, paint, f2, f3, ((-f6) / 2.0f) + 180.0f, (f6 / 2.0f) + 180.0f);
                return;
            } else if (f2 < 90.0f) {
                g(canvas, rectF, paint, f2, f3, bpbVar.g, bpbVar.h);
                return;
            } else {
                g(canvas, rectF, paint, f2, f3, -bpbVar.i, bpbVar.j);
                return;
            }
        }
        boolean z2 = bpbVar.m;
        if (!z2 && !bpbVar.l) {
            float f7 = bpbVar.f;
            if (f2 < 90.0f) {
                g(canvas, rectF, paint, f2, f3, (-f7) / 2.0f, f7 / 2.0f);
                return;
            } else {
                g(canvas, rectF, paint, f2, f3, ((-f7) / 2.0f) + 180.0f, (f7 / 2.0f) + 180.0f);
                return;
            }
        }
        if (bpbVar.l) {
            float f8 = bpbVar.f;
            g(canvas, rectF, paint, f2, f3, ((-f8) / 2.0f) + 180.0f, (f8 / 2.0f) + 180.0f);
        } else if (!z2) {
            canvas.drawArc(rectF, f2, f3 - f2, false, paint);
        } else {
            float f9 = bpbVar.f;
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
    public static void m(Canvas canvas, nob nobVar, ImageReceiver imageReceiver, bpb bpbVar, Paint paint, Paint paint2, Paint paint3, Paint paint4, boolean z) {
        Paint paint5;
        RectF rectF;
        int max;
        Paint paint6;
        bpb bpbVar2 = bpbVar;
        bqd bqdVar = bpbVar2.J;
        boolean z2 = bpbVar2.E;
        c(bqdVar);
        d(bpbVar2.J, bpbVar2.o);
        long j2 = bpbVar2.s;
        int i2 = 0;
        int D = j2 != 0 ? nobVar.D(0, j2) : nobVar.D(0, bpbVar2.x);
        int i3 = 2;
        bpbVar2.n = D == 0 ? (byte) 2 : (byte) 1;
        TL_stories.PeerStories x = nobVar.x(bpbVar2.x);
        ArrayList arrayList = nobVar.h;
        if (x == null) {
            x = nobVar.y(bpbVar2.x);
        }
        TL_stories.PeerStories peerStories = x;
        int size = bpbVar2.r ? arrayList.size() : (peerStories == null || peerStories.stories.size() == 1) ? 1 : peerStories.stories.size();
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
            paint5 = z2 ? paintArr[bpbVar2.o ? 1 : 0] : e;
        }
        Paint paint7 = paint5;
        RectF rectF2 = n;
        if (size <= 1) {
            long j3 = bpbVar2.x;
            TL_stories.PeerStories peerStories2 = (TL_stories.PeerStories) nobVar.i.f(j3);
            if (peerStories2 == null) {
                peerStories2 = nobVar.y(j3);
            }
            if (peerStories2 != null) {
                if (j3 != aee.h(nobVar.a).e() || Utilities.x((Collection) nobVar.b.f(j3))) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= peerStories2.stories.size()) {
                            break;
                        }
                        TL_stories.StoryItem storyItem = peerStories2.stories.get(i4);
                        if (storyItem != null) {
                            if (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream) {
                                i2 = 2;
                                break;
                            } else if (storyItem.id > peerStories2.max_read_id) {
                                break;
                            }
                        }
                        i4++;
                    }
                }
                i2 = 1;
            }
            Paint paint8 = i2 == 2 ? paint3 : paint7 == b.c ? paint4 : i2 == 1 ? paint2 : paint;
            l(canvas, rectF2, paint8, -90.0f, 90.0f, bpbVar2, z);
            l(canvas, rectF2, paint8, 90.0f, 270.0f, bpbVar, z);
            float f2 = bpbVar.e;
            if (f2 == 1.0f || paint8 == paint7) {
                return;
            }
            paint7.setAlpha((int) ((1.0f - f2) * 255.0f));
            l(canvas, rectF2, paint7, -90.0f, 90.0f, bpbVar, z);
            l(canvas, rectF2, paint7, 90.0f, 270.0f, bpbVar, z);
            paint7.setAlpha(q28.d4);
            return;
        }
        Paint paint9 = paint7;
        float f3 = 360.0f / size;
        float f4 = (size > 20 ? 3 : 5) * bpbVar2.e;
        if (f4 > f3) {
            f4 = 0.0f;
        }
        float f5 = f4;
        if (bpbVar2.r) {
            rectF = rectF2;
            max = 0;
        } else {
            rectF = rectF2;
            max = Math.max(peerStories.max_read_id, nobVar.f.get(bpbVar2.x, 0));
        }
        int i5 = 0;
        while (i5 < size) {
            Paint paint10 = z2 ? paintArr[bpbVar2.o ? 1 : 0] : e;
            if (bpbVar2.r) {
                int D2 = nobVar.D(i2, cm3.n(((TL_stories.PeerStories) arrayList.get((size - 1) - i5)).peer));
                if (D2 != i3) {
                    if (D2 != 3) {
                    }
                    paint10 = paint3;
                }
                paint10 = paint4;
            } else {
                if (i5 < peerStories.stories.size()) {
                    if (peerStories.stories.get(i5).justUploaded || peerStories.stories.get(i5).id > max) {
                        if (!(peerStories.stories.get(i5).media instanceof TLRPC.TL_messageMediaVideoStream)) {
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
            l(canvas, rectF3, paint12, f8, f9, bpbVar, z);
            RectF rectF4 = rectF3;
            if (bpbVar.e == 1.0f || paint12 == paint11) {
                paint6 = paint11;
            } else {
                paint11.getStrokeWidth();
                paint11.setAlpha((int) ((1.0f - bpbVar.e) * 255.0f));
                l(canvas, rectF4, paint11, f8, f9, bpbVar, z);
                rectF4 = rectF4;
                paint6 = paint11;
                paint6.setAlpha(q28.d4);
            }
            i5 = i7 + 1;
            bpbVar2 = bpbVar;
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
    public static ey0 n(TL_stories.PeerStories peerStories, Runnable runnable) {
        TL_stories.StoryItem storyItem;
        TLRPC.Photo photo;
        ArrayList<TLRPC.PhotoSize> arrayList;
        ey0 ey0Var;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Photo photo2;
        ArrayList<TLRPC.PhotoSize> arrayList2;
        if (peerStories == null || peerStories.stories.isEmpty() || cm3.n(peerStories.peer) == aee.h(aee.w0).n) {
            runnable.run();
            return null;
        }
        nob nobVar = wp7.w1(aee.w0).j0;
        int i2 = nobVar.f.get(cm3.n(peerStories.peer));
        int i3 = 0;
        while (true) {
            if (i3 >= peerStories.stories.size()) {
                storyItem = null;
                break;
            }
            if (peerStories.stories.get(i3).id > i2) {
                storyItem = peerStories.stories.get(i3);
                break;
            }
            i3++;
        }
        if (storyItem == null) {
            storyItem = peerStories.stories.get(0);
        }
        TL_stories.StoryItem storyItem2 = storyItem;
        TLRPC.MessageMedia messageMedia2 = storyItem2.media;
        if (messageMedia2 == null) {
            photo = null;
        } else {
            if (messageMedia2.document != null) {
                gk4.I(aee.w0);
                File M = gk4.M(storyItem2.media.document, "", false, true);
                if (M != null && M.exists()) {
                    runnable.run();
                    return null;
                }
                gk4.I(aee.w0);
                File M2 = gk4.M(storyItem2.media.document, "", true, true);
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
                long n2 = cm3.n(peerStories.peer);
                ey0Var = new ey0();
                ey0Var.b = false;
                ey0Var.a = n2;
                ey0Var.c = nobVar;
                ey0Var.d = new yob(ey0Var, runnable, (byte) 4);
                Runnable[] runnableArr = {r2};
                yob yobVar = new yob(runnableArr, ey0Var, (byte) 5);
                an.i3(yobVar, 3000L);
                apb apbVar = new apb(runnableArr, ey0Var);
                ey0Var.e = apbVar;
                apbVar.C1 = true;
                apbVar.H();
                String s2 = s();
                messageMedia = storyItem2.media;
                if (messageMedia == null) {
                    TLRPC.Document document = messageMedia.document;
                    if (document != null) {
                        ((apb) ey0Var.e).Y(mz5.b(document), s2.concat("_pframe"), null, null, null, 0L, null, storyItem2, 0);
                        return ey0Var;
                    }
                    photo2 = messageMedia.photo;
                } else {
                    photo2 = null;
                }
                if (photo2 != null || (arrayList2 = photo2.sizes) == null) {
                    ((yob) ey0Var.d).run();
                    return null;
                }
                ((apb) ey0Var.e).X(null, null, mz5.i(gk4.y(arrayList2, ConnectionsManager.DEFAULT_DATACENTER_ID, false, null, false), photo2), s2, null, null, null, 0L, null, storyItem2, 0);
                return ey0Var;
            }
            photo = messageMedia2.photo;
        }
        if (photo == null || (arrayList = photo.sizes) == null) {
            runnable.run();
            return null;
        }
        TLRPC.PhotoSize y = gk4.y(arrayList, ConnectionsManager.DEFAULT_DATACENTER_ID, false, null, false);
        gk4.I(aee.w0);
        File M3 = gk4.M(y, "", false, true);
        if (M3 != null && M3.exists()) {
            runnable.run();
            return null;
        }
        long n22 = cm3.n(peerStories.peer);
        ey0Var = new ey0();
        ey0Var.b = false;
        ey0Var.a = n22;
        ey0Var.c = nobVar;
        ey0Var.d = new yob(ey0Var, runnable, (byte) 4);
        Runnable[] runnableArr2 = {yobVar};
        yob yobVar2 = new yob(runnableArr2, ey0Var, (byte) 5);
        an.i3(yobVar2, 3000L);
        apb apbVar2 = new apb(runnableArr2, ey0Var);
        ey0Var.e = apbVar2;
        apbVar2.C1 = true;
        apbVar2.H();
        String s22 = s();
        messageMedia = storyItem2.media;
        if (messageMedia == null) {
        }
        if (photo2 != null) {
        }
        ((yob) ey0Var.d).run();
        return null;
    }

    public static Paint o(ImageReceiver imageReceiver) {
        if (b == null) {
            cd5 cd5Var = new cd5();
            b = cd5Var;
            cd5Var.a = true;
            cd5Var.b = true;
            cd5Var.d(fqd.v0(null, fqd.Uk, false), fqd.v0(null, fqd.Vk, false), 0, 0);
            b.c.setStrokeWidth(an.O(2.0f));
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
        Bitmap createBitmap = Bitmap.createBitmap(360, q28.J2, Bitmap.Config.ARGB_8888);
        createBitmap.eraseColor(-7829368);
        Canvas canvas = new Canvas(createBitmap);
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(15.0f);
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setColor(fr2.p(-16777216, 100));
        canvas.drawText("expired", 180.0f, 86.0f, textPaint);
        canvas.drawText("story", 180.0f, 106.0f, textPaint);
        BitmapDrawable bitmapDrawable2 = new BitmapDrawable(createBitmap);
        m = bitmapDrawable2;
        return bitmapDrawable2;
    }

    public static Paint q(ImageReceiver imageReceiver) {
        if (c == null) {
            cd5 cd5Var = new cd5();
            c = cd5Var;
            cd5Var.a = true;
            cd5Var.b = true;
            cd5Var.d(fqd.v0(null, fqd.Wk, false), fqd.v0(null, fqd.Xk, false), 0, 0);
            c.c.setStrokeWidth(an.O(2.0f));
            c.c.setStyle(Paint.Style.STROKE);
            c.c.setStrokeCap(Paint.Cap.ROUND);
        }
        c.b(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), imageReceiver.w());
        return c.c;
    }

    public static int r(nob nobVar, long j2) {
        TLRPC.TL_recentStory tL_recentStory;
        TLRPC.TL_recentStory tL_recentStory2;
        if (j2 == 0) {
            return 0;
        }
        int i2 = aee.w0;
        if (j2 <= 0) {
            TLRPC.Chat O0 = wp7.w1(i2).O0(Long.valueOf(-j2));
            if (O0 == null || (tL_recentStory = O0.stories_max_id) == null || tL_recentStory.max_id <= 0 || O0.stories_unavailable) {
                return 0;
            }
            int i3 = nobVar.f.get(j2, 0);
            TLRPC.TL_recentStory tL_recentStory3 = O0.stories_max_id;
            if (tL_recentStory3.live) {
                return 3;
            }
            return tL_recentStory3.max_id > i3 ? 1 : 2;
        }
        TLRPC.User b2 = wp7.w1(i2).b2(Long.valueOf(j2));
        if (j2 == aee.h(aee.w0).n || b2 == null || (tL_recentStory2 = b2.stories_max_id) == null || tL_recentStory2.max_id <= 0 || b2.stories_unavailable) {
            return 0;
        }
        int i4 = nobVar.f.get(j2, 0);
        TLRPC.TL_recentStory tL_recentStory4 = b2.stories_max_id;
        if (tL_recentStory4.live) {
            return 3;
        }
        return tL_recentStory4.max_id > i4 ? 1 : 2;
    }

    public static String s() {
        int max = (int) (Math.max(an.f1().x, an.f1().y) / an.p);
        return jl4.o(max, max, "_");
    }

    public static Paint t(ImageReceiver imageReceiver, boolean z) {
        cd5[] cd5VarArr = a;
        if (cd5VarArr[z ? 1 : 0] == null) {
            cd5 cd5Var = new cd5();
            cd5VarArr[z ? 1 : 0] = cd5Var;
            cd5Var.a = true;
            cd5Var.b = true;
            if (z) {
                cd5Var.d(fqd.v0(null, fqd.Sk, false), fqd.v0(null, fqd.Tk, false), 0, 0);
            } else {
                cd5Var.d(fqd.v0(null, fqd.Qk, false), fqd.v0(null, fqd.Rk, false), 0, 0);
            }
            cd5VarArr[z ? 1 : 0].c.setStrokeWidth(an.O(2.0f));
            cd5VarArr[z ? 1 : 0].c.setStyle(Paint.Style.STROKE);
            cd5VarArr[z ? 1 : 0].c.setStrokeCap(Paint.Cap.ROUND);
        }
        cd5VarArr[z ? 1 : 0].b(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), imageReceiver.w());
        return cd5VarArr[z ? 1 : 0].c;
    }

    public static CharSequence u(TextView textView, boolean z) {
        String M0 = z ? oo6.M0(2131744122, null) : oo6.M0(2131743249, null);
        if (M0.indexOf("…") <= 0) {
            return M0;
        }
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(M0);
        sde sdeVar = new sde();
        valueOf.setSpan(sdeVar, valueOf.length() - 1, valueOf.length(), 0);
        sdeVar.a = textView;
        sdeVar.n = false;
        return valueOf;
    }

    public static boolean v(TL_stories.StoryItem storyItem) {
        return storyItem != null && ConnectionsManager.getInstance(aee.w0).getCurrentTime() > storyItem.expire_date + 86400;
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
                imageReceiver.Y(mz5.c(gk4.y(document.thumbs, ConnectionsManager.DEFAULT_DATACENTER_ID, false, null, false), storyItem.media.document), "320_320", null, null, lz5.i(storyItem.media.document.thumbs), 0L, null, storyItem, 0);
                imageReceiver.a(new lvb(storyItem));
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
            createBitmap.eraseColor(fr2.f(0.2f, -16777216, -1));
            imageReceiver.e0(createBitmap);
            imageReceiver.a(new lvb(storyItem2));
            return;
        }
        if (photo == null || (arrayList = photo.sizes) == null) {
            imageReceiver.f();
            return;
        }
        TL_stories.StoryItem storyItem3 = storyItem2;
        imageReceiver.X(null, null, mz5.i(gk4.y(arrayList, ConnectionsManager.DEFAULT_DATACENTER_ID, false, null, false), photo), "320_320", null, null, lz5.i(photo.sizes), 0L, null, storyItem3, 0);
        imageReceiver.a(new lvb(storyItem3));
    }

    public static void y(ImageReceiver imageReceiver, TL_stories.StoryItem storyItem) {
        ArrayList<TLRPC.PhotoSize> arrayList;
        if (storyItem == null) {
            return;
        }
        TLRPC.MessageMedia messageMedia = storyItem.media;
        TLRPC.Document document = messageMedia.document;
        if (document != null) {
            imageReceiver.Y(mz5.c(gk4.y(document.thumbs, 1000, false, null, false), storyItem.media.document), "100_100", null, null, lz5.i(storyItem.media.document.thumbs), 0L, null, storyItem, 0);
            return;
        }
        TLRPC.Photo photo = messageMedia.photo;
        if (photo == null || (arrayList = photo.sizes) == null) {
            imageReceiver.f();
        } else {
            imageReceiver.X(null, null, mz5.i(gk4.y(arrayList, 1000, false, null, false), photo), "100_100", null, null, lz5.i(photo.sizes), 0L, null, storyItem, 0);
        }
    }
}
