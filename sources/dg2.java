// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class dg2 extends FrameLayout {
    public final int[] E;
    public final zv1 a;
    public cg2 b;
    public List c;
    public boolean d;
    public fc7 e;
    public final byte f;
    public final byte h;
    public float n;
    public float r;
    public float s;
    public long w;
    public boolean x;
    public boolean y;

    public dg2(zv1 zv1Var, Context context) {
        super(context);
        this.c = Collections.EMPTY_LIST;
        this.f = (byte) 22;
        this.h = (byte) 24;
        this.E = new int[2];
        setVisibility(8);
        this.a = zv1Var;
        setClipToPadding(false);
        setClipChildren(false);
        zv1Var.B0.l(new y(this, (byte) 26));
    }

    public final void a(boolean z) {
        if (z) {
            setVisibility(0);
            post(new bg2(this, (byte) 1));
            return;
        }
        this.y = false;
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(150L);
        duration.addUpdateListener(new a02(this, (byte) 11));
        duration.addListener(new l91((Object) this, (byte) 25));
        duration.start();
    }

    public final fc7 b() {
        ac7 S6;
        TLRPC.TL_messageReactions tL_messageReactions;
        ArrayList<TLRPC.ReactionCount> arrayList;
        if (!this.d || this.c.isEmpty()) {
            return null;
        }
        int i = 0;
        fc7 fc7Var = (fc7) this.c.get(0);
        if (fc7Var.g1() != 0 && (S6 = this.a.S6(fc7Var.g1())) != null) {
            ArrayList arrayList2 = S6.d;
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                fc7 fc7Var2 = (fc7) obj;
                TLRPC.Message message = fc7Var2.k;
                if (message != null && (tL_messageReactions = message.reactions) != null && (arrayList = tL_messageReactions.results) != null && !arrayList.isEmpty()) {
                    return fc7Var2;
                }
            }
        }
        return fc7Var;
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
            bm.g3(new bg2(this, b));
        }
        zv1 zv1Var = this.a;
        yr1 yr1Var = zv1Var.B0;
        int[] iArr = this.E;
        yr1Var.getLocationInWindow(iArr);
        byte b2 = 1;
        float f4 = iArr[1];
        getLocationInWindow(iArr);
        float f5 = (f4 - iArr[1]) - zv1Var.ra;
        for (int i = 0; i < yr1Var.getChildCount(); i++) {
            View childAt = yr1Var.getChildAt(i);
            if (childAt instanceof yd2) {
                yd2 yd2Var = (yd2) childAt;
                fc7 messageObject = yd2Var.getMessageObject();
                if (messageObject.i1() == this.e.i1()) {
                    boolean Y3 = messageObject.Y3();
                    cg2 cg2Var = this.b;
                    if (cg2Var != null) {
                        cg2Var.setMirrorX(Y3);
                        cg2 cg2Var2 = this.b;
                        int M = bm.M(4.0f);
                        boolean z4 = wi6.a0;
                        byte b3 = this.h;
                        int i2 = M + ((z4 || Y3) ? (byte) 0 : b3);
                        float f6 = this.f;
                        int M2 = bm.M(f6);
                        int M3 = bm.M(4.0f);
                        if (!wi6.a0 && !Y3) {
                            b3 = 0;
                        }
                        cg2Var2.setPadding(i2, M2, M3 + b3, bm.M(f6));
                    }
                    int height2 = getHeight() != 0 ? getHeight() : yr1Var.getHeight();
                    if (yd2Var.getCurrentMessagesGroup() != null) {
                        zb7 zb7Var = yd2Var.getCurrentMessagesGroup().m;
                        height = zb7Var.d - zb7Var.b;
                    } else {
                        height = yd2Var.getHeight();
                    }
                    float y = (yd2Var.getY() + f5) - bm.M(74.0f);
                    float M4 = bm.M(14.0f);
                    float M5 = height2 - bm.M(218.0f);
                    js1 js1Var = zv1Var.n2;
                    if (js1Var != null && js1Var.getVisibility() == 0) {
                        M4 += js1Var.getHeight();
                    }
                    float f7 = height;
                    if (y <= M4 - (f7 / 2.0f) || y >= M5) {
                        if (y < (M4 - f7) - bm.M(92.0f) || y > M5) {
                            z2 = false;
                        } else {
                            this.s = bm.M(56.0f) + height;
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
                    float interpolation = (a73.f.getInterpolation(this.n) * this.s) + y;
                    cg2 cg2Var3 = this.b;
                    if (cg2Var3 != null) {
                        if (z2 != cg2Var3.O) {
                            cg2Var3.setFlippedVertically(z2);
                            bm.g3(new bg2(this, b));
                        }
                        if (z3 != this.b.isEnabled()) {
                            this.b.setEnabled(z3);
                            this.b.invalidate();
                            if (z3) {
                                this.b.setVisibility(0);
                                if (!this.y) {
                                    this.y = true;
                                    this.b.m(this.e, zv1Var.u8, true);
                                }
                            }
                        }
                        this.b.setTranslationY(t7f.a(interpolation, M4, M5));
                        this.b.setTranslationX(yd2Var.W1(true));
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
                        int d = o40.d(32.0f, yd2Var.getBackgroundDrawableLeft(), 0);
                        int d2 = o40.d(32.0f, yd2Var.getWidth() - yd2Var.getBackgroundDrawableRight(), (int) yd2Var.W1(true));
                        int M6 = bm.M(40.0f) << 3;
                        if ((getWidth() - d2) - d < M6) {
                            if (Y3) {
                                d = Math.min(d, getWidth() - M6);
                                d2 = 0;
                            } else {
                                d2 = Math.min(d2, getWidth() - M6);
                                d = 0;
                            }
                        }
                        int i3 = Y3 ? 5 : 3;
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
        cg2 cg2Var4 = this.b;
        if (cg2Var4 == null || !cg2Var4.isEnabled()) {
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
    public void setSelectedMessages(List<fc7> list) {
        TLRPC.ChatFull chatFull;
        TLRPC.Message message;
        this.c = list;
        zv1 zv1Var = this.a;
        int i = zv1Var.h4;
        boolean z = true;
        if (i != 1 && i != 5 && i != 6 && !zv1Var.a8() && !zv1Var.z() && (((chatFull = zv1Var.u8) == null || !(chatFull.available_reactions instanceof TLRPC.TL_chatReactionsNone)) && !list.isEmpty())) {
            long j = 0;
            boolean z2 = false;
            for (fc7 fc7Var : list) {
                if ((fc7Var != null && (message = fc7Var.k) != null && message.rich_message != null) || (fc7Var != null && !fc7Var.y5() && ((fc7.b4(fc7Var.k) && fc7.r1(fc7Var.k).webpage == null) || (fc7Var.I0() != null && (fc7.U4(fc7Var.I0()) || fc7.C3(fc7Var.I0(), false)))))) {
                    if (!z2) {
                        j = fc7Var.g1();
                        z2 = true;
                    } else if (j == fc7Var.g1() && j != 0) {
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
