// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class dg2 extends FrameLayout {
    public final int[] E;
    public final gw1 a;
    public cg2 b;
    public List c;
    public boolean d;
    public db7 e;
    public final byte f;
    public final byte h;
    public float n;
    public float r;
    public float s;
    public long w;
    public boolean x;
    public boolean y;

    public dg2(gw1 gw1Var, Context context) {
        super(context);
        this.c = Collections.EMPTY_LIST;
        this.f = (byte) 22;
        this.h = (byte) 24;
        this.E = new int[2];
        setVisibility(8);
        this.a = gw1Var;
        setClipToPadding(false);
        setClipChildren(false);
        gw1Var.A0.k(new y(this, (byte) 26));
    }

    public final void a(boolean z) {
        if (z) {
            setVisibility(0);
            post(new bg2(this, (byte) 1));
            return;
        }
        this.y = false;
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(150L);
        duration.addUpdateListener(new h02(this, (byte) 11));
        duration.addListener(new o91((Object) this, (byte) 25));
        duration.start();
    }

    public final db7 b() {
        ya7 S6;
        TLRPC.TL_messageReactions tL_messageReactions;
        ArrayList<TLRPC.ReactionCount> arrayList;
        if (!this.d || this.c.isEmpty()) {
            return null;
        }
        int i = 0;
        db7 db7Var = (db7) this.c.get(0);
        if (db7Var.d1() != 0 && (S6 = this.a.S6(db7Var.d1())) != null) {
            ArrayList arrayList2 = S6.d;
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                db7 db7Var2 = (db7) obj;
                TLRPC.Message message = db7Var2.k;
                if (message != null && (tL_messageReactions = message.reactions) != null && (arrayList = tL_messageReactions.results) != null && !arrayList.isEmpty()) {
                    return db7Var2;
                }
            }
        }
        return db7Var;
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
            bm.f3(new bg2(this, b));
        }
        gw1 gw1Var = this.a;
        es1 es1Var = gw1Var.A0;
        int[] iArr = this.E;
        es1Var.getLocationInWindow(iArr);
        byte b2 = 1;
        float f4 = iArr[1];
        getLocationInWindow(iArr);
        float f5 = (f4 - iArr[1]) - gw1Var.pa;
        for (int i = 0; i < es1Var.getChildCount(); i++) {
            View childAt = es1Var.getChildAt(i);
            if (childAt instanceof yd2) {
                yd2 yd2Var = (yd2) childAt;
                db7 messageObject = yd2Var.getMessageObject();
                if (messageObject.f1() == this.e.f1()) {
                    boolean Q3 = messageObject.Q3();
                    cg2 cg2Var = this.b;
                    if (cg2Var != null) {
                        cg2Var.setMirrorX(Q3);
                        cg2 cg2Var2 = this.b;
                        int M = bm.M(4.0f);
                        boolean z4 = ki6.a0;
                        byte b3 = this.h;
                        int i2 = M + ((z4 || Q3) ? (byte) 0 : b3);
                        float f6 = this.f;
                        int M2 = bm.M(f6);
                        int M3 = bm.M(4.0f);
                        if (!ki6.a0 && !Q3) {
                            b3 = 0;
                        }
                        cg2Var2.setPadding(i2, M2, M3 + b3, bm.M(f6));
                    }
                    int height2 = getHeight() != 0 ? getHeight() : es1Var.getHeight();
                    if (yd2Var.getCurrentMessagesGroup() != null) {
                        xa7 xa7Var = yd2Var.getCurrentMessagesGroup().m;
                        height = xa7Var.d - xa7Var.b;
                    } else {
                        height = yd2Var.getHeight();
                    }
                    float y = (yd2Var.getY() + f5) - bm.M(74.0f);
                    float M4 = bm.M(14.0f);
                    float M5 = height2 - bm.M(218.0f);
                    qs1 qs1Var = gw1Var.m2;
                    if (qs1Var != null && qs1Var.getVisibility() == 0) {
                        M4 += qs1Var.getHeight();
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
                    float interpolation = (f73.f.getInterpolation(this.n) * this.s) + y;
                    cg2 cg2Var3 = this.b;
                    if (cg2Var3 != null) {
                        if (z2 != cg2Var3.O) {
                            cg2Var3.setFlippedVertically(z2);
                            bm.f3(new bg2(this, b));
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
                        this.b.setTranslationY(q4f.a(interpolation, M4, M5));
                        this.b.setTranslationX(yd2Var.T1(true));
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
                        int d = o40.d(32.0f, yd2Var.getBackgroundDrawableLeft(), 0);
                        int d2 = o40.d(32.0f, yd2Var.getWidth() - yd2Var.getBackgroundDrawableRight(), (int) yd2Var.T1(true));
                        int M6 = bm.M(40.0f) << 3;
                        if ((getWidth() - d2) - d < M6) {
                            if (Q3) {
                                d = Math.min(d, getWidth() - M6);
                                d2 = 0;
                            } else {
                                d2 = Math.min(d2, getWidth() - M6);
                                d = 0;
                            }
                        }
                        int i3 = Q3 ? 5 : 3;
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
    public void setSelectedMessages(List<db7> list) {
        TLRPC.ChatFull chatFull;
        TLRPC.Message message;
        this.c = list;
        gw1 gw1Var = this.a;
        int i = gw1Var.g4;
        boolean z = true;
        if (i != 1 && i != 5 && i != 6 && !gw1Var.Y7() && !gw1Var.z() && (((chatFull = gw1Var.s8) == null || !(chatFull.available_reactions instanceof TLRPC.TL_chatReactionsNone)) && !list.isEmpty())) {
            long j = 0;
            boolean z2 = false;
            for (db7 db7Var : list) {
                if ((db7Var != null && (message = db7Var.k) != null && message.rich_message != null) || (db7Var != null && !db7Var.q5() && ((db7.T3(db7Var.k) && db7.o1(db7Var.k).webpage == null) || (db7Var.F0() != null && (db7.M4(db7Var.F0()) || db7.u3(db7Var.F0(), false)))))) {
                    if (!z2) {
                        j = db7Var.d1();
                        z2 = true;
                    } else if (j == db7Var.d1() && j != 0) {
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
