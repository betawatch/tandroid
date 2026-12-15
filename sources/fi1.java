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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class fi1 extends FrameLayout {
    public int E;
    public final di1 F;
    public final gg9 G;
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
    public final vbb c;
    public TL_stories.TL_premium_boostsStatus d;
    public final cyb e;
    public ScrollSlidingTextTabStrip f;
    public final ArrayList h;
    public final ArrayList n;
    public boolean r;
    public int s;
    public boolean w;
    public int x;
    public final ArrayList y;

    public fi1(vbb vbbVar, long j, cyb cybVar) {
        super(vbbVar.getParentActivity());
        int i = ilc.t0;
        this.b = i;
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.y = new ArrayList();
        this.E = 0;
        di1 di1Var = new di1(this);
        this.F = di1Var;
        this.K = "";
        this.L = "";
        this.M = (byte) 5;
        this.N = (byte) 5;
        this.c = vbbVar;
        Activity parentActivity = vbbVar.getParentActivity();
        this.e = cybVar;
        this.a = j;
        this.J = oj7.s1(i).M0(Long.valueOf(-j));
        gg9 gg9Var = new gg9(parentActivity, null);
        this.G = gg9Var;
        gg9Var.setSections(true);
        gg9Var.setCaptureSectionsDecoratorAllowed(true);
        gg9Var.setLayoutManager(new qb6());
        ve3 ve3Var = new ve3();
        ve3Var.m = false;
        ve3Var.C = false;
        gg9Var.setItemAnimator(ve3Var);
        gg9Var.setClipToPadding(false);
        gg9Var.setOnItemClickListener(new bi1(this, parentActivity, j, cybVar, vbbVar));
        addView(gg9Var);
        oj7.s1(i).G0().a(j, new ah2(this, (byte) 14));
        gg9Var.setAdapter(di1Var);
        d(false);
        Context context = getContext();
        LinearLayout linearLayout = new LinearLayout(context);
        this.I = linearLayout;
        linearLayout.setOrientation(1);
        jb9 jb9Var = new jb9(context);
        jb9Var.setAutoRepeat(true);
        jb9Var.f(R.raw.statistic_preload, uv7.E1, uv7.E1, null);
        jb9Var.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        int i2 = gyb.xj;
        izb.X(textView, i2, null);
        textView.setTag(Integer.valueOf(i2));
        textView.setText(ki6.M0(2131748495, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i3 = gyb.yj;
        izb.X(textView2, i3, null);
        textView2.setTag(Integer.valueOf(i3));
        textView2.setText(ki6.M0(2131748494, null));
        textView2.setGravity(1);
        this.I.addView(jb9Var, l3f.t(uv7.E1, uv7.E1, 1, 0, 0, 0, 20));
        this.I.addView(textView, l3f.t(-2, -2, 1, 0, 0, 0, 10));
        this.I.addView(textView2, l3f.r(-2, -2, 1));
        addView(this.I, l3f.d(uv7.O3, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        this.I.setAlpha(0.0f);
        this.I.animate().alpha(1.0f).setDuration(200L).setStartDelay(500L).start();
        g7b.v(i, false).s();
    }

    public final void a(CountDownLatch countDownLatch, ci1 ci1Var) {
        TL_stories.TL_premium_getBoostsList tL_premium_getBoostsList = new TL_stories.TL_premium_getBoostsList();
        tL_premium_getBoostsList.limit = this.N;
        tL_premium_getBoostsList.offset = this.K;
        int i = this.b;
        tL_premium_getBoostsList.peer = oj7.s1(i).j1(this.a);
        ConnectionsManager.getInstance(i).sendRequest(tL_premium_getBoostsList, new oo0((Object) this, (Object) countDownLatch, (Object) ci1Var, (byte) 13), 2);
    }

    public final void b(CountDownLatch countDownLatch, ci1 ci1Var) {
        TL_stories.TL_premium_getBoostsList tL_premium_getBoostsList = new TL_stories.TL_premium_getBoostsList();
        tL_premium_getBoostsList.limit = this.M;
        tL_premium_getBoostsList.gifts = true;
        tL_premium_getBoostsList.offset = this.L;
        int i = this.b;
        tL_premium_getBoostsList.peer = oj7.s1(i).j1(this.a);
        ConnectionsManager.getInstance(i).sendRequest(tL_premium_getBoostsList, new oo0((Object) this, (Object) countDownLatch, (Object) ci1Var, (byte) 12), 2);
    }

    public final void c(Boolean bool) {
        if (this.H) {
            return;
        }
        byte b = 1;
        this.H = true;
        if (bool == null) {
            Utilities.e.b(new ci1(this, (byte) 0));
        } else if (bool.booleanValue()) {
            b(null, new ci1(this, b));
        } else {
            a(null, new ci1(this, (byte) 2));
        }
    }

    public final void d(boolean z) {
        ArrayList arrayList = new ArrayList(this.y);
        this.y.clear();
        if (this.d != null) {
            this.y.add(new ei1(4, false));
            this.y.add(new ei1(1, ki6.M0(2131744455, null)));
            this.y.add(new ei1(0, false));
            this.y.add(new ei1(2, false));
            if (this.d.prepaid_giveaways.size() > 0) {
                this.y.add(new ei1(12, ki6.M0(2131753311, null)));
                int i = 0;
                while (i < this.d.prepaid_giveaways.size()) {
                    TL_stories.PrepaidGiveaway prepaidGiveaway = this.d.prepaid_giveaways.get(i);
                    ArrayList arrayList2 = this.y;
                    boolean z2 = i == this.d.prepaid_giveaways.size() - 1;
                    ei1 ei1Var = new ei1(11, true);
                    ei1Var.e = prepaidGiveaway;
                    ei1Var.f = z2;
                    arrayList2.add(ei1Var);
                    i++;
                }
                this.y.add(new ei1(6, ki6.M0(2131753273, null)));
            }
            this.y.add(new ei1(13, ki6.M0(2131753593, null)));
            if (this.E == 0) {
                if (this.h.isEmpty()) {
                    this.y.add(new ei1(8, false));
                    this.y.add(new ei1(2, false));
                } else {
                    int i2 = 0;
                    while (i2 < this.h.size()) {
                        this.y.add(new ei1((TL_stories.Boost) this.h.get(i2), i2 == this.h.size() - 1 && !this.r, this.E));
                        i2++;
                    }
                    boolean z3 = this.r;
                    ArrayList arrayList3 = this.y;
                    if (z3) {
                        arrayList3.add(new ei1(9, true));
                    } else {
                        arrayList3.add(new ei1(7, false));
                    }
                    this.y.add(new ei1(6, ki6.M0(bf2.V(this.J) ? 2131753592 : 2131753591, null)));
                }
            } else if (this.n.isEmpty()) {
                this.y.add(new ei1(8, false));
                this.y.add(new ei1(2, false));
            } else {
                int i3 = 0;
                while (i3 < this.n.size()) {
                    this.y.add(new ei1((TL_stories.Boost) this.n.get(i3), i3 == this.n.size() - 1 && !this.w, this.E));
                    i3++;
                }
                boolean z4 = this.w;
                ArrayList arrayList4 = this.y;
                if (z4) {
                    arrayList4.add(new ei1(9, true));
                } else {
                    arrayList4.add(new ei1(7, false));
                }
                this.y.add(new ei1(6, ki6.M0(bf2.V(this.J) ? 2131753592 : 2131753591, null)));
            }
            this.y.add(new ei1(1, ki6.M0(2131748632, null)));
            this.y.add(new ei1(3, this.d.boost_url));
            if (oj7.s1(this.b).n4.X1.f && bf2.N(this.J)) {
                this.y.add(new ei1(6, ki6.M0(bf2.V(this.J) ? 2131753256 : 2131753255, null)));
                this.y.add(new ei1(10, true));
                this.y.add(new ei1(6, ki6.M0(bf2.V(this.J) ? 2131753490 : 2131753489, null)));
            }
        }
        di1 di1Var = this.F;
        if (z) {
            di1Var.E(arrayList, this.y);
        } else {
            di1Var.f();
        }
    }
}
