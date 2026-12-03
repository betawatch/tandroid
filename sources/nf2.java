// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class nf2 extends FrameLayout {
    public final int[] E;
    public final cw1 a;
    public mf2 b;
    public List c;
    public boolean d;
    public u87 e;
    public final byte f;
    public final byte h;
    public float n;
    public float r;
    public float s;
    public long w;
    public boolean x;
    public boolean y;

    public nf2(cw1 cw1Var, Context context) {
        super(context);
        this.c = Collections.EMPTY_LIST;
        this.f = (byte) 22;
        this.h = (byte) 24;
        this.E = new int[2];
        setVisibility(8);
        this.a = cw1Var;
        setClipToPadding(false);
        setClipChildren(false);
        cw1Var.A0.j(new y(this, (byte) 26));
    }

    public final void a(boolean z) {
        if (z) {
            setVisibility(0);
            post(new lf2(this, (byte) 1));
            return;
        }
        this.y = false;
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(150L);
        duration.addUpdateListener(new ht1(this, (byte) 12));
        duration.addListener(new a91((Object) this, (byte) 25));
        duration.start();
    }

    public final u87 b() {
        p87 T6;
        TLRPC.TL_messageReactions tL_messageReactions;
        ArrayList<TLRPC.ReactionCount> arrayList;
        if (!this.d || this.c.isEmpty()) {
            return null;
        }
        int i = 0;
        u87 u87Var = (u87) this.c.get(0);
        if (u87Var.d1() != 0 && (T6 = this.a.T6(u87Var.d1())) != null) {
            ArrayList arrayList2 = T6.d;
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                u87 u87Var2 = (u87) obj;
                TLRPC.Message message = u87Var2.k;
                if (message != null && (tL_messageReactions = message.reactions) != null && (arrayList = tL_messageReactions.results) != null && !arrayList.isEmpty()) {
                    return u87Var2;
                }
            }
        }
        return u87Var;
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
            pl.e3(new lf2(this, b));
        }
        cw1 cw1Var = this.a;
        xr1 xr1Var = cw1Var.A0;
        int[] iArr = this.E;
        xr1Var.getLocationInWindow(iArr);
        byte b2 = 1;
        float f4 = iArr[1];
        getLocationInWindow(iArr);
        float f5 = (f4 - iArr[1]) - cw1Var.ma;
        for (int i = 0; i < xr1Var.getChildCount(); i++) {
            View childAt = xr1Var.getChildAt(i);
            if (childAt instanceof md2) {
                md2 md2Var = (md2) childAt;
                u87 messageObject = md2Var.getMessageObject();
                if (messageObject.f1() == this.e.f1()) {
                    boolean P3 = messageObject.P3();
                    mf2 mf2Var = this.b;
                    if (mf2Var != null) {
                        mf2Var.setMirrorX(P3);
                        mf2 mf2Var2 = this.b;
                        int M = pl.M(4.0f);
                        boolean z4 = qf6.a0;
                        byte b3 = this.h;
                        int i2 = M + ((z4 || P3) ? (byte) 0 : b3);
                        float f6 = this.f;
                        int M2 = pl.M(f6);
                        int M3 = pl.M(4.0f);
                        if (!qf6.a0 && !P3) {
                            b3 = 0;
                        }
                        mf2Var2.setPadding(i2, M2, M3 + b3, pl.M(f6));
                    }
                    int height2 = getHeight() != 0 ? getHeight() : xr1Var.getHeight();
                    if (md2Var.getCurrentMessagesGroup() != null) {
                        o87 o87Var = md2Var.getCurrentMessagesGroup().m;
                        height = o87Var.d - o87Var.b;
                    } else {
                        height = md2Var.getHeight();
                    }
                    float y = (md2Var.getY() + f5) - pl.M(74.0f);
                    float M4 = pl.M(14.0f);
                    float M5 = height2 - pl.M(218.0f);
                    is1 is1Var = cw1Var.m2;
                    if (is1Var != null && is1Var.getVisibility() == 0) {
                        M4 += is1Var.getHeight();
                    }
                    float f7 = height;
                    if (y <= M4 - (f7 / 2.0f) || y >= M5) {
                        if (y < (M4 - f7) - pl.M(92.0f) || y > M5) {
                            z2 = false;
                        } else {
                            this.s = pl.M(56.0f) + height;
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
                    float interpolation = (k63.f.getInterpolation(this.n) * this.s) + y;
                    mf2 mf2Var3 = this.b;
                    if (mf2Var3 != null) {
                        if (z2 != mf2Var3.O) {
                            mf2Var3.setFlippedVertically(z2);
                            pl.e3(new lf2(this, b));
                        }
                        if (z3 != this.b.isEnabled()) {
                            this.b.setEnabled(z3);
                            this.b.invalidate();
                            if (z3) {
                                this.b.setVisibility(0);
                                if (!this.y) {
                                    this.y = true;
                                    this.b.m(this.e, cw1Var.s8, true);
                                }
                            }
                        }
                        this.b.setTranslationY(yze.a(interpolation, M4, M5));
                        this.b.setTranslationX(md2Var.U1(true));
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
                        int d = a10.d(32.0f, md2Var.getBackgroundDrawableLeft(), 0);
                        int d2 = a10.d(32.0f, md2Var.getWidth() - md2Var.getBackgroundDrawableRight(), (int) md2Var.U1(true));
                        int M6 = pl.M(40.0f) << 3;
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
        mf2 mf2Var4 = this.b;
        if (mf2Var4 == null || !mf2Var4.isEnabled()) {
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
    public void setSelectedMessages(List<u87> list) {
        TLRPC.ChatFull chatFull;
        TLRPC.Message message;
        this.c = list;
        cw1 cw1Var = this.a;
        int i = cw1Var.g4;
        boolean z = true;
        if (i != 1 && i != 5 && i != 6 && !cw1Var.b8() && !cw1Var.y() && (((chatFull = cw1Var.s8) == null || !(chatFull.available_reactions instanceof TLRPC.TL_chatReactionsNone)) && !list.isEmpty())) {
            long j = 0;
            boolean z2 = false;
            for (u87 u87Var : list) {
                if ((u87Var != null && (message = u87Var.k) != null && message.rich_message != null) || (u87Var != null && !u87Var.n5() && ((u87.S3(u87Var.k) && u87.o1(u87Var.k).webpage == null) || (u87Var.F0() != null && (u87.K4(u87Var.F0()) || u87.t3(u87Var.F0(), false)))))) {
                    if (!z2) {
                        j = u87Var.d1();
                        z2 = true;
                    } else if (j == u87Var.d1() && j != 0) {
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
