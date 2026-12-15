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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public abstract class ugb {
    public static m75 b;
    public static m75 c;
    public static m75 d;
    public static Paint e;
    public static RectF f;
    public static Paint g;
    public static Paint h;
    public static xub i;
    public static int j;
    public static BitmapDrawable m;
    public static final m75[] a = new m75[2];
    public static final Paint[] k = new Paint[2];
    public static final int[] l = new int[2];
    public static final RectF n = new RectF();
    public static final pw o = new pw((byte) 10);
    public static final RectF p = new RectF();
    private static final Path q = new Path();
    public static final Matrix r = new Matrix();
    public static final PathMeasure s = new PathMeasure();
    private static final Path t = new Path();

    public static void a(yva yvaVar) {
        String M0 = ki6.M0(2131743358, null);
        if (M0.indexOf("…") <= 0) {
            yvaVar.l(M0, false);
            return;
        }
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(M0);
        zkc zkcVar = new zkc();
        valueOf.setSpan(zkcVar, valueOf.length() - 1, valueOf.length(), 0);
        zkcVar.a = yvaVar;
        zkcVar.n = true;
        yvaVar.l(valueOf, false);
    }

    public static void b(TL_stories.StoryItem storyItem, TLRPC.User user) {
        if (user == null || storyItem.dialogId != ilc.h(ilc.t0).n || v(storyItem)) {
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

    public static void c(cyb cybVar) {
        if (e == null) {
            Paint paint = new Paint(1);
            e = paint;
            paint.setStyle(Paint.Style.STROKE);
            e.setStrokeWidth(bm.O(1.3f));
            e.setStrokeCap(Paint.Cap.ROUND);
        }
        int u0 = gyb.u0(gyb.X5, cybVar);
        if (j != u0) {
            j = u0;
            float B = bm.B(u0);
            if (B >= 0.721f) {
                e.setColor(hp2.f(0.2f, u0, -16777216));
                return;
            }
            Paint paint2 = e;
            if (B < 0.25f) {
                paint2.setColor(hp2.f(0.2f, u0, -1));
            } else {
                paint2.setColor(hp2.f(0.44f, u0, -1));
            }
        }
    }

    public static void d(cyb cybVar, boolean z) {
        Paint[] paintArr = k;
        if (paintArr[z ? 1 : 0] == null) {
            Paint paint = new Paint(1);
            paintArr[z ? 1 : 0] = paint;
            paint.setStyle(Paint.Style.STROKE);
            paintArr[z ? 1 : 0].setStrokeWidth(bm.O(1.3f));
            paintArr[z ? 1 : 0].setStrokeCap(Paint.Cap.ROUND);
        }
        int u0 = gyb.u0(!z ? gyb.m8 : gyb.G8, cybVar);
        int[] iArr = l;
        if (iArr[z ? 1 : 0] != u0) {
            iArr[z ? 1 : 0] = u0;
            float B = bm.B(u0);
            if (B >= 0.721f) {
                paintArr[z ? 1 : 0].setColor(hp2.f(0.2f, u0, -16777216));
            } else if (B < 0.25f) {
                paintArr[z ? 1 : 0].setColor(hp2.f(0.2f, u0, -1));
            } else {
                paintArr[z ? 1 : 0].setColor(hp2.f(0.44f, u0, -1));
            }
        }
    }

    public static SpannableStringBuilder e(Object[] objArr, int i2, boolean z) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").append((CharSequence) ki6.a0(null, null, i2, objArr));
        ip2 ip2Var = new ip2(R.drawable.msg_mini_bomb, 0);
        if (z) {
            ip2Var.I = 0.8f;
            ip2Var.J = 0.8f;
        } else {
            ip2Var.n = -1;
        }
        spannableStringBuilder.setSpan(ip2Var, 0, 1, 0);
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder f() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").append((CharSequence) ki6.M0(2131744295, null));
        spannableStringBuilder.setSpan(new ip2(R.drawable.msg_mini_replystory2, 0), 0, 1, 0);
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

    public static void h(long j2, Canvas canvas, ImageReceiver imageReceiver, rgb rgbVar) {
        i(j2, canvas, imageReceiver, ilc.h(ilc.t0).e() != j2 && oj7.s1(ilc.t0).O1().J(j2), rgbVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:198:0x044d, code lost:
    
        if (r1 != 1) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0263, code lost:
    
        if (r35.B == 1.0f) goto L140;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:151:0x04d8  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x04df  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x04f9  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0515  */
    /* JADX WARN: Removed duplicated region for block: B:166:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x04ae A[LOOP:0: B:184:0x04aa->B:186:0x04ae, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x049a  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x046d  */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [int] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void i(long j2, Canvas canvas, ImageReceiver imageReceiver, boolean z, rgb rgbVar) {
        int r2;
        int i2;
        float X1;
        float f2;
        int i3;
        egb egbVar;
        float f3;
        float f4;
        float f5;
        int i4;
        Canvas canvas2;
        RectF rectF;
        int i5;
        float f6;
        ImageReceiver imageReceiver2;
        rgb rgbVar2;
        boolean z2;
        egb egbVar2;
        ImageReceiver imageReceiver3;
        rgb rgbVar3;
        RectF rectF2;
        boolean z3;
        boolean z4;
        xt5 xt5Var;
        float f7;
        Paint paint;
        Paint paint2;
        Paint paint3;
        Paint paint4;
        float O;
        float f8;
        float f9;
        float z5;
        boolean z6;
        boolean z7;
        ?? r9;
        float f10;
        Paint paint5;
        Paint paint6;
        Paint paint7;
        Paint paint8;
        float O2;
        float f11;
        float z8;
        m75 m75Var;
        float z9;
        egb O1 = oj7.s1(ilc.t0).O1();
        boolean z10 = rgbVar.b;
        boolean z11 = rgbVar.E;
        RectF rectF3 = rgbVar.F;
        if (rgbVar.x != j2) {
            rgbVar.x = j2;
            rgbVar.g();
            z10 = false;
        }
        boolean z12 = O1.j.get(j2, 0) == 1;
        boolean z13 = bf2.b0(ilc.t0, j2) && !rgbVar.D;
        boolean z14 = rgbVar.r ? !O1.h.isEmpty() : z;
        if (rgbVar.d != null) {
            O1.D(rgbVar.c, j2);
            z12 = false;
        }
        if (z12) {
            if (O1.J(j2)) {
                i2 = 3;
                z10 = false;
                r2 = 2;
            } else {
                r2 = r(O1, j2);
                i2 = 3;
                z10 = false;
            }
        } else if (z14) {
            if (rgbVar.a) {
                r2 = 2;
            } else {
                r2 = O1.D(rgbVar.c, j2);
                if (r2 != 0) {
                    i2 = 1;
                }
            }
            i2 = 2;
        } else {
            r2 = r(O1, j2);
            i2 = r2;
        }
        int i6 = rgbVar.z;
        if (i6 != 0) {
            r2 = i6;
            i2 = r2;
        }
        int i7 = rgbVar.y;
        if (i7 != i2) {
            if (i7 == 3) {
                z10 = true;
            }
            if (i2 == 3) {
                rgbVar.q = r2;
                rgbVar.t = 0.0f;
            }
            if (z10) {
                rgbVar.A = i7;
                rgbVar.y = i2;
                rgbVar.B = 0.0f;
            } else {
                rgbVar.y = i2;
                rgbVar.B = 1.0f;
            }
        }
        e61 e61Var = rgbVar.H;
        float a2 = e61Var != null ? e61Var.a(0.08f) : 1.0f;
        if (rgbVar.C != z12 && z12) {
            rgbVar.K = 1.0f;
            rgbVar.L = false;
        }
        rgbVar.C = z12;
        if (rgbVar.y == 0 && rgbVar.B == 1.0f) {
            imageReceiver.k0(rectF3);
            canvas.save();
            canvas.scale(a2, a2, rectF3.centerX(), rectF3.centerY());
            imageReceiver.h(canvas, null);
            canvas.restore();
            return;
        }
        int save = canvas.save();
        if (a2 != 1.0f) {
            canvas.scale(a2, a2, rectF3.centerX(), rectF3.centerY());
        }
        float f12 = O1.G(rgbVar.x) ? rgbVar.e : 0.0f;
        float f13 = rgbVar.B;
        if (f13 != 1.0f) {
            f13 = f73.f.getInterpolation(f13);
        }
        float f14 = f13;
        if (!z11 || rgbVar.v) {
            int i8 = rgbVar.A;
            int i9 = rgbVar.q;
            if (i8 == 3) {
                i8 = i9;
            }
            int M = i8 == 2 ? bm.M(3.0f) : i8 == 1 ? bm.M(4.0f) : 0;
            int i10 = rgbVar.y;
            int i11 = rgbVar.q;
            if (i10 == 3) {
                i10 = i11;
            }
            X1 = bm.X1(rgbVar.B, M, i10 == 2 ? bm.M(3.0f) : i10 == 1 ? bm.M(4.0f) : 0);
        } else {
            X1 = 0.0f;
        }
        RectF rectF4 = n;
        if (X1 == 0.0f) {
            imageReceiver.k0(rectF3);
        } else {
            rectF4.set(rectF3);
            rectF4.inset(X1, X1);
            imageReceiver.k0(rectF4);
        }
        if (f12 > 0.0f) {
            f4 = 1.0f;
            egbVar = O1;
            rectF = rectF4;
            f2 = X1;
            i3 = save;
            f3 = f12;
            i4 = r2;
            i5 = 3;
            f5 = 0.08f;
            canvas2 = canvas;
            canvas2.saveLayerAlpha(rectF4.left - bm.M(15.0f), rectF4.top - bm.M(15.0f), rectF4.right + bm.M(15.0f), rectF4.bottom + bm.M(15.0f), uv7.d4, 31);
        } else {
            f2 = X1;
            i3 = save;
            egbVar = O1;
            f3 = f12;
            f4 = 1.0f;
            f5 = 0.08f;
            i4 = r2;
            canvas2 = canvas;
            rectF = rectF4;
            i5 = 3;
        }
        int i12 = rgbVar.A;
        m75[] m75VarArr = a;
        if ((i12 == 1 && rgbVar.B != f4) || rgbVar.y == 1) {
            if (i4 == 2) {
                o(imageReceiver);
                m75Var = b;
            } else if (i4 == i5) {
                q(imageReceiver);
                m75Var = c;
            } else {
                t(imageReceiver, z11);
                m75Var = m75VarArr[z11 ? 1 : 0];
            }
            boolean z15 = rgbVar.A == 1 && rgbVar.B != f4;
            float f15 = (!z11 || rgbVar.v) ? 0.0f : -bm.M(4.0f);
            if (z15) {
                z9 = (bm.M(5.0f) * f14) + f15;
                m75Var.c.setAlpha((int) ((f4 - f14) * rgbVar.u * 255.0f));
            } else {
                m75Var.c.setAlpha((int) (rgbVar.u * 255.0f * f14));
                z9 = jo4.z(f4, f14, bm.M(5.0f), f15);
            }
            float f16 = z9 + rgbVar.G;
            rectF.set(rectF3);
            rectF.inset(f16, f16);
            View view = imageReceiver.e;
            j(canvas2, rgbVar, m75Var.c, z13);
        }
        int i13 = rgbVar.A;
        Paint[] paintArr = k;
        if (i13 == 2) {
            f6 = 1.0f;
        } else {
            f6 = 1.0f;
        }
        if (rgbVar.y != 2) {
            imageReceiver2 = imageReceiver;
            rgbVar2 = rgbVar;
            z2 = z13;
            egbVar2 = egbVar;
            if ((rgbVar2.A == i5 || rgbVar2.B == 1.0f) && rgbVar2.y != i5) {
                imageReceiver3 = imageReceiver2;
                rgbVar3 = rgbVar2;
                rectF2 = rectF;
                z3 = true;
                z4 = false;
            } else {
                if (rgbVar2.q == 1) {
                    t(imageReceiver2, z11);
                    paint = m75VarArr[z11 ? 1 : 0].c;
                } else if (z11) {
                    d(rgbVar2.J, rgbVar2.o);
                    paint = paintArr[rgbVar2.o ? 1 : 0];
                } else {
                    c(rgbVar2.J);
                    paint = e;
                }
                paint.setAlpha((int) (f14 * 255.0f));
                if (rgbVar2.a) {
                    paint2 = t(imageReceiver2, z11);
                    paint2.setAlpha((int) (rgbVar2.u * 255.0f));
                    Paint o2 = o(imageReceiver2);
                    o2.setAlpha((int) (rgbVar2.u * 255.0f));
                    Paint q2 = q(imageReceiver2);
                    q2.setAlpha((int) (rgbVar2.u * 255.0f));
                    c(rgbVar2.J);
                    paint4 = o2;
                    paint3 = q2;
                } else {
                    paint2 = null;
                    paint3 = null;
                    paint4 = null;
                }
                if (rgbVar2.a) {
                    if (z11 && !rgbVar2.v) {
                        O = bm.O(3.5f);
                        f8 = -O;
                    }
                    f8 = 0.0f;
                } else {
                    if (z11 && !rgbVar2.v) {
                        O = bm.O(2.7f);
                        f8 = -O;
                    }
                    f8 = 0.0f;
                }
                if (rgbVar2.A != i5 || rgbVar2.B == 1.0f) {
                    paint.setAlpha((int) (rgbVar2.u * 255.0f * f14));
                    f9 = 1.0f;
                    z5 = jo4.z(1.0f, f14, bm.M(5.0f), f8);
                } else {
                    z5 = (bm.M(7.0f) * f14) + f8;
                    paint.setAlpha((int) ((1.0f - f14) * rgbVar2.u * 255.0f));
                    f9 = 1.0f;
                }
                float f17 = z5 + rgbVar2.G;
                rectF.set(rectF3);
                rectF.inset(f17, f17);
                boolean z16 = rgbVar2.a;
                if (z16 && rgbVar2.y == i5) {
                    float f18 = rgbVar2.t;
                    if (f18 != f9) {
                        float f19 = f18 + f5;
                        rgbVar2.t = f19;
                        if (f19 > f9) {
                            rgbVar2.t = f9;
                            f10 = f9;
                        } else {
                            f10 = f19;
                        }
                        float f20 = rgbVar2.e;
                        rgbVar2.e = f9 - f10;
                        m(canvas2, egbVar2, imageReceiver2, rgbVar2, paint, paint2, paint3, paint4, z2);
                        imageReceiver3 = imageReceiver2;
                        rgbVar3 = rgbVar2;
                        rgbVar3.e = f20;
                        if (imageReceiver3.e != null) {
                            imageReceiver3.invalidate();
                            imageReceiver3.e.invalidate();
                        }
                        canvas2 = canvas;
                        rectF2 = rectF;
                        xt5Var = null;
                        z3 = true;
                        z4 = false;
                        imageReceiver3.h(canvas2, xt5Var);
                        rgbVar3.w = f3 > 0.5f ? z3 : z4;
                        if (f12 > 0.0f) {
                            float f21 = f2 + rgbVar3.G;
                            rectF2.set(rectF3);
                            rectF2.inset(f21, f21);
                            k(f3, 0.0f, canvas2, rectF2, imageReceiver3.R0);
                        }
                        f7 = rgbVar3.B;
                        if (f7 != 1.0f) {
                            float f22 = (bm.t / 250.0f) + f7;
                            rgbVar3.B = f22;
                            if (f22 > 1.0f) {
                                rgbVar3.B = 1.0f;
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
                }
                rgbVar3 = rgbVar2;
                Paint paint9 = paint3;
                Paint paint10 = paint4;
                imageReceiver3 = imageReceiver2;
                if (z16) {
                    int D = egbVar2.D(0, rgbVar3.x);
                    if (D == 2) {
                        paint2 = paint10;
                    } else if (D == i5) {
                        paint2 = paint9;
                    }
                    View view2 = imageReceiver3.e;
                    z6 = rgbVar3.L;
                    float f23 = rgbVar3.K;
                    if (z6) {
                        z4 = false;
                        float f24 = f23 - 0.016f;
                        rgbVar3.K = f24;
                        if (f24 < 0.0f) {
                            rgbVar3.K = 0.0f;
                            z3 = true;
                            rgbVar3.L = true;
                            rgbVar3.M += 1.152f;
                            view2.invalidate();
                            z7 = rgbVar3.L;
                            float f25 = rgbVar3.M;
                            float f26 = rgbVar3.K;
                            if (z7) {
                                float f27 = 360.0f * f26;
                                rectF2 = rectF;
                                canvas.drawArc(rectF2, f25, f27, false, paint2);
                            } else {
                                float f28 = f26 * (-360.0f);
                                rectF2 = rectF;
                                canvas.drawArc(rectF2, f25 + 360.0f, f28, false, paint2);
                            }
                            for (r9 = z4; r9 < 16; r9++) {
                                float f29 = (((float) r9) * 22.5f) + 10.0f;
                                canvas.drawArc(rectF2, rgbVar3.M + f29, ((22.5f + f29) - 10.0f) - f29, false, paint2);
                            }
                            canvas2 = canvas;
                        }
                    } else {
                        float f30 = f23 + 0.016f;
                        rgbVar3.K = f30;
                        if (f30 >= 1.0f) {
                            rgbVar3.K = 1.0f;
                            z4 = false;
                            rgbVar3.L = false;
                        } else {
                            z4 = false;
                        }
                    }
                    z3 = true;
                    rgbVar3.M += 1.152f;
                    view2.invalidate();
                    z7 = rgbVar3.L;
                    float f252 = rgbVar3.M;
                    float f262 = rgbVar3.K;
                    if (z7) {
                    }
                    while (r9 < 16) {
                    }
                    canvas2 = canvas;
                }
                paint2 = paint;
                View view22 = imageReceiver3.e;
                z6 = rgbVar3.L;
                float f232 = rgbVar3.K;
                if (z6) {
                }
                z3 = true;
                rgbVar3.M += 1.152f;
                view22.invalidate();
                z7 = rgbVar3.L;
                float f2522 = rgbVar3.M;
                float f2622 = rgbVar3.K;
                if (z7) {
                }
                while (r9 < 16) {
                }
                canvas2 = canvas;
            }
            xt5Var = null;
            imageReceiver3.h(canvas2, xt5Var);
            rgbVar3.w = f3 > 0.5f ? z3 : z4;
            if (f12 > 0.0f) {
            }
            f7 = rgbVar3.B;
            if (f7 != 1.0f) {
            }
            if (i3 != 0) {
            }
        }
        boolean z17 = i13 == 2 && rgbVar.B != f6;
        if (z11) {
            d(rgbVar.J, rgbVar.o);
            paint5 = paintArr[rgbVar.o ? 1 : 0];
        } else {
            c(rgbVar.J);
            paint5 = e;
        }
        Paint paint11 = paint5;
        if (rgbVar.a) {
            paint6 = t(imageReceiver, z11);
            paint6.setAlpha((int) (rgbVar.u * 255.0f));
            Paint o3 = o(imageReceiver);
            o3.setAlpha((int) (rgbVar.u * 255.0f));
            Paint q3 = q(imageReceiver);
            q3.setAlpha((int) (rgbVar.u * 255.0f));
            c(rgbVar.J);
            paint8 = o3;
            paint7 = q3;
        } else {
            paint6 = null;
            paint7 = null;
            paint8 = null;
        }
        if (rgbVar.a) {
            if (z11 && !rgbVar.v) {
                O2 = bm.O(3.5f);
                f11 = -O2;
            }
            f11 = 0.0f;
        } else {
            if (z11 && !rgbVar.v) {
                O2 = bm.O(2.7f);
                f11 = -O2;
            }
            f11 = 0.0f;
        }
        if (z17) {
            z8 = (bm.M(5.0f) * f14) + f11;
            paint11.setAlpha((int) ((1.0f - f14) * rgbVar.u * 255.0f));
        } else {
            paint11.setAlpha((int) (rgbVar.u * 255.0f * f14));
            z8 = jo4.z(1.0f, f14, bm.M(5.0f), f11);
        }
        float f31 = z8 + rgbVar.G;
        rectF.set(rectF3);
        rectF.inset(f31, f31);
        imageReceiver2 = imageReceiver;
        rgbVar2 = rgbVar;
        z2 = z13;
        if (rgbVar.a) {
            egbVar2 = egbVar;
            m(canvas2, egbVar2, imageReceiver2, rgbVar2, paint11, paint6, paint7, paint8, z2);
        } else {
            egbVar2 = egbVar;
            View view3 = imageReceiver2.e;
            j(canvas2, rgbVar2, paint11, z2);
        }
        if (rgbVar2.A == i5) {
        }
        imageReceiver3 = imageReceiver2;
        rgbVar3 = rgbVar2;
        rectF2 = rectF;
        z3 = true;
        z4 = false;
        xt5Var = null;
        imageReceiver3.h(canvas2, xt5Var);
        rgbVar3.w = f3 > 0.5f ? z3 : z4;
        if (f12 > 0.0f) {
        }
        f7 = rgbVar3.B;
        if (f7 != 1.0f) {
        }
        if (i3 != 0) {
        }
    }

    public static void j(Canvas canvas, rgb rgbVar, Paint paint, boolean z) {
        RectF rectF = n;
        if (z) {
            RectF rectF2 = p;
            rectF2.set(rectF);
            rectF2.inset(bm.M(0.5f), bm.M(0.5f));
            canvas.drawRoundRect(rectF2, bm.M(18.0f), bm.M(18.0f), paint);
            return;
        }
        float f2 = rgbVar.f;
        if (f2 == 0.0f) {
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, paint);
        } else {
            canvas.drawArc(rectF, (f2 / 2.0f) + 360.0f, 360.0f - f2, false, paint);
        }
    }

    public static void k(float f2, float f3, Canvas canvas, RectF rectF, boolean z) {
        Canvas canvas2;
        if (i == null) {
            i = new xub(ki6.M0(2131748543, null), 9.66f, bm.o());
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
        h.setColor(gyb.p1(f2, gyb.v0(null, gyb.Xk, false)));
        float X1 = bm.X1(f3, bm.M(4.66f), bm.M(7.0f));
        float j2 = i.j() + X1 + X1;
        float X12 = bm.X1(f3, bm.M(15.0f), bm.M(18.0f));
        float M = bm.M(2.0f);
        canvas.save();
        float f4 = j2 / 2.0f;
        float f5 = 0.8f * X12;
        float f6 = X12 * 0.2f;
        f.set((rectF.centerX() - f4) - M, (rectF.bottom - f5) - M, rectF.centerX() + f4 + M, rectF.bottom + f6 + M);
        float U1 = bm.U1(0.7f, 1.0f, f2);
        canvas.scale(U1, U1, f.centerX(), f.centerY());
        RectF rectF2 = f;
        bm.h3(rectF2, f2, rectF2.centerX(), rectF2.centerY());
        RectF rectF3 = f;
        canvas.drawRoundRect(rectF3, rectF3.height() / 2.0f, f.height() / 2.0f, g);
        if (z) {
            f.set(rectF.centerX() - f4, rectF.bottom - f5, rectF.centerX() + f4, rectF.bottom + f6);
            RectF rectF4 = f;
            canvas.drawRoundRect(rectF4, rectF4.height() / 2.0f, f.height() / 2.0f, h);
            xub xubVar = i;
            RectF rectF5 = f;
            canvas2 = canvas;
            xubVar.c(rectF5.left + X1, rectF5.centerY(), f2, -1, canvas2);
        } else {
            canvas2 = canvas;
        }
        canvas2.restore();
    }

    public static void l(Canvas canvas, RectF rectF, Paint paint, float f2, float f3, rgb rgbVar, boolean z) {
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
        if (!rgbVar.k) {
            if (rgbVar.l) {
                float f6 = rgbVar.f;
                g(canvas, rectF, paint, f2, f3, ((-f6) / 2.0f) + 180.0f, (f6 / 2.0f) + 180.0f);
                return;
            } else if (f2 < 90.0f) {
                g(canvas, rectF, paint, f2, f3, rgbVar.g, rgbVar.h);
                return;
            } else {
                g(canvas, rectF, paint, f2, f3, -rgbVar.i, rgbVar.j);
                return;
            }
        }
        boolean z2 = rgbVar.m;
        if (!z2 && !rgbVar.l) {
            float f7 = rgbVar.f;
            if (f2 < 90.0f) {
                g(canvas, rectF, paint, f2, f3, (-f7) / 2.0f, f7 / 2.0f);
                return;
            } else {
                g(canvas, rectF, paint, f2, f3, ((-f7) / 2.0f) + 180.0f, (f7 / 2.0f) + 180.0f);
                return;
            }
        }
        if (rgbVar.l) {
            float f8 = rgbVar.f;
            g(canvas, rectF, paint, f2, f3, ((-f8) / 2.0f) + 180.0f, (f8 / 2.0f) + 180.0f);
        } else if (!z2) {
            canvas.drawArc(rectF, f2, f3 - f2, false, paint);
        } else {
            float f9 = rgbVar.f;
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
    public static void m(Canvas canvas, egb egbVar, ImageReceiver imageReceiver, rgb rgbVar, Paint paint, Paint paint2, Paint paint3, Paint paint4, boolean z) {
        Paint paint5;
        RectF rectF;
        int max;
        Paint paint6;
        rgb rgbVar2 = rgbVar;
        cyb cybVar = rgbVar2.J;
        boolean z2 = rgbVar2.E;
        c(cybVar);
        d(rgbVar2.J, rgbVar2.o);
        long j2 = rgbVar2.s;
        int i2 = 0;
        int D = j2 != 0 ? egbVar.D(0, j2) : egbVar.D(0, rgbVar2.x);
        int i3 = 2;
        rgbVar2.n = D == 0 ? (byte) 2 : (byte) 1;
        TL_stories.PeerStories x = egbVar.x(rgbVar2.x);
        ArrayList arrayList = egbVar.h;
        if (x == null) {
            x = egbVar.y(rgbVar2.x);
        }
        TL_stories.PeerStories peerStories = x;
        int size = rgbVar2.r ? arrayList.size() : (peerStories == null || peerStories.stories.size() == 1) ? 1 : peerStories.stories.size();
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
            paint5 = z2 ? paintArr[rgbVar2.o ? 1 : 0] : e;
        }
        Paint paint7 = paint5;
        RectF rectF2 = n;
        if (size <= 1) {
            long j3 = rgbVar2.x;
            TL_stories.PeerStories peerStories2 = (TL_stories.PeerStories) egbVar.i.f(j3);
            if (peerStories2 == null) {
                peerStories2 = egbVar.y(j3);
            }
            if (peerStories2 != null) {
                if (j3 != ilc.h(egbVar.a).e() || Utilities.x((Collection) egbVar.b.f(j3))) {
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
            l(canvas, rectF2, paint8, -90.0f, 90.0f, rgbVar2, z);
            l(canvas, rectF2, paint8, 90.0f, 270.0f, rgbVar, z);
            float f2 = rgbVar.e;
            if (f2 == 1.0f || paint8 == paint7) {
                return;
            }
            paint7.setAlpha((int) ((1.0f - f2) * 255.0f));
            l(canvas, rectF2, paint7, -90.0f, 90.0f, rgbVar, z);
            l(canvas, rectF2, paint7, 90.0f, 270.0f, rgbVar, z);
            paint7.setAlpha(uv7.d4);
            return;
        }
        Paint paint9 = paint7;
        float f3 = 360.0f / size;
        float f4 = (size > 20 ? 3 : 5) * rgbVar2.e;
        if (f4 > f3) {
            f4 = 0.0f;
        }
        float f5 = f4;
        if (rgbVar2.r) {
            rectF = rectF2;
            max = 0;
        } else {
            rectF = rectF2;
            max = Math.max(peerStories.max_read_id, egbVar.f.get(rgbVar2.x, 0));
        }
        int i5 = 0;
        while (i5 < size) {
            Paint paint10 = z2 ? paintArr[rgbVar2.o ? 1 : 0] : e;
            if (rgbVar2.r) {
                int D2 = egbVar.D(i2, si3.n(((TL_stories.PeerStories) arrayList.get((size - 1) - i5)).peer));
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
            l(canvas, rectF3, paint12, f8, f9, rgbVar, z);
            RectF rectF4 = rectF3;
            if (rgbVar.e == 1.0f || paint12 == paint11) {
                paint6 = paint11;
            } else {
                paint11.getStrokeWidth();
                paint11.setAlpha((int) ((1.0f - rgbVar.e) * 255.0f));
                l(canvas, rectF4, paint11, f8, f9, rgbVar, z);
                rectF4 = rectF4;
                paint6 = paint11;
                paint6.setAlpha(uv7.d4);
            }
            i5 = i7 + 1;
            rgbVar2 = rgbVar;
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
    public static ww0 n(TL_stories.PeerStories peerStories, Runnable runnable) {
        TL_stories.StoryItem storyItem;
        TLRPC.Photo photo;
        ArrayList<TLRPC.PhotoSize> arrayList;
        ww0 ww0Var;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Photo photo2;
        ArrayList<TLRPC.PhotoSize> arrayList2;
        if (peerStories == null || peerStories.stories.isEmpty() || si3.n(peerStories.peer) == ilc.h(ilc.t0).n) {
            runnable.run();
            return null;
        }
        egb egbVar = oj7.s1(ilc.t0).g0;
        int i2 = egbVar.f.get(si3.n(peerStories.peer));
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
                xf4.H(ilc.t0);
                File L = xf4.L(storyItem2.media.document, "", false, true);
                if (L != null && L.exists()) {
                    runnable.run();
                    return null;
                }
                xf4.H(ilc.t0);
                File L2 = xf4.L(storyItem2.media.document, "", true, true);
                if (L2 != null) {
                    try {
                        int lastIndexOf = L2.getName().lastIndexOf(".");
                        if (lastIndexOf > 0) {
                            File file = new File(L2.getParentFile(), L2.getName().substring(0, lastIndexOf) + ".temp");
                            if (file.exists() && file.length() > 0) {
                                runnable.run();
                                return null;
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
                long n2 = si3.n(peerStories.peer);
                ww0Var = new ww0();
                ww0Var.b = false;
                ww0Var.a = n2;
                ww0Var.c = egbVar;
                ww0Var.d = new veb((Object) ww0Var, (Object) runnable, (byte) 15);
                Runnable[] runnableArr = {r2};
                veb vebVar = new veb((Object) runnableArr, (Object) ww0Var, (byte) 16);
                bm.g3(vebVar, 3000L);
                qgb qgbVar = new qgb(runnableArr, ww0Var);
                ww0Var.e = qgbVar;
                qgbVar.A1 = true;
                qgbVar.I();
                String s2 = s();
                messageMedia = storyItem2.media;
                if (messageMedia == null) {
                    TLRPC.Document document = messageMedia.document;
                    if (document != null) {
                        ((qgb) ww0Var.e).Z(vt5.b(document), s2.concat("_pframe"), null, null, null, 0L, null, storyItem2, 0);
                        return ww0Var;
                    }
                    photo2 = messageMedia.photo;
                } else {
                    photo2 = null;
                }
                if (photo2 != null || (arrayList2 = photo2.sizes) == null) {
                    ((veb) ww0Var.d).run();
                    return null;
                }
                ((qgb) ww0Var.e).Y(null, null, vt5.i(xf4.x(arrayList2, ConnectionsManager.DEFAULT_DATACENTER_ID, false, null, false), photo2), s2, null, null, null, 0L, null, storyItem2, 0);
                return ww0Var;
            }
            photo = messageMedia2.photo;
        }
        if (photo == null || (arrayList = photo.sizes) == null) {
            runnable.run();
            return null;
        }
        TLRPC.PhotoSize x = xf4.x(arrayList, ConnectionsManager.DEFAULT_DATACENTER_ID, false, null, false);
        xf4.H(ilc.t0);
        File L3 = xf4.L(x, "", false, true);
        if (L3 != null && L3.exists()) {
            runnable.run();
            return null;
        }
        long n22 = si3.n(peerStories.peer);
        ww0Var = new ww0();
        ww0Var.b = false;
        ww0Var.a = n22;
        ww0Var.c = egbVar;
        ww0Var.d = new veb((Object) ww0Var, (Object) runnable, (byte) 15);
        Runnable[] runnableArr2 = {vebVar};
        veb vebVar2 = new veb((Object) runnableArr2, (Object) ww0Var, (byte) 16);
        bm.g3(vebVar2, 3000L);
        qgb qgbVar2 = new qgb(runnableArr2, ww0Var);
        ww0Var.e = qgbVar2;
        qgbVar2.A1 = true;
        qgbVar2.I();
        String s22 = s();
        messageMedia = storyItem2.media;
        if (messageMedia == null) {
        }
        if (photo2 != null) {
        }
        ((veb) ww0Var.d).run();
        return null;
    }

    public static Paint o(ImageReceiver imageReceiver) {
        if (b == null) {
            m75 m75Var = new m75();
            b = m75Var;
            m75Var.a = true;
            m75Var.b = true;
            m75Var.d(gyb.v0(null, gyb.Uk, false), gyb.v0(null, gyb.Vk, false), 0, 0);
            b.c.setStrokeWidth(bm.O(2.0f));
            b.c.setStyle(Paint.Style.STROKE);
            b.c.setStrokeCap(Paint.Cap.ROUND);
        }
        b.b(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), imageReceiver.x());
        return b.c;
    }

    public static Drawable p() {
        BitmapDrawable bitmapDrawable = m;
        if (bitmapDrawable != null) {
            return bitmapDrawable;
        }
        Bitmap createBitmap = Bitmap.createBitmap(360, uv7.J2, Bitmap.Config.ARGB_8888);
        createBitmap.eraseColor(-7829368);
        Canvas canvas = new Canvas(createBitmap);
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(15.0f);
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setColor(hp2.o(-16777216, 100));
        canvas.drawText("expired", 180.0f, 86.0f, textPaint);
        canvas.drawText("story", 180.0f, 106.0f, textPaint);
        BitmapDrawable bitmapDrawable2 = new BitmapDrawable(createBitmap);
        m = bitmapDrawable2;
        return bitmapDrawable2;
    }

    public static Paint q(ImageReceiver imageReceiver) {
        if (c == null) {
            m75 m75Var = new m75();
            c = m75Var;
            m75Var.a = true;
            m75Var.b = true;
            m75Var.d(gyb.v0(null, gyb.Wk, false), gyb.v0(null, gyb.Xk, false), 0, 0);
            c.c.setStrokeWidth(bm.O(2.0f));
            c.c.setStyle(Paint.Style.STROKE);
            c.c.setStrokeCap(Paint.Cap.ROUND);
        }
        c.b(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), imageReceiver.x());
        return c.c;
    }

    public static int r(egb egbVar, long j2) {
        TLRPC.TL_recentStory tL_recentStory;
        TLRPC.TL_recentStory tL_recentStory2;
        if (j2 == 0) {
            return 0;
        }
        int i2 = ilc.t0;
        if (j2 <= 0) {
            TLRPC.Chat M0 = oj7.s1(i2).M0(Long.valueOf(-j2));
            if (M0 == null || (tL_recentStory = M0.stories_max_id) == null || tL_recentStory.max_id <= 0 || M0.stories_unavailable) {
                return 0;
            }
            int i3 = egbVar.f.get(j2, 0);
            TLRPC.TL_recentStory tL_recentStory3 = M0.stories_max_id;
            if (tL_recentStory3.live) {
                return 3;
            }
            return tL_recentStory3.max_id > i3 ? 1 : 2;
        }
        TLRPC.User X1 = oj7.s1(i2).X1(Long.valueOf(j2));
        if (j2 == ilc.h(ilc.t0).n || X1 == null || (tL_recentStory2 = X1.stories_max_id) == null || tL_recentStory2.max_id <= 0 || X1.stories_unavailable) {
            return 0;
        }
        int i4 = egbVar.f.get(j2, 0);
        TLRPC.TL_recentStory tL_recentStory4 = X1.stories_max_id;
        if (tL_recentStory4.live) {
            return 3;
        }
        return tL_recentStory4.max_id > i4 ? 1 : 2;
    }

    public static String s() {
        int max = (int) (Math.max(bm.e1().x, bm.e1().y) / bm.p);
        return jo4.m(max, max, "_");
    }

    public static Paint t(ImageReceiver imageReceiver, boolean z) {
        m75[] m75VarArr = a;
        if (m75VarArr[z ? 1 : 0] == null) {
            m75 m75Var = new m75();
            m75VarArr[z ? 1 : 0] = m75Var;
            m75Var.a = true;
            m75Var.b = true;
            if (z) {
                m75Var.d(gyb.v0(null, gyb.Sk, false), gyb.v0(null, gyb.Tk, false), 0, 0);
            } else {
                m75Var.d(gyb.v0(null, gyb.Qk, false), gyb.v0(null, gyb.Rk, false), 0, 0);
            }
            m75VarArr[z ? 1 : 0].c.setStrokeWidth(bm.O(2.0f));
            m75VarArr[z ? 1 : 0].c.setStyle(Paint.Style.STROKE);
            m75VarArr[z ? 1 : 0].c.setStrokeCap(Paint.Cap.ROUND);
        }
        m75VarArr[z ? 1 : 0].b(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), imageReceiver.x());
        return m75VarArr[z ? 1 : 0].c;
    }

    public static CharSequence u(TextView textView, boolean z) {
        String M0 = z ? ki6.M0(2131744229, null) : ki6.M0(2131743358, null);
        if (M0.indexOf("…") <= 0) {
            return M0;
        }
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(M0);
        zkc zkcVar = new zkc();
        valueOf.setSpan(zkcVar, valueOf.length() - 1, valueOf.length(), 0);
        zkcVar.a = textView;
        zkcVar.n = false;
        return valueOf;
    }

    public static boolean v(TL_stories.StoryItem storyItem) {
        return storyItem != null && ConnectionsManager.getInstance(ilc.t0).getCurrentTime() > storyItem.expire_date + 86400;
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
                imageReceiver.Z(vt5.c(xf4.x(document.thumbs, ConnectionsManager.DEFAULT_DATACENTER_ID, false, null, false), storyItem.media.document), "320_320", null, null, ut5.i(storyItem.media.document.thumbs), 0L, null, storyItem, 0);
                imageReceiver.a(new xmb(storyItem));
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
            createBitmap.eraseColor(hp2.f(0.2f, -16777216, -1));
            imageReceiver.f0(createBitmap);
            imageReceiver.a(new xmb(storyItem2));
            return;
        }
        if (photo == null || (arrayList = photo.sizes) == null) {
            imageReceiver.f();
            return;
        }
        TL_stories.StoryItem storyItem3 = storyItem2;
        imageReceiver.Y(null, null, vt5.i(xf4.x(arrayList, ConnectionsManager.DEFAULT_DATACENTER_ID, false, null, false), photo), "320_320", null, null, ut5.i(photo.sizes), 0L, null, storyItem3, 0);
        imageReceiver.a(new xmb(storyItem3));
    }

    public static void y(ImageReceiver imageReceiver, TL_stories.StoryItem storyItem) {
        ArrayList<TLRPC.PhotoSize> arrayList;
        if (storyItem == null) {
            return;
        }
        TLRPC.MessageMedia messageMedia = storyItem.media;
        TLRPC.Document document = messageMedia.document;
        if (document != null) {
            imageReceiver.Z(vt5.c(xf4.x(document.thumbs, 1000, false, null, false), storyItem.media.document), "100_100", null, null, ut5.i(storyItem.media.document.thumbs), 0L, null, storyItem, 0);
            return;
        }
        TLRPC.Photo photo = messageMedia.photo;
        if (photo == null || (arrayList = photo.sizes) == null) {
            imageReceiver.f();
        } else {
            imageReceiver.Y(null, null, vt5.i(xf4.x(arrayList, 1000, false, null, false), photo), "100_100", null, null, ut5.i(photo.sizes), 0L, null, storyItem, 0);
        }
    }
}
