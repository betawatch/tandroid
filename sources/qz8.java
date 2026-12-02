// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class qz8 extends View implements as7 {
    public final tm E;
    public float F;
    public t2b G;
    public final ArrayList H;
    public final ArrayList I;
    public final HashSet J;
    public int K;
    public final DecelerateInterpolator L;
    public final LinearInterpolator M;
    public pz8 N;
    public final int a;
    public final long b;
    public final a66 c;
    public boolean d;
    public float e;
    public float f;
    public boolean h;
    public float n;
    public float r;
    public float s;
    public float w;
    public float x;
    public float y;

    public qz8(Context context, int i, long j, a66 a66Var) {
        super(context);
        this.d = true;
        this.E = new tm(this, 0L, 350L, j63.h);
        this.F = 1.0f;
        this.H = new ArrayList();
        this.I = new ArrayList();
        this.J = new HashSet();
        this.L = new DecelerateInterpolator();
        this.M = new LinearInterpolator();
        this.a = i;
        this.b = j;
        this.c = a66Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01d4 A[LOOP:4: B:75:0x01d0->B:77:0x01d4, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        TLRPC.EmojiStatus emojiStatus;
        boolean z;
        int i;
        qz8 qz8Var;
        ArrayList arrayList;
        int i2;
        int i3;
        pz8 pz8Var;
        pz8 pz8Var2;
        qz8 qz8Var2;
        if (!zg7.s1(this.a).l4.U1.f) {
            return;
        }
        this.K = zg7.s1(this.a).l4.S1.f();
        this.H.clear();
        this.H.addAll(this.I);
        this.I.clear();
        this.J.clear();
        long j = this.b;
        int i4 = this.a;
        if (j >= 0) {
            TLRPC.User X1 = zg7.s1(i4).X1(Long.valueOf(this.b));
            if (X1 != null) {
                emojiStatus = X1.emoji_status;
            }
            emojiStatus = null;
        } else {
            TLRPC.User X12 = zg7.s1(i4).X1(Long.valueOf(-this.b));
            if (X12 != null) {
                emojiStatus = X12.emoji_status;
            }
            emojiStatus = null;
        }
        if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            this.J.add(Long.valueOf(((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id));
        }
        t2b D = c3b.v(this.a, false).D(this.b, true);
        this.G = D;
        if (D != null) {
            for (int i5 = 0; i5 < this.G.l.size(); i5++) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.G.l.get(i5);
                if (!savedStarGift.unsaved && savedStarGift.pinned_to_top) {
                    TL_stars.StarGift starGift = savedStarGift.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        pz8 pz8Var3 = new pz8(this, (TL_stars.TL_starGiftUnique) starGift);
                        if (!this.J.contains(Long.valueOf(pz8Var3.a))) {
                            this.I.add(pz8Var3);
                            this.J.add(Long.valueOf(pz8Var3.a));
                        }
                    }
                }
            }
        }
        if (this.I.size() == this.H.size()) {
            for (int i6 = 0; i6 < this.I.size(); i6++) {
                pz8 pz8Var4 = (pz8) this.I.get(i6);
                pz8 pz8Var5 = (pz8) this.H.get(i6);
                if (pz8Var5 == null) {
                    pz8Var4.getClass();
                } else if (pz8Var5.a == pz8Var4.a) {
                }
            }
            z = false;
            i = 0;
            while (i < this.I.size()) {
                pz8 pz8Var6 = (pz8) this.I.get(i);
                int i7 = 0;
                while (true) {
                    if (i7 >= this.H.size()) {
                        pz8Var2 = null;
                        break;
                    } else {
                        if (((pz8) this.H.get(i7)).a == pz8Var6.a) {
                            pz8Var2 = (pz8) this.H.get(i7);
                            break;
                        }
                        i7++;
                    }
                }
                if (pz8Var2 != null) {
                    pz8Var6.getClass();
                    pz8Var6.h = pz8Var2.h;
                    pz8Var6.j = pz8Var2.j;
                    pz8Var6.i = pz8Var2.i;
                    pz8Var6.k = pz8Var2.k;
                    pz8Var6.f = pz8Var2.f;
                    pz8Var6.g = pz8Var2.g;
                    qz8Var2 = this;
                } else {
                    float M = ol.M(22.5f);
                    int i8 = pz8Var6.d;
                    pz8Var6.h = new RadialGradient(0.0f, 0.0f, M, new int[]{i8, xtb.p1(0.0f, i8)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                    Paint paint = new Paint(1);
                    pz8Var6.i = paint;
                    paint.setShader(pz8Var6.h);
                    TLRPC.Document document = pz8Var6.b;
                    int i9 = this.a;
                    if (document != null) {
                        pz8Var6.j = dm.l(i9, 0, document);
                    } else {
                        pz8Var6.j = dm.m(i9, pz8Var6.c, null, 0);
                    }
                    qz8Var2 = this;
                    tm tmVar = new tm(qz8Var2, 0L, 320L, (Interpolator) null);
                    pz8Var6.k = tmVar;
                    tmVar.e(true, 0.0f);
                    if (qz8Var2.isAttachedToWindow()) {
                        pz8Var6.j.b(qz8Var2);
                    }
                }
                i++;
                this = qz8Var2;
            }
            qz8Var = this;
            arrayList = new ArrayList();
            for (i2 = 0; i2 < qz8Var.K; i2 = jg4.g(i2, i2, 1, arrayList)) {
            }
            for (i3 = 0; i3 < qz8Var.H.size(); i3++) {
                pz8 pz8Var7 = (pz8) qz8Var.H.get(i3);
                int i10 = 0;
                while (true) {
                    if (i10 >= qz8Var.I.size()) {
                        pz8Var = null;
                        break;
                    } else {
                        if (((pz8) qz8Var.I.get(i10)).a == pz8Var7.a) {
                            pz8Var = (pz8) qz8Var.I.get(i10);
                            break;
                        }
                        i10++;
                    }
                }
                if (pz8Var == null) {
                    pz8Var7.j.o(qz8Var);
                    pz8Var7.j = null;
                    pz8Var7.h = null;
                } else {
                    arrayList.remove(Integer.valueOf(pz8Var7.g));
                }
            }
            if (!arrayList.isEmpty()) {
                df0 df0Var = new df0(arrayList);
                for (int i11 = 0; i11 < qz8Var.I.size(); i11++) {
                    pz8 pz8Var8 = (pz8) qz8Var.I.get(i11);
                    if (pz8Var8.g == -1) {
                        pz8Var8.g = ((Integer) df0Var.b()).intValue();
                    }
                }
            }
            if (z) {
                return;
            }
            qz8Var.invalidate();
            return;
        }
        z = true;
        i = 0;
        while (i < this.I.size()) {
        }
        qz8Var = this;
        arrayList = new ArrayList();
        while (i2 < qz8Var.K) {
        }
        while (i3 < qz8Var.H.size()) {
        }
        if (!arrayList.isEmpty()) {
        }
        if (z) {
        }
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.H3 && ((Long) objArr[0]).longValue() == this.b) {
            a();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0185  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float M;
        int M2;
        float f2;
        float l;
        float f3;
        ArrayList arrayList;
        float f4;
        pz8 pz8Var;
        boolean z;
        qz8 qz8Var = this;
        ArrayList arrayList2 = qz8Var.I;
        if (arrayList2.isEmpty()) {
            return;
        }
        float f5 = 1.0f;
        if (qz8Var.e < 1.0f) {
            float f6 = 0.0f;
            if (qz8Var.f > 0.0f) {
                a66 a66Var = qz8Var.c;
                float x = a66Var.getX();
                float y = a66Var.getY();
                float scaleX = a66Var.getScaleX() * a66Var.getWidth();
                float scaleY = a66Var.getScaleY() * a66Var.getHeight();
                float O = ol.O(96.0f);
                float f7 = 2.0f;
                float min = Math.min(x, (qz8Var.getWidth() - O) / 2.0f);
                float f8 = cq1.f(qz8Var.y, O, 2.0f, y);
                float max = Math.max(scaleX, O);
                float max2 = Math.max(scaleY, O);
                canvas.save();
                canvas.clipRect(0.0f, 0.0f, qz8Var.getWidth(), qz8Var.x);
                float f9 = (max / 2.0f) + min;
                float f10 = (max2 / 2.0f) + f8;
                float f11 = (scaleX / 2.0f) + x;
                float f12 = (scaleY / 2.0f) + y;
                float f13 = qz8Var.x;
                float f14 = f13 / qz8Var.y;
                float l2 = Utilities.l((f13 - (a.getCurrentActionBarHeight() + ol.m)) / ol.M(50.0f));
                boolean z2 = false;
                int i = 0;
                while (i < arrayList2.size()) {
                    pz8 pz8Var2 = (pz8) arrayList2.get(i);
                    float f15 = f7;
                    float e = pz8Var2.k.e(z2, f5);
                    float S1 = ol.S1(0.5f, f5, e);
                    float f16 = f6;
                    int i2 = i;
                    float z3 = jg4.z(f5, qz8Var.n, (f5 - qz8Var.e) * e, l2);
                    int i3 = pz8Var2.g;
                    float f17 = 1.6f;
                    float f18 = f5;
                    if (i3 != 0) {
                        if (i3 != 1) {
                            if (i3 == 2) {
                                f = l2;
                                M = ((f9 * f15) / 3.0f) - (ol.M(12.0f) * f14);
                                f2 = (f8 + max2) - ol.M(16.0f);
                            } else if (i3 == 3) {
                                f = l2;
                                M = (ol.M(20.0f) * f14) + (1.5f * f9);
                                M2 = ol.M(13.0f);
                            } else if (i3 != 4) {
                                M = (ol.M(12.0f) * f14) + ((4.0f * f9) / 3.0f);
                                f = l2;
                                f2 = (f8 + max2) - ol.M(16.0f);
                            } else {
                                f = l2;
                                M = (ol.M(12.0f) * f14) + ((f9 * 4.0f) / 3.0f);
                                f2 = f8 - ol.M(4.0f);
                            }
                            f17 = 0.9f;
                            float min2 = (!qz8Var.h || e >= f18) ? qz8Var.f : Math.min(e, qz8Var.f);
                            float f19 = f17 * 0.2f;
                            l = min2 >= f18 - f19 ? f18 : Utilities.l(((min2 - 0.32000002f) + f19) / 0.67999995f);
                            if (l < f18) {
                                M = ol.S1(f11, M, qz8Var.L.getInterpolation(l));
                                f2 = ol.S1(f12, f2, qz8Var.M.getInterpolation(l));
                                S1 = ol.S1(S1 / f15, S1, l);
                            }
                            if (z3 <= f16) {
                                f3 = f12;
                                arrayList = arrayList2;
                                f4 = f16;
                                z = false;
                            } else {
                                float M3 = ol.M(45.0f);
                                float f20 = S1;
                                float f21 = M3 / f15;
                                f3 = f12;
                                arrayList = arrayList2;
                                pz8Var2.l.set(M - f21, f2 - f21, M + f21, f2 + f21);
                                canvas.save();
                                canvas.translate(M, f2);
                                f4 = f16;
                                canvas.rotate(f4);
                                float a = pz8Var2.m.a(0.1f) * f20;
                                canvas.scale(a, a);
                                pz8Var2.f.d();
                                pz8Var2.f.b(canvas, pz8Var2.d, z3);
                                Paint paint = pz8Var2.i;
                                if (paint != null) {
                                    paint.setAlpha((int) (z3 * 255.0f * f18));
                                    float f22 = (-M3) / f15;
                                    pz8Var = pz8Var2;
                                    z = false;
                                    canvas.drawRect(f22, f22, f21, f21, pz8Var2.i);
                                } else {
                                    pz8Var = pz8Var2;
                                    z = false;
                                }
                                if (pz8Var.j != null) {
                                    int M4 = ol.M(24.0f);
                                    int i4 = (-M4) / 2;
                                    int i5 = M4 / 2;
                                    pz8Var.j.setBounds(i4, i4, i5, i5);
                                    pz8Var.j.setAlpha((int) (z3 * 255.0f));
                                    pz8Var.j.draw(canvas);
                                }
                                canvas.restore();
                            }
                            i = i2 + 1;
                            f6 = f4;
                            f7 = f15;
                            z2 = z;
                            f12 = f3;
                            f5 = f18;
                            arrayList2 = arrayList;
                            l2 = f;
                            qz8Var = this;
                        } else {
                            f = l2;
                            M = ((f9 * f15) / 3.0f) - (ol.M(6.0f) * f14);
                            f2 = f8 - ol.M(4.0f);
                        }
                        f17 = f16;
                        if (qz8Var.h) {
                        }
                        float f192 = f17 * 0.2f;
                        if (min2 >= f18 - f192) {
                        }
                        if (l < f18) {
                        }
                        if (z3 <= f16) {
                        }
                        i = i2 + 1;
                        f6 = f4;
                        f7 = f15;
                        z2 = z;
                        f12 = f3;
                        f5 = f18;
                        arrayList2 = arrayList;
                        l2 = f;
                        qz8Var = this;
                    } else {
                        f = l2;
                        M = (f9 / f15) - (ol.M(20.0f) * f14);
                        M2 = ol.M(13.0f);
                    }
                    f2 = f10 - M2;
                    if (qz8Var.h) {
                    }
                    float f1922 = f17 * 0.2f;
                    if (min2 >= f18 - f1922) {
                    }
                    if (l < f18) {
                    }
                    if (z3 <= f16) {
                    }
                    i = i2 + 1;
                    f6 = f4;
                    f7 = f15;
                    z2 = z;
                    f12 = f3;
                    f5 = f18;
                    arrayList2 = arrayList;
                    l2 = f;
                    qz8Var = this;
                }
                canvas.restore();
            }
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        es7.f(this.a).b(this, es7.H3);
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((pz8) obj).j.b(this);
        }
        a();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        es7.f(this.a).n(this, es7.H3);
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((pz8) obj).j.o(this);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        pz8 pz8Var;
        pz8 pz8Var2;
        if (this.d) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int i = 0;
            while (true) {
                ArrayList arrayList = this.I;
                if (i >= arrayList.size()) {
                    pz8Var = null;
                    break;
                }
                if (((pz8) arrayList.get(i)).l.contains(x, y)) {
                    pz8Var = (pz8) arrayList.get(i);
                    break;
                }
                i++;
            }
            if (motionEvent.getAction() == 0) {
                this.N = pz8Var;
                if (pz8Var != null) {
                    pz8Var.m.c(true);
                }
            } else if (motionEvent.getAction() == 2) {
                pz8 pz8Var3 = this.N;
                if (pz8Var3 != pz8Var && pz8Var3 != null) {
                    pz8Var3.m.c(false);
                    this.N = null;
                }
            } else if (motionEvent.getAction() == 1) {
                pz8 pz8Var4 = this.N;
                if (pz8Var4 != null) {
                    k11.u(getContext(), "https://t.me/nft/" + pz8Var4.e);
                    this.N.m.c(false);
                    this.N = null;
                }
            } else if (motionEvent.getAction() == 3 && (pz8Var2 = this.N) != null) {
                pz8Var2.m.c(false);
                this.N = null;
            }
            if (this.N != null) {
                return true;
            }
        }
        return false;
    }

    public void setActionBarActionMode(float f) {
        this.n = f;
        invalidate();
    }

    public void setActive(boolean z) {
        this.d = z;
    }

    public void setExpandCoords(float f) {
        this.x = f;
        invalidate();
    }

    public void setExpandProgress(float f) {
        if (this.e != f) {
            this.e = f;
            invalidate();
        }
    }

    public void setProgressToStoriesInsets(float f) {
        if (this.F == f) {
            return;
        }
        this.F = f;
        invalidate();
    }
}
