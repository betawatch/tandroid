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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class o39 extends View implements qv7 {
    public static final boolean p0;
    public static final double q0;
    public static final float[] r0;
    public static final float[] s0;
    public float E;
    public float F;
    public final gn G;
    public float H;
    public x6b I;
    public final ArrayList J;
    public final ArrayList K;
    public final HashSet L;
    public int M;
    public final DecelerateInterpolator N;
    public final LinearInterpolator O;
    public final ArrayList P;
    public float Q;
    public float R;
    public float S;
    public boolean T;
    public double U;
    public long V;
    public float W;
    public boolean a;
    public float a0;
    public final int b;
    public float b0;
    public final long c;
    public float c0;
    public final v86 d;
    public float d0;
    public boolean e;
    public float e0;
    public sz8 f;
    public boolean f0;
    public boolean g0;
    public float h;
    public float h0;
    public float i0;
    public float j0;
    public long k0;
    public float l0;
    public float m0;
    public float n;
    public VelocityTracker n0;
    public n39 o0;
    public boolean r;
    public float s;
    public float w;
    public float x;
    public float y;

    static {
        p0 = Build.VERSION.SDK_INT >= 33;
        q0 = 0.3839724354387525d;
        r0 = new float[]{-24.0f, 16.0f, -8.0f, 28.0f, -16.0f, 6.0f};
        s0 = new float[]{1.0f, 0.9f, 1.06f, 0.95f, 1.03f, 0.88f};
    }

    public o39(Context context, int i, long j, v86 v86Var) {
        super(context);
        this.a = p0;
        this.e = true;
        this.G = new gn(this, 0L, 350L, f73.h);
        this.H = 1.0f;
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.L = new HashSet();
        this.N = new DecelerateInterpolator();
        this.O = new LinearInterpolator();
        this.P = new ArrayList();
        this.a0 = 1.0f;
        this.m0 = 1.0f;
        this.b = i;
        this.c = j;
        this.d = v86Var;
    }

    public final void a(Canvas canvas, boolean z) {
        if (this.T) {
            canvas.save();
            canvas.clipRect(0.0f, 0.0f, getWidth(), this.E);
            int i = 0;
            while (true) {
                ArrayList arrayList = this.P;
                if (i >= arrayList.size()) {
                    break;
                }
                n39 n39Var = (n39) arrayList.get(i);
                if ((n39Var.s >= 0.0f) == z && n39Var.t > 0.0f) {
                    float a = n39Var.o.a(0.1f) * n39Var.r;
                    float M = bm.M(21.0f) * a;
                    RectF rectF = n39Var.n;
                    float f = n39Var.p;
                    float f2 = n39Var.q;
                    rectF.set(f - M, f2 - M, f + M, f2 + M);
                    canvas.save();
                    canvas.translate(n39Var.p, n39Var.q);
                    canvas.scale(a, a);
                    if (n39Var.k == null || !canvas.isHardwareAccelerated()) {
                        Paint paint = n39Var.j;
                        if (paint != null) {
                            paint.setAlpha((int) (n39Var.t * 255.0f));
                            canvas.drawCircle(0.0f, 0.0f, bm.M(10.0f) + bm.M(21.0f), n39Var.j);
                        }
                    } else {
                        n39Var.k.setAlpha((int) (n39Var.t * 255.0f));
                        canvas.drawCircle(0.0f, 0.0f, bm.M(10.0f) + bm.M(21.0f), n39Var.k);
                    }
                    n39Var.g.d();
                    n39Var.g.b(canvas, gyb.p1(0.9f, -1), n39Var.t);
                    if (n39Var.l != null) {
                        int M2 = bm.M(26.0f);
                        int i2 = (-M2) / 2;
                        int i3 = M2 / 2;
                        n39Var.l.setBounds(i2, i2, i3, i3);
                        n39Var.l.setAlpha((int) (n39Var.t * 255.0f));
                        n39Var.l.draw(canvas);
                    }
                    canvas.restore();
                }
                i++;
            }
            canvas.restore();
            if (z) {
                return;
            }
            if (bf6.e(131072) || this.W != 0.0f || this.g0) {
                postInvalidateOnAnimation();
            }
        }
    }

    public final boolean b(float f, float f2) {
        return this.a && this.e && this.T && getVisibility() == 0 && getAlpha() >= 1.0f && this.h <= 0.0f && this.n >= 1.0f && f2 <= this.E && Math.abs(f - this.b0) <= this.d0 && Math.abs(f2 - this.c0) <= this.e0;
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
        o39 o39Var;
        ArrayList arrayList;
        int i2;
        int i3;
        n39 n39Var;
        n39 n39Var2;
        o39 o39Var2;
        if (!oj7.s1(this.b).n4.U1.f) {
            return;
        }
        this.M = oj7.s1(this.b).n4.S1.f();
        this.J.clear();
        this.J.addAll(this.K);
        this.K.clear();
        this.L.clear();
        long j = this.c;
        int i4 = this.b;
        if (j >= 0) {
            TLRPC.User X1 = oj7.s1(i4).X1(Long.valueOf(this.c));
            if (X1 != null) {
                emojiStatus = X1.emoji_status;
            }
            emojiStatus = null;
        } else {
            TLRPC.User X12 = oj7.s1(i4).X1(Long.valueOf(-this.c));
            if (X12 != null) {
                emojiStatus = X12.emoji_status;
            }
            emojiStatus = null;
        }
        if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            this.L.add(Long.valueOf(((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id));
        }
        x6b D = g7b.v(this.b, false).D(this.c, true);
        this.I = D;
        if (D != null) {
            for (int i5 = 0; i5 < this.I.l.size(); i5++) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.I.l.get(i5);
                if (!savedStarGift.unsaved && savedStarGift.pinned_to_top) {
                    TL_stars.StarGift starGift = savedStarGift.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        n39 n39Var3 = new n39(this, (TL_stars.TL_starGiftUnique) starGift);
                        if (!this.L.contains(Long.valueOf(n39Var3.a))) {
                            this.K.add(n39Var3);
                            this.L.add(Long.valueOf(n39Var3.a));
                        }
                    }
                }
            }
        }
        if (this.K.size() == this.J.size()) {
            for (int i6 = 0; i6 < this.K.size(); i6++) {
                n39 n39Var4 = (n39) this.K.get(i6);
                n39 n39Var5 = (n39) this.J.get(i6);
                if (n39Var5 == null) {
                    n39Var4.getClass();
                } else if (n39Var5.a == n39Var4.a) {
                }
            }
            z = false;
            i = 0;
            while (i < this.K.size()) {
                n39 n39Var6 = (n39) this.K.get(i);
                int i7 = 0;
                while (true) {
                    if (i7 >= this.J.size()) {
                        n39Var2 = null;
                        break;
                    } else {
                        if (((n39) this.J.get(i7)).a == n39Var6.a) {
                            n39Var2 = (n39) this.J.get(i7);
                            break;
                        }
                        i7++;
                    }
                }
                if (n39Var2 != null) {
                    n39Var6.getClass();
                    n39Var6.i = n39Var2.i;
                    n39Var6.l = n39Var2.l;
                    n39Var6.j = n39Var2.j;
                    n39Var6.k = n39Var2.k;
                    n39Var6.m = n39Var2.m;
                    n39Var6.g = n39Var2.g;
                    n39Var6.h = n39Var2.h;
                    o39Var2 = this;
                } else {
                    float M = bm.M(22.5f);
                    int i8 = n39Var6.d;
                    n39Var6.i = new RadialGradient(0.0f, 0.0f, M, new int[]{i8, gyb.p1(0.0f, i8)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                    Paint paint = new Paint(1);
                    n39Var6.j = paint;
                    paint.setShader(n39Var6.i);
                    if (this.a) {
                        n39Var6.k = t4.b(bm.M(21.0f), bm.M(10.0f), n39Var6.d, n39Var6.e);
                    }
                    TLRPC.Document document = n39Var6.b;
                    int i9 = this.b;
                    if (document != null) {
                        n39Var6.l = qm.l(i9, 0, document);
                    } else {
                        n39Var6.l = qm.m(i9, n39Var6.c, null, 0);
                    }
                    o39Var2 = this;
                    gn gnVar = new gn(o39Var2, 0L, 320L, (Interpolator) null);
                    n39Var6.m = gnVar;
                    gnVar.e(true, 0.0f);
                    if (o39Var2.isAttachedToWindow()) {
                        n39Var6.l.b(o39Var2);
                    }
                }
                i++;
                this = o39Var2;
            }
            o39Var = this;
            arrayList = new ArrayList();
            for (i2 = 0; i2 < o39Var.M; i2 = jo4.g(i2, i2, 1, arrayList)) {
            }
            for (i3 = 0; i3 < o39Var.J.size(); i3++) {
                n39 n39Var7 = (n39) o39Var.J.get(i3);
                int i10 = 0;
                while (true) {
                    if (i10 >= o39Var.K.size()) {
                        n39Var = null;
                        break;
                    } else {
                        if (((n39) o39Var.K.get(i10)).a == n39Var7.a) {
                            n39Var = (n39) o39Var.K.get(i10);
                            break;
                        }
                        i10++;
                    }
                }
                if (n39Var == null) {
                    n39Var7.l.o(o39Var);
                    n39Var7.l = null;
                    n39Var7.i = null;
                } else {
                    arrayList.remove(Integer.valueOf(n39Var7.h));
                }
            }
            if (!arrayList.isEmpty()) {
                pf0 pf0Var = new pf0(arrayList);
                for (int i11 = 0; i11 < o39Var.K.size(); i11++) {
                    n39 n39Var8 = (n39) o39Var.K.get(i11);
                    if (n39Var8.h == -1) {
                        n39Var8.h = ((Integer) pf0Var.b()).intValue();
                    }
                }
            }
            if (z) {
                return;
            }
            o39Var.invalidate();
            return;
        }
        z = true;
        i = 0;
        while (i < this.K.size()) {
        }
        o39Var = this;
        arrayList = new ArrayList();
        while (i2 < o39Var.M) {
        }
        while (i3 < o39Var.J.size()) {
        }
        if (!arrayList.isEmpty()) {
        }
        if (z) {
        }
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.J3 && ((Long) objArr[0]).longValue() == this.c) {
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
        n39 n39Var;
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
        sz8 sz8Var;
        o39 o39Var = this;
        boolean z2 = o39Var.a;
        LinearInterpolator linearInterpolator3 = o39Var.O;
        DecelerateInterpolator decelerateInterpolator2 = o39Var.N;
        ArrayList arrayList2 = o39Var.K;
        v86 v86Var = o39Var.d;
        if (!z2) {
            if (arrayList2.isEmpty() || o39Var.h >= 1.0f || o39Var.n <= 0.0f) {
                return;
            }
            float x = v86Var.getX();
            float y = v86Var.getY();
            float scaleX = v86Var.getScaleX() * v86Var.getWidth();
            float scaleY = v86Var.getScaleY() * v86Var.getHeight();
            float O = bm.O(96.0f);
            float min = Math.min(x, (o39Var.getWidth() - O) / 2.0f);
            float B = zu2.B(o39Var.F, O, 2.0f, y);
            float max = Math.max(scaleX, O);
            float max2 = Math.max(scaleY, O);
            canvas.save();
            canvas.clipRect(0.0f, 0.0f, o39Var.getWidth(), o39Var.E);
            float f8 = (max / 2.0f) + min;
            float f9 = (max2 / 2.0f) + B;
            float f10 = (scaleX / 2.0f) + x;
            float f11 = (scaleY / 2.0f) + y;
            float f12 = o39Var.E;
            float f13 = f12 / o39Var.F;
            float l2 = Utilities.l((f12 - (a.getCurrentActionBarHeight() + bm.m)) / bm.M(50.0f));
            int i = 0;
            while (i < arrayList2.size()) {
                n39 n39Var2 = (n39) arrayList2.get(i);
                int i2 = i;
                float e = n39Var2.m.e(false, 1.0f);
                float U1 = bm.U1(0.5f, 1.0f, e);
                float f14 = f9;
                float y2 = jo4.y(1.0f, o39Var.s, (1.0f - o39Var.h) * e, l2);
                int i3 = n39Var2.h;
                if (i3 != 0) {
                    if (i3 != 1) {
                        f2 = 0.9f;
                        if (i3 == 2) {
                            f = l2;
                            M = ((f8 * 2.0f) / 3.0f) - (bm.M(12.0f) * f13);
                            M4 = (B + max2) - bm.M(16.0f);
                        } else if (i3 == 3) {
                            f = l2;
                            M = (bm.M(20.0f) * f13) + (1.5f * f8);
                            M2 = f14 - bm.M(13.0f);
                        } else if (i3 != 4) {
                            M = (bm.M(12.0f) * f13) + ((f8 * 4.0f) / 3.0f);
                            f = l2;
                            M3 = (B + max2) - bm.M(16.0f);
                        } else {
                            f = l2;
                            M = (bm.M(12.0f) * f13) + ((f8 * 4.0f) / 3.0f);
                            M4 = B - bm.M(4.0f);
                        }
                        M2 = M4;
                        float min2 = (!o39Var.r || e >= 1.0f) ? o39Var.n : Math.min(e, o39Var.n);
                        float f15 = f2 * 0.2f;
                        l = min2 >= 1.0f - f15 ? 1.0f : Utilities.l(((min2 - 0.32000002f) + f15) / 0.67999995f);
                        if (l < 1.0f) {
                            M = bm.U1(f10, M, decelerateInterpolator2.getInterpolation(l));
                            M2 = bm.U1(f11, M2, linearInterpolator3.getInterpolation(l));
                            f3 = 2.0f;
                            U1 = bm.U1(U1 / 2.0f, U1, l);
                        } else {
                            f3 = 2.0f;
                        }
                        if (y2 <= 0.0f) {
                            linearInterpolator = linearInterpolator3;
                            decelerateInterpolator = decelerateInterpolator2;
                        } else {
                            float M5 = bm.M(45.0f);
                            float f16 = U1;
                            float f17 = M5 / f3;
                            linearInterpolator = linearInterpolator3;
                            decelerateInterpolator = decelerateInterpolator2;
                            n39Var2.n.set(M - f17, M2 - f17, M + f17, M2 + f17);
                            canvas.save();
                            canvas.translate(M, M2);
                            canvas.rotate(0.0f);
                            float a = n39Var2.o.a(0.1f) * f16;
                            canvas.scale(a, a);
                            n39Var2.g.d();
                            n39Var2.g.b(canvas, n39Var2.d, y2);
                            Paint paint = n39Var2.j;
                            if (paint != null) {
                                paint.setAlpha((int) (y2 * 255.0f * 1.0f));
                                float f18 = (-M5) / 2.0f;
                                n39Var = n39Var2;
                                canvas.drawRect(f18, f18, f17, f17, n39Var2.j);
                            } else {
                                n39Var = n39Var2;
                            }
                            if (n39Var.l != null) {
                                int M6 = bm.M(24.0f);
                                int i4 = (-M6) / 2;
                                int i5 = M6 / 2;
                                n39Var.l.setBounds(i4, i4, i5, i5);
                                n39Var.l.setAlpha((int) (y2 * 255.0f));
                                n39Var.l.draw(canvas);
                            }
                            canvas.restore();
                        }
                        i = i2 + 1;
                        o39Var = this;
                        f9 = f14;
                        linearInterpolator3 = linearInterpolator;
                        decelerateInterpolator2 = decelerateInterpolator;
                        l2 = f;
                    } else {
                        f = l2;
                        M = ((f8 * 2.0f) / 3.0f) - (bm.M(6.0f) * f13);
                        M3 = B - bm.M(4.0f);
                    }
                    M2 = M3;
                    f2 = 0.0f;
                    if (o39Var.r) {
                    }
                    float f152 = f2 * 0.2f;
                    if (min2 >= 1.0f - f152) {
                    }
                    if (l < 1.0f) {
                    }
                    if (y2 <= 0.0f) {
                    }
                    i = i2 + 1;
                    o39Var = this;
                    f9 = f14;
                    linearInterpolator3 = linearInterpolator;
                    decelerateInterpolator2 = decelerateInterpolator;
                    l2 = f;
                } else {
                    f = l2;
                    M = (f8 / 2.0f) - (bm.M(20.0f) * f13);
                    M2 = f14 - bm.M(13.0f);
                }
                f2 = 1.6f;
                if (o39Var.r) {
                }
                float f1522 = f2 * 0.2f;
                if (min2 >= 1.0f - f1522) {
                }
                if (l < 1.0f) {
                }
                if (y2 <= 0.0f) {
                }
                i = i2 + 1;
                o39Var = this;
                f9 = f14;
                linearInterpolator3 = linearInterpolator;
                decelerateInterpolator2 = decelerateInterpolator;
                l2 = f;
            }
            canvas.restore();
            return;
        }
        ArrayList arrayList3 = o39Var.P;
        arrayList3.clear();
        if (arrayList2.isEmpty()) {
            f4 = 50.0f;
        } else {
            f4 = 50.0f;
            if (o39Var.h < 1.0f && o39Var.n > 0.0f) {
                z = true;
                o39Var.T = z;
                if (z) {
                    float x2 = v86Var.getX();
                    float y3 = v86Var.getY();
                    float width = v86Var.getWidth() * v86Var.getScaleX();
                    float scaleY2 = v86Var.getScaleY() * v86Var.getHeight();
                    float O2 = bm.O(96.0f);
                    float min3 = Math.min(x2, (o39Var.getWidth() - O2) / 2.0f);
                    float B2 = zu2.B(o39Var.F, O2, 2.0f, y3);
                    float max3 = Math.max(width, O2) / 2.0f;
                    float f19 = min3 + max3;
                    float max4 = (Math.max(scaleY2, O2) / 2.0f) + B2;
                    float f20 = width / 2.0f;
                    float f21 = x2 + f20;
                    float f22 = (scaleY2 / 2.0f) + y3;
                    o39Var.Q = f21;
                    o39Var.R = f22;
                    o39Var.S = f20;
                    float min4 = Math.min(2.5f * max3, ((o39Var.getWidth() / 2.0f) - (bm.M(21.0f) * 1.24f)) - bm.M(8.0f));
                    boolean e2 = bf6.e(131072);
                    long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                    LinearInterpolator linearInterpolator4 = linearInterpolator3;
                    long j2 = o39Var.V;
                    if (j2 == 0) {
                        d = e2 ? ((currentAnimationTimeMillis % 26000) * 6.283185307179586d) / 26000.0d : 0.0d;
                        o39Var.U = d;
                        o39Var.V = currentAnimationTimeMillis;
                        arrayList = arrayList3;
                        f5 = min4;
                    } else {
                        arrayList = arrayList3;
                        long max5 = Math.max(0L, Math.min(currentAnimationTimeMillis - j2, 100L));
                        o39Var.V = currentAnimationTimeMillis;
                        if (o39Var.g0 || max5 <= 0) {
                            f5 = min4;
                            j = 0;
                            f6 = 2.4166098E-4f;
                        } else {
                            if (o39Var.W != 0.0f) {
                                j = 0;
                                float exp = (float) Math.exp((-max5) / 1700.0f);
                                double d2 = o39Var.U;
                                f6 = 2.4166098E-4f;
                                float f23 = o39Var.W;
                                f5 = min4;
                                o39Var.U = d2 + ((1.0f - exp) * 1700.0f * f23);
                                float f24 = f23 * exp;
                                o39Var.W = f24;
                                if (Math.abs(f24) < 1.2083049E-6f) {
                                    o39Var.W = 0.0f;
                                }
                            } else {
                                f5 = min4;
                                j = 0;
                                f6 = 2.4166098E-4f;
                            }
                            if (e2) {
                                o39Var.U += max5 * f6;
                            }
                        }
                        o39Var.U %= 6.283185307179586d;
                        if (o39Var.g0 && max5 > j && currentAnimationTimeMillis - o39Var.k0 > 40) {
                            o39Var.l0 *= (float) Math.exp((-max5) / 80.0f);
                        }
                        if (o39Var.g0) {
                            f7 = o39Var.l0;
                        } else {
                            f7 = (e2 ? f6 : 0.0f) + o39Var.W;
                        }
                        float max6 = 1.0f / ((Math.max(0.0f, (Math.abs(f7) / f6) - 1.0f) * 0.35f) + 1.0f);
                        if (max5 > j) {
                            float f25 = o39Var.m0;
                            o39Var.m0 = jo4.z(1.0f, (float) Math.exp((-max5) / 220.0f), max6 - f25, f25);
                        }
                        if (Math.abs(o39Var.m0 - max6) > 0.001f) {
                            o39Var.postInvalidateOnAnimation();
                        } else {
                            o39Var.m0 = max6;
                        }
                        d = o39Var.U;
                    }
                    double d3 = q0;
                    float f26 = 0.24f;
                    o39Var.a0 = f5 / (1.0f - (((float) Math.cos(d3)) * 0.24f));
                    o39Var.b0 = f19;
                    o39Var.c0 = max4 + bm.M(4.0f);
                    o39Var.e0 = 0.0f;
                    o39Var.d0 = 0.0f;
                    float l3 = Utilities.l((o39Var.E - (a.getCurrentActionBarHeight() + bm.m)) / bm.M(f4));
                    int max7 = Math.max(o39Var.M, 1);
                    int i6 = 0;
                    while (i6 < arrayList2.size()) {
                        n39 n39Var3 = (n39) arrayList2.get(i6);
                        float f27 = f26;
                        int max8 = Math.max(n39Var3.h, 0);
                        double d4 = d3;
                        float e3 = n39Var3.m.e(false, 1.0f);
                        float[] fArr = s0;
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
                        float[] fArr2 = r0;
                        double radians = Math.toRadians(fArr2[max8 % fArr2.length]);
                        float cos3 = 1.0f / (1.0f - (((float) Math.cos(d4)) * f27));
                        float f31 = f28 * cos3;
                        float sin3 = ((float) Math.sin(d4)) * f28 * cos3;
                        float M7 = (bm.M(21.0f) * cos3) + bm.M(8.0f);
                        float cos4 = (float) Math.cos(radians);
                        float sin4 = (float) Math.sin(radians);
                        int i8 = i6;
                        ArrayList arrayList4 = arrayList2;
                        o39Var.d0 = Math.max(o39Var.d0, ((float) Math.hypot(f31 * cos4, sin3 * sin4)) + M7);
                        o39Var.e0 = Math.max(o39Var.e0, ((float) Math.hypot(sin4 * f31, sin3 * cos4)) + M7);
                        double d7 = radians * o39Var.m0;
                        float cos5 = (float) Math.cos(d7);
                        float sin5 = (float) Math.sin(d7);
                        float f32 = ((f30 * cos5) + f19) - (sin2 * sin5);
                        float M8 = (cos5 * sin2) + (sin5 * f30) + max4 + bm.M(4.0f);
                        float U12 = bm.U1(0.5f, 1.0f, e3) * f29;
                        float min5 = (o39Var.r || e3 >= 1.0f) ? o39Var.n : Math.min(e3, o39Var.n);
                        float f33 = (max8 % 3) * 0.8f * 0.2f;
                        float l4 = min5 >= 1.0f - f33 ? 1.0f : Utilities.l(((min5 - 0.32f) + f33) / 0.68f);
                        if (l4 < 1.0f) {
                            f32 = bm.U1(f21, f32, decelerateInterpolator2.getInterpolation(l4));
                            linearInterpolator2 = linearInterpolator4;
                            M8 = bm.U1(f22, M8, linearInterpolator2.getInterpolation(l4));
                            U12 = bm.U1(U12 / 2.0f, U12, l4);
                        } else {
                            linearInterpolator2 = linearInterpolator4;
                        }
                        n39Var3.p = f32;
                        n39Var3.q = M8;
                        n39Var3.r = U12;
                        n39Var3.s = cos2;
                        n39Var3.t = bm.U1(0.75f, 1.0f, (cos2 + 1.0f) / 2.0f) * jo4.y(1.0f, o39Var.s, (1.0f - o39Var.h) * e3, l3);
                        arrayList.add(n39Var3);
                        i6 = i8 + 1;
                        linearInterpolator4 = linearInterpolator2;
                        f26 = f27;
                        max7 = i7;
                        d3 = d4;
                        d = d5;
                        arrayList2 = arrayList4;
                    }
                    Collections.sort(arrayList, new qs7((byte) 12));
                }
                o39Var.a(canvas, false);
                sz8Var = o39Var.f;
                if (sz8Var == null) {
                    sz8Var.invalidate();
                    return;
                }
                return;
            }
        }
        z = false;
        o39Var.T = z;
        if (z) {
        }
        o39Var.a(canvas, false);
        sz8Var = o39Var.f;
        if (sz8Var == null) {
        }
    }

    public View getFrontLayer() {
        if (!this.a) {
            return null;
        }
        sz8 sz8Var = this.f;
        if (sz8Var != null) {
            return sz8Var;
        }
        sz8 sz8Var2 = new sz8((byte) 1, getContext(), this);
        this.f = sz8Var2;
        return sz8Var2;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        sz8 sz8Var = this.f;
        if (sz8Var != null) {
            sz8Var.invalidate();
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        uv7.f(this.b).b(this, uv7.J3);
        ArrayList arrayList = this.K;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((n39) obj).l.b(this);
        }
        c();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        uv7.f(this.b).n(this, uv7.J3);
        ArrayList arrayList = this.K;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((n39) obj).l.o(this);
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
        n39 n39Var;
        n39 n39Var2;
        if (this.e) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (this.a) {
                ArrayList arrayList = this.P;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    n39Var = (n39) arrayList.get(size);
                    if (n39Var.t > 0.0f && n39Var.n.contains(x, y) && (n39Var.s >= 0.0f || Math.hypot(x - this.Q, y - this.R) >= this.S)) {
                        break;
                    }
                }
                n39Var = null;
                if (motionEvent.getAction() != 0) {
                    this.o0 = n39Var;
                    if (n39Var != null) {
                        n39Var.o.c(true);
                    }
                } else if (motionEvent.getAction() == 2) {
                    n39 n39Var3 = this.o0;
                    if (n39Var3 != n39Var && n39Var3 != null) {
                        n39Var3.o.c(false);
                        this.o0 = null;
                    }
                } else if (motionEvent.getAction() == 1) {
                    n39 n39Var4 = this.o0;
                    if (n39Var4 != null) {
                        v11.u(getContext(), "https://t.me/nft/" + n39Var4.f);
                        this.o0.o.c(false);
                        this.o0 = null;
                    }
                } else if (motionEvent.getAction() == 3 && (n39Var2 = this.o0) != null) {
                    n39Var2.o.c(false);
                    this.o0 = null;
                }
                if (this.o0 == null) {
                    return true;
                }
            } else {
                int i = 0;
                while (true) {
                    ArrayList arrayList2 = this.K;
                    if (i >= arrayList2.size()) {
                        break;
                    }
                    if (((n39) arrayList2.get(i)).n.contains(x, y)) {
                        n39Var = (n39) arrayList2.get(i);
                        break;
                    }
                    i++;
                }
                n39Var = null;
                if (motionEvent.getAction() != 0) {
                }
                if (this.o0 == null) {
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
        sz8 sz8Var = this.f;
        if (sz8Var != null) {
            sz8Var.invalidate();
        }
    }

    public void setBubbles(boolean z) {
        this.a = p0 && z;
    }

    public void setExpandCoords(float f) {
        this.E = f;
        invalidate();
    }

    public void setExpandProgress(float f) {
        if (this.h != f) {
            this.h = f;
            invalidate();
        }
    }

    public void setProgressToStoriesInsets(float f) {
        if (this.H == f) {
            return;
        }
        this.H = f;
        invalidate();
    }
}
