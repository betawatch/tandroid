// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class rf2 extends FrameLayout {
    public final int[] H;
    public final yv1 a;
    public qf2 b;
    public List c;
    public boolean d;
    public xa7 e;
    public final byte f;
    public final byte h;
    public float n;
    public float r;
    public float s;
    public long w;
    public boolean x;
    public boolean y;

    public rf2(yv1 yv1Var, Context context) {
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
            post(new pf2(this, (byte) 1));
            return;
        }
        this.y = false;
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(150L);
        duration.addUpdateListener(new ht1(this, (byte) 13));
        duration.addListener(new sz0(this, (byte) 27));
        duration.start();
    }

    public final xa7 b() {
        ra7 d7;
        qfc qfcVar;
        ArrayList<TLRPC.ReactionCount> arrayList;
        if (!this.d || this.c.isEmpty()) {
            return null;
        }
        int i = 0;
        xa7 xa7Var = (xa7) this.c.get(0);
        if (xa7Var.h1() != 0 && (d7 = this.a.d7(xa7Var.h1())) != null) {
            ArrayList arrayList2 = d7.d;
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                xa7 xa7Var2 = (xa7) obj;
                TLRPC.Message message = xa7Var2.k;
                if (message != null && (qfcVar = message.reactions) != null && (arrayList = qfcVar.results) != null && !arrayList.isEmpty()) {
                    return xa7Var2;
                }
            }
        }
        return xa7Var;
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
            nm.h3(new pf2(this, b));
        }
        yv1 yv1Var = this.a;
        cs1 cs1Var = yv1Var.E0;
        int[] iArr = this.H;
        cs1Var.getLocationInWindow(iArr);
        byte b2 = 1;
        float f4 = iArr[1];
        getLocationInWindow(iArr);
        float f5 = (f4 - iArr[1]) - yv1Var.wa;
        for (int i = 0; i < cs1Var.getChildCount(); i++) {
            View childAt = cs1Var.getChildAt(i);
            if (childAt instanceof od2) {
                od2 od2Var = (od2) childAt;
                xa7 messageObject = od2Var.getMessageObject();
                if (messageObject.j1() == this.e.j1()) {
                    boolean b4 = messageObject.b4();
                    qf2 qf2Var = this.b;
                    if (qf2Var != null) {
                        qf2Var.setMirrorX(b4);
                        qf2 qf2Var2 = this.b;
                        int M = nm.M(4.0f);
                        boolean z4 = ki6.a0;
                        byte b3 = this.h;
                        int i2 = M + ((z4 || b4) ? (byte) 0 : b3);
                        float f6 = this.f;
                        int M2 = nm.M(f6);
                        int M3 = nm.M(4.0f);
                        if (!ki6.a0 && !b4) {
                            b3 = 0;
                        }
                        qf2Var2.setPadding(i2, M2, M3 + b3, nm.M(f6));
                    }
                    int height2 = getHeight() != 0 ? getHeight() : cs1Var.getHeight();
                    if (od2Var.getCurrentMessagesGroup() != null) {
                        qa7 qa7Var = od2Var.getCurrentMessagesGroup().m;
                        height = qa7Var.d - qa7Var.b;
                    } else {
                        height = od2Var.getHeight();
                    }
                    float y = (od2Var.getY() + f5) - nm.M(74.0f);
                    float M4 = nm.M(14.0f);
                    float M5 = height2 - nm.M(218.0f);
                    ls1 ls1Var = yv1Var.q2;
                    if (ls1Var != null && ls1Var.getVisibility() == 0) {
                        M4 += ls1Var.getHeight();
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
                    float interpolation = (h63.f.getInterpolation(this.n) * this.s) + y;
                    qf2 qf2Var3 = this.b;
                    if (qf2Var3 != null) {
                        if (z2 != qf2Var3.R) {
                            qf2Var3.setFlippedVertically(z2);
                            nm.h3(new pf2(this, b));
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
                        this.b.setTranslationY(trh.a(interpolation, M4, M5));
                        this.b.setTranslationX(od2Var.Y1(true));
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
                        int d = h50.d(32.0f, od2Var.getBackgroundDrawableLeft(), 0);
                        int d2 = h50.d(32.0f, od2Var.getWidth() - od2Var.getBackgroundDrawableRight(), (int) od2Var.Y1(true));
                        int M6 = nm.M(40.0f) << 3;
                        if ((getWidth() - d2) - d < M6) {
                            if (b4) {
                                d = Math.min(d, getWidth() - M6);
                                d2 = 0;
                            } else {
                                d2 = Math.min(d2, getWidth() - M6);
                                d = 0;
                            }
                        }
                        int i3 = b4 ? 5 : 3;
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
        qf2 qf2Var4 = this.b;
        if (qf2Var4 == null || !qf2Var4.isEnabled()) {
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
    public void setSelectedMessages(List<xa7> list) {
        vub vubVar;
        TLRPC.Message message;
        this.c = list;
        yv1 yv1Var = this.a;
        int i = yv1Var.k4;
        boolean z = true;
        if (i != 1 && i != 5 && i != 6 && !yv1Var.m8() && !yv1Var.C() && (((vubVar = yv1Var.y8) == null || !(vubVar.available_reactions instanceof swb)) && !list.isEmpty())) {
            long j = 0;
            boolean z2 = false;
            for (xa7 xa7Var : list) {
                if ((xa7Var != null && (message = xa7Var.k) != null && message.rich_message != null) || (xa7Var != null && !xa7Var.B5() && ((xa7.e4(xa7Var.k) && xa7.s1(xa7Var.k).webpage == null) || (xa7Var.I0() != null && (xa7.X4(xa7Var.I0()) || xa7.F3(xa7Var.I0(), false)))))) {
                    if (!z2) {
                        j = xa7Var.h1();
                        z2 = true;
                    } else if (j == xa7Var.h1() && j != 0) {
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
