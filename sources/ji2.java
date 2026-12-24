// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ji2 extends FrameLayout {
    public final int[] H;
    public final yx1 a;
    public ii2 b;
    public List c;
    public boolean d;
    public fi7 e;
    public final byte f;
    public final byte h;
    public float n;
    public float r;
    public float s;
    public long w;
    public boolean x;
    public boolean y;

    public ji2(yx1 yx1Var, Context context) {
        super(context);
        this.c = Collections.EMPTY_LIST;
        this.f = (byte) 22;
        this.h = (byte) 24;
        this.H = new int[2];
        setVisibility(8);
        this.a = yx1Var;
        setClipToPadding(false);
        setClipChildren(false);
        yx1Var.E0.l(new x(this, (byte) 27));
    }

    public final void a(boolean z) {
        if (z) {
            setVisibility(0);
            post(new hi2(this, (byte) 1));
            return;
        }
        this.y = false;
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(150L);
        duration.addUpdateListener(new cv1(this, (byte) 13));
        duration.addListener(new q01(this, (byte) 28));
        duration.start();
    }

    public final fi7 b() {
        ai7 a7;
        TLRPC.TL_messageReactions tL_messageReactions;
        ArrayList<TLRPC.ReactionCount> arrayList;
        if (!this.d || this.c.isEmpty()) {
            return null;
        }
        int i = 0;
        fi7 fi7Var = (fi7) this.c.get(0);
        if (fi7Var.g1() != 0 && (a7 = this.a.a7(fi7Var.g1())) != null) {
            ArrayList arrayList2 = a7.d;
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                fi7 fi7Var2 = (fi7) obj;
                TLRPC.Message message = fi7Var2.k;
                if (message != null && (tL_messageReactions = message.reactions) != null && (arrayList = tL_messageReactions.results) != null && !arrayList.isEmpty()) {
                    return fi7Var2;
                }
            }
        }
        return fi7Var;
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
            cn.g3(new hi2(this, b));
        }
        yx1 yx1Var = this.a;
        vt1 vt1Var = yx1Var.E0;
        int[] iArr = this.H;
        vt1Var.getLocationInWindow(iArr);
        byte b2 = 1;
        float f4 = iArr[1];
        getLocationInWindow(iArr);
        float f5 = (f4 - iArr[1]) - yx1Var.va;
        for (int i = 0; i < vt1Var.getChildCount(); i++) {
            View childAt = vt1Var.getChildAt(i);
            if (childAt instanceof eg2) {
                eg2 eg2Var = (eg2) childAt;
                fi7 messageObject = eg2Var.getMessageObject();
                if (messageObject.i1() == this.e.i1()) {
                    boolean a4 = messageObject.a4();
                    ii2 ii2Var = this.b;
                    if (ii2Var != null) {
                        ii2Var.setMirrorX(a4);
                        ii2 ii2Var2 = this.b;
                        int M = cn.M(4.0f);
                        boolean z4 = xo6.a0;
                        byte b3 = this.h;
                        int i2 = M + ((z4 || a4) ? (byte) 0 : b3);
                        float f6 = this.f;
                        int M2 = cn.M(f6);
                        int M3 = cn.M(4.0f);
                        if (!xo6.a0 && !a4) {
                            b3 = 0;
                        }
                        ii2Var2.setPadding(i2, M2, M3 + b3, cn.M(f6));
                    }
                    int height2 = getHeight() != 0 ? getHeight() : vt1Var.getHeight();
                    if (eg2Var.getCurrentMessagesGroup() != null) {
                        zh7 zh7Var = eg2Var.getCurrentMessagesGroup().m;
                        height = zh7Var.d - zh7Var.b;
                    } else {
                        height = eg2Var.getHeight();
                    }
                    float y = (eg2Var.getY() + f5) - cn.M(74.0f);
                    float M4 = cn.M(14.0f);
                    float M5 = height2 - cn.M(218.0f);
                    fu1 fu1Var = yx1Var.q2;
                    if (fu1Var != null && fu1Var.getVisibility() == 0) {
                        M4 += fu1Var.getHeight();
                    }
                    float f7 = height;
                    if (y <= M4 - (f7 / 2.0f) || y >= M5) {
                        if (y < (M4 - f7) - cn.M(92.0f) || y > M5) {
                            z2 = false;
                        } else {
                            this.s = cn.M(56.0f) + height;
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
                    float interpolation = (m93.f.getInterpolation(this.n) * this.s) + y;
                    ii2 ii2Var3 = this.b;
                    if (ii2Var3 != null) {
                        if (z2 != ii2Var3.R) {
                            ii2Var3.setFlippedVertically(z2);
                            cn.g3(new hi2(this, b));
                        }
                        if (z3 != this.b.isEnabled()) {
                            this.b.setEnabled(z3);
                            this.b.invalidate();
                            if (z3) {
                                this.b.setVisibility(0);
                                if (!this.y) {
                                    this.y = true;
                                    this.b.m(this.e, yx1Var.x8, true);
                                }
                            }
                        }
                        this.b.setTranslationY(qhf.a(interpolation, M4, M5));
                        this.b.setTranslationX(eg2Var.X1(true));
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
                        int d = y50.d(32.0f, eg2Var.getBackgroundDrawableLeft(), 0);
                        int d2 = y50.d(32.0f, eg2Var.getWidth() - eg2Var.getBackgroundDrawableRight(), (int) eg2Var.X1(true));
                        int M6 = cn.M(40.0f) << 3;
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
        ii2 ii2Var4 = this.b;
        if (ii2Var4 == null || !ii2Var4.isEnabled()) {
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
    public void setSelectedMessages(List<fi7> list) {
        TLRPC.ChatFull chatFull;
        TLRPC.Message message;
        this.c = list;
        yx1 yx1Var = this.a;
        int i = yx1Var.k4;
        boolean z = true;
        if (i != 1 && i != 5 && i != 6 && !yx1Var.i8() && !yx1Var.B() && (((chatFull = yx1Var.x8) == null || !(chatFull.available_reactions instanceof TLRPC.TL_chatReactionsNone)) && !list.isEmpty())) {
            long j = 0;
            boolean z2 = false;
            for (fi7 fi7Var : list) {
                if ((fi7Var != null && (message = fi7Var.k) != null && message.rich_message != null) || (fi7Var != null && !fi7Var.A5() && ((fi7.d4(fi7Var.k) && fi7.r1(fi7Var.k).webpage == null) || (fi7Var.I0() != null && (fi7.W4(fi7Var.I0()) || fi7.E3(fi7Var.I0(), false)))))) {
                    if (!z2) {
                        j = fi7Var.g1();
                        z2 = true;
                    } else if (j == fi7Var.g1() && j != 0) {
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
