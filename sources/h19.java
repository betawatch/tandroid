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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class h19 extends View implements ut7 {
    public static final boolean p0;
    public static final double q0;
    public static final float[] r0;
    public static final float[] s0;
    public float E;
    public float F;
    public final zm G;
    public float H;
    public o4b I;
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
    public final p66 d;
    public float d0;
    public boolean e;
    public float e0;
    public ox8 f;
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
    public g19 o0;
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

    public h19(Context context, int i, long j, p66 p66Var) {
        super(context);
        this.a = p0;
        this.e = true;
        this.G = new zm(this, 0L, 350L, n63.h);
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
        this.d = p66Var;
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
                g19 g19Var = (g19) arrayList.get(i);
                if ((g19Var.s >= 0.0f) == z && g19Var.t > 0.0f) {
                    float a = g19Var.o.a(0.1f) * g19Var.r;
                    float M = ul.M(21.0f) * a;
                    RectF rectF = g19Var.n;
                    float f = g19Var.p;
                    float f2 = g19Var.q;
                    rectF.set(f - M, f2 - M, f + M, f2 + M);
                    canvas.save();
                    canvas.translate(g19Var.p, g19Var.q);
                    canvas.scale(a, a);
                    if (g19Var.k == null || !canvas.isHardwareAccelerated()) {
                        Paint paint = g19Var.j;
                        if (paint != null) {
                            paint.setAlpha((int) (g19Var.t * 255.0f));
                            canvas.drawCircle(0.0f, 0.0f, ul.M(10.0f) + ul.M(21.0f), g19Var.j);
                        }
                    } else {
                        g19Var.k.setAlpha((int) (g19Var.t * 255.0f));
                        canvas.drawCircle(0.0f, 0.0f, ul.M(10.0f) + ul.M(21.0f), g19Var.k);
                    }
                    g19Var.g.d();
                    g19Var.g.b(canvas, svb.r1(0.9f, -1), g19Var.t);
                    if (g19Var.l != null) {
                        int M2 = ul.M(26.0f);
                        int i2 = (-M2) / 2;
                        int i3 = M2 / 2;
                        g19Var.l.setBounds(i2, i2, i3, i3);
                        g19Var.l.setAlpha((int) (g19Var.t * 255.0f));
                        g19Var.l.draw(canvas);
                    }
                    canvas.restore();
                }
                i++;
            }
            canvas.restore();
            if (z) {
                return;
            }
            if (wc6.e(131072) || this.W != 0.0f || this.g0) {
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
        h19 h19Var;
        ArrayList arrayList;
        int i2;
        int i3;
        g19 g19Var;
        g19 g19Var2;
        h19 h19Var2;
        if (!qh7.s1(this.b).n4.W1.f) {
            return;
        }
        this.M = qh7.s1(this.b).n4.U1.f();
        this.J.clear();
        this.J.addAll(this.K);
        this.K.clear();
        this.L.clear();
        long j = this.c;
        int i4 = this.b;
        if (j >= 0) {
            TLRPC.User X1 = qh7.s1(i4).X1(Long.valueOf(this.c));
            if (X1 != null) {
                emojiStatus = X1.emoji_status;
            }
            emojiStatus = null;
        } else {
            TLRPC.User X12 = qh7.s1(i4).X1(Long.valueOf(-this.c));
            if (X12 != null) {
                emojiStatus = X12.emoji_status;
            }
            emojiStatus = null;
        }
        if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            this.L.add(Long.valueOf(((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id));
        }
        o4b D = x4b.v(this.b, false).D(this.c, true);
        this.I = D;
        if (D != null) {
            for (int i5 = 0; i5 < this.I.l.size(); i5++) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.I.l.get(i5);
                if (!savedStarGift.unsaved && savedStarGift.pinned_to_top) {
                    TL_stars.StarGift starGift = savedStarGift.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        g19 g19Var3 = new g19(this, (TL_stars.TL_starGiftUnique) starGift);
                        if (!this.L.contains(Long.valueOf(g19Var3.a))) {
                            this.K.add(g19Var3);
                            this.L.add(Long.valueOf(g19Var3.a));
                        }
                    }
                }
            }
        }
        if (this.K.size() == this.J.size()) {
            for (int i6 = 0; i6 < this.K.size(); i6++) {
                g19 g19Var4 = (g19) this.K.get(i6);
                g19 g19Var5 = (g19) this.J.get(i6);
                if (g19Var5 == null) {
                    g19Var4.getClass();
                } else if (g19Var5.a == g19Var4.a) {
                }
            }
            z = false;
            i = 0;
            while (i < this.K.size()) {
                g19 g19Var6 = (g19) this.K.get(i);
                int i7 = 0;
                while (true) {
                    if (i7 >= this.J.size()) {
                        g19Var2 = null;
                        break;
                    } else {
                        if (((g19) this.J.get(i7)).a == g19Var6.a) {
                            g19Var2 = (g19) this.J.get(i7);
                            break;
                        }
                        i7++;
                    }
                }
                if (g19Var2 != null) {
                    g19Var6.getClass();
                    g19Var6.i = g19Var2.i;
                    g19Var6.l = g19Var2.l;
                    g19Var6.j = g19Var2.j;
                    g19Var6.k = g19Var2.k;
                    g19Var6.m = g19Var2.m;
                    g19Var6.g = g19Var2.g;
                    g19Var6.h = g19Var2.h;
                    h19Var2 = this;
                } else {
                    float M = ul.M(22.5f);
                    int i8 = g19Var6.d;
                    g19Var6.i = new RadialGradient(0.0f, 0.0f, M, new int[]{i8, svb.r1(0.0f, i8)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                    Paint paint = new Paint(1);
                    g19Var6.j = paint;
                    paint.setShader(g19Var6.i);
                    if (this.a) {
                        g19Var6.k = t4.b(ul.M(21.0f), ul.M(10.0f), g19Var6.d, g19Var6.e);
                    }
                    TLRPC.Document document = g19Var6.b;
                    int i9 = this.b;
                    if (document != null) {
                        g19Var6.l = jm.l(i9, 0, document);
                    } else {
                        g19Var6.l = jm.m(i9, g19Var6.c, null, 0);
                    }
                    h19Var2 = this;
                    zm zmVar = new zm(h19Var2, 0L, 320L, (Interpolator) null);
                    g19Var6.m = zmVar;
                    zmVar.e(true, 0.0f);
                    if (h19Var2.isAttachedToWindow()) {
                        g19Var6.l.b(h19Var2);
                    }
                }
                i++;
                this = h19Var2;
            }
            h19Var = this;
            arrayList = new ArrayList();
            for (i2 = 0; i2 < h19Var.M; i2 = xg4.g(i2, i2, 1, arrayList)) {
            }
            for (i3 = 0; i3 < h19Var.J.size(); i3++) {
                g19 g19Var7 = (g19) h19Var.J.get(i3);
                int i10 = 0;
                while (true) {
                    if (i10 >= h19Var.K.size()) {
                        g19Var = null;
                        break;
                    } else {
                        if (((g19) h19Var.K.get(i10)).a == g19Var7.a) {
                            g19Var = (g19) h19Var.K.get(i10);
                            break;
                        }
                        i10++;
                    }
                }
                if (g19Var == null) {
                    g19Var7.l.o(h19Var);
                    g19Var7.l = null;
                    g19Var7.i = null;
                } else {
                    arrayList.remove(Integer.valueOf(g19Var7.h));
                }
            }
            if (!arrayList.isEmpty()) {
                jf0 jf0Var = new jf0(arrayList);
                for (int i11 = 0; i11 < h19Var.K.size(); i11++) {
                    g19 g19Var8 = (g19) h19Var.K.get(i11);
                    if (g19Var8.h == -1) {
                        g19Var8.h = ((Integer) jf0Var.b()).intValue();
                    }
                }
            }
            if (z) {
                return;
            }
            h19Var.invalidate();
            return;
        }
        z = true;
        i = 0;
        while (i < this.K.size()) {
        }
        h19Var = this;
        arrayList = new ArrayList();
        while (i2 < h19Var.M) {
        }
        while (i3 < h19Var.J.size()) {
        }
        if (!arrayList.isEmpty()) {
        }
        if (z) {
        }
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.J3 && ((Long) objArr[0]).longValue() == this.c) {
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
        g19 g19Var;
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
        ox8 ox8Var;
        h19 h19Var = this;
        boolean z2 = h19Var.a;
        LinearInterpolator linearInterpolator3 = h19Var.O;
        DecelerateInterpolator decelerateInterpolator2 = h19Var.N;
        ArrayList arrayList2 = h19Var.K;
        p66 p66Var = h19Var.d;
        if (!z2) {
            if (arrayList2.isEmpty() || h19Var.h >= 1.0f || h19Var.n <= 0.0f) {
                return;
            }
            float x = p66Var.getX();
            float y = p66Var.getY();
            float scaleX = p66Var.getScaleX() * p66Var.getWidth();
            float scaleY = p66Var.getScaleY() * p66Var.getHeight();
            float O = ul.O(96.0f);
            float min = Math.min(x, (h19Var.getWidth() - O) / 2.0f);
            float B = gu2.B(h19Var.F, O, 2.0f, y);
            float max = Math.max(scaleX, O);
            float max2 = Math.max(scaleY, O);
            canvas.save();
            canvas.clipRect(0.0f, 0.0f, h19Var.getWidth(), h19Var.E);
            float f8 = (max / 2.0f) + min;
            float f9 = (max2 / 2.0f) + B;
            float f10 = (scaleX / 2.0f) + x;
            float f11 = (scaleY / 2.0f) + y;
            float f12 = h19Var.E;
            float f13 = f12 / h19Var.F;
            float l2 = Utilities.l((f12 - (a.getCurrentActionBarHeight() + ul.m)) / ul.M(50.0f));
            int i = 0;
            while (i < arrayList2.size()) {
                g19 g19Var2 = (g19) arrayList2.get(i);
                int i2 = i;
                float e = g19Var2.m.e(false, 1.0f);
                float T1 = ul.T1(0.5f, 1.0f, e);
                float f14 = f9;
                float z3 = xg4.z(1.0f, h19Var.s, (1.0f - h19Var.h) * e, l2);
                int i3 = g19Var2.h;
                if (i3 != 0) {
                    if (i3 != 1) {
                        f2 = 0.9f;
                        if (i3 == 2) {
                            f = l2;
                            M = ((f8 * 2.0f) / 3.0f) - (ul.M(12.0f) * f13);
                            M4 = (B + max2) - ul.M(16.0f);
                        } else if (i3 == 3) {
                            f = l2;
                            M = (ul.M(20.0f) * f13) + (1.5f * f8);
                            M2 = f14 - ul.M(13.0f);
                        } else if (i3 != 4) {
                            M = (ul.M(12.0f) * f13) + ((f8 * 4.0f) / 3.0f);
                            f = l2;
                            M3 = (B + max2) - ul.M(16.0f);
                        } else {
                            f = l2;
                            M = (ul.M(12.0f) * f13) + ((f8 * 4.0f) / 3.0f);
                            M4 = B - ul.M(4.0f);
                        }
                        M2 = M4;
                        float min2 = (!h19Var.r || e >= 1.0f) ? h19Var.n : Math.min(e, h19Var.n);
                        float f15 = f2 * 0.2f;
                        l = min2 >= 1.0f - f15 ? 1.0f : Utilities.l(((min2 - 0.32000002f) + f15) / 0.67999995f);
                        if (l < 1.0f) {
                            M = ul.T1(f10, M, decelerateInterpolator2.getInterpolation(l));
                            M2 = ul.T1(f11, M2, linearInterpolator3.getInterpolation(l));
                            f3 = 2.0f;
                            T1 = ul.T1(T1 / 2.0f, T1, l);
                        } else {
                            f3 = 2.0f;
                        }
                        if (z3 <= 0.0f) {
                            linearInterpolator = linearInterpolator3;
                            decelerateInterpolator = decelerateInterpolator2;
                        } else {
                            float M5 = ul.M(45.0f);
                            float f16 = T1;
                            float f17 = M5 / f3;
                            linearInterpolator = linearInterpolator3;
                            decelerateInterpolator = decelerateInterpolator2;
                            g19Var2.n.set(M - f17, M2 - f17, M + f17, M2 + f17);
                            canvas.save();
                            canvas.translate(M, M2);
                            canvas.rotate(0.0f);
                            float a = g19Var2.o.a(0.1f) * f16;
                            canvas.scale(a, a);
                            g19Var2.g.d();
                            g19Var2.g.b(canvas, g19Var2.d, z3);
                            Paint paint = g19Var2.j;
                            if (paint != null) {
                                paint.setAlpha((int) (z3 * 255.0f * 1.0f));
                                float f18 = (-M5) / 2.0f;
                                g19Var = g19Var2;
                                canvas.drawRect(f18, f18, f17, f17, g19Var2.j);
                            } else {
                                g19Var = g19Var2;
                            }
                            if (g19Var.l != null) {
                                int M6 = ul.M(24.0f);
                                int i4 = (-M6) / 2;
                                int i5 = M6 / 2;
                                g19Var.l.setBounds(i4, i4, i5, i5);
                                g19Var.l.setAlpha((int) (z3 * 255.0f));
                                g19Var.l.draw(canvas);
                            }
                            canvas.restore();
                        }
                        i = i2 + 1;
                        h19Var = this;
                        f9 = f14;
                        linearInterpolator3 = linearInterpolator;
                        decelerateInterpolator2 = decelerateInterpolator;
                        l2 = f;
                    } else {
                        f = l2;
                        M = ((f8 * 2.0f) / 3.0f) - (ul.M(6.0f) * f13);
                        M3 = B - ul.M(4.0f);
                    }
                    M2 = M3;
                    f2 = 0.0f;
                    if (h19Var.r) {
                    }
                    float f152 = f2 * 0.2f;
                    if (min2 >= 1.0f - f152) {
                    }
                    if (l < 1.0f) {
                    }
                    if (z3 <= 0.0f) {
                    }
                    i = i2 + 1;
                    h19Var = this;
                    f9 = f14;
                    linearInterpolator3 = linearInterpolator;
                    decelerateInterpolator2 = decelerateInterpolator;
                    l2 = f;
                } else {
                    f = l2;
                    M = (f8 / 2.0f) - (ul.M(20.0f) * f13);
                    M2 = f14 - ul.M(13.0f);
                }
                f2 = 1.6f;
                if (h19Var.r) {
                }
                float f1522 = f2 * 0.2f;
                if (min2 >= 1.0f - f1522) {
                }
                if (l < 1.0f) {
                }
                if (z3 <= 0.0f) {
                }
                i = i2 + 1;
                h19Var = this;
                f9 = f14;
                linearInterpolator3 = linearInterpolator;
                decelerateInterpolator2 = decelerateInterpolator;
                l2 = f;
            }
            canvas.restore();
            return;
        }
        ArrayList arrayList3 = h19Var.P;
        arrayList3.clear();
        if (arrayList2.isEmpty()) {
            f4 = 50.0f;
        } else {
            f4 = 50.0f;
            if (h19Var.h < 1.0f && h19Var.n > 0.0f) {
                z = true;
                h19Var.T = z;
                if (z) {
                    float x2 = p66Var.getX();
                    float y2 = p66Var.getY();
                    float width = p66Var.getWidth() * p66Var.getScaleX();
                    float scaleY2 = p66Var.getScaleY() * p66Var.getHeight();
                    float O2 = ul.O(96.0f);
                    float min3 = Math.min(x2, (h19Var.getWidth() - O2) / 2.0f);
                    float B2 = gu2.B(h19Var.F, O2, 2.0f, y2);
                    float max3 = Math.max(width, O2) / 2.0f;
                    float f19 = min3 + max3;
                    float max4 = (Math.max(scaleY2, O2) / 2.0f) + B2;
                    float f20 = width / 2.0f;
                    float f21 = x2 + f20;
                    float f22 = (scaleY2 / 2.0f) + y2;
                    h19Var.Q = f21;
                    h19Var.R = f22;
                    h19Var.S = f20;
                    float min4 = Math.min(2.5f * max3, ((h19Var.getWidth() / 2.0f) - (ul.M(21.0f) * 1.24f)) - ul.M(8.0f));
                    boolean e2 = wc6.e(131072);
                    long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                    LinearInterpolator linearInterpolator4 = linearInterpolator3;
                    long j2 = h19Var.V;
                    if (j2 == 0) {
                        d = e2 ? ((currentAnimationTimeMillis % 26000) * 6.283185307179586d) / 26000.0d : 0.0d;
                        h19Var.U = d;
                        h19Var.V = currentAnimationTimeMillis;
                        arrayList = arrayList3;
                        f5 = min4;
                    } else {
                        arrayList = arrayList3;
                        long max5 = Math.max(0L, Math.min(currentAnimationTimeMillis - j2, 100L));
                        h19Var.V = currentAnimationTimeMillis;
                        if (h19Var.g0 || max5 <= 0) {
                            f5 = min4;
                            j = 0;
                            f6 = 2.4166098E-4f;
                        } else {
                            if (h19Var.W != 0.0f) {
                                j = 0;
                                float exp = (float) Math.exp((-max5) / 1700.0f);
                                double d2 = h19Var.U;
                                f6 = 2.4166098E-4f;
                                float f23 = h19Var.W;
                                f5 = min4;
                                h19Var.U = d2 + ((1.0f - exp) * 1700.0f * f23);
                                float f24 = f23 * exp;
                                h19Var.W = f24;
                                if (Math.abs(f24) < 1.2083049E-6f) {
                                    h19Var.W = 0.0f;
                                }
                            } else {
                                f5 = min4;
                                j = 0;
                                f6 = 2.4166098E-4f;
                            }
                            if (e2) {
                                h19Var.U += max5 * f6;
                            }
                        }
                        h19Var.U %= 6.283185307179586d;
                        if (h19Var.g0 && max5 > j && currentAnimationTimeMillis - h19Var.k0 > 40) {
                            h19Var.l0 *= (float) Math.exp((-max5) / 80.0f);
                        }
                        if (h19Var.g0) {
                            f7 = h19Var.l0;
                        } else {
                            f7 = (e2 ? f6 : 0.0f) + h19Var.W;
                        }
                        float max6 = 1.0f / ((Math.max(0.0f, (Math.abs(f7) / f6) - 1.0f) * 0.35f) + 1.0f);
                        if (max5 > j) {
                            float f25 = h19Var.m0;
                            h19Var.m0 = xg4.A(1.0f, (float) Math.exp((-max5) / 220.0f), max6 - f25, f25);
                        }
                        if (Math.abs(h19Var.m0 - max6) > 0.001f) {
                            h19Var.postInvalidateOnAnimation();
                        } else {
                            h19Var.m0 = max6;
                        }
                        d = h19Var.U;
                    }
                    double d3 = q0;
                    float f26 = 0.24f;
                    h19Var.a0 = f5 / (1.0f - (((float) Math.cos(d3)) * 0.24f));
                    h19Var.b0 = f19;
                    h19Var.c0 = max4 + ul.M(4.0f);
                    h19Var.e0 = 0.0f;
                    h19Var.d0 = 0.0f;
                    float l3 = Utilities.l((h19Var.E - (a.getCurrentActionBarHeight() + ul.m)) / ul.M(f4));
                    int max7 = Math.max(h19Var.M, 1);
                    int i6 = 0;
                    while (i6 < arrayList2.size()) {
                        g19 g19Var3 = (g19) arrayList2.get(i6);
                        float f27 = f26;
                        int max8 = Math.max(g19Var3.h, 0);
                        double d4 = d3;
                        float e3 = g19Var3.m.e(false, 1.0f);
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
                        float M7 = (ul.M(21.0f) * cos3) + ul.M(8.0f);
                        float cos4 = (float) Math.cos(radians);
                        float sin4 = (float) Math.sin(radians);
                        int i8 = i6;
                        ArrayList arrayList4 = arrayList2;
                        h19Var.d0 = Math.max(h19Var.d0, ((float) Math.hypot(f31 * cos4, sin3 * sin4)) + M7);
                        h19Var.e0 = Math.max(h19Var.e0, ((float) Math.hypot(sin4 * f31, sin3 * cos4)) + M7);
                        double d7 = radians * h19Var.m0;
                        float cos5 = (float) Math.cos(d7);
                        float sin5 = (float) Math.sin(d7);
                        float f32 = ((f30 * cos5) + f19) - (sin2 * sin5);
                        float M8 = (cos5 * sin2) + (sin5 * f30) + max4 + ul.M(4.0f);
                        float T12 = ul.T1(0.5f, 1.0f, e3) * f29;
                        float min5 = (h19Var.r || e3 >= 1.0f) ? h19Var.n : Math.min(e3, h19Var.n);
                        float f33 = (max8 % 3) * 0.8f * 0.2f;
                        float l4 = min5 >= 1.0f - f33 ? 1.0f : Utilities.l(((min5 - 0.32f) + f33) / 0.68f);
                        if (l4 < 1.0f) {
                            f32 = ul.T1(f21, f32, decelerateInterpolator2.getInterpolation(l4));
                            linearInterpolator2 = linearInterpolator4;
                            M8 = ul.T1(f22, M8, linearInterpolator2.getInterpolation(l4));
                            T12 = ul.T1(T12 / 2.0f, T12, l4);
                        } else {
                            linearInterpolator2 = linearInterpolator4;
                        }
                        g19Var3.p = f32;
                        g19Var3.q = M8;
                        g19Var3.r = T12;
                        g19Var3.s = cos2;
                        g19Var3.t = ul.T1(0.75f, 1.0f, (cos2 + 1.0f) / 2.0f) * xg4.z(1.0f, h19Var.s, (1.0f - h19Var.h) * e3, l3);
                        arrayList.add(g19Var3);
                        i6 = i8 + 1;
                        linearInterpolator4 = linearInterpolator2;
                        f26 = f27;
                        max7 = i7;
                        d3 = d4;
                        d = d5;
                        arrayList2 = arrayList4;
                    }
                    Collections.sort(arrayList, new ir7((byte) 11));
                }
                h19Var.a(canvas, false);
                ox8Var = h19Var.f;
                if (ox8Var == null) {
                    ox8Var.invalidate();
                    return;
                }
                return;
            }
        }
        z = false;
        h19Var.T = z;
        if (z) {
        }
        h19Var.a(canvas, false);
        ox8Var = h19Var.f;
        if (ox8Var == null) {
        }
    }

    public View getFrontLayer() {
        if (!this.a) {
            return null;
        }
        ox8 ox8Var = this.f;
        if (ox8Var != null) {
            return ox8Var;
        }
        ox8 ox8Var2 = new ox8((byte) 1, getContext(), this);
        this.f = ox8Var2;
        return ox8Var2;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        ox8 ox8Var = this.f;
        if (ox8Var != null) {
            ox8Var.invalidate();
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yt7.f(this.b).b(this, yt7.J3);
        ArrayList arrayList = this.K;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((g19) obj).l.b(this);
        }
        c();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yt7.f(this.b).n(this, yt7.J3);
        ArrayList arrayList = this.K;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((g19) obj).l.o(this);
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
        g19 g19Var;
        g19 g19Var2;
        if (this.e) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (this.a) {
                ArrayList arrayList = this.P;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    g19Var = (g19) arrayList.get(size);
                    if (g19Var.t > 0.0f && g19Var.n.contains(x, y) && (g19Var.s >= 0.0f || Math.hypot(x - this.Q, y - this.R) >= this.S)) {
                        break;
                    }
                }
                g19Var = null;
                if (motionEvent.getAction() != 0) {
                    this.o0 = g19Var;
                    if (g19Var != null) {
                        g19Var.o.c(true);
                    }
                } else if (motionEvent.getAction() == 2) {
                    g19 g19Var3 = this.o0;
                    if (g19Var3 != g19Var && g19Var3 != null) {
                        g19Var3.o.c(false);
                        this.o0 = null;
                    }
                } else if (motionEvent.getAction() == 1) {
                    g19 g19Var4 = this.o0;
                    if (g19Var4 != null) {
                        q11.u(getContext(), "https://t.me/nft/" + g19Var4.f);
                        this.o0.o.c(false);
                        this.o0 = null;
                    }
                } else if (motionEvent.getAction() == 3 && (g19Var2 = this.o0) != null) {
                    g19Var2.o.c(false);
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
                    if (((g19) arrayList2.get(i)).n.contains(x, y)) {
                        g19Var = (g19) arrayList2.get(i);
                        break;
                    }
                    i++;
                }
                g19Var = null;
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
        ox8 ox8Var = this.f;
        if (ox8Var != null) {
            ox8Var.invalidate();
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
