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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ai1 extends FrameLayout {
    public int E;
    public final yh1 F;
    public final ce9 G;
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
    public final l9b c;
    public TL_stories.TL_premium_boostsStatus d;
    public final nvb e;
    public ScrollSlidingTextTabStrip f;
    public final ArrayList h;
    public final ArrayList n;
    public boolean r;
    public int s;
    public boolean w;
    public int x;
    public final ArrayList y;

    public ai1(l9b l9bVar, long j, nvb nvbVar) {
        super(l9bVar.getParentActivity());
        int i = uic.t0;
        this.b = i;
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.y = new ArrayList();
        this.E = 0;
        yh1 yh1Var = new yh1(this);
        this.F = yh1Var;
        this.K = "";
        this.L = "";
        this.M = (byte) 5;
        this.N = (byte) 5;
        this.c = l9bVar;
        Activity parentActivity = l9bVar.getParentActivity();
        this.e = nvbVar;
        this.a = j;
        this.J = qh7.s1(i).M0(Long.valueOf(-j));
        ce9 ce9Var = new ce9(parentActivity, null);
        this.G = ce9Var;
        ce9Var.setSections(true);
        ce9Var.setCaptureSectionsDecoratorAllowed(true);
        ce9Var.setLayoutManager(new l96());
        ee3 ee3Var = new ee3();
        ee3Var.m = false;
        ee3Var.C = false;
        ce9Var.setItemAnimator(ee3Var);
        ce9Var.setClipToPadding(false);
        ce9Var.setOnItemClickListener(new wh1(this, parentActivity, j, nvbVar, l9bVar));
        addView(ce9Var);
        qh7.s1(i).G0().a(j, new og2(this, (byte) 14));
        ce9Var.setAdapter(yh1Var);
        d(false);
        Context context = getContext();
        LinearLayout linearLayout = new LinearLayout(context);
        this.I = linearLayout;
        linearLayout.setOrientation(1);
        g99 g99Var = new g99(context);
        g99Var.setAutoRepeat(true);
        g99Var.f(R.raw.statistic_preload, yt7.E1, yt7.E1, null);
        g99Var.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(ul.o());
        int i2 = svb.Dj;
        qwb.X(textView, i2, null);
        textView.setTag(Integer.valueOf(i2));
        textView.setText(fg6.M0(2131748521, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i3 = svb.Ej;
        qwb.X(textView2, i3, null);
        textView2.setTag(Integer.valueOf(i3));
        textView2.setText(fg6.M0(2131748520, null));
        textView2.setGravity(1);
        this.I.addView(g99Var, n0f.t(yt7.E1, yt7.E1, 1, 0, 0, 0, 20));
        this.I.addView(textView, n0f.t(-2, -2, 1, 0, 0, 0, 10));
        this.I.addView(textView2, n0f.r(-2, -2, 1));
        addView(this.I, n0f.d(yt7.O3, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        this.I.setAlpha(0.0f);
        this.I.animate().alpha(1.0f).setDuration(200L).setStartDelay(500L).start();
        x4b.v(i, false).s();
    }

    public final void a(CountDownLatch countDownLatch, xh1 xh1Var) {
        TL_stories.TL_premium_getBoostsList tL_premium_getBoostsList = new TL_stories.TL_premium_getBoostsList();
        tL_premium_getBoostsList.limit = this.N;
        tL_premium_getBoostsList.offset = this.K;
        int i = this.b;
        tL_premium_getBoostsList.peer = qh7.s1(i).j1(this.a);
        ConnectionsManager.getInstance(i).sendRequest(tL_premium_getBoostsList, new io0((Object) this, (Object) countDownLatch, (Object) xh1Var, (byte) 13), 2);
    }

    public final void b(CountDownLatch countDownLatch, xh1 xh1Var) {
        TL_stories.TL_premium_getBoostsList tL_premium_getBoostsList = new TL_stories.TL_premium_getBoostsList();
        tL_premium_getBoostsList.limit = this.M;
        tL_premium_getBoostsList.gifts = true;
        tL_premium_getBoostsList.offset = this.L;
        int i = this.b;
        tL_premium_getBoostsList.peer = qh7.s1(i).j1(this.a);
        ConnectionsManager.getInstance(i).sendRequest(tL_premium_getBoostsList, new io0((Object) this, (Object) countDownLatch, (Object) xh1Var, (byte) 12), 2);
    }

    public final void c(Boolean bool) {
        if (this.H) {
            return;
        }
        byte b = 1;
        this.H = true;
        if (bool == null) {
            Utilities.e.b(new xh1(this, (byte) 0));
        } else if (bool.booleanValue()) {
            b(null, new xh1(this, b));
        } else {
            a(null, new xh1(this, (byte) 2));
        }
    }

    public final void d(boolean z) {
        ArrayList arrayList = new ArrayList(this.y);
        this.y.clear();
        if (this.d != null) {
            this.y.add(new zh1(4, false));
            this.y.add(new zh1(1, fg6.M0(2131744494, null)));
            this.y.add(new zh1(0, false));
            this.y.add(new zh1(2, false));
            if (this.d.prepaid_giveaways.size() > 0) {
                this.y.add(new zh1(12, fg6.M0(2131753310, null)));
                int i = 0;
                while (i < this.d.prepaid_giveaways.size()) {
                    TL_stories.PrepaidGiveaway prepaidGiveaway = this.d.prepaid_giveaways.get(i);
                    ArrayList arrayList2 = this.y;
                    boolean z2 = i == this.d.prepaid_giveaways.size() - 1;
                    zh1 zh1Var = new zh1(11, true);
                    zh1Var.e = prepaidGiveaway;
                    zh1Var.f = z2;
                    arrayList2.add(zh1Var);
                    i++;
                }
                this.y.add(new zh1(6, fg6.M0(2131753272, null)));
            }
            this.y.add(new zh1(13, fg6.M0(2131753592, null)));
            if (this.E == 0) {
                if (this.h.isEmpty()) {
                    this.y.add(new zh1(8, false));
                    this.y.add(new zh1(2, false));
                } else {
                    int i2 = 0;
                    while (i2 < this.h.size()) {
                        this.y.add(new zh1((TL_stories.Boost) this.h.get(i2), i2 == this.h.size() - 1 && !this.r, this.E));
                        i2++;
                    }
                    boolean z3 = this.r;
                    ArrayList arrayList3 = this.y;
                    if (z3) {
                        arrayList3.add(new zh1(9, true));
                    } else {
                        arrayList3.add(new zh1(7, false));
                    }
                    this.y.add(new zh1(6, fg6.M0(se2.V(this.J) ? 2131753591 : 2131753590, null)));
                }
            } else if (this.n.isEmpty()) {
                this.y.add(new zh1(8, false));
                this.y.add(new zh1(2, false));
            } else {
                int i3 = 0;
                while (i3 < this.n.size()) {
                    this.y.add(new zh1((TL_stories.Boost) this.n.get(i3), i3 == this.n.size() - 1 && !this.w, this.E));
                    i3++;
                }
                boolean z4 = this.w;
                ArrayList arrayList4 = this.y;
                if (z4) {
                    arrayList4.add(new zh1(9, true));
                } else {
                    arrayList4.add(new zh1(7, false));
                }
                this.y.add(new zh1(6, fg6.M0(se2.V(this.J) ? 2131753591 : 2131753590, null)));
            }
            this.y.add(new zh1(1, fg6.M0(2131748658, null)));
            this.y.add(new zh1(3, this.d.boost_url));
            if (qh7.s1(this.b).n4.Z1.f && se2.N(this.J)) {
                this.y.add(new zh1(6, fg6.M0(se2.V(this.J) ? 2131753255 : 2131753254, null)));
                this.y.add(new zh1(10, true));
                this.y.add(new zh1(6, fg6.M0(se2.V(this.J) ? 2131753489 : 2131753488, null)));
            }
        }
        yh1 yh1Var = this.F;
        if (z) {
            yh1Var.E(arrayList, this.y);
        } else {
            yh1Var.f();
        }
    }
}
