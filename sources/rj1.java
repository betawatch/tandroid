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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class rj1 extends FrameLayout {
    public int H;
    public final pj1 I;
    public final oo9 J;
    public boolean K;
    public final LinearLayout L;
    public final TLRPC.Chat M;
    public String N;
    public String O;
    public byte P;
    public byte Q;
    public int R;
    public int S;
    public final long a;
    public final int b;
    public final elb c;
    public opc d;
    public final krd e;
    public ScrollSlidingTextTabStrip f;
    public final ArrayList h;
    public final ArrayList n;
    public boolean r;
    public int s;
    public boolean w;
    public int x;
    public final ArrayList y;

    public rj1(elb elbVar, long j, krd krdVar) {
        super(elbVar.getParentActivity());
        int i = mfe.w0;
        this.b = i;
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.y = new ArrayList();
        this.H = 0;
        pj1 pj1Var = new pj1(this);
        this.I = pj1Var;
        this.N = "";
        this.O = "";
        this.P = (byte) 5;
        this.Q = (byte) 5;
        this.c = elbVar;
        Activity parentActivity = elbVar.getParentActivity();
        this.e = krdVar;
        this.a = j;
        this.M = kq7.w1(i).O0(Long.valueOf(-j));
        oo9 oo9Var = new oo9(parentActivity, null);
        this.J = oo9Var;
        oo9Var.setSections(true);
        oo9Var.setCaptureSectionsDecoratorAllowed(true);
        oo9Var.setLayoutManager(new xh6());
        lh3 lh3Var = new lh3();
        lh3Var.m = false;
        lh3Var.C = false;
        oo9Var.setItemAnimator(lh3Var);
        oo9Var.setClipToPadding(false);
        oo9Var.setOnItemClickListener(new nj1(this, parentActivity, j, krdVar, elbVar));
        addView(oo9Var);
        kq7.w1(i).I0().a(j, new yi2(this, (byte) 13));
        oo9Var.setAdapter(pj1Var);
        d(false);
        Context context = getContext();
        LinearLayout linearLayout = new LinearLayout(context);
        this.L = linearLayout;
        linearLayout.setOrientation(1);
        tj9 tj9Var = new tj9(context);
        tj9Var.setAutoRepeat(true);
        tj9Var.f(R.raw.statistic_preload, e38.E1, e38.E1, null);
        tj9Var.d();
        TextView k = de9.k(context, 1, 20.0f);
        k.setTypeface(an.o());
        int i2 = ord.xj;
        qsd.X(k, i2, null);
        k.setTag(Integer.valueOf(i2));
        k.setText(qo6.M0(2131748416, null));
        k.setGravity(1);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 15.0f);
        int i3 = ord.yj;
        qsd.X(textView, i3, null);
        textView.setTag(Integer.valueOf(i3));
        textView.setText(qo6.M0(2131748415, null));
        textView.setGravity(1);
        this.L.addView(tj9Var, tzg.t(e38.E1, e38.E1, 1, 0, 0, 0, 20));
        this.L.addView(k, tzg.t(-2, -2, 1, 0, 0, 0, 10));
        this.L.addView(textView, tzg.r(-2, -2, 1));
        addView(this.L, tzg.d(240, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        this.L.setAlpha(0.0f);
        this.L.animate().alpha(1.0f).setDuration(200L).setStartDelay(500L).start();
        sgb.v(i, false).s();
    }

    public final void a(CountDownLatch countDownLatch, oj1 oj1Var) {
        ihd ihdVar = new ihd();
        ihdVar.limit = this.Q;
        ihdVar.offset = this.N;
        int i = this.b;
        ihdVar.peer = kq7.w1(i).n1(this.a);
        ConnectionsManager.getInstance(i).sendRequest(ihdVar, new aq0((Object) this, (Object) countDownLatch, (Object) oj1Var, (byte) 13), 2);
    }

    public final void b(CountDownLatch countDownLatch, oj1 oj1Var) {
        ihd ihdVar = new ihd();
        ihdVar.limit = this.P;
        ihdVar.gifts = true;
        ihdVar.offset = this.O;
        int i = this.b;
        ihdVar.peer = kq7.w1(i).n1(this.a);
        ConnectionsManager.getInstance(i).sendRequest(ihdVar, new aq0((Object) this, (Object) countDownLatch, (Object) oj1Var, (byte) 12), 2);
    }

    public final void c(Boolean bool) {
        if (this.K) {
            return;
        }
        byte b = 1;
        this.K = true;
        if (bool == null) {
            Utilities.e.b(new oj1(this, (byte) 0));
        } else if (bool.booleanValue()) {
            b(null, new oj1(this, b));
        } else {
            a(null, new oj1(this, (byte) 2));
        }
    }

    public final void d(boolean z) {
        ArrayList arrayList = new ArrayList(this.y);
        this.y.clear();
        if (this.d != null) {
            this.y.add(new qj1(4, false));
            this.y.add(new qj1(1, qo6.M0(2131744348, null)));
            this.y.add(new qj1(0, false));
            this.y.add(new qj1(2, false));
            if (this.d.prepaid_giveaways.size() > 0) {
                this.y.add(new qj1(12, qo6.M0(2131753279, null)));
                int i = 0;
                while (i < this.d.prepaid_giveaways.size()) {
                    TL_stories.PrepaidGiveaway prepaidGiveaway = this.d.prepaid_giveaways.get(i);
                    ArrayList arrayList2 = this.y;
                    boolean z2 = i == this.d.prepaid_giveaways.size() - 1;
                    qj1 qj1Var = new qj1(11, true);
                    qj1Var.e = prepaidGiveaway;
                    qj1Var.f = z2;
                    arrayList2.add(qj1Var);
                    i++;
                }
                this.y.add(new qj1(6, qo6.M0(2131753241, null)));
            }
            this.y.add(new qj1(13, qo6.M0(2131753561, null)));
            if (this.H == 0) {
                if (this.h.isEmpty()) {
                    this.y.add(new qj1(8, false));
                    this.y.add(new qj1(2, false));
                } else {
                    int i2 = 0;
                    while (i2 < this.h.size()) {
                        this.y.add(new qj1((TL_stories.Boost) this.h.get(i2), i2 == this.h.size() - 1 && !this.r, this.H));
                        i2++;
                    }
                    boolean z3 = this.r;
                    ArrayList arrayList3 = this.y;
                    if (z3) {
                        arrayList3.add(new qj1(9, true));
                    } else {
                        arrayList3.add(new qj1(7, false));
                    }
                    this.y.add(new qj1(6, qo6.M0(yg2.V(this.M) ? 2131753560 : 2131753559, null)));
                }
            } else if (this.n.isEmpty()) {
                this.y.add(new qj1(8, false));
                this.y.add(new qj1(2, false));
            } else {
                int i3 = 0;
                while (i3 < this.n.size()) {
                    this.y.add(new qj1((TL_stories.Boost) this.n.get(i3), i3 == this.n.size() - 1 && !this.w, this.H));
                    i3++;
                }
                boolean z4 = this.w;
                ArrayList arrayList4 = this.y;
                if (z4) {
                    arrayList4.add(new qj1(9, true));
                } else {
                    arrayList4.add(new qj1(7, false));
                }
                this.y.add(new qj1(6, qo6.M0(yg2.V(this.M) ? 2131753560 : 2131753559, null)));
            }
            this.y.add(new qj1(1, qo6.M0(2131748553, null)));
            this.y.add(new qj1(3, this.d.boost_url));
            if (kq7.w1(this.b).r4.f2.f && yg2.N(this.M)) {
                this.y.add(new qj1(6, qo6.M0(yg2.V(this.M) ? 2131753224 : 2131753223, null)));
                this.y.add(new qj1(10, true));
                this.y.add(new qj1(6, qo6.M0(yg2.V(this.M) ? 2131753458 : 2131753457, null)));
            }
        }
        pj1 pj1Var = this.I;
        if (z) {
            pj1Var.E(arrayList, this.y);
        } else {
            pj1Var.f();
        }
    }
}
