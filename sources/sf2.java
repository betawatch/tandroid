// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class sf2 extends FrameLayout {
    public final int[] H;
    public final yv1 a;
    public rf2 b;
    public List c;
    public boolean d;
    public dc7 e;
    public final byte f;
    public final byte h;
    public float n;
    public float r;
    public float s;
    public long w;
    public boolean x;
    public boolean y;

    public sf2(yv1 yv1Var, Context context) {
        super(context);
        this.c = Collections.EMPTY_LIST;
        this.f = (byte) 22;
        this.h = (byte) 24;
        this.H = new int[2];
        setVisibility(8);
        this.a = yv1Var;
        setClipToPadding(false);
        setClipChildren(false);
        yv1Var.E0.l(new x(this, (byte) 27));
    }

    public final void a(boolean z) {
        if (z) {
            setVisibility(0);
            post(new qf2(this, (byte) 1));
            return;
        }
        this.y = false;
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(150L);
        duration.addUpdateListener(new jt1(this, (byte) 13));
        duration.addListener(new sz0(this, (byte) 27));
        duration.start();
    }

    public final dc7 b() {
        xb7 d7;
        iic iicVar;
        ArrayList<TLRPC.ReactionCount> arrayList;
        if (!this.d || this.c.isEmpty()) {
            return null;
        }
        int i = 0;
        dc7 dc7Var = (dc7) this.c.get(0);
        if (dc7Var.h1() != 0 && (d7 = this.a.d7(dc7Var.h1())) != null) {
            ArrayList arrayList2 = d7.d;
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                dc7 dc7Var2 = (dc7) obj;
                TLRPC.Message message = dc7Var2.k;
                if (message != null && (iicVar = message.reactions) != null && (arrayList = iicVar.results) != null && !arrayList.isEmpty()) {
                    return dc7Var2;
                }
            }
        }
        return dc7Var;
    }

    public final void c(boolean z) {
        int height;
        boolean z2;
        boolean z3;
        if (!this.d || this.e == null || this.b == null) {
            return;
        }
        long min = Math.min(16L, System.currentTimeMillis() - this.w);
        this.w = System.currentTimeMillis();
        float f = this.n;
        float f2 = this.r;
        byte b = 0;
        if (f != f2) {
            float f3 = min / 220.0f;
            if (f2 > f) {
                this.n = Math.min(f + f3, f2);
            } else if (f2 < f) {
                this.n = Math.max(f - f3, f2);
            }
            nm.h3(new qf2(this, b));
        }
        yv1 yv1Var = this.a;
        es1 es1Var = yv1Var.E0;
        int[] iArr = this.H;
        es1Var.getLocationInWindow(iArr);
        byte b2 = 1;
        float f4 = iArr[1];
        getLocationInWindow(iArr);
        float f5 = (f4 - iArr[1]) - yv1Var.wa;
        for (int i = 0; i < es1Var.getChildCount(); i++) {
            View childAt = es1Var.getChildAt(i);
            if (childAt instanceof pd2) {
                pd2 pd2Var = (pd2) childAt;
                dc7 messageObject = pd2Var.getMessageObject();
                if (messageObject.j1() == this.e.j1()) {
                    boolean c4 = messageObject.c4();
                    rf2 rf2Var = this.b;
                    if (rf2Var != null) {
                        rf2Var.setMirrorX(c4);
                        rf2 rf2Var2 = this.b;
                        int M = nm.M(4.0f);
                        boolean z4 = fj6.a0;
                        byte b3 = this.h;
                        int i2 = M + ((z4 || c4) ? (byte) 0 : b3);
                        float f6 = this.f;
                        int M2 = nm.M(f6);
                        int M3 = nm.M(4.0f);
                        if (!fj6.a0 && !c4) {
                            b3 = 0;
                        }
                        rf2Var2.setPadding(i2, M2, M3 + b3, nm.M(f6));
                    }
                    int height2 = getHeight() != 0 ? getHeight() : es1Var.getHeight();
                    if (pd2Var.getCurrentMessagesGroup() != null) {
                        wb7 wb7Var = pd2Var.getCurrentMessagesGroup().m;
                        height = wb7Var.d - wb7Var.b;
                    } else {
                        height = pd2Var.getHeight();
                    }
                    float y = (pd2Var.getY() + f5) - nm.M(74.0f);
                    float M4 = nm.M(14.0f);
                    float M5 = height2 - nm.M(218.0f);
                    ns1 ns1Var = yv1Var.q2;
                    if (ns1Var != null && ns1Var.getVisibility() == 0) {
                        M4 += ns1Var.getHeight();
                    }
                    float f7 = height;
                    if (y <= M4 - (f7 / 2.0f) || y >= M5) {
                        if (y < (M4 - f7) - nm.M(92.0f) || y > M5) {
                            z2 = false;
                        } else {
                            this.s = nm.M(56.0f) + height;
                            this.r = 1.0f;
                            z2 = true;
                        }
                        z3 = z2;
                    } else {
                        this.r = 0.0f;
                        z3 = true;
                        z2 = false;
                    }
                    if (!z) {
                        this.n = this.r;
                    }
                    float interpolation = (i63.f.getInterpolation(this.n) * this.s) + y;
                    rf2 rf2Var3 = this.b;
                    if (rf2Var3 != null) {
                        if (z2 != rf2Var3.R) {
                            rf2Var3.setFlippedVertically(z2);
                            nm.h3(new qf2(this, b));
                        }
                        if (z3 != this.b.isEnabled()) {
                            this.b.setEnabled(z3);
                            this.b.invalidate();
                            if (z3) {
                                this.b.setVisibility(0);
                                if (!this.y) {
                                    this.y = true;
                                    this.b.m(this.e, yv1Var.y8, true);
                                }
                            }
                        }
                        this.b.setTranslationY(mvh.a(interpolation, M4, M5));
                        this.b.setTranslationX(pd2Var.a2(true));
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
                        int d = h50.d(32.0f, pd2Var.getBackgroundDrawableLeft(), 0);
                        int d2 = h50.d(32.0f, pd2Var.getWidth() - pd2Var.getBackgroundDrawableRight(), (int) pd2Var.a2(true));
                        int M6 = nm.M(40.0f) << 3;
                        if ((getWidth() - d2) - d < M6) {
                            if (c4) {
                                d = Math.min(d, getWidth() - M6);
                                d2 = 0;
                            } else {
                                d2 = Math.min(d2, getWidth() - M6);
                                d = 0;
                            }
                        }
                        int i3 = c4 ? 5 : 3;
                        if (i3 != layoutParams.gravity) {
                            layoutParams.gravity = i3;
                            b = 1;
                        }
                        if (d != layoutParams.leftMargin) {
                            layoutParams.leftMargin = d;
                            b = 1;
                        }
                        if (d2 != layoutParams.rightMargin) {
                            layoutParams.rightMargin = d2;
                        } else {
                            b2 = b;
                        }
                        if (b2 != 0) {
                            this.b.requestLayout();
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
        }
        rf2 rf2Var4 = this.b;
        if (rf2Var4 == null || !rf2Var4.isEnabled()) {
            return;
        }
        this.b.setEnabled(false);
    }

    public final boolean d() {
        return this.d && !this.x;
    }

    public void setHiddenByScroll(boolean z) {
        this.x = z;
        if (z) {
            a(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setSelectedMessages(List<dc7> list) {
        dxb dxbVar;
        TLRPC.Message message;
        this.c = list;
        yv1 yv1Var = this.a;
        int i = yv1Var.k4;
        boolean z = true;
        if (i != 1 && i != 5 && i != 6 && !yv1Var.m8() && !yv1Var.C() && (((dxbVar = yv1Var.y8) == null || !(dxbVar.available_reactions instanceof azb)) && !list.isEmpty())) {
            long j = 0;
            boolean z2 = false;
            for (dc7 dc7Var : list) {
                if ((dc7Var != null && (message = dc7Var.k) != null && message.rich_message != null) || (dc7Var != null && !dc7Var.C5() && ((dc7.f4(dc7Var.k) && dc7.s1(dc7Var.k).webpage == null) || (dc7Var.I0() != null && (dc7.Y4(dc7Var.I0()) || dc7.G3(dc7Var.I0(), false)))))) {
                    if (!z2) {
                        j = dc7Var.h1();
                        z2 = true;
                    } else if (j == dc7Var.h1() && j != 0) {
                    }
                }
            }
            if (z == this.d) {
                this.d = z;
                this.x = false;
                a(z);
                return;
            } else {
                if (z) {
                    this.e = b();
                    return;
                }
                return;
            }
        }
        z = false;
        if (z == this.d) {
        }
    }
}
