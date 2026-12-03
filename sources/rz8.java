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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class rz8 extends View implements as7 {
    public final um E;
    public float F;
    public t2b G;
    public final ArrayList H;
    public final ArrayList I;
    public final HashSet J;
    public int K;
    public final DecelerateInterpolator L;
    public final LinearInterpolator M;
    public qz8 N;
    public final int a;
    public final long b;
    public final b66 c;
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

    public rz8(Context context, int i, long j, b66 b66Var) {
        super(context);
        this.d = true;
        this.E = new um(this, 0L, 350L, k63.h);
        this.F = 1.0f;
        this.H = new ArrayList();
        this.I = new ArrayList();
        this.J = new HashSet();
        this.L = new DecelerateInterpolator();
        this.M = new LinearInterpolator();
        this.a = i;
        this.b = j;
        this.c = b66Var;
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
        rz8 rz8Var;
        ArrayList arrayList;
        int i2;
        int i3;
        qz8 qz8Var;
        qz8 qz8Var2;
        rz8 rz8Var2;
        if (!ah7.s1(this.a).n4.V1.f) {
            return;
        }
        this.K = ah7.s1(this.a).n4.T1.f();
        this.H.clear();
        this.H.addAll(this.I);
        this.I.clear();
        this.J.clear();
        long j = this.b;
        int i4 = this.a;
        if (j >= 0) {
            TLRPC.User X1 = ah7.s1(i4).X1(Long.valueOf(this.b));
            if (X1 != null) {
                emojiStatus = X1.emoji_status;
            }
            emojiStatus = null;
        } else {
            TLRPC.User X12 = ah7.s1(i4).X1(Long.valueOf(-this.b));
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
                        qz8 qz8Var3 = new qz8(this, (TL_stars.TL_starGiftUnique) starGift);
                        if (!this.J.contains(Long.valueOf(qz8Var3.a))) {
                            this.I.add(qz8Var3);
                            this.J.add(Long.valueOf(qz8Var3.a));
                        }
                    }
                }
            }
        }
        if (this.I.size() == this.H.size()) {
            for (int i6 = 0; i6 < this.I.size(); i6++) {
                qz8 qz8Var4 = (qz8) this.I.get(i6);
                qz8 qz8Var5 = (qz8) this.H.get(i6);
                if (qz8Var5 == null) {
                    qz8Var4.getClass();
                } else if (qz8Var5.a == qz8Var4.a) {
                }
            }
            z = false;
            i = 0;
            while (i < this.I.size()) {
                qz8 qz8Var6 = (qz8) this.I.get(i);
                int i7 = 0;
                while (true) {
                    if (i7 >= this.H.size()) {
                        qz8Var2 = null;
                        break;
                    } else {
                        if (((qz8) this.H.get(i7)).a == qz8Var6.a) {
                            qz8Var2 = (qz8) this.H.get(i7);
                            break;
                        }
                        i7++;
                    }
                }
                if (qz8Var2 != null) {
                    qz8Var6.getClass();
                    qz8Var6.h = qz8Var2.h;
                    qz8Var6.j = qz8Var2.j;
                    qz8Var6.i = qz8Var2.i;
                    qz8Var6.k = qz8Var2.k;
                    qz8Var6.f = qz8Var2.f;
                    qz8Var6.g = qz8Var2.g;
                    rz8Var2 = this;
                } else {
                    float M = pl.M(22.5f);
                    int i8 = qz8Var6.d;
                    qz8Var6.h = new RadialGradient(0.0f, 0.0f, M, new int[]{i8, wtb.p1(0.0f, i8)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                    Paint paint = new Paint(1);
                    qz8Var6.i = paint;
                    paint.setShader(qz8Var6.h);
                    TLRPC.Document document = qz8Var6.b;
                    int i9 = this.a;
                    if (document != null) {
                        qz8Var6.j = em.l(i9, 0, document);
                    } else {
                        qz8Var6.j = em.m(i9, qz8Var6.c, null, 0);
                    }
                    rz8Var2 = this;
                    um umVar = new um(rz8Var2, 0L, 320L, (Interpolator) null);
                    qz8Var6.k = umVar;
                    umVar.e(true, 0.0f);
                    if (rz8Var2.isAttachedToWindow()) {
                        qz8Var6.j.b(rz8Var2);
                    }
                }
                i++;
                this = rz8Var2;
            }
            rz8Var = this;
            arrayList = new ArrayList();
            for (i2 = 0; i2 < rz8Var.K; i2 = en4.g(i2, i2, 1, arrayList)) {
            }
            for (i3 = 0; i3 < rz8Var.H.size(); i3++) {
                qz8 qz8Var7 = (qz8) rz8Var.H.get(i3);
                int i10 = 0;
                while (true) {
                    if (i10 >= rz8Var.I.size()) {
                        qz8Var = null;
                        break;
                    } else {
                        if (((qz8) rz8Var.I.get(i10)).a == qz8Var7.a) {
                            qz8Var = (qz8) rz8Var.I.get(i10);
                            break;
                        }
                        i10++;
                    }
                }
                if (qz8Var == null) {
                    qz8Var7.j.o(rz8Var);
                    qz8Var7.j = null;
                    qz8Var7.h = null;
                } else {
                    arrayList.remove(Integer.valueOf(qz8Var7.g));
                }
            }
            if (!arrayList.isEmpty()) {
                ef0 ef0Var = new ef0(arrayList);
                for (int i11 = 0; i11 < rz8Var.I.size(); i11++) {
                    qz8 qz8Var8 = (qz8) rz8Var.I.get(i11);
                    if (qz8Var8.g == -1) {
                        qz8Var8.g = ((Integer) ef0Var.b()).intValue();
                    }
                }
            }
            if (z) {
                return;
            }
            rz8Var.invalidate();
            return;
        }
        z = true;
        i = 0;
        while (i < this.I.size()) {
        }
        rz8Var = this;
        arrayList = new ArrayList();
        while (i2 < rz8Var.K) {
        }
        while (i3 < rz8Var.H.size()) {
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
        qz8 qz8Var;
        boolean z;
        rz8 rz8Var = this;
        ArrayList arrayList2 = rz8Var.I;
        if (arrayList2.isEmpty()) {
            return;
        }
        float f5 = 1.0f;
        if (rz8Var.e < 1.0f) {
            float f6 = 0.0f;
            if (rz8Var.f > 0.0f) {
                b66 b66Var = rz8Var.c;
                float x = b66Var.getX();
                float y = b66Var.getY();
                float scaleX = b66Var.getScaleX() * b66Var.getWidth();
                float scaleY = b66Var.getScaleY() * b66Var.getHeight();
                float O = pl.O(96.0f);
                float f7 = 2.0f;
                float min = Math.min(x, (rz8Var.getWidth() - O) / 2.0f);
                float g = dq1.g(rz8Var.y, O, 2.0f, y);
                float max = Math.max(scaleX, O);
                float max2 = Math.max(scaleY, O);
                canvas.save();
                canvas.clipRect(0.0f, 0.0f, rz8Var.getWidth(), rz8Var.x);
                float f8 = (max / 2.0f) + min;
                float f9 = (max2 / 2.0f) + g;
                float f10 = (scaleX / 2.0f) + x;
                float f11 = (scaleY / 2.0f) + y;
                float f12 = rz8Var.x;
                float f13 = f12 / rz8Var.y;
                float l2 = Utilities.l((f12 - (a.getCurrentActionBarHeight() + pl.m)) / pl.M(50.0f));
                boolean z2 = false;
                int i = 0;
                while (i < arrayList2.size()) {
                    qz8 qz8Var2 = (qz8) arrayList2.get(i);
                    float f14 = f7;
                    float e = qz8Var2.k.e(z2, f5);
                    float T1 = pl.T1(0.5f, f5, e);
                    float f15 = f6;
                    int i2 = i;
                    float y2 = en4.y(f5, rz8Var.n, (f5 - rz8Var.e) * e, l2);
                    int i3 = qz8Var2.g;
                    float f16 = 1.6f;
                    float f17 = f5;
                    if (i3 != 0) {
                        if (i3 != 1) {
                            if (i3 == 2) {
                                f = l2;
                                M = ((f8 * f14) / 3.0f) - (pl.M(12.0f) * f13);
                                f2 = (g + max2) - pl.M(16.0f);
                            } else if (i3 == 3) {
                                f = l2;
                                M = (pl.M(20.0f) * f13) + (1.5f * f8);
                                M2 = pl.M(13.0f);
                            } else if (i3 != 4) {
                                M = (pl.M(12.0f) * f13) + ((4.0f * f8) / 3.0f);
                                f = l2;
                                f2 = (g + max2) - pl.M(16.0f);
                            } else {
                                f = l2;
                                M = (pl.M(12.0f) * f13) + ((f8 * 4.0f) / 3.0f);
                                f2 = g - pl.M(4.0f);
                            }
                            f16 = 0.9f;
                            float min2 = (!rz8Var.h || e >= f17) ? rz8Var.f : Math.min(e, rz8Var.f);
                            float f18 = f16 * 0.2f;
                            l = min2 >= f17 - f18 ? f17 : Utilities.l(((min2 - 0.32000002f) + f18) / 0.67999995f);
                            if (l < f17) {
                                M = pl.T1(f10, M, rz8Var.L.getInterpolation(l));
                                f2 = pl.T1(f11, f2, rz8Var.M.getInterpolation(l));
                                T1 = pl.T1(T1 / f14, T1, l);
                            }
                            if (y2 <= f15) {
                                f3 = f11;
                                arrayList = arrayList2;
                                f4 = f15;
                                z = false;
                            } else {
                                float M3 = pl.M(45.0f);
                                float f19 = T1;
                                float f20 = M3 / f14;
                                f3 = f11;
                                arrayList = arrayList2;
                                qz8Var2.l.set(M - f20, f2 - f20, M + f20, f2 + f20);
                                canvas.save();
                                canvas.translate(M, f2);
                                f4 = f15;
                                canvas.rotate(f4);
                                float a = qz8Var2.m.a(0.1f) * f19;
                                canvas.scale(a, a);
                                qz8Var2.f.d();
                                qz8Var2.f.b(canvas, qz8Var2.d, y2);
                                Paint paint = qz8Var2.i;
                                if (paint != null) {
                                    paint.setAlpha((int) (y2 * 255.0f * f17));
                                    float f21 = (-M3) / f14;
                                    qz8Var = qz8Var2;
                                    z = false;
                                    canvas.drawRect(f21, f21, f20, f20, qz8Var2.i);
                                } else {
                                    qz8Var = qz8Var2;
                                    z = false;
                                }
                                if (qz8Var.j != null) {
                                    int M4 = pl.M(24.0f);
                                    int i4 = (-M4) / 2;
                                    int i5 = M4 / 2;
                                    qz8Var.j.setBounds(i4, i4, i5, i5);
                                    qz8Var.j.setAlpha((int) (y2 * 255.0f));
                                    qz8Var.j.draw(canvas);
                                }
                                canvas.restore();
                            }
                            i = i2 + 1;
                            f6 = f4;
                            f7 = f14;
                            z2 = z;
                            f11 = f3;
                            f5 = f17;
                            arrayList2 = arrayList;
                            l2 = f;
                            rz8Var = this;
                        } else {
                            f = l2;
                            M = ((f8 * f14) / 3.0f) - (pl.M(6.0f) * f13);
                            f2 = g - pl.M(4.0f);
                        }
                        f16 = f15;
                        if (rz8Var.h) {
                        }
                        float f182 = f16 * 0.2f;
                        if (min2 >= f17 - f182) {
                        }
                        if (l < f17) {
                        }
                        if (y2 <= f15) {
                        }
                        i = i2 + 1;
                        f6 = f4;
                        f7 = f14;
                        z2 = z;
                        f11 = f3;
                        f5 = f17;
                        arrayList2 = arrayList;
                        l2 = f;
                        rz8Var = this;
                    } else {
                        f = l2;
                        M = (f8 / f14) - (pl.M(20.0f) * f13);
                        M2 = pl.M(13.0f);
                    }
                    f2 = f9 - M2;
                    if (rz8Var.h) {
                    }
                    float f1822 = f16 * 0.2f;
                    if (min2 >= f17 - f1822) {
                    }
                    if (l < f17) {
                    }
                    if (y2 <= f15) {
                    }
                    i = i2 + 1;
                    f6 = f4;
                    f7 = f14;
                    z2 = z;
                    f11 = f3;
                    f5 = f17;
                    arrayList2 = arrayList;
                    l2 = f;
                    rz8Var = this;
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
            ((qz8) obj).j.b(this);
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
            ((qz8) obj).j.o(this);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        qz8 qz8Var;
        qz8 qz8Var2;
        if (this.d) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int i = 0;
            while (true) {
                ArrayList arrayList = this.I;
                if (i >= arrayList.size()) {
                    qz8Var = null;
                    break;
                }
                if (((qz8) arrayList.get(i)).l.contains(x, y)) {
                    qz8Var = (qz8) arrayList.get(i);
                    break;
                }
                i++;
            }
            if (motionEvent.getAction() == 0) {
                this.N = qz8Var;
                if (qz8Var != null) {
                    qz8Var.m.c(true);
                }
            } else if (motionEvent.getAction() == 2) {
                qz8 qz8Var3 = this.N;
                if (qz8Var3 != qz8Var && qz8Var3 != null) {
                    qz8Var3.m.c(false);
                    this.N = null;
                }
            } else if (motionEvent.getAction() == 1) {
                qz8 qz8Var4 = this.N;
                if (qz8Var4 != null) {
                    l11.u(getContext(), "https://t.me/nft/" + qz8Var4.e);
                    this.N.m.c(false);
                    this.N = null;
                }
            } else if (motionEvent.getAction() == 3 && (qz8Var2 = this.N) != null) {
                qz8Var2.m.c(false);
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
