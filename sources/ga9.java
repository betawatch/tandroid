// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ga9 extends View implements r18 {
    public static final boolean s0;
    public static final double t0;
    public static final float[] u0;
    public static final float[] v0;
    public float H;
    public float I;
    public final hn J;
    public float K;
    public reb L;
    public final ArrayList M;
    public final ArrayList N;
    public final HashSet O;
    public int P;
    public final DecelerateInterpolator Q;
    public final LinearInterpolator R;
    public final ArrayList S;
    public float T;
    public float U;
    public float V;
    public boolean W;
    public boolean a;
    public double a0;
    public final int b;
    public long b0;
    public final long c;
    public float c0;
    public final la6 d;
    public float d0;
    public boolean e;
    public float e0;
    public l69 f;
    public float f0;
    public float g0;
    public float h;
    public float h0;
    public boolean i0;
    public boolean j0;
    public float k0;
    public float l0;
    public float m0;
    public float n;
    public long n0;
    public float o0;
    public float p0;
    public VelocityTracker q0;
    public boolean r;
    public fa9 r0;
    public float s;
    public float w;
    public float x;
    public float y;

    static {
        s0 = Build.VERSION.SDK_INT >= 33;
        t0 = 0.3839724354387525d;
        u0 = new float[]{-24.0f, 16.0f, -8.0f, 28.0f, -16.0f, 6.0f};
        v0 = new float[]{1.0f, 0.9f, 1.06f, 0.95f, 1.03f, 0.88f};
    }

    public ga9(Context context, int i, long j, la6 la6Var) {
        super(context);
        this.a = s0;
        this.e = true;
        this.J = new hn(this, 0L, 350L, i83.h);
        this.K = 1.0f;
        this.M = new ArrayList();
        this.N = new ArrayList();
        this.O = new HashSet();
        this.Q = new DecelerateInterpolator();
        this.R = new LinearInterpolator();
        this.S = new ArrayList();
        this.d0 = 1.0f;
        this.p0 = 1.0f;
        this.b = i;
        this.c = j;
        this.d = la6Var;
    }

    public final void a(Canvas canvas, boolean z) {
        if (this.W) {
            canvas.save();
            canvas.clipRect(0.0f, 0.0f, getWidth(), this.H);
            int i = 0;
            while (true) {
                ArrayList arrayList = this.S;
                if (i >= arrayList.size()) {
                    break;
                }
                fa9 fa9Var = (fa9) arrayList.get(i);
                if ((fa9Var.s >= 0.0f) == z && fa9Var.t > 0.0f) {
                    float a = fa9Var.o.a(0.1f) * fa9Var.r;
                    float M = cm.M(21.0f) * a;
                    RectF rectF = fa9Var.n;
                    float f = fa9Var.p;
                    float f2 = fa9Var.q;
                    rectF.set(f - M, f2 - M, f + M, f2 + M);
                    canvas.save();
                    canvas.translate(fa9Var.p, fa9Var.q);
                    canvas.scale(a, a);
                    if (fa9Var.k == null || !canvas.isHardwareAccelerated()) {
                        Paint paint = fa9Var.j;
                        if (paint != null) {
                            paint.setAlpha((int) (fa9Var.t * 255.0f));
                            canvas.drawCircle(0.0f, 0.0f, cm.M(10.0f) + cm.M(21.0f), fa9Var.j);
                        }
                    } else {
                        fa9Var.k.setAlpha((int) (fa9Var.t * 255.0f));
                        canvas.drawCircle(0.0f, 0.0f, cm.M(10.0f) + cm.M(21.0f), fa9Var.k);
                    }
                    fa9Var.g.d();
                    fa9Var.g.b(canvas, j6c.p1(0.9f, -1), fa9Var.t);
                    if (fa9Var.l != null) {
                        int M2 = cm.M(26.0f);
                        int i2 = (-M2) / 2;
                        int i3 = M2 / 2;
                        fa9Var.l.setBounds(i2, i2, i3, i3);
                        fa9Var.l.setAlpha((int) (fa9Var.t * 255.0f));
                        fa9Var.l.draw(canvas);
                    }
                    canvas.restore();
                }
                i++;
            }
            canvas.restore();
            if (z) {
                return;
            }
            if (fk6.e(131072) || this.c0 != 0.0f || this.j0) {
                postInvalidateOnAnimation();
            }
        }
    }

    public final boolean b(float f, float f2) {
        return this.a && this.e && this.W && getVisibility() == 0 && getAlpha() >= 1.0f && this.h <= 0.0f && this.n >= 1.0f && f2 <= this.H && Math.abs(f - this.e0) <= this.g0 && Math.abs(f2 - this.f0) <= this.h0;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01f5 A[LOOP:4: B:78:0x01f1->B:80:0x01f5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0203  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c() {
        TLRPC.EmojiStatus emojiStatus;
        boolean z;
        int i;
        ga9 ga9Var;
        ArrayList arrayList;
        int i2;
        int i3;
        fa9 fa9Var;
        fa9 fa9Var2;
        ga9 ga9Var2;
        if (!ep7.s1(this.b).q4.V1.f) {
            return;
        }
        this.P = ep7.s1(this.b).q4.T1.f();
        this.M.clear();
        this.M.addAll(this.N);
        this.N.clear();
        this.O.clear();
        long j = this.c;
        int i4 = this.b;
        if (j >= 0) {
            TLRPC.User X1 = ep7.s1(i4).X1(Long.valueOf(this.c));
            if (X1 != null) {
                emojiStatus = X1.emoji_status;
            }
            emojiStatus = null;
        } else {
            TLRPC.User X12 = ep7.s1(i4).X1(Long.valueOf(-this.c));
            if (X12 != null) {
                emojiStatus = X12.emoji_status;
            }
            emojiStatus = null;
        }
        if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            this.O.add(Long.valueOf(((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id));
        }
        reb D = afb.v(this.b, false).D(this.c, true);
        this.L = D;
        if (D != null) {
            for (int i5 = 0; i5 < this.L.l.size(); i5++) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.L.l.get(i5);
                if (!savedStarGift.unsaved && savedStarGift.pinned_to_top) {
                    TL_stars.StarGift starGift = savedStarGift.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        fa9 fa9Var3 = new fa9(this, (TL_stars.TL_starGiftUnique) starGift);
                        if (!this.O.contains(Long.valueOf(fa9Var3.a))) {
                            this.N.add(fa9Var3);
                            this.O.add(Long.valueOf(fa9Var3.a));
                        }
                    }
                }
            }
        }
        if (this.N.size() == this.M.size()) {
            for (int i6 = 0; i6 < this.N.size(); i6++) {
                fa9 fa9Var4 = (fa9) this.N.get(i6);
                fa9 fa9Var5 = (fa9) this.M.get(i6);
                if (fa9Var5 == null) {
                    fa9Var4.getClass();
                } else if (fa9Var5.a == fa9Var4.a) {
                }
            }
            z = false;
            i = 0;
            while (i < this.N.size()) {
                fa9 fa9Var6 = (fa9) this.N.get(i);
                int i7 = 0;
                while (true) {
                    if (i7 >= this.M.size()) {
                        fa9Var2 = null;
                        break;
                    } else {
                        if (((fa9) this.M.get(i7)).a == fa9Var6.a) {
                            fa9Var2 = (fa9) this.M.get(i7);
                            break;
                        }
                        i7++;
                    }
                }
                if (fa9Var2 != null) {
                    fa9Var6.getClass();
                    fa9Var6.i = fa9Var2.i;
                    fa9Var6.l = fa9Var2.l;
                    fa9Var6.j = fa9Var2.j;
                    fa9Var6.k = fa9Var2.k;
                    fa9Var6.m = fa9Var2.m;
                    fa9Var6.g = fa9Var2.g;
                    fa9Var6.h = fa9Var2.h;
                    ga9Var2 = this;
                } else {
                    float M = cm.M(22.5f);
                    int i8 = fa9Var6.d;
                    fa9Var6.i = new RadialGradient(0.0f, 0.0f, M, new int[]{i8, j6c.p1(0.0f, i8)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                    Paint paint = new Paint(1);
                    fa9Var6.j = paint;
                    paint.setShader(fa9Var6.i);
                    if (this.a) {
                        fa9Var6.k = t4.b(cm.M(21.0f), cm.M(10.0f), fa9Var6.d, fa9Var6.e);
                    }
                    TLRPC.Document document = fa9Var6.b;
                    int i9 = this.b;
                    if (document != null) {
                        fa9Var6.l = rm.l(i9, 0, document);
                    } else {
                        fa9Var6.l = rm.m(i9, fa9Var6.c, null, 0);
                    }
                    ga9Var2 = this;
                    hn hnVar = new hn(ga9Var2, 0L, 320L, (Interpolator) null);
                    fa9Var6.m = hnVar;
                    hnVar.e(true, 0.0f);
                    if (ga9Var2.isAttachedToWindow()) {
                        fa9Var6.l.b(ga9Var2);
                    }
                }
                i++;
                this = ga9Var2;
            }
            ga9Var = this;
            arrayList = new ArrayList();
            for (i2 = 0; i2 < ga9Var.P; i2 = ny6.e(i2, i2, 1, arrayList)) {
            }
            for (i3 = 0; i3 < ga9Var.M.size(); i3++) {
                fa9 fa9Var7 = (fa9) ga9Var.M.get(i3);
                int i10 = 0;
                while (true) {
                    if (i10 >= ga9Var.N.size()) {
                        fa9Var = null;
                        break;
                    } else {
                        if (((fa9) ga9Var.N.get(i10)).a == fa9Var7.a) {
                            fa9Var = (fa9) ga9Var.N.get(i10);
                            break;
                        }
                        i10++;
                    }
                }
                if (fa9Var == null) {
                    fa9Var7.l.o(ga9Var);
                    fa9Var7.l = null;
                    fa9Var7.i = null;
                } else {
                    arrayList.remove(Integer.valueOf(fa9Var7.h));
                }
            }
            if (!arrayList.isEmpty()) {
                ag0 ag0Var = new ag0(arrayList);
                for (int i11 = 0; i11 < ga9Var.N.size(); i11++) {
                    fa9 fa9Var8 = (fa9) ga9Var.N.get(i11);
                    if (fa9Var8.h == -1) {
                        fa9Var8.h = ((Integer) ag0Var.e()).intValue();
                    }
                }
            }
            if (z) {
                return;
            }
            ga9Var.invalidate();
            return;
        }
        z = true;
        i = 0;
        while (i < this.N.size()) {
        }
        ga9Var = this;
        arrayList = new ArrayList();
        while (i2 < ga9Var.P) {
        }
        while (i3 < ga9Var.M.size()) {
        }
        if (!arrayList.isEmpty()) {
        }
        if (z) {
        }
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.J3 && ((Long) objArr[0]).longValue() == this.c) {
            c();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0540  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0555  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x056a  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x058c  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0592  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0585  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0558  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float M;
        float M2;
        float f2;
        float l;
        float f3;
        LinearInterpolator linearInterpolator;
        DecelerateInterpolator decelerateInterpolator;
        fa9 fa9Var;
        float M3;
        float M4;
        float f4;
        boolean z;
        ArrayList arrayList;
        float f5;
        long j;
        float f6;
        float f7;
        double d;
        LinearInterpolator linearInterpolator2;
        l69 l69Var;
        ga9 ga9Var = this;
        boolean z2 = ga9Var.a;
        LinearInterpolator linearInterpolator3 = ga9Var.R;
        DecelerateInterpolator decelerateInterpolator2 = ga9Var.Q;
        ArrayList arrayList2 = ga9Var.N;
        la6 la6Var = ga9Var.d;
        if (!z2) {
            if (arrayList2.isEmpty() || ga9Var.h >= 1.0f || ga9Var.n <= 0.0f) {
                return;
            }
            float x = la6Var.getX();
            float y = la6Var.getY();
            float scaleX = la6Var.getScaleX() * la6Var.getWidth();
            float scaleY = la6Var.getScaleY() * la6Var.getHeight();
            float O = cm.O(96.0f);
            float min = Math.min(x, (ga9Var.getWidth() - O) / 2.0f);
            float C = xv2.C(ga9Var.I, O, 2.0f, y);
            float max = Math.max(scaleX, O);
            float max2 = Math.max(scaleY, O);
            canvas.save();
            canvas.clipRect(0.0f, 0.0f, ga9Var.getWidth(), ga9Var.H);
            float f8 = (max / 2.0f) + min;
            float f9 = (max2 / 2.0f) + C;
            float f10 = (scaleX / 2.0f) + x;
            float f11 = (scaleY / 2.0f) + y;
            float f12 = ga9Var.H;
            float f13 = f12 / ga9Var.I;
            float l2 = Utilities.l((f12 - (a.getCurrentActionBarHeight() + cm.m)) / cm.M(50.0f));
            int i = 0;
            while (i < arrayList2.size()) {
                fa9 fa9Var2 = (fa9) arrayList2.get(i);
                int i2 = i;
                float e = fa9Var2.m.e(false, 1.0f);
                float U1 = cm.U1(0.5f, 1.0f, e);
                float f14 = f9;
                float h = nk4.h(1.0f, ga9Var.s, (1.0f - ga9Var.h) * e, l2);
                int i3 = fa9Var2.h;
                if (i3 != 0) {
                    if (i3 != 1) {
                        f2 = 0.9f;
                        if (i3 == 2) {
                            f = l2;
                            M = ((f8 * 2.0f) / 3.0f) - (cm.M(12.0f) * f13);
                            M4 = (C + max2) - cm.M(16.0f);
                        } else if (i3 == 3) {
                            f = l2;
                            M = (cm.M(20.0f) * f13) + (1.5f * f8);
                            M2 = f14 - cm.M(13.0f);
                        } else if (i3 != 4) {
                            M = (cm.M(12.0f) * f13) + ((f8 * 4.0f) / 3.0f);
                            f = l2;
                            M3 = (C + max2) - cm.M(16.0f);
                        } else {
                            f = l2;
                            M = (cm.M(12.0f) * f13) + ((f8 * 4.0f) / 3.0f);
                            M4 = C - cm.M(4.0f);
                        }
                        M2 = M4;
                        float min2 = (!ga9Var.r || e >= 1.0f) ? ga9Var.n : Math.min(e, ga9Var.n);
                        float f15 = f2 * 0.2f;
                        l = min2 >= 1.0f - f15 ? 1.0f : Utilities.l(((min2 - 0.32000002f) + f15) / 0.67999995f);
                        if (l < 1.0f) {
                            M = cm.U1(f10, M, decelerateInterpolator2.getInterpolation(l));
                            M2 = cm.U1(f11, M2, linearInterpolator3.getInterpolation(l));
                            f3 = 2.0f;
                            U1 = cm.U1(U1 / 2.0f, U1, l);
                        } else {
                            f3 = 2.0f;
                        }
                        if (h <= 0.0f) {
                            linearInterpolator = linearInterpolator3;
                            decelerateInterpolator = decelerateInterpolator2;
                        } else {
                            float M5 = cm.M(45.0f);
                            float f16 = U1;
                            float f17 = M5 / f3;
                            linearInterpolator = linearInterpolator3;
                            decelerateInterpolator = decelerateInterpolator2;
                            fa9Var2.n.set(M - f17, M2 - f17, M + f17, M2 + f17);
                            canvas.save();
                            canvas.translate(M, M2);
                            canvas.rotate(0.0f);
                            float a = fa9Var2.o.a(0.1f) * f16;
                            canvas.scale(a, a);
                            fa9Var2.g.d();
                            fa9Var2.g.b(canvas, fa9Var2.d, h);
                            Paint paint = fa9Var2.j;
                            if (paint != null) {
                                paint.setAlpha((int) (h * 255.0f * 1.0f));
                                float f18 = (-M5) / 2.0f;
                                fa9Var = fa9Var2;
                                canvas.drawRect(f18, f18, f17, f17, fa9Var2.j);
                            } else {
                                fa9Var = fa9Var2;
                            }
                            if (fa9Var.l != null) {
                                int M6 = cm.M(24.0f);
                                int i4 = (-M6) / 2;
                                int i5 = M6 / 2;
                                fa9Var.l.setBounds(i4, i4, i5, i5);
                                fa9Var.l.setAlpha((int) (h * 255.0f));
                                fa9Var.l.draw(canvas);
                            }
                            canvas.restore();
                        }
                        i = i2 + 1;
                        ga9Var = this;
                        f9 = f14;
                        linearInterpolator3 = linearInterpolator;
                        decelerateInterpolator2 = decelerateInterpolator;
                        l2 = f;
                    } else {
                        f = l2;
                        M = ((f8 * 2.0f) / 3.0f) - (cm.M(6.0f) * f13);
                        M3 = C - cm.M(4.0f);
                    }
                    M2 = M3;
                    f2 = 0.0f;
                    if (ga9Var.r) {
                    }
                    float f152 = f2 * 0.2f;
                    if (min2 >= 1.0f - f152) {
                    }
                    if (l < 1.0f) {
                    }
                    if (h <= 0.0f) {
                    }
                    i = i2 + 1;
                    ga9Var = this;
                    f9 = f14;
                    linearInterpolator3 = linearInterpolator;
                    decelerateInterpolator2 = decelerateInterpolator;
                    l2 = f;
                } else {
                    f = l2;
                    M = (f8 / 2.0f) - (cm.M(20.0f) * f13);
                    M2 = f14 - cm.M(13.0f);
                }
                f2 = 1.6f;
                if (ga9Var.r) {
                }
                float f1522 = f2 * 0.2f;
                if (min2 >= 1.0f - f1522) {
                }
                if (l < 1.0f) {
                }
                if (h <= 0.0f) {
                }
                i = i2 + 1;
                ga9Var = this;
                f9 = f14;
                linearInterpolator3 = linearInterpolator;
                decelerateInterpolator2 = decelerateInterpolator;
                l2 = f;
            }
            canvas.restore();
            return;
        }
        ArrayList arrayList3 = ga9Var.S;
        arrayList3.clear();
        if (arrayList2.isEmpty()) {
            f4 = 50.0f;
        } else {
            f4 = 50.0f;
            if (ga9Var.h < 1.0f && ga9Var.n > 0.0f) {
                z = true;
                ga9Var.W = z;
                if (z) {
                    float x2 = la6Var.getX();
                    float y2 = la6Var.getY();
                    float width = la6Var.getWidth() * la6Var.getScaleX();
                    float scaleY2 = la6Var.getScaleY() * la6Var.getHeight();
                    float O2 = cm.O(96.0f);
                    float min3 = Math.min(x2, (ga9Var.getWidth() - O2) / 2.0f);
                    float C2 = xv2.C(ga9Var.I, O2, 2.0f, y2);
                    float max3 = Math.max(width, O2) / 2.0f;
                    float f19 = min3 + max3;
                    float max4 = (Math.max(scaleY2, O2) / 2.0f) + C2;
                    float f20 = width / 2.0f;
                    float f21 = x2 + f20;
                    float f22 = (scaleY2 / 2.0f) + y2;
                    ga9Var.T = f21;
                    ga9Var.U = f22;
                    ga9Var.V = f20;
                    float min4 = Math.min(2.5f * max3, ((ga9Var.getWidth() / 2.0f) - (cm.M(21.0f) * 1.24f)) - cm.M(8.0f));
                    boolean e2 = fk6.e(131072);
                    long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                    LinearInterpolator linearInterpolator4 = linearInterpolator3;
                    long j2 = ga9Var.b0;
                    if (j2 == 0) {
                        d = e2 ? ((currentAnimationTimeMillis % 26000) * 6.283185307179586d) / 26000.0d : 0.0d;
                        ga9Var.a0 = d;
                        ga9Var.b0 = currentAnimationTimeMillis;
                        arrayList = arrayList3;
                        f5 = min4;
                    } else {
                        arrayList = arrayList3;
                        long max5 = Math.max(0L, Math.min(currentAnimationTimeMillis - j2, 100L));
                        ga9Var.b0 = currentAnimationTimeMillis;
                        if (ga9Var.j0 || max5 <= 0) {
                            f5 = min4;
                            j = 0;
                            f6 = 2.4166098E-4f;
                        } else {
                            if (ga9Var.c0 != 0.0f) {
                                j = 0;
                                float exp = (float) Math.exp((-max5) / 1700.0f);
                                double d2 = ga9Var.a0;
                                f6 = 2.4166098E-4f;
                                float f23 = ga9Var.c0;
                                f5 = min4;
                                ga9Var.a0 = d2 + ((1.0f - exp) * 1700.0f * f23);
                                float f24 = f23 * exp;
                                ga9Var.c0 = f24;
                                if (Math.abs(f24) < 1.2083049E-6f) {
                                    ga9Var.c0 = 0.0f;
                                }
                            } else {
                                f5 = min4;
                                j = 0;
                                f6 = 2.4166098E-4f;
                            }
                            if (e2) {
                                ga9Var.a0 += max5 * f6;
                            }
                        }
                        ga9Var.a0 %= 6.283185307179586d;
                        if (ga9Var.j0 && max5 > j && currentAnimationTimeMillis - ga9Var.n0 > 40) {
                            ga9Var.o0 *= (float) Math.exp((-max5) / 80.0f);
                        }
                        if (ga9Var.j0) {
                            f7 = ga9Var.o0;
                        } else {
                            f7 = (e2 ? f6 : 0.0f) + ga9Var.c0;
                        }
                        float max6 = 1.0f / ((Math.max(0.0f, (Math.abs(f7) / f6) - 1.0f) * 0.35f) + 1.0f);
                        if (max5 > j) {
                            float f25 = ga9Var.p0;
                            ga9Var.p0 = nk4.z(1.0f, (float) Math.exp((-max5) / 220.0f), max6 - f25, f25);
                        }
                        if (Math.abs(ga9Var.p0 - max6) > 0.001f) {
                            ga9Var.postInvalidateOnAnimation();
                        } else {
                            ga9Var.p0 = max6;
                        }
                        d = ga9Var.a0;
                    }
                    double d3 = t0;
                    float f26 = 0.24f;
                    ga9Var.d0 = f5 / (1.0f - (((float) Math.cos(d3)) * 0.24f));
                    ga9Var.e0 = f19;
                    ga9Var.f0 = max4 + cm.M(4.0f);
                    ga9Var.h0 = 0.0f;
                    ga9Var.g0 = 0.0f;
                    float l3 = Utilities.l((ga9Var.H - (a.getCurrentActionBarHeight() + cm.m)) / cm.M(f4));
                    int max7 = Math.max(ga9Var.P, 1);
                    int i6 = 0;
                    while (i6 < arrayList2.size()) {
                        fa9 fa9Var3 = (fa9) arrayList2.get(i6);
                        float f27 = f26;
                        int max8 = Math.max(fa9Var3.h, 0);
                        double d4 = d3;
                        float e3 = fa9Var3.m.e(false, 1.0f);
                        float[] fArr = v0;
                        float f28 = fArr[max8 % fArr.length] * f5;
                        double d5 = d;
                        double d6 = ((max8 * 6.283185307179586d) / max7) + d5;
                        float cos = ((float) Math.cos(d6)) * f28;
                        float sin = ((float) Math.sin(d6)) * f28;
                        float cos2 = (((float) Math.cos(d4)) * sin) / f28;
                        float f29 = 1.0f / (1.0f - (cos2 * f27));
                        float f30 = cos * f29;
                        int i7 = max7;
                        float sin2 = ((float) Math.sin(d4)) * sin * f29;
                        float[] fArr2 = u0;
                        double radians = Math.toRadians(fArr2[max8 % fArr2.length]);
                        float cos3 = 1.0f / (1.0f - (((float) Math.cos(d4)) * f27));
                        float f31 = f28 * cos3;
                        float sin3 = ((float) Math.sin(d4)) * f28 * cos3;
                        float M7 = (cm.M(21.0f) * cos3) + cm.M(8.0f);
                        float cos4 = (float) Math.cos(radians);
                        float sin4 = (float) Math.sin(radians);
                        int i8 = i6;
                        ArrayList arrayList4 = arrayList2;
                        ga9Var.g0 = Math.max(ga9Var.g0, ((float) Math.hypot(f31 * cos4, sin3 * sin4)) + M7);
                        ga9Var.h0 = Math.max(ga9Var.h0, ((float) Math.hypot(sin4 * f31, sin3 * cos4)) + M7);
                        double d7 = radians * ga9Var.p0;
                        float cos5 = (float) Math.cos(d7);
                        float sin5 = (float) Math.sin(d7);
                        float f32 = ((f30 * cos5) + f19) - (sin2 * sin5);
                        float M8 = (cos5 * sin2) + (sin5 * f30) + max4 + cm.M(4.0f);
                        float U12 = cm.U1(0.5f, 1.0f, e3) * f29;
                        float min5 = (ga9Var.r || e3 >= 1.0f) ? ga9Var.n : Math.min(e3, ga9Var.n);
                        float f33 = (max8 % 3) * 0.8f * 0.2f;
                        float l4 = min5 >= 1.0f - f33 ? 1.0f : Utilities.l(((min5 - 0.32f) + f33) / 0.68f);
                        if (l4 < 1.0f) {
                            f32 = cm.U1(f21, f32, decelerateInterpolator2.getInterpolation(l4));
                            linearInterpolator2 = linearInterpolator4;
                            M8 = cm.U1(f22, M8, linearInterpolator2.getInterpolation(l4));
                            U12 = cm.U1(U12 / 2.0f, U12, l4);
                        } else {
                            linearInterpolator2 = linearInterpolator4;
                        }
                        fa9Var3.p = f32;
                        fa9Var3.q = M8;
                        fa9Var3.r = U12;
                        fa9Var3.s = cos2;
                        fa9Var3.t = cm.U1(0.75f, 1.0f, (cos2 + 1.0f) / 2.0f) * nk4.h(1.0f, ga9Var.s, (1.0f - ga9Var.h) * e3, l3);
                        arrayList.add(fa9Var3);
                        i6 = i8 + 1;
                        linearInterpolator4 = linearInterpolator2;
                        f26 = f27;
                        max7 = i7;
                        d3 = d4;
                        d = d5;
                        arrayList2 = arrayList4;
                    }
                    Collections.sort(arrayList, new ku7((byte) 13));
                }
                ga9Var.a(canvas, false);
                l69Var = ga9Var.f;
                if (l69Var == null) {
                    l69Var.invalidate();
                    return;
                }
                return;
            }
        }
        z = false;
        ga9Var.W = z;
        if (z) {
        }
        ga9Var.a(canvas, false);
        l69Var = ga9Var.f;
        if (l69Var == null) {
        }
    }

    public View getFrontLayer() {
        if (!this.a) {
            return null;
        }
        l69 l69Var = this.f;
        if (l69Var != null) {
            return l69Var;
        }
        l69 l69Var2 = new l69((byte) 1, getContext(), this);
        this.f = l69Var2;
        return l69Var2;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        l69 l69Var = this.f;
        if (l69Var != null) {
            l69Var.invalidate();
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v18.f(this.b).b(this, v18.J3);
        ArrayList arrayList = this.N;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((fa9) obj).l.b(this);
        }
        c();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.f(this.b).n(this, v18.J3);
        ArrayList arrayList = this.N;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((fa9) obj).l.o(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00d8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0082  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        fa9 fa9Var;
        fa9 fa9Var2;
        if (this.e) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (this.a) {
                ArrayList arrayList = this.S;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    fa9Var = (fa9) arrayList.get(size);
                    if (fa9Var.t > 0.0f && fa9Var.n.contains(x, y) && (fa9Var.s >= 0.0f || Math.hypot(x - this.T, y - this.U) >= this.V)) {
                        break;
                    }
                }
                fa9Var = null;
                if (motionEvent.getAction() != 0) {
                    this.r0 = fa9Var;
                    if (fa9Var != null) {
                        fa9Var.o.c(true);
                    }
                } else if (motionEvent.getAction() == 2) {
                    fa9 fa9Var3 = this.r0;
                    if (fa9Var3 != fa9Var && fa9Var3 != null) {
                        fa9Var3.o.c(false);
                        this.r0 = null;
                    }
                } else if (motionEvent.getAction() == 1) {
                    fa9 fa9Var4 = this.r0;
                    if (fa9Var4 != null) {
                        l21.u(getContext(), "https://t.me/nft/" + fa9Var4.f);
                        this.r0.o.c(false);
                        this.r0 = null;
                    }
                } else if (motionEvent.getAction() == 3 && (fa9Var2 = this.r0) != null) {
                    fa9Var2.o.c(false);
                    this.r0 = null;
                }
                if (this.r0 == null) {
                    return true;
                }
            } else {
                int i = 0;
                while (true) {
                    ArrayList arrayList2 = this.N;
                    if (i >= arrayList2.size()) {
                        break;
                    }
                    if (((fa9) arrayList2.get(i)).n.contains(x, y)) {
                        fa9Var = (fa9) arrayList2.get(i);
                        break;
                    }
                    i++;
                }
                fa9Var = null;
                if (motionEvent.getAction() != 0) {
                }
                if (this.r0 == null) {
                }
            }
        }
        return false;
    }

    public void setActionBarActionMode(float f) {
        this.s = f;
        invalidate();
    }

    public void setActive(boolean z) {
        this.e = z;
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        super.setAlpha(f);
        l69 l69Var = this.f;
        if (l69Var != null) {
            l69Var.invalidate();
        }
    }

    public void setBubbles(boolean z) {
        this.a = s0 && z;
    }

    public void setExpandCoords(float f) {
        this.H = f;
        invalidate();
    }

    public void setExpandProgress(float f) {
        if (this.h != f) {
            this.h = f;
            invalidate();
        }
    }

    public void setProgressToStoriesInsets(float f) {
        if (this.K == f) {
            return;
        }
        this.K = f;
        invalidate();
    }
}
