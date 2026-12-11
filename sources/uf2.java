// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class uf2 extends FrameLayout {
    public final int[] E;
    public final hw1 a;
    public tf2 b;
    public List c;
    public boolean d;
    public ca7 e;
    public final byte f;
    public final byte h;
    public float n;
    public float r;
    public float s;
    public long w;
    public boolean x;
    public boolean y;

    public uf2(hw1 hw1Var, Context context) {
        super(context);
        this.c = Collections.EMPTY_LIST;
        this.f = (byte) 22;
        this.h = (byte) 24;
        this.E = new int[2];
        setVisibility(8);
        this.a = hw1Var;
        setClipToPadding(false);
        setClipChildren(false);
        hw1Var.A0.j(new y(this, (byte) 26));
    }

    public final void a(boolean z) {
        if (z) {
            setVisibility(0);
            post(new sf2(this, (byte) 1));
            return;
        }
        this.y = false;
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(150L);
        duration.addUpdateListener(new h02(this, (byte) 11));
        duration.addListener(new l91((Object) this, (byte) 25));
        duration.start();
    }

    public final ca7 b() {
        x97 U6;
        TLRPC.TL_messageReactions tL_messageReactions;
        ArrayList<TLRPC.ReactionCount> arrayList;
        if (!this.d || this.c.isEmpty()) {
            return null;
        }
        int i = 0;
        ca7 ca7Var = (ca7) this.c.get(0);
        if (ca7Var.d1() != 0 && (U6 = this.a.U6(ca7Var.d1())) != null) {
            ArrayList arrayList2 = U6.d;
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                ca7 ca7Var2 = (ca7) obj;
                TLRPC.Message message = ca7Var2.k;
                if (message != null && (tL_messageReactions = message.reactions) != null && (arrayList = tL_messageReactions.results) != null && !arrayList.isEmpty()) {
                    return ca7Var2;
                }
            }
        }
        return ca7Var;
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
            am.f3(new sf2(this, b));
        }
        hw1 hw1Var = this.a;
        fs1 fs1Var = hw1Var.A0;
        int[] iArr = this.E;
        fs1Var.getLocationInWindow(iArr);
        byte b2 = 1;
        float f4 = iArr[1];
        getLocationInWindow(iArr);
        float f5 = (f4 - iArr[1]) - hw1Var.qa;
        for (int i = 0; i < fs1Var.getChildCount(); i++) {
            View childAt = fs1Var.getChildAt(i);
            if (childAt instanceof td2) {
                td2 td2Var = (td2) childAt;
                ca7 messageObject = td2Var.getMessageObject();
                if (messageObject.f1() == this.e.f1()) {
                    boolean P3 = messageObject.P3();
                    tf2 tf2Var = this.b;
                    if (tf2Var != null) {
                        tf2Var.setMirrorX(P3);
                        tf2 tf2Var2 = this.b;
                        int M = am.M(4.0f);
                        boolean z4 = jh6.a0;
                        byte b3 = this.h;
                        int i2 = M + ((z4 || P3) ? (byte) 0 : b3);
                        float f6 = this.f;
                        int M2 = am.M(f6);
                        int M3 = am.M(4.0f);
                        if (!jh6.a0 && !P3) {
                            b3 = 0;
                        }
                        tf2Var2.setPadding(i2, M2, M3 + b3, am.M(f6));
                    }
                    int height2 = getHeight() != 0 ? getHeight() : fs1Var.getHeight();
                    if (td2Var.getCurrentMessagesGroup() != null) {
                        w97 w97Var = td2Var.getCurrentMessagesGroup().m;
                        height = w97Var.d - w97Var.b;
                    } else {
                        height = td2Var.getHeight();
                    }
                    float y = (td2Var.getY() + f5) - am.M(74.0f);
                    float M4 = am.M(14.0f);
                    float M5 = height2 - am.M(218.0f);
                    qs1 qs1Var = hw1Var.m2;
                    if (qs1Var != null && qs1Var.getVisibility() == 0) {
                        M4 += qs1Var.getHeight();
                    }
                    float f7 = height;
                    if (y <= M4 - (f7 / 2.0f) || y >= M5) {
                        if (y < (M4 - f7) - am.M(92.0f) || y > M5) {
                            z2 = false;
                        } else {
                            this.s = am.M(56.0f) + height;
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
                    float interpolation = (r63.f.getInterpolation(this.n) * this.s) + y;
                    tf2 tf2Var3 = this.b;
                    if (tf2Var3 != null) {
                        if (z2 != tf2Var3.O) {
                            tf2Var3.setFlippedVertically(z2);
                            am.f3(new sf2(this, b));
                        }
                        if (z3 != this.b.isEnabled()) {
                            this.b.setEnabled(z3);
                            this.b.invalidate();
                            if (z3) {
                                this.b.setVisibility(0);
                                if (!this.y) {
                                    this.y = true;
                                    this.b.m(this.e, hw1Var.s8, true);
                                }
                            }
                        }
                        this.b.setTranslationY(i2f.a(interpolation, M4, M5));
                        this.b.setTranslationX(td2Var.W1(true));
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
                        int d = j10.d(32.0f, td2Var.getBackgroundDrawableLeft(), 0);
                        int d2 = j10.d(32.0f, td2Var.getWidth() - td2Var.getBackgroundDrawableRight(), (int) td2Var.W1(true));
                        int M6 = am.M(40.0f) << 3;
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
        tf2 tf2Var4 = this.b;
        if (tf2Var4 == null || !tf2Var4.isEnabled()) {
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
    public void setSelectedMessages(List<ca7> list) {
        TLRPC.ChatFull chatFull;
        TLRPC.Message message;
        this.c = list;
        hw1 hw1Var = this.a;
        int i = hw1Var.g4;
        boolean z = true;
        if (i != 1 && i != 5 && i != 6 && !hw1Var.c8() && !hw1Var.z() && (((chatFull = hw1Var.s8) == null || !(chatFull.available_reactions instanceof TLRPC.TL_chatReactionsNone)) && !list.isEmpty())) {
            long j = 0;
            boolean z2 = false;
            for (ca7 ca7Var : list) {
                if ((ca7Var != null && (message = ca7Var.k) != null && message.rich_message != null) || (ca7Var != null && !ca7Var.o5() && ((ca7.S3(ca7Var.k) && ca7.o1(ca7Var.k).webpage == null) || (ca7Var.F0() != null && (ca7.K4(ca7Var.F0()) || ca7.t3(ca7Var.F0(), false)))))) {
                    if (!z2) {
                        j = ca7Var.d1();
                        z2 = true;
                    } else if (j == ca7Var.d1() && j != 0) {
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
