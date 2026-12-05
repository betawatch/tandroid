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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class uh1 extends FrameLayout {
    public int E;
    public final sh1 F;
    public final td9 G;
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
    public final c9b c;
    public TL_stories.TL_premium_boostsStatus d;
    public final hvb e;
    public ScrollSlidingTextTabStrip f;
    public final ArrayList h;
    public final ArrayList n;
    public boolean r;
    public int s;
    public boolean w;
    public int x;
    public final ArrayList y;

    public uh1(c9b c9bVar, long j, hvb hvbVar) {
        super(c9bVar.getParentActivity());
        int i = nic.t0;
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
        this.c = c9bVar;
        Activity parentActivity = c9bVar.getParentActivity();
        this.e = hvbVar;
        this.a = j;
        this.J = kh7.s1(i).M0(Long.valueOf(-j));
        td9 td9Var = new td9(parentActivity, null);
        this.G = td9Var;
        td9Var.setSections(true);
        td9Var.setCaptureSectionsDecoratorAllowed(true);
        td9Var.setLayoutManager(new g96());
        yd3 yd3Var = new yd3();
        yd3Var.m = false;
        yd3Var.C = false;
        td9Var.setItemAnimator(yd3Var);
        td9Var.setClipToPadding(false);
        td9Var.setOnItemClickListener(new qh1(this, parentActivity, j, hvbVar, c9bVar));
        addView(td9Var);
        kh7.s1(i).G0().a(j, new jg2(this, (byte) 14));
        td9Var.setAdapter(sh1Var);
        d(false);
        Context context = getContext();
        LinearLayout linearLayout = new LinearLayout(context);
        this.I = linearLayout;
        linearLayout.setOrientation(1);
        x89 x89Var = new x89(context);
        x89Var.setAutoRepeat(true);
        x89Var.f(R.raw.statistic_preload, rt7.E1, rt7.E1, null);
        x89Var.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pl.o());
        int i2 = lvb.Fj;
        jwb.X(textView, i2, null);
        textView.setTag(Integer.valueOf(i2));
        textView.setText(ag6.M0(2131748520, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i3 = lvb.Gj;
        jwb.X(textView2, i3, null);
        textView2.setTag(Integer.valueOf(i3));
        textView2.setText(ag6.M0(2131748519, null));
        textView2.setGravity(1);
        this.I.addView(x89Var, j0f.t(rt7.E1, rt7.E1, 1, 0, 0, 0, 20));
        this.I.addView(textView, j0f.t(-2, -2, 1, 0, 0, 0, 10));
        this.I.addView(textView2, j0f.r(-2, -2, 1));
        addView(this.I, j0f.d(rt7.O3, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        this.I.setAlpha(0.0f);
        this.I.animate().alpha(1.0f).setDuration(200L).setStartDelay(500L).start();
        o4b.v(i, false).s();
    }

    public final void a(CountDownLatch countDownLatch, rh1 rh1Var) {
        TL_stories.TL_premium_getBoostsList tL_premium_getBoostsList = new TL_stories.TL_premium_getBoostsList();
        tL_premium_getBoostsList.limit = this.N;
        tL_premium_getBoostsList.offset = this.K;
        int i = this.b;
        tL_premium_getBoostsList.peer = kh7.s1(i).j1(this.a);
        ConnectionsManager.getInstance(i).sendRequest(tL_premium_getBoostsList, new do0((Object) this, (Object) countDownLatch, (Object) rh1Var, (byte) 13), 2);
    }

    public final void b(CountDownLatch countDownLatch, rh1 rh1Var) {
        TL_stories.TL_premium_getBoostsList tL_premium_getBoostsList = new TL_stories.TL_premium_getBoostsList();
        tL_premium_getBoostsList.limit = this.M;
        tL_premium_getBoostsList.gifts = true;
        tL_premium_getBoostsList.offset = this.L;
        int i = this.b;
        tL_premium_getBoostsList.peer = kh7.s1(i).j1(this.a);
        ConnectionsManager.getInstance(i).sendRequest(tL_premium_getBoostsList, new do0((Object) this, (Object) countDownLatch, (Object) rh1Var, (byte) 12), 2);
    }

    public final void c(Boolean bool) {
        if (this.H) {
            return;
        }
        byte b = 1;
        this.H = true;
        if (bool == null) {
            Utilities.e.b(new rh1(this, (byte) 0));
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
            this.y.add(new th1(1, ag6.M0(2131744493, null)));
            this.y.add(new th1(0, false));
            this.y.add(new th1(2, false));
            if (this.d.prepaid_giveaways.size() > 0) {
                this.y.add(new th1(12, ag6.M0(2131753309, null)));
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
                this.y.add(new th1(6, ag6.M0(2131753271, null)));
            }
            this.y.add(new th1(13, ag6.M0(2131753591, null)));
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
                    this.y.add(new th1(6, ag6.M0(ne2.V(this.J) ? 2131753590 : 2131753589, null)));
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
                this.y.add(new th1(6, ag6.M0(ne2.V(this.J) ? 2131753590 : 2131753589, null)));
            }
            this.y.add(new th1(1, ag6.M0(2131748657, null)));
            this.y.add(new th1(3, this.d.boost_url));
            if (kh7.s1(this.b).n4.Z1.f && ne2.N(this.J)) {
                this.y.add(new th1(6, ag6.M0(ne2.V(this.J) ? 2131753254 : 2131753253, null)));
                this.y.add(new th1(10, true));
                this.y.add(new th1(6, ag6.M0(ne2.V(this.J) ? 2131753488 : 2131753487, null)));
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
