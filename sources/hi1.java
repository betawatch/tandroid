// default package

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class hi1 extends FrameLayout {
    public int H;
    public final fi1 I;
    public final ch9 J;
    public boolean K;
    public final LinearLayout L;
    public final bxb M;
    public String N;
    public String O;
    public byte P;
    public byte Q;
    public int R;
    public int S;
    public final long a;
    public final int b;
    public final sbb c;
    public ujd d;
    public final ule e;
    public ScrollSlidingTextTabStrip f;
    public final ArrayList h;
    public final ArrayList n;
    public boolean r;
    public int s;
    public boolean w;
    public int x;
    public final ArrayList y;

    public hi1(sbb sbbVar, long j, ule uleVar) {
        super(sbbVar.getParentActivity());
        int i = t9f.w0;
        this.b = i;
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.y = new ArrayList();
        this.H = 0;
        fi1 fi1Var = new fi1(this);
        this.I = fi1Var;
        this.N = "";
        this.O = "";
        this.P = (byte) 5;
        this.Q = (byte) 5;
        this.c = sbbVar;
        Activity parentActivity = sbbVar.getParentActivity();
        this.e = uleVar;
        this.a = j;
        this.M = mk7.w1(i).O0(Long.valueOf(-j));
        ch9 ch9Var = new ch9(parentActivity, null);
        this.J = ch9Var;
        ch9Var.setSections(true);
        ch9Var.setCaptureSectionsDecoratorAllowed(true);
        ch9Var.setLayoutManager(new xb6());
        re3 re3Var = new re3();
        re3Var.m = false;
        re3Var.C = false;
        ch9Var.setItemAnimator(re3Var);
        ch9Var.setClipToPadding(false);
        ch9Var.setOnItemClickListener(new di1(this, parentActivity, j, uleVar, sbbVar));
        addView(ch9Var);
        mk7.w1(i).I0().a(j, new ng2(this, (byte) 13));
        ch9Var.setAdapter(fi1Var);
        d(false);
        Context context = getContext();
        LinearLayout linearLayout = new LinearLayout(context);
        this.L = linearLayout;
        linearLayout.setOrientation(1);
        lc9 lc9Var = new lc9(context);
        lc9Var.setAutoRepeat(true);
        lc9Var.f(R.raw.statistic_preload, ex7.E1, ex7.E1, null);
        lc9Var.d();
        TextView k = y69.k(context, 1, 20.0f);
        k.setTypeface(nm.o());
        int i2 = yle.xj;
        ane.X(k, i2, null);
        k.setTag(Integer.valueOf(i2));
        k.setText(fj6.M0(2131748413, null));
        k.setGravity(1);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 15.0f);
        int i3 = yle.yj;
        ane.X(textView, i3, null);
        textView.setTag(Integer.valueOf(i3));
        textView.setText(fj6.M0(2131748412, null));
        textView.setGravity(1);
        this.L.addView(lc9Var, euh.t(ex7.E1, ex7.E1, 1, 0, 0, 0, 20));
        this.L.addView(k, euh.t(-2, -2, 1, 0, 0, 0, 10));
        this.L.addView(textView, euh.r(-2, -2, 1));
        addView(this.L, euh.d(240, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        this.L.setAlpha(0.0f);
        this.L.animate().alpha(1.0f).setDuration(200L).setStartDelay(500L).start();
        h7b.v(i, false).s();
    }

    public final void a(CountDownLatch countDownLatch, ei1 ei1Var) {
        dce dceVar = new dce();
        dceVar.limit = this.Q;
        dceVar.offset = this.N;
        int i = this.b;
        dceVar.peer = mk7.w1(i).n1(this.a);
        ConnectionsManager.getInstance(i).sendRequest(dceVar, new dp0((Object) this, (Object) countDownLatch, (Object) ei1Var, (byte) 13), 2);
    }

    public final void b(CountDownLatch countDownLatch, ei1 ei1Var) {
        dce dceVar = new dce();
        dceVar.limit = this.P;
        dceVar.gifts = true;
        dceVar.offset = this.O;
        int i = this.b;
        dceVar.peer = mk7.w1(i).n1(this.a);
        ConnectionsManager.getInstance(i).sendRequest(dceVar, new dp0((Object) this, (Object) countDownLatch, (Object) ei1Var, (byte) 12), 2);
    }

    public final void c(Boolean bool) {
        if (this.K) {
            return;
        }
        byte b = 1;
        this.K = true;
        if (bool == null) {
            Utilities.e.b(new ei1(this, (byte) 0));
        } else if (bool.booleanValue()) {
            b(null, new ei1(this, b));
        } else {
            a(null, new ei1(this, (byte) 2));
        }
    }

    public final void d(boolean z) {
        ArrayList arrayList = new ArrayList(this.y);
        this.y.clear();
        if (this.d != null) {
            this.y.add(new gi1(4, false));
            this.y.add(new gi1(1, fj6.M0(2131744315, null)));
            this.y.add(new gi1(0, false));
            this.y.add(new gi1(2, false));
            if (this.d.prepaid_giveaways.size() > 0) {
                this.y.add(new gi1(12, fj6.M0(2131753279, null)));
                int i = 0;
                while (i < this.d.prepaid_giveaways.size()) {
                    ymc ymcVar = this.d.prepaid_giveaways.get(i);
                    ArrayList arrayList2 = this.y;
                    boolean z2 = i == this.d.prepaid_giveaways.size() - 1;
                    gi1 gi1Var = new gi1(11, true);
                    gi1Var.e = ymcVar;
                    gi1Var.f = z2;
                    arrayList2.add(gi1Var);
                    i++;
                }
                this.y.add(new gi1(6, fj6.M0(2131753241, null)));
            }
            this.y.add(new gi1(13, fj6.M0(2131753561, null)));
            if (this.H == 0) {
                if (this.h.isEmpty()) {
                    this.y.add(new gi1(8, false));
                    this.y.add(new gi1(2, false));
                } else {
                    int i2 = 0;
                    while (i2 < this.h.size()) {
                        this.y.add(new gi1((TL_stories.Boost) this.h.get(i2), i2 == this.h.size() - 1 && !this.r, this.H));
                        i2++;
                    }
                    boolean z3 = this.r;
                    ArrayList arrayList3 = this.y;
                    if (z3) {
                        arrayList3.add(new gi1(9, true));
                    } else {
                        arrayList3.add(new gi1(7, false));
                    }
                    this.y.add(new gi1(6, fj6.M0(qe2.V(this.M) ? 2131753560 : 2131753559, null)));
                }
            } else if (this.n.isEmpty()) {
                this.y.add(new gi1(8, false));
                this.y.add(new gi1(2, false));
            } else {
                int i3 = 0;
                while (i3 < this.n.size()) {
                    this.y.add(new gi1((TL_stories.Boost) this.n.get(i3), i3 == this.n.size() - 1 && !this.w, this.H));
                    i3++;
                }
                boolean z4 = this.w;
                ArrayList arrayList4 = this.y;
                if (z4) {
                    arrayList4.add(new gi1(9, true));
                } else {
                    arrayList4.add(new gi1(7, false));
                }
                this.y.add(new gi1(6, fj6.M0(qe2.V(this.M) ? 2131753560 : 2131753559, null)));
            }
            this.y.add(new gi1(1, fj6.M0(2131748550, null)));
            this.y.add(new gi1(3, this.d.boost_url));
            if (mk7.w1(this.b).r4.g2.f && qe2.N(this.M)) {
                this.y.add(new gi1(6, fj6.M0(qe2.V(this.M) ? 2131753224 : 2131753223, null)));
                this.y.add(new gi1(10, true));
                this.y.add(new gi1(6, fj6.M0(qe2.V(this.M) ? 2131753458 : 2131753457, null)));
            }
        }
        fi1 fi1Var = this.I;
        if (z) {
            fi1Var.E(arrayList, this.y);
        } else {
            fi1Var.f();
        }
    }
}
