// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ge2 extends FrameLayout {
    public final int[] E;
    public final cv1 a;
    public ee2 b;
    public List c;
    public boolean d;
    public a77 e;
    public final byte f;
    public final byte h;
    public float n;
    public float r;
    public float s;
    public long w;
    public boolean x;
    public boolean y;

    public ge2(cv1 cv1Var, Context context) {
        super(context);
        this.c = Collections.EMPTY_LIST;
        this.f = (byte) 22;
        this.h = (byte) 24;
        this.E = new int[2];
        setVisibility(8);
        this.a = cv1Var;
        setClipToPadding(false);
        setClipChildren(false);
        cv1Var.A0.j(new y(this, (byte) 25));
    }

    public final void a(boolean z) {
        if (z) {
            setVisibility(0);
            post(new de2(this, (byte) 1));
            return;
        }
        this.y = false;
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(150L);
        duration.addUpdateListener(new dz1(this, (byte) 9));
        duration.addListener(new lb1((Object) this, (byte) 23));
        duration.start();
    }

    public final a77 b() {
        v67 S6;
        TLRPC.TL_messageReactions tL_messageReactions;
        ArrayList<TLRPC.ReactionCount> arrayList;
        if (!this.d || this.c.isEmpty()) {
            return null;
        }
        int i = 0;
        a77 a77Var = (a77) this.c.get(0);
        if (a77Var.c1() != 0 && (S6 = this.a.S6(a77Var.c1())) != null) {
            ArrayList arrayList2 = S6.d;
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                a77 a77Var2 = (a77) obj;
                TLRPC.Message message = a77Var2.k;
                if (message != null && (tL_messageReactions = message.reactions) != null && (arrayList = tL_messageReactions.results) != null && !arrayList.isEmpty()) {
                    return a77Var2;
                }
            }
        }
        return a77Var;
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
            hl.d3(new de2(this, b));
        }
        cv1 cv1Var = this.a;
        yq1 yq1Var = cv1Var.A0;
        int[] iArr = this.E;
        yq1Var.getLocationInWindow(iArr);
        byte b2 = 1;
        float f4 = iArr[1];
        getLocationInWindow(iArr);
        float f5 = (f4 - iArr[1]) - cv1Var.ma;
        for (int i = 0; i < yq1Var.getChildCount(); i++) {
            View childAt = yq1Var.getChildAt(i);
            if (childAt instanceof fc2) {
                fc2 fc2Var = (fc2) childAt;
                a77 messageObject = fc2Var.getMessageObject();
                if (messageObject.e1() == this.e.e1()) {
                    boolean O3 = messageObject.O3();
                    ee2 ee2Var = this.b;
                    if (ee2Var != null) {
                        ee2Var.setMirrorX(O3);
                        ee2 ee2Var2 = this.b;
                        int M = hl.M(4.0f);
                        boolean z4 = xd6.a0;
                        byte b3 = this.h;
                        int i2 = M + ((z4 || O3) ? (byte) 0 : b3);
                        float f6 = this.f;
                        int M2 = hl.M(f6);
                        int M3 = hl.M(4.0f);
                        if (!xd6.a0 && !O3) {
                            b3 = 0;
                        }
                        ee2Var2.setPadding(i2, M2, M3 + b3, hl.M(f6));
                    }
                    int height2 = getHeight() != 0 ? getHeight() : yq1Var.getHeight();
                    if (fc2Var.getCurrentMessagesGroup() != null) {
                        u67 u67Var = fc2Var.getCurrentMessagesGroup().m;
                        height = u67Var.d - u67Var.b;
                    } else {
                        height = fc2Var.getHeight();
                    }
                    float y = (fc2Var.getY() + f5) - hl.M(74.0f);
                    float M4 = hl.M(14.0f);
                    float M5 = height2 - hl.M(218.0f);
                    jr1 jr1Var = cv1Var.m2;
                    if (jr1Var != null && jr1Var.getVisibility() == 0) {
                        M4 += jr1Var.getHeight();
                    }
                    float f7 = height;
                    if (y <= M4 - (f7 / 2.0f) || y >= M5) {
                        if (y < (M4 - f7) - hl.M(92.0f) || y > M5) {
                            z2 = false;
                        } else {
                            this.s = hl.M(56.0f) + height;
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
                    float interpolation = (v43.f.getInterpolation(this.n) * this.s) + y;
                    ee2 ee2Var3 = this.b;
                    if (ee2Var3 != null) {
                        if (z2 != ee2Var3.O) {
                            ee2Var3.setFlippedVertically(z2);
                            hl.d3(new de2(this, b));
                        }
                        if (z3 != this.b.isEnabled()) {
                            this.b.setEnabled(z3);
                            this.b.invalidate();
                            if (z3) {
                                this.b.setVisibility(0);
                                if (!this.y) {
                                    this.y = true;
                                    this.b.m(this.e, cv1Var.s8, true);
                                }
                            }
                        }
                        this.b.setTranslationY(xxe.a(interpolation, M4, M5));
                        this.b.setTranslationX(fc2Var.U1(true));
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
                        int d = b00.d(32.0f, fc2Var.getBackgroundDrawableLeft(), 0);
                        int d2 = b00.d(32.0f, fc2Var.getWidth() - fc2Var.getBackgroundDrawableRight(), (int) fc2Var.U1(true));
                        int M6 = hl.M(40.0f) << 3;
                        if ((getWidth() - d2) - d < M6) {
                            if (O3) {
                                d = Math.min(d, getWidth() - M6);
                                d2 = 0;
                            } else {
                                d2 = Math.min(d2, getWidth() - M6);
                                d = 0;
                            }
                        }
                        int i3 = O3 ? 5 : 3;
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
        ee2 ee2Var4 = this.b;
        if (ee2Var4 == null || !ee2Var4.isEnabled()) {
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
    public void setSelectedMessages(List<a77> list) {
        TLRPC.ChatFull chatFull;
        TLRPC.Message message;
        this.c = list;
        cv1 cv1Var = this.a;
        int i = cv1Var.g4;
        boolean z = true;
        if (i != 1 && i != 5 && i != 6 && !cv1Var.a8() && !cv1Var.x() && (((chatFull = cv1Var.s8) == null || !(chatFull.available_reactions instanceof TLRPC.TL_chatReactionsNone)) && !list.isEmpty())) {
            long j = 0;
            boolean z2 = false;
            for (a77 a77Var : list) {
                if ((a77Var != null && (message = a77Var.k) != null && message.rich_message != null) || (a77Var != null && !a77Var.l5() && ((a77.R3(a77Var.k) && a77.n1(a77Var.k).webpage == null) || (a77Var.F0() != null && (a77.J4(a77Var.F0()) || a77.s3(a77Var.F0(), false)))))) {
                    if (!z2) {
                        j = a77Var.c1();
                        z2 = true;
                    } else if (j == a77Var.c1() && j != 0) {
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
