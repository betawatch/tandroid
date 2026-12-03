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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class uh1 extends FrameLayout {
    public int E;
    public final sh1 F;
    public final lc9 G;
    public boolean H;
    public final LinearLayout I;
    public final TLRPC.Chat J;
    public String K;
    public String L;
    public byte M;
    public byte N;
    public int O;
    public int P;
    public final long a;
    public final int b;
    public final o7b c;
    public TL_stories.TL_premium_boostsStatus d;
    public final rtb e;
    public ScrollSlidingTextTabStrip f;
    public final ArrayList h;
    public final ArrayList n;
    public boolean r;
    public int s;
    public boolean w;
    public int x;
    public final ArrayList y;

    public uh1(o7b o7bVar, long j, rtb rtbVar) {
        super(o7bVar.getParentActivity());
        int i = xgc.t0;
        this.b = i;
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.y = new ArrayList();
        this.E = 0;
        sh1 sh1Var = new sh1(this);
        this.F = sh1Var;
        this.K = "";
        this.L = "";
        this.M = (byte) 5;
        this.N = (byte) 5;
        this.c = o7bVar;
        Activity parentActivity = o7bVar.getParentActivity();
        this.e = rtbVar;
        this.a = j;
        this.J = yg7.s1(i).M0(Long.valueOf(-j));
        lc9 lc9Var = new lc9(parentActivity, null);
        this.G = lc9Var;
        lc9Var.setSections(true);
        lc9Var.setCaptureSectionsDecoratorAllowed(true);
        lc9Var.setLayoutManager(new u86());
        yd3 yd3Var = new yd3();
        yd3Var.m = false;
        yd3Var.C = false;
        lc9Var.setItemAnimator(yd3Var);
        lc9Var.setClipToPadding(false);
        lc9Var.setOnItemClickListener(new qh1(this, parentActivity, j, rtbVar, o7bVar));
        addView(lc9Var);
        yg7.s1(i).G0().a(j, new jg2(this, (byte) 14));
        lc9Var.setAdapter(sh1Var);
        d(false);
        Context context = getContext();
        LinearLayout linearLayout = new LinearLayout(context);
        this.I = linearLayout;
        linearLayout.setOrientation(1);
        n79 n79Var = new n79(context);
        n79Var.setAutoRepeat(true);
        n79Var.f(R.raw.statistic_preload, ds7.E1, ds7.E1, null);
        n79Var.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(ol.o());
        int i2 = wtb.Fj;
        uub.X(textView, i2, null);
        textView.setTag(Integer.valueOf(i2));
        textView.setText(of6.M0(2131748520, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i3 = wtb.Gj;
        uub.X(textView2, i3, null);
        textView2.setTag(Integer.valueOf(i3));
        textView2.setText(of6.M0(2131748519, null));
        textView2.setGravity(1);
        this.I.addView(n79Var, sye.t(ds7.E1, ds7.E1, 1, 0, 0, 0, 20));
        this.I.addView(textView, sye.t(-2, -2, 1, 0, 0, 0, 10));
        this.I.addView(textView2, sye.r(-2, -2, 1));
        addView(this.I, sye.d(ds7.O3, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        this.I.setAlpha(0.0f);
        this.I.animate().alpha(1.0f).setDuration(200L).setStartDelay(500L).start();
        b3b.v(i, false).s();
    }

    public final void a(CountDownLatch countDownLatch, rh1 rh1Var) {
        TL_stories.TL_premium_getBoostsList tL_premium_getBoostsList = new TL_stories.TL_premium_getBoostsList();
        tL_premium_getBoostsList.limit = this.N;
        tL_premium_getBoostsList.offset = this.K;
        int i = this.b;
        tL_premium_getBoostsList.peer = yg7.s1(i).j1(this.a);
        ConnectionsManager.getInstance(i).sendRequest(tL_premium_getBoostsList, new co0((Object) this, (Object) countDownLatch, (Object) rh1Var, (byte) 13), 2);
    }

    public final void b(CountDownLatch countDownLatch, rh1 rh1Var) {
        TL_stories.TL_premium_getBoostsList tL_premium_getBoostsList = new TL_stories.TL_premium_getBoostsList();
        tL_premium_getBoostsList.limit = this.M;
        tL_premium_getBoostsList.gifts = true;
        tL_premium_getBoostsList.offset = this.L;
        int i = this.b;
        tL_premium_getBoostsList.peer = yg7.s1(i).j1(this.a);
        ConnectionsManager.getInstance(i).sendRequest(tL_premium_getBoostsList, new co0((Object) this, (Object) countDownLatch, (Object) rh1Var, (byte) 12), 2);
    }

    public final void c(Boolean bool) {
        if (this.H) {
            return;
        }
        byte b = 1;
        this.H = true;
        if (bool == null) {
            Utilities.e.c(new rh1(this, (byte) 0));
        } else if (bool.booleanValue()) {
            b(null, new rh1(this, b));
        } else {
            a(null, new rh1(this, (byte) 2));
        }
    }

    public final void d(boolean z) {
        ArrayList arrayList = new ArrayList(this.y);
        this.y.clear();
        if (this.d != null) {
            this.y.add(new th1(4, false));
            this.y.add(new th1(1, of6.M0(2131744538, null)));
            this.y.add(new th1(0, false));
            this.y.add(new th1(2, false));
            if (this.d.prepaid_giveaways.size() > 0) {
                this.y.add(new th1(12, of6.M0(2131753309, null)));
                int i = 0;
                while (i < this.d.prepaid_giveaways.size()) {
                    TL_stories.PrepaidGiveaway prepaidGiveaway = this.d.prepaid_giveaways.get(i);
                    ArrayList arrayList2 = this.y;
                    boolean z2 = i == this.d.prepaid_giveaways.size() - 1;
                    th1 th1Var = new th1(11, true);
                    th1Var.e = prepaidGiveaway;
                    th1Var.f = z2;
                    arrayList2.add(th1Var);
                    i++;
                }
                this.y.add(new th1(6, of6.M0(2131753271, null)));
            }
            this.y.add(new th1(13, of6.M0(2131753591, null)));
            if (this.E == 0) {
                if (this.h.isEmpty()) {
                    this.y.add(new th1(8, false));
                    this.y.add(new th1(2, false));
                } else {
                    int i2 = 0;
                    while (i2 < this.h.size()) {
                        this.y.add(new th1((TL_stories.Boost) this.h.get(i2), i2 == this.h.size() - 1 && !this.r, this.E));
                        i2++;
                    }
                    boolean z3 = this.r;
                    ArrayList arrayList3 = this.y;
                    if (z3) {
                        arrayList3.add(new th1(9, true));
                    } else {
                        arrayList3.add(new th1(7, false));
                    }
                    this.y.add(new th1(6, of6.M0(ne2.V(this.J) ? 2131753590 : 2131753589, null)));
                }
            } else if (this.n.isEmpty()) {
                this.y.add(new th1(8, false));
                this.y.add(new th1(2, false));
            } else {
                int i3 = 0;
                while (i3 < this.n.size()) {
                    this.y.add(new th1((TL_stories.Boost) this.n.get(i3), i3 == this.n.size() - 1 && !this.w, this.E));
                    i3++;
                }
                boolean z4 = this.w;
                ArrayList arrayList4 = this.y;
                if (z4) {
                    arrayList4.add(new th1(9, true));
                } else {
                    arrayList4.add(new th1(7, false));
                }
                this.y.add(new th1(6, of6.M0(ne2.V(this.J) ? 2131753590 : 2131753589, null)));
            }
            this.y.add(new th1(1, of6.M0(2131748657, null)));
            this.y.add(new th1(3, this.d.boost_url));
            if (yg7.s1(this.b).l4.Y1.f && ne2.N(this.J)) {
                this.y.add(new th1(6, of6.M0(ne2.V(this.J) ? 2131753254 : 2131753253, null)));
                this.y.add(new th1(10, true));
                this.y.add(new th1(6, of6.M0(ne2.V(this.J) ? 2131753488 : 2131753487, null)));
            }
        }
        sh1 sh1Var = this.F;
        if (z) {
            sh1Var.E(arrayList, this.y);
        } else {
            sh1Var.f();
        }
    }
}
