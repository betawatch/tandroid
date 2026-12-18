// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class gh2 extends FrameLayout {
    public final int[] H;
    public final zw1 a;
    public fh2 b;
    public List c;
    public boolean d;
    public ug7 e;
    public final byte f;
    public final byte h;
    public float n;
    public float r;
    public float s;
    public long w;
    public boolean x;
    public boolean y;

    public gh2(zw1 zw1Var, Context context) {
        super(context);
        this.c = Collections.EMPTY_LIST;
        this.f = (byte) 22;
        this.h = (byte) 24;
        this.H = new int[2];
        setVisibility(8);
        this.a = zw1Var;
        setClipToPadding(false);
        setClipChildren(false);
        zw1Var.D0.l(new x(this, (byte) 26));
    }

    public final void a(boolean z) {
        if (z) {
            setVisibility(0);
            post(new eh2(this, (byte) 1));
            return;
        }
        this.y = false;
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(150L);
        duration.addUpdateListener(new h12(this, (byte) 12));
        duration.addListener(new fa1((Object) this, (byte) 26));
        duration.start();
    }

    public final ug7 b() {
        pg7 Z6;
        TLRPC.TL_messageReactions tL_messageReactions;
        ArrayList<TLRPC.ReactionCount> arrayList;
        if (!this.d || this.c.isEmpty()) {
            return null;
        }
        int i = 0;
        ug7 ug7Var = (ug7) this.c.get(0);
        if (ug7Var.d1() != 0 && (Z6 = this.a.Z6(ug7Var.d1())) != null) {
            ArrayList arrayList2 = Z6.d;
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                ug7 ug7Var2 = (ug7) obj;
                TLRPC.Message message = ug7Var2.k;
                if (message != null && (tL_messageReactions = message.reactions) != null && (arrayList = tL_messageReactions.results) != null && !arrayList.isEmpty()) {
                    return ug7Var2;
                }
            }
        }
        return ug7Var;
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
            cm.f3(new eh2(this, b));
        }
        zw1 zw1Var = this.a;
        xs1 xs1Var = zw1Var.D0;
        int[] iArr = this.H;
        xs1Var.getLocationInWindow(iArr);
        byte b2 = 1;
        float f4 = iArr[1];
        getLocationInWindow(iArr);
        float f5 = (f4 - iArr[1]) - zw1Var.ta;
        for (int i = 0; i < xs1Var.getChildCount(); i++) {
            View childAt = xs1Var.getChildAt(i);
            if (childAt instanceof bf2) {
                bf2 bf2Var = (bf2) childAt;
                ug7 messageObject = bf2Var.getMessageObject();
                if (messageObject.f1() == this.e.f1()) {
                    boolean T3 = messageObject.T3();
                    fh2 fh2Var = this.b;
                    if (fh2Var != null) {
                        fh2Var.setMirrorX(T3);
                        fh2 fh2Var2 = this.b;
                        int M = cm.M(4.0f);
                        boolean z4 = on6.a0;
                        byte b3 = this.h;
                        int i2 = M + ((z4 || T3) ? (byte) 0 : b3);
                        float f6 = this.f;
                        int M2 = cm.M(f6);
                        int M3 = cm.M(4.0f);
                        if (!on6.a0 && !T3) {
                            b3 = 0;
                        }
                        fh2Var2.setPadding(i2, M2, M3 + b3, cm.M(f6));
                    }
                    int height2 = getHeight() != 0 ? getHeight() : xs1Var.getHeight();
                    if (bf2Var.getCurrentMessagesGroup() != null) {
                        og7 og7Var = bf2Var.getCurrentMessagesGroup().m;
                        height = og7Var.d - og7Var.b;
                    } else {
                        height = bf2Var.getHeight();
                    }
                    float y = (bf2Var.getY() + f5) - cm.M(74.0f);
                    float M4 = cm.M(14.0f);
                    float M5 = height2 - cm.M(218.0f);
                    it1 it1Var = zw1Var.p2;
                    if (it1Var != null && it1Var.getVisibility() == 0) {
                        M4 += it1Var.getHeight();
                    }
                    float f7 = height;
                    if (y <= M4 - (f7 / 2.0f) || y >= M5) {
                        if (y < (M4 - f7) - cm.M(92.0f) || y > M5) {
                            z2 = false;
                        } else {
                            this.s = cm.M(56.0f) + height;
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
                    float interpolation = (i83.f.getInterpolation(this.n) * this.s) + y;
                    fh2 fh2Var3 = this.b;
                    if (fh2Var3 != null) {
                        if (z2 != fh2Var3.R) {
                            fh2Var3.setFlippedVertically(z2);
                            cm.f3(new eh2(this, b));
                        }
                        if (z3 != this.b.isEnabled()) {
                            this.b.setEnabled(z3);
                            this.b.invalidate();
                            if (z3) {
                                this.b.setVisibility(0);
                                if (!this.y) {
                                    this.y = true;
                                    this.b.m(this.e, zw1Var.v8, true);
                                }
                            }
                        }
                        this.b.setTranslationY(dff.a(interpolation, M4, M5));
                        this.b.setTranslationX(bf2Var.U1(true));
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
                        int d = y40.d(32.0f, bf2Var.getBackgroundDrawableLeft(), 0);
                        int d2 = y40.d(32.0f, bf2Var.getWidth() - bf2Var.getBackgroundDrawableRight(), (int) bf2Var.U1(true));
                        int M6 = cm.M(40.0f) << 3;
                        if ((getWidth() - d2) - d < M6) {
                            if (T3) {
                                d = Math.min(d, getWidth() - M6);
                                d2 = 0;
                            } else {
                                d2 = Math.min(d2, getWidth() - M6);
                                d = 0;
                            }
                        }
                        int i3 = T3 ? 5 : 3;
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
        fh2 fh2Var4 = this.b;
        if (fh2Var4 == null || !fh2Var4.isEnabled()) {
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
    public void setSelectedMessages(List<ug7> list) {
        TLRPC.ChatFull chatFull;
        TLRPC.Message message;
        this.c = list;
        zw1 zw1Var = this.a;
        int i = zw1Var.j4;
        boolean z = true;
        if (i != 1 && i != 5 && i != 6 && !zw1Var.f8() && !zw1Var.B() && (((chatFull = zw1Var.v8) == null || !(chatFull.available_reactions instanceof TLRPC.TL_chatReactionsNone)) && !list.isEmpty())) {
            long j = 0;
            boolean z2 = false;
            for (ug7 ug7Var : list) {
                if ((ug7Var != null && (message = ug7Var.k) != null && message.rich_message != null) || (ug7Var != null && !ug7Var.t5() && ((ug7.W3(ug7Var.k) && ug7.o1(ug7Var.k).webpage == null) || (ug7Var.F0() != null && (ug7.P4(ug7Var.F0()) || ug7.x3(ug7Var.F0(), false)))))) {
                    if (!z2) {
                        j = ug7Var.d1();
                        z2 = true;
                    } else if (j == ug7Var.d1() && j != 0) {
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
