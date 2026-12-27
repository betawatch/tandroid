// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ai2 extends FrameLayout {
    public final int[] H;
    public final rx1 a;
    public zh2 b;
    public List c;
    public boolean d;
    public vh7 e;
    public final byte f;
    public final byte h;
    public float n;
    public float r;
    public float s;
    public long w;
    public boolean x;
    public boolean y;

    public ai2(rx1 rx1Var, Context context) {
        super(context);
        this.c = Collections.EMPTY_LIST;
        this.f = (byte) 22;
        this.h = (byte) 24;
        this.H = new int[2];
        setVisibility(8);
        this.a = rx1Var;
        setClipToPadding(false);
        setClipChildren(false);
        rx1Var.E0.l(new x(this, (byte) 27));
    }

    public final void a(boolean z) {
        if (z) {
            setVisibility(0);
            post(new yh2(this, (byte) 1));
            return;
        }
        this.y = false;
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(150L);
        duration.addUpdateListener(new vu1(this, (byte) 13));
        duration.addListener(new k01(this, (byte) 28));
        duration.start();
    }

    public final vh7 b() {
        qh7 d7;
        TLRPC.TL_messageReactions tL_messageReactions;
        ArrayList<TLRPC.ReactionCount> arrayList;
        if (!this.d || this.c.isEmpty()) {
            return null;
        }
        int i = 0;
        vh7 vh7Var = (vh7) this.c.get(0);
        if (vh7Var.g1() != 0 && (d7 = this.a.d7(vh7Var.g1())) != null) {
            ArrayList arrayList2 = d7.d;
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                vh7 vh7Var2 = (vh7) obj;
                TLRPC.Message message = vh7Var2.k;
                if (message != null && (tL_messageReactions = message.reactions) != null && (arrayList = tL_messageReactions.results) != null && !arrayList.isEmpty()) {
                    return vh7Var2;
                }
            }
        }
        return vh7Var;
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
            an.h3(new yh2(this, b));
        }
        rx1 rx1Var = this.a;
        pt1 pt1Var = rx1Var.E0;
        int[] iArr = this.H;
        pt1Var.getLocationInWindow(iArr);
        byte b2 = 1;
        float f4 = iArr[1];
        getLocationInWindow(iArr);
        float f5 = (f4 - iArr[1]) - rx1Var.wa;
        for (int i = 0; i < pt1Var.getChildCount(); i++) {
            View childAt = pt1Var.getChildAt(i);
            if (childAt instanceof wf2) {
                wf2 wf2Var = (wf2) childAt;
                vh7 messageObject = wf2Var.getMessageObject();
                if (messageObject.i1() == this.e.i1()) {
                    boolean a4 = messageObject.a4();
                    zh2 zh2Var = this.b;
                    if (zh2Var != null) {
                        zh2Var.setMirrorX(a4);
                        zh2 zh2Var2 = this.b;
                        int M = an.M(4.0f);
                        boolean z4 = qo6.a0;
                        byte b3 = this.h;
                        int i2 = M + ((z4 || a4) ? (byte) 0 : b3);
                        float f6 = this.f;
                        int M2 = an.M(f6);
                        int M3 = an.M(4.0f);
                        if (!qo6.a0 && !a4) {
                            b3 = 0;
                        }
                        zh2Var2.setPadding(i2, M2, M3 + b3, an.M(f6));
                    }
                    int height2 = getHeight() != 0 ? getHeight() : pt1Var.getHeight();
                    if (wf2Var.getCurrentMessagesGroup() != null) {
                        ph7 ph7Var = wf2Var.getCurrentMessagesGroup().m;
                        height = ph7Var.d - ph7Var.b;
                    } else {
                        height = wf2Var.getHeight();
                    }
                    float y = (wf2Var.getY() + f5) - an.M(74.0f);
                    float M4 = an.M(14.0f);
                    float M5 = height2 - an.M(218.0f);
                    yt1 yt1Var = rx1Var.q2;
                    if (yt1Var != null && yt1Var.getVisibility() == 0) {
                        M4 += yt1Var.getHeight();
                    }
                    float f7 = height;
                    if (y <= M4 - (f7 / 2.0f) || y >= M5) {
                        if (y < (M4 - f7) - an.M(92.0f) || y > M5) {
                            z2 = false;
                        } else {
                            this.s = an.M(56.0f) + height;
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
                    float interpolation = (d93.f.getInterpolation(this.n) * this.s) + y;
                    zh2 zh2Var3 = this.b;
                    if (zh2Var3 != null) {
                        if (z2 != zh2Var3.R) {
                            zh2Var3.setFlippedVertically(z2);
                            an.h3(new yh2(this, b));
                        }
                        if (z3 != this.b.isEnabled()) {
                            this.b.setEnabled(z3);
                            this.b.invalidate();
                            if (z3) {
                                this.b.setVisibility(0);
                                if (!this.y) {
                                    this.y = true;
                                    this.b.m(this.e, rx1Var.y8, true);
                                }
                            }
                        }
                        this.b.setTranslationY(x0h.a(interpolation, M4, M5));
                        this.b.setTranslationX(wf2Var.Y1(true));
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
                        int d = w50.d(32.0f, wf2Var.getBackgroundDrawableLeft(), 0);
                        int d2 = w50.d(32.0f, wf2Var.getWidth() - wf2Var.getBackgroundDrawableRight(), (int) wf2Var.Y1(true));
                        int M6 = an.M(40.0f) << 3;
                        if ((getWidth() - d2) - d < M6) {
                            if (a4) {
                                d = Math.min(d, getWidth() - M6);
                                d2 = 0;
                            } else {
                                d2 = Math.min(d2, getWidth() - M6);
                                d = 0;
                            }
                        }
                        int i3 = a4 ? 5 : 3;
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
        zh2 zh2Var4 = this.b;
        if (zh2Var4 == null || !zh2Var4.isEnabled()) {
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
    public void setSelectedMessages(List<vh7> list) {
        TLRPC.ChatFull chatFull;
        TLRPC.Message message;
        this.c = list;
        rx1 rx1Var = this.a;
        int i = rx1Var.k4;
        boolean z = true;
        if (i != 1 && i != 5 && i != 6 && !rx1Var.m8() && !rx1Var.B() && (((chatFull = rx1Var.y8) == null || !(chatFull.available_reactions instanceof g2c)) && !list.isEmpty())) {
            long j = 0;
            boolean z2 = false;
            for (vh7 vh7Var : list) {
                if ((vh7Var != null && (message = vh7Var.k) != null && message.rich_message != null) || (vh7Var != null && !vh7Var.A5() && ((vh7.d4(vh7Var.k) && vh7.r1(vh7Var.k).webpage == null) || (vh7Var.I0() != null && (vh7.W4(vh7Var.I0()) || vh7.E3(vh7Var.I0(), false)))))) {
                    if (!z2) {
                        j = vh7Var.g1();
                        z2 = true;
                    } else if (j == vh7Var.g1() && j != 0) {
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
