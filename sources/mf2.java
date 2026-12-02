// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class mf2 extends FrameLayout {
    public final int[] E;
    public final bw1 a;
    public lf2 b;
    public List c;
    public boolean d;
    public t87 e;
    public final byte f;
    public final byte h;
    public float n;
    public float r;
    public float s;
    public long w;
    public boolean x;
    public boolean y;

    public mf2(bw1 bw1Var, Context context) {
        super(context);
        this.c = Collections.EMPTY_LIST;
        this.f = (byte) 22;
        this.h = (byte) 24;
        this.E = new int[2];
        setVisibility(8);
        this.a = bw1Var;
        setClipToPadding(false);
        setClipChildren(false);
        bw1Var.A0.j(new y(this, (byte) 26));
    }

    public final void a(boolean z) {
        if (z) {
            setVisibility(0);
            post(new kf2(this, (byte) 1));
            return;
        }
        this.y = false;
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(150L);
        duration.addUpdateListener(new gt1(this, (byte) 12));
        duration.addListener(new z81((Object) this, (byte) 25));
        duration.start();
    }

    public final t87 b() {
        o87 T6;
        TLRPC.TL_messageReactions tL_messageReactions;
        ArrayList<TLRPC.ReactionCount> arrayList;
        if (!this.d || this.c.isEmpty()) {
            return null;
        }
        int i = 0;
        t87 t87Var = (t87) this.c.get(0);
        if (t87Var.c1() != 0 && (T6 = this.a.T6(t87Var.c1())) != null) {
            ArrayList arrayList2 = T6.d;
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                t87 t87Var2 = (t87) obj;
                TLRPC.Message message = t87Var2.k;
                if (message != null && (tL_messageReactions = message.reactions) != null && (arrayList = tL_messageReactions.results) != null && !arrayList.isEmpty()) {
                    return t87Var2;
                }
            }
        }
        return t87Var;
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
            ol.d3(new kf2(this, b));
        }
        bw1 bw1Var = this.a;
        wr1 wr1Var = bw1Var.A0;
        int[] iArr = this.E;
        wr1Var.getLocationInWindow(iArr);
        byte b2 = 1;
        float f4 = iArr[1];
        getLocationInWindow(iArr);
        float f5 = (f4 - iArr[1]) - bw1Var.ma;
        for (int i = 0; i < wr1Var.getChildCount(); i++) {
            View childAt = wr1Var.getChildAt(i);
            if (childAt instanceof ld2) {
                ld2 ld2Var = (ld2) childAt;
                t87 messageObject = ld2Var.getMessageObject();
                if (messageObject.e1() == this.e.e1()) {
                    boolean O3 = messageObject.O3();
                    lf2 lf2Var = this.b;
                    if (lf2Var != null) {
                        lf2Var.setMirrorX(O3);
                        lf2 lf2Var2 = this.b;
                        int M = ol.M(4.0f);
                        boolean z4 = pf6.a0;
                        byte b3 = this.h;
                        int i2 = M + ((z4 || O3) ? (byte) 0 : b3);
                        float f6 = this.f;
                        int M2 = ol.M(f6);
                        int M3 = ol.M(4.0f);
                        if (!pf6.a0 && !O3) {
                            b3 = 0;
                        }
                        lf2Var2.setPadding(i2, M2, M3 + b3, ol.M(f6));
                    }
                    int height2 = getHeight() != 0 ? getHeight() : wr1Var.getHeight();
                    if (ld2Var.getCurrentMessagesGroup() != null) {
                        n87 n87Var = ld2Var.getCurrentMessagesGroup().m;
                        height = n87Var.d - n87Var.b;
                    } else {
                        height = ld2Var.getHeight();
                    }
                    float y = (ld2Var.getY() + f5) - ol.M(74.0f);
                    float M4 = ol.M(14.0f);
                    float M5 = height2 - ol.M(218.0f);
                    hs1 hs1Var = bw1Var.m2;
                    if (hs1Var != null && hs1Var.getVisibility() == 0) {
                        M4 += hs1Var.getHeight();
                    }
                    float f7 = height;
                    if (y <= M4 - (f7 / 2.0f) || y >= M5) {
                        if (y < (M4 - f7) - ol.M(92.0f) || y > M5) {
                            z2 = false;
                        } else {
                            this.s = ol.M(56.0f) + height;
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
                    float interpolation = (j63.f.getInterpolation(this.n) * this.s) + y;
                    lf2 lf2Var3 = this.b;
                    if (lf2Var3 != null) {
                        if (z2 != lf2Var3.O) {
                            lf2Var3.setFlippedVertically(z2);
                            ol.d3(new kf2(this, b));
                        }
                        if (z3 != this.b.isEnabled()) {
                            this.b.setEnabled(z3);
                            this.b.invalidate();
                            if (z3) {
                                this.b.setVisibility(0);
                                if (!this.y) {
                                    this.y = true;
                                    this.b.m(this.e, bw1Var.s8, true);
                                }
                            }
                        }
                        this.b.setTranslationY(zze.a(interpolation, M4, M5));
                        this.b.setTranslationX(ld2Var.U1(true));
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
                        int d = z00.d(32.0f, ld2Var.getBackgroundDrawableLeft(), 0);
                        int d2 = z00.d(32.0f, ld2Var.getWidth() - ld2Var.getBackgroundDrawableRight(), (int) ld2Var.U1(true));
                        int M6 = ol.M(40.0f) << 3;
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
        lf2 lf2Var4 = this.b;
        if (lf2Var4 == null || !lf2Var4.isEnabled()) {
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
    public void setSelectedMessages(List<t87> list) {
        TLRPC.ChatFull chatFull;
        TLRPC.Message message;
        this.c = list;
        bw1 bw1Var = this.a;
        int i = bw1Var.g4;
        boolean z = true;
        if (i != 1 && i != 5 && i != 6 && !bw1Var.b8() && !bw1Var.y() && (((chatFull = bw1Var.s8) == null || !(chatFull.available_reactions instanceof TLRPC.TL_chatReactionsNone)) && !list.isEmpty())) {
            long j = 0;
            boolean z2 = false;
            for (t87 t87Var : list) {
                if ((t87Var != null && (message = t87Var.k) != null && message.rich_message != null) || (t87Var != null && !t87Var.m5() && ((t87.R3(t87Var.k) && t87.n1(t87Var.k).webpage == null) || (t87Var.F0() != null && (t87.J4(t87Var.F0()) || t87.s3(t87Var.F0(), false)))))) {
                    if (!z2) {
                        j = t87Var.c1();
                        z2 = true;
                    } else if (j == t87Var.c1() && j != 0) {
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
