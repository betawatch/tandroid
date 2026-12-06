// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class rf2 extends FrameLayout {
    public final int[] E;
    public final gw1 a;
    public qf2 b;
    public List c;
    public boolean d;
    public k97 e;
    public final byte f;
    public final byte h;
    public float n;
    public float r;
    public float s;
    public long w;
    public boolean x;
    public boolean y;

    public rf2(gw1 gw1Var, Context context) {
        super(context);
        this.c = Collections.EMPTY_LIST;
        this.f = (byte) 22;
        this.h = (byte) 24;
        this.E = new int[2];
        setVisibility(8);
        this.a = gw1Var;
        setClipToPadding(false);
        setClipChildren(false);
        gw1Var.A0.j(new y(this, (byte) 26));
    }

    public final void a(boolean z) {
        if (z) {
            setVisibility(0);
            post(new pf2(this, (byte) 1));
            return;
        }
        this.y = false;
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(150L);
        duration.addUpdateListener(new lt1(this, (byte) 12));
        duration.addListener(new f91((Object) this, (byte) 25));
        duration.start();
    }

    public final k97 b() {
        f97 T6;
        TLRPC.TL_messageReactions tL_messageReactions;
        ArrayList<TLRPC.ReactionCount> arrayList;
        if (!this.d || this.c.isEmpty()) {
            return null;
        }
        int i = 0;
        k97 k97Var = (k97) this.c.get(0);
        if (k97Var.d1() != 0 && (T6 = this.a.T6(k97Var.d1())) != null) {
            ArrayList arrayList2 = T6.d;
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                k97 k97Var2 = (k97) obj;
                TLRPC.Message message = k97Var2.k;
                if (message != null && (tL_messageReactions = message.reactions) != null && (arrayList = tL_messageReactions.results) != null && !arrayList.isEmpty()) {
                    return k97Var2;
                }
            }
        }
        return k97Var;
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
            ul.e3(new pf2(this, b));
        }
        gw1 gw1Var = this.a;
        cs1 cs1Var = gw1Var.A0;
        int[] iArr = this.E;
        cs1Var.getLocationInWindow(iArr);
        byte b2 = 1;
        float f4 = iArr[1];
        getLocationInWindow(iArr);
        float f5 = (f4 - iArr[1]) - gw1Var.ma;
        for (int i = 0; i < cs1Var.getChildCount(); i++) {
            View childAt = cs1Var.getChildAt(i);
            if (childAt instanceof qd2) {
                qd2 qd2Var = (qd2) childAt;
                k97 messageObject = qd2Var.getMessageObject();
                if (messageObject.f1() == this.e.f1()) {
                    boolean P3 = messageObject.P3();
                    qf2 qf2Var = this.b;
                    if (qf2Var != null) {
                        qf2Var.setMirrorX(P3);
                        qf2 qf2Var2 = this.b;
                        int M = ul.M(4.0f);
                        boolean z4 = fg6.a0;
                        byte b3 = this.h;
                        int i2 = M + ((z4 || P3) ? (byte) 0 : b3);
                        float f6 = this.f;
                        int M2 = ul.M(f6);
                        int M3 = ul.M(4.0f);
                        if (!fg6.a0 && !P3) {
                            b3 = 0;
                        }
                        qf2Var2.setPadding(i2, M2, M3 + b3, ul.M(f6));
                    }
                    int height2 = getHeight() != 0 ? getHeight() : cs1Var.getHeight();
                    if (qd2Var.getCurrentMessagesGroup() != null) {
                        e97 e97Var = qd2Var.getCurrentMessagesGroup().m;
                        height = e97Var.d - e97Var.b;
                    } else {
                        height = qd2Var.getHeight();
                    }
                    float y = (qd2Var.getY() + f5) - ul.M(74.0f);
                    float M4 = ul.M(14.0f);
                    float M5 = height2 - ul.M(218.0f);
                    ns1 ns1Var = gw1Var.m2;
                    if (ns1Var != null && ns1Var.getVisibility() == 0) {
                        M4 += ns1Var.getHeight();
                    }
                    float f7 = height;
                    if (y <= M4 - (f7 / 2.0f) || y >= M5) {
                        if (y < (M4 - f7) - ul.M(92.0f) || y > M5) {
                            z2 = false;
                        } else {
                            this.s = ul.M(56.0f) + height;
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
                    float interpolation = (n63.f.getInterpolation(this.n) * this.s) + y;
                    qf2 qf2Var3 = this.b;
                    if (qf2Var3 != null) {
                        if (z2 != qf2Var3.O) {
                            qf2Var3.setFlippedVertically(z2);
                            ul.e3(new pf2(this, b));
                        }
                        if (z3 != this.b.isEnabled()) {
                            this.b.setEnabled(z3);
                            this.b.invalidate();
                            if (z3) {
                                this.b.setVisibility(0);
                                if (!this.y) {
                                    this.y = true;
                                    this.b.m(this.e, gw1Var.s8, true);
                                }
                            }
                        }
                        this.b.setTranslationY(t1f.a(interpolation, M4, M5));
                        this.b.setTranslationX(qd2Var.T1(true));
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
                        int d = f10.d(32.0f, qd2Var.getBackgroundDrawableLeft(), 0);
                        int d2 = f10.d(32.0f, qd2Var.getWidth() - qd2Var.getBackgroundDrawableRight(), (int) qd2Var.T1(true));
                        int M6 = ul.M(40.0f) << 3;
                        if ((getWidth() - d2) - d < M6) {
                            if (P3) {
                                d = Math.min(d, getWidth() - M6);
                                d2 = 0;
                            } else {
                                d2 = Math.min(d2, getWidth() - M6);
                                d = 0;
                            }
                        }
                        int i3 = P3 ? 5 : 3;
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
    public void setSelectedMessages(List<k97> list) {
        TLRPC.ChatFull chatFull;
        TLRPC.Message message;
        this.c = list;
        gw1 gw1Var = this.a;
        int i = gw1Var.g4;
        boolean z = true;
        if (i != 1 && i != 5 && i != 6 && !gw1Var.b8() && !gw1Var.z() && (((chatFull = gw1Var.s8) == null || !(chatFull.available_reactions instanceof TLRPC.TL_chatReactionsNone)) && !list.isEmpty())) {
            long j = 0;
            boolean z2 = false;
            for (k97 k97Var : list) {
                if ((k97Var != null && (message = k97Var.k) != null && message.rich_message != null) || (k97Var != null && !k97Var.n5() && ((k97.S3(k97Var.k) && k97.o1(k97Var.k).webpage == null) || (k97Var.F0() != null && (k97.K4(k97Var.F0()) || k97.t3(k97Var.F0(), false)))))) {
                    if (!z2) {
                        j = k97Var.d1();
                        z2 = true;
                    } else if (j == k97Var.d1() && j != 0) {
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
