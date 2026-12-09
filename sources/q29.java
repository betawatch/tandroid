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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class q29 extends View implements zu7 {
    public static final boolean p0;
    public static final double q0;
    public static final float[] r0;
    public static final float[] s0;
    public float E;
    public float F;
    public final gn G;
    public float H;
    public j5b I;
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
    public final i46 d;
    public float d0;
    public boolean e;
    public float e0;
    public uy8 f;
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
    public p29 o0;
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

    public q29(Context context, int i, long j, i46 i46Var) {
        super(context);
        this.a = p0;
        this.e = true;
        this.G = new gn(this, 0L, 350L, t63.h);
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
        this.d = i46Var;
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
                p29 p29Var = (p29) arrayList.get(i);
                if ((p29Var.s >= 0.0f) == z && p29Var.t > 0.0f) {
                    float a = p29Var.o.a(0.1f) * p29Var.r;
                    float M = bm.M(21.0f) * a;
                    RectF rectF = p29Var.n;
                    float f = p29Var.p;
                    float f2 = p29Var.q;
                    rectF.set(f - M, f2 - M, f + M, f2 + M);
                    canvas.save();
                    canvas.translate(p29Var.p, p29Var.q);
                    canvas.scale(a, a);
                    if (p29Var.k == null || !canvas.isHardwareAccelerated()) {
                        Paint paint = p29Var.j;
                        if (paint != null) {
                            paint.setAlpha((int) (p29Var.t * 255.0f));
                            canvas.drawCircle(0.0f, 0.0f, bm.M(10.0f) + bm.M(21.0f), p29Var.j);
                        }
                    } else {
                        p29Var.k.setAlpha((int) (p29Var.t * 255.0f));
                        canvas.drawCircle(0.0f, 0.0f, bm.M(10.0f) + bm.M(21.0f), p29Var.k);
                    }
                    p29Var.g.d();
                    p29Var.g.b(canvas, nwb.r1(0.9f, -1), p29Var.t);
                    if (p29Var.l != null) {
                        int M2 = bm.M(26.0f);
                        int i2 = (-M2) / 2;
                        int i3 = M2 / 2;
                        p29Var.l.setBounds(i2, i2, i3, i3);
                        p29Var.l.setAlpha((int) (p29Var.t * 255.0f));
                        p29Var.l.draw(canvas);
                    }
                    canvas.restore();
                }
                i++;
            }
            canvas.restore();
            if (z) {
                return;
            }
            if (be6.e(131072) || this.W != 0.0f || this.g0) {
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
        q29 q29Var;
        ArrayList arrayList;
        int i2;
        int i3;
        p29 p29Var;
        p29 p29Var2;
        q29 q29Var2;
        if (!xi7.s1(this.b).n4.W1.f) {
            return;
        }
        this.M = xi7.s1(this.b).n4.U1.f();
        this.J.clear();
        this.J.addAll(this.K);
        this.K.clear();
        this.L.clear();
        long j = this.c;
        int i4 = this.b;
        if (j >= 0) {
            TLRPC.User X1 = xi7.s1(i4).X1(Long.valueOf(this.c));
            if (X1 != null) {
                emojiStatus = X1.emoji_status;
            }
            emojiStatus = null;
        } else {
            TLRPC.User X12 = xi7.s1(i4).X1(Long.valueOf(-this.c));
            if (X12 != null) {
                emojiStatus = X12.emoji_status;
            }
            emojiStatus = null;
        }
        if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            this.L.add(Long.valueOf(((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id));
        }
        j5b D = s5b.v(this.b, false).D(this.c, true);
        this.I = D;
        if (D != null) {
            for (int i5 = 0; i5 < this.I.l.size(); i5++) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.I.l.get(i5);
                if (!savedStarGift.unsaved && savedStarGift.pinned_to_top) {
                    TL_stars.StarGift starGift = savedStarGift.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        p29 p29Var3 = new p29(this, (TL_stars.TL_starGiftUnique) starGift);
                        if (!this.L.contains(Long.valueOf(p29Var3.a))) {
                            this.K.add(p29Var3);
                            this.L.add(Long.valueOf(p29Var3.a));
                        }
                    }
                }
            }
        }
        if (this.K.size() == this.J.size()) {
            for (int i6 = 0; i6 < this.K.size(); i6++) {
                p29 p29Var4 = (p29) this.K.get(i6);
                p29 p29Var5 = (p29) this.J.get(i6);
                if (p29Var5 == null) {
                    p29Var4.getClass();
                } else if (p29Var5.a == p29Var4.a) {
                }
            }
            z = false;
            i = 0;
            while (i < this.K.size()) {
                p29 p29Var6 = (p29) this.K.get(i);
                int i7 = 0;
                while (true) {
                    if (i7 >= this.J.size()) {
                        p29Var2 = null;
                        break;
                    } else {
                        if (((p29) this.J.get(i7)).a == p29Var6.a) {
                            p29Var2 = (p29) this.J.get(i7);
                            break;
                        }
                        i7++;
                    }
                }
                if (p29Var2 != null) {
                    p29Var6.getClass();
                    p29Var6.i = p29Var2.i;
                    p29Var6.l = p29Var2.l;
                    p29Var6.j = p29Var2.j;
                    p29Var6.k = p29Var2.k;
                    p29Var6.m = p29Var2.m;
                    p29Var6.g = p29Var2.g;
                    p29Var6.h = p29Var2.h;
                    q29Var2 = this;
                } else {
                    float M = bm.M(22.5f);
                    int i8 = p29Var6.d;
                    p29Var6.i = new RadialGradient(0.0f, 0.0f, M, new int[]{i8, nwb.r1(0.0f, i8)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                    Paint paint = new Paint(1);
                    p29Var6.j = paint;
                    paint.setShader(p29Var6.i);
                    if (this.a) {
                        p29Var6.k = t4.b(bm.M(21.0f), bm.M(10.0f), p29Var6.d, p29Var6.e);
                    }
                    TLRPC.Document document = p29Var6.b;
                    int i9 = this.b;
                    if (document != null) {
                        p29Var6.l = qm.l(i9, 0, document);
                    } else {
                        p29Var6.l = qm.m(i9, p29Var6.c, null, 0);
                    }
                    q29Var2 = this;
                    gn gnVar = new gn(q29Var2, 0L, 320L, (Interpolator) null);
                    p29Var6.m = gnVar;
                    gnVar.e(true, 0.0f);
                    if (q29Var2.isAttachedToWindow()) {
                        p29Var6.l.b(q29Var2);
                    }
                }
                i++;
                this = q29Var2;
            }
            q29Var = this;
            arrayList = new ArrayList();
            for (i2 = 0; i2 < q29Var.M; i2 = bh4.g(i2, i2, 1, arrayList)) {
            }
            for (i3 = 0; i3 < q29Var.J.size(); i3++) {
                p29 p29Var7 = (p29) q29Var.J.get(i3);
                int i10 = 0;
                while (true) {
                    if (i10 >= q29Var.K.size()) {
                        p29Var = null;
                        break;
                    } else {
                        if (((p29) q29Var.K.get(i10)).a == p29Var7.a) {
                            p29Var = (p29) q29Var.K.get(i10);
                            break;
                        }
                        i10++;
                    }
                }
                if (p29Var == null) {
                    p29Var7.l.o(q29Var);
                    p29Var7.l = null;
                    p29Var7.i = null;
                } else {
                    arrayList.remove(Integer.valueOf(p29Var7.h));
                }
            }
            if (!arrayList.isEmpty()) {
                of0 of0Var = new of0(arrayList);
                for (int i11 = 0; i11 < q29Var.K.size(); i11++) {
                    p29 p29Var8 = (p29) q29Var.K.get(i11);
                    if (p29Var8.h == -1) {
                        p29Var8.h = ((Integer) of0Var.b()).intValue();
                    }
                }
            }
            if (z) {
                return;
            }
            q29Var.invalidate();
            return;
        }
        z = true;
        i = 0;
        while (i < this.K.size()) {
        }
        q29Var = this;
        arrayList = new ArrayList();
        while (i2 < q29Var.M) {
        }
        while (i3 < q29Var.J.size()) {
        }
        if (!arrayList.isEmpty()) {
        }
        if (z) {
        }
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.J3 && ((Long) objArr[0]).longValue() == this.c) {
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
        p29 p29Var;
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
        uy8 uy8Var;
        q29 q29Var = this;
        boolean z2 = q29Var.a;
        LinearInterpolator linearInterpolator3 = q29Var.O;
        DecelerateInterpolator decelerateInterpolator2 = q29Var.N;
        ArrayList arrayList2 = q29Var.K;
        i46 i46Var = q29Var.d;
        if (!z2) {
            if (arrayList2.isEmpty() || q29Var.h >= 1.0f || q29Var.n <= 0.0f) {
                return;
            }
            float x = i46Var.getX();
            float y = i46Var.getY();
            float scaleX = i46Var.getScaleX() * i46Var.getWidth();
            float scaleY = i46Var.getScaleY() * i46Var.getHeight();
            float O = bm.O(96.0f);
            float min = Math.min(x, (q29Var.getWidth() - O) / 2.0f);
            float B = lu2.B(q29Var.F, O, 2.0f, y);
            float max = Math.max(scaleX, O);
            float max2 = Math.max(scaleY, O);
            canvas.save();
            canvas.clipRect(0.0f, 0.0f, q29Var.getWidth(), q29Var.E);
            float f8 = (max / 2.0f) + min;
            float f9 = (max2 / 2.0f) + B;
            float f10 = (scaleX / 2.0f) + x;
            float f11 = (scaleY / 2.0f) + y;
            float f12 = q29Var.E;
            float f13 = f12 / q29Var.F;
            float l2 = Utilities.l((f12 - (a.getCurrentActionBarHeight() + bm.m)) / bm.M(50.0f));
            int i = 0;
            while (i < arrayList2.size()) {
                p29 p29Var2 = (p29) arrayList2.get(i);
                int i2 = i;
                float e = p29Var2.m.e(false, 1.0f);
                float U1 = bm.U1(0.5f, 1.0f, e);
                float f14 = f9;
                float z3 = bh4.z(1.0f, q29Var.s, (1.0f - q29Var.h) * e, l2);
                int i3 = p29Var2.h;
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
                        float min2 = (!q29Var.r || e >= 1.0f) ? q29Var.n : Math.min(e, q29Var.n);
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
                        if (z3 <= 0.0f) {
                            linearInterpolator = linearInterpolator3;
                            decelerateInterpolator = decelerateInterpolator2;
                        } else {
                            float M5 = bm.M(45.0f);
                            float f16 = U1;
                            float f17 = M5 / f3;
                            linearInterpolator = linearInterpolator3;
                            decelerateInterpolator = decelerateInterpolator2;
                            p29Var2.n.set(M - f17, M2 - f17, M + f17, M2 + f17);
                            canvas.save();
                            canvas.translate(M, M2);
                            canvas.rotate(0.0f);
                            float a = p29Var2.o.a(0.1f) * f16;
                            canvas.scale(a, a);
                            p29Var2.g.d();
                            p29Var2.g.b(canvas, p29Var2.d, z3);
                            Paint paint = p29Var2.j;
                            if (paint != null) {
                                paint.setAlpha((int) (z3 * 255.0f * 1.0f));
                                float f18 = (-M5) / 2.0f;
                                p29Var = p29Var2;
                                canvas.drawRect(f18, f18, f17, f17, p29Var2.j);
                            } else {
                                p29Var = p29Var2;
                            }
                            if (p29Var.l != null) {
                                int M6 = bm.M(24.0f);
                                int i4 = (-M6) / 2;
                                int i5 = M6 / 2;
                                p29Var.l.setBounds(i4, i4, i5, i5);
                                p29Var.l.setAlpha((int) (z3 * 255.0f));
                                p29Var.l.draw(canvas);
                            }
                            canvas.restore();
                        }
                        i = i2 + 1;
                        q29Var = this;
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
                    if (q29Var.r) {
                    }
                    float f152 = f2 * 0.2f;
                    if (min2 >= 1.0f - f152) {
                    }
                    if (l < 1.0f) {
                    }
                    if (z3 <= 0.0f) {
                    }
                    i = i2 + 1;
                    q29Var = this;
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
                if (q29Var.r) {
                }
                float f1522 = f2 * 0.2f;
                if (min2 >= 1.0f - f1522) {
                }
                if (l < 1.0f) {
                }
                if (z3 <= 0.0f) {
                }
                i = i2 + 1;
                q29Var = this;
                f9 = f14;
                linearInterpolator3 = linearInterpolator;
                decelerateInterpolator2 = decelerateInterpolator;
                l2 = f;
            }
            canvas.restore();
            return;
        }
        ArrayList arrayList3 = q29Var.P;
        arrayList3.clear();
        if (arrayList2.isEmpty()) {
            f4 = 50.0f;
        } else {
            f4 = 50.0f;
            if (q29Var.h < 1.0f && q29Var.n > 0.0f) {
                z = true;
                q29Var.T = z;
                if (z) {
                    float x2 = i46Var.getX();
                    float y2 = i46Var.getY();
                    float width = i46Var.getWidth() * i46Var.getScaleX();
                    float scaleY2 = i46Var.getScaleY() * i46Var.getHeight();
                    float O2 = bm.O(96.0f);
                    float min3 = Math.min(x2, (q29Var.getWidth() - O2) / 2.0f);
                    float B2 = lu2.B(q29Var.F, O2, 2.0f, y2);
                    float max3 = Math.max(width, O2) / 2.0f;
                    float f19 = min3 + max3;
                    float max4 = (Math.max(scaleY2, O2) / 2.0f) + B2;
                    float f20 = width / 2.0f;
                    float f21 = x2 + f20;
                    float f22 = (scaleY2 / 2.0f) + y2;
                    q29Var.Q = f21;
                    q29Var.R = f22;
                    q29Var.S = f20;
                    float min4 = Math.min(2.5f * max3, ((q29Var.getWidth() / 2.0f) - (bm.M(21.0f) * 1.24f)) - bm.M(8.0f));
                    boolean e2 = be6.e(131072);
                    long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                    LinearInterpolator linearInterpolator4 = linearInterpolator3;
                    long j2 = q29Var.V;
                    if (j2 == 0) {
                        d = e2 ? ((currentAnimationTimeMillis % 26000) * 6.283185307179586d) / 26000.0d : 0.0d;
                        q29Var.U = d;
                        q29Var.V = currentAnimationTimeMillis;
                        arrayList = arrayList3;
                        f5 = min4;
                    } else {
                        arrayList = arrayList3;
                        long max5 = Math.max(0L, Math.min(currentAnimationTimeMillis - j2, 100L));
                        q29Var.V = currentAnimationTimeMillis;
                        if (q29Var.g0 || max5 <= 0) {
                            f5 = min4;
                            j = 0;
                            f6 = 2.4166098E-4f;
                        } else {
                            if (q29Var.W != 0.0f) {
                                j = 0;
                                float exp = (float) Math.exp((-max5) / 1700.0f);
                                double d2 = q29Var.U;
                                f6 = 2.4166098E-4f;
                                float f23 = q29Var.W;
                                f5 = min4;
                                q29Var.U = d2 + ((1.0f - exp) * 1700.0f * f23);
                                float f24 = f23 * exp;
                                q29Var.W = f24;
                                if (Math.abs(f24) < 1.2083049E-6f) {
                                    q29Var.W = 0.0f;
                                }
                            } else {
                                f5 = min4;
                                j = 0;
                                f6 = 2.4166098E-4f;
                            }
                            if (e2) {
                                q29Var.U += max5 * f6;
                            }
                        }
                        q29Var.U %= 6.283185307179586d;
                        if (q29Var.g0 && max5 > j && currentAnimationTimeMillis - q29Var.k0 > 40) {
                            q29Var.l0 *= (float) Math.exp((-max5) / 80.0f);
                        }
                        if (q29Var.g0) {
                            f7 = q29Var.l0;
                        } else {
                            f7 = (e2 ? f6 : 0.0f) + q29Var.W;
                        }
                        float max6 = 1.0f / ((Math.max(0.0f, (Math.abs(f7) / f6) - 1.0f) * 0.35f) + 1.0f);
                        if (max5 > j) {
                            float f25 = q29Var.m0;
                            q29Var.m0 = bh4.A(1.0f, (float) Math.exp((-max5) / 220.0f), max6 - f25, f25);
                        }
                        if (Math.abs(q29Var.m0 - max6) > 0.001f) {
                            q29Var.postInvalidateOnAnimation();
                        } else {
                            q29Var.m0 = max6;
                        }
                        d = q29Var.U;
                    }
                    double d3 = q0;
                    float f26 = 0.24f;
                    q29Var.a0 = f5 / (1.0f - (((float) Math.cos(d3)) * 0.24f));
                    q29Var.b0 = f19;
                    q29Var.c0 = max4 + bm.M(4.0f);
                    q29Var.e0 = 0.0f;
                    q29Var.d0 = 0.0f;
                    float l3 = Utilities.l((q29Var.E - (a.getCurrentActionBarHeight() + bm.m)) / bm.M(f4));
                    int max7 = Math.max(q29Var.M, 1);
                    int i6 = 0;
                    while (i6 < arrayList2.size()) {
                        p29 p29Var3 = (p29) arrayList2.get(i6);
                        float f27 = f26;
                        int max8 = Math.max(p29Var3.h, 0);
                        double d4 = d3;
                        float e3 = p29Var3.m.e(false, 1.0f);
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
                        q29Var.d0 = Math.max(q29Var.d0, ((float) Math.hypot(f31 * cos4, sin3 * sin4)) + M7);
                        q29Var.e0 = Math.max(q29Var.e0, ((float) Math.hypot(sin4 * f31, sin3 * cos4)) + M7);
                        double d7 = radians * q29Var.m0;
                        float cos5 = (float) Math.cos(d7);
                        float sin5 = (float) Math.sin(d7);
                        float f32 = ((f30 * cos5) + f19) - (sin2 * sin5);
                        float M8 = (cos5 * sin2) + (sin5 * f30) + max4 + bm.M(4.0f);
                        float U12 = bm.U1(0.5f, 1.0f, e3) * f29;
                        float min5 = (q29Var.r || e3 >= 1.0f) ? q29Var.n : Math.min(e3, q29Var.n);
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
                        p29Var3.p = f32;
                        p29Var3.q = M8;
                        p29Var3.r = U12;
                        p29Var3.s = cos2;
                        p29Var3.t = bm.U1(0.75f, 1.0f, (cos2 + 1.0f) / 2.0f) * bh4.z(1.0f, q29Var.s, (1.0f - q29Var.h) * e3, l3);
                        arrayList.add(p29Var3);
                        i6 = i8 + 1;
                        linearInterpolator4 = linearInterpolator2;
                        f26 = f27;
                        max7 = i7;
                        d3 = d4;
                        d = d5;
                        arrayList2 = arrayList4;
                    }
                    Collections.sort(arrayList, new bs7((byte) 12));
                }
                q29Var.a(canvas, false);
                uy8Var = q29Var.f;
                if (uy8Var == null) {
                    uy8Var.invalidate();
                    return;
                }
                return;
            }
        }
        z = false;
        q29Var.T = z;
        if (z) {
        }
        q29Var.a(canvas, false);
        uy8Var = q29Var.f;
        if (uy8Var == null) {
        }
    }

    public View getFrontLayer() {
        if (!this.a) {
            return null;
        }
        uy8 uy8Var = this.f;
        if (uy8Var != null) {
            return uy8Var;
        }
        uy8 uy8Var2 = new uy8((byte) 1, getContext(), this);
        this.f = uy8Var2;
        return uy8Var2;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        uy8 uy8Var = this.f;
        if (uy8Var != null) {
            uy8Var.invalidate();
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        dv7.f(this.b).b(this, dv7.J3);
        ArrayList arrayList = this.K;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((p29) obj).l.b(this);
        }
        c();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dv7.f(this.b).n(this, dv7.J3);
        ArrayList arrayList = this.K;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((p29) obj).l.o(this);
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
        p29 p29Var;
        p29 p29Var2;
        if (this.e) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (this.a) {
                ArrayList arrayList = this.P;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    p29Var = (p29) arrayList.get(size);
                    if (p29Var.t > 0.0f && p29Var.n.contains(x, y) && (p29Var.s >= 0.0f || Math.hypot(x - this.Q, y - this.R) >= this.S)) {
                        break;
                    }
                }
                p29Var = null;
                if (motionEvent.getAction() != 0) {
                    this.o0 = p29Var;
                    if (p29Var != null) {
                        p29Var.o.c(true);
                    }
                } else if (motionEvent.getAction() == 2) {
                    p29 p29Var3 = this.o0;
                    if (p29Var3 != p29Var && p29Var3 != null) {
                        p29Var3.o.c(false);
                        this.o0 = null;
                    }
                } else if (motionEvent.getAction() == 1) {
                    p29 p29Var4 = this.o0;
                    if (p29Var4 != null) {
                        v11.u(getContext(), "https://t.me/nft/" + p29Var4.f);
                        this.o0.o.c(false);
                        this.o0 = null;
                    }
                } else if (motionEvent.getAction() == 3 && (p29Var2 = this.o0) != null) {
                    p29Var2.o.c(false);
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
                    if (((p29) arrayList2.get(i)).n.contains(x, y)) {
                        p29Var = (p29) arrayList2.get(i);
                        break;
                    }
                    i++;
                }
                p29Var = null;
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
        uy8 uy8Var = this.f;
        if (uy8Var != null) {
            uy8Var.invalidate();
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
