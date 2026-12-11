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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ci1 extends FrameLayout {
    public int E;
    public final ai1 F;
    public final ye9 G;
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
    public final cab c;
    public TL_stories.TL_premium_boostsStatus d;
    public final ewb e;
    public ScrollSlidingTextTabStrip f;
    public final ArrayList h;
    public final ArrayList n;
    public boolean r;
    public int s;
    public boolean w;
    public int x;
    public final ArrayList y;

    public ci1(cab cabVar, long j, ewb ewbVar) {
        super(cabVar.getParentActivity());
        int i = djc.t0;
        this.b = i;
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.y = new ArrayList();
        this.E = 0;
        ai1 ai1Var = new ai1(this);
        this.F = ai1Var;
        this.K = "";
        this.L = "";
        this.M = (byte) 5;
        this.N = (byte) 5;
        this.c = cabVar;
        Activity parentActivity = cabVar.getParentActivity();
        this.e = ewbVar;
        this.a = j;
        this.J = li7.s1(i).M0(Long.valueOf(-j));
        ye9 ye9Var = new ye9(parentActivity, null);
        this.G = ye9Var;
        ye9Var.setSections(true);
        ye9Var.setCaptureSectionsDecoratorAllowed(true);
        ye9Var.setLayoutManager(new pa6());
        he3 he3Var = new he3();
        he3Var.m = false;
        he3Var.C = false;
        ye9Var.setItemAnimator(he3Var);
        ye9Var.setClipToPadding(false);
        ye9Var.setOnItemClickListener(new yh1(this, parentActivity, j, ewbVar, cabVar));
        addView(ye9Var);
        li7.s1(i).G0().a(j, new rg2(this, (byte) 14));
        ye9Var.setAdapter(ai1Var);
        d(false);
        Context context = getContext();
        LinearLayout linearLayout = new LinearLayout(context);
        this.I = linearLayout;
        linearLayout.setOrientation(1);
        ca9 ca9Var = new ca9(context);
        ca9Var.setAutoRepeat(true);
        ca9Var.f(R.raw.statistic_preload, ru7.E1, ru7.E1, null);
        ca9Var.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(am.o());
        int i2 = jwb.Dj;
        hxb.X(textView, i2, null);
        textView.setTag(Integer.valueOf(i2));
        textView.setText(jh6.M0(2131748504, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i3 = jwb.Ej;
        hxb.X(textView2, i3, null);
        textView2.setTag(Integer.valueOf(i3));
        textView2.setText(jh6.M0(2131748503, null));
        textView2.setGravity(1);
        this.I.addView(ca9Var, b1f.t(ru7.E1, ru7.E1, 1, 0, 0, 0, 20));
        this.I.addView(textView, b1f.t(-2, -2, 1, 0, 0, 0, 10));
        this.I.addView(textView2, b1f.r(-2, -2, 1));
        addView(this.I, b1f.d(ru7.O3, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        this.I.setAlpha(0.0f);
        this.I.animate().alpha(1.0f).setDuration(200L).setStartDelay(500L).start();
        o5b.v(i, false).s();
    }

    public final void a(CountDownLatch countDownLatch, zh1 zh1Var) {
        TL_stories.TL_premium_getBoostsList tL_premium_getBoostsList = new TL_stories.TL_premium_getBoostsList();
        tL_premium_getBoostsList.limit = this.N;
        tL_premium_getBoostsList.offset = this.K;
        int i = this.b;
        tL_premium_getBoostsList.peer = li7.s1(i).j1(this.a);
        ConnectionsManager.getInstance(i).sendRequest(tL_premium_getBoostsList, new oo0((Object) this, (Object) countDownLatch, (Object) zh1Var, (byte) 13), 2);
    }

    public final void b(CountDownLatch countDownLatch, zh1 zh1Var) {
        TL_stories.TL_premium_getBoostsList tL_premium_getBoostsList = new TL_stories.TL_premium_getBoostsList();
        tL_premium_getBoostsList.limit = this.M;
        tL_premium_getBoostsList.gifts = true;
        tL_premium_getBoostsList.offset = this.L;
        int i = this.b;
        tL_premium_getBoostsList.peer = li7.s1(i).j1(this.a);
        ConnectionsManager.getInstance(i).sendRequest(tL_premium_getBoostsList, new oo0((Object) this, (Object) countDownLatch, (Object) zh1Var, (byte) 12), 2);
    }

    public final void c(Boolean bool) {
        if (this.H) {
            return;
        }
        byte b = 1;
        this.H = true;
        if (bool == null) {
            Utilities.e.b(new zh1(this, (byte) 0));
        } else if (bool.booleanValue()) {
            b(null, new zh1(this, b));
        } else {
            a(null, new zh1(this, (byte) 2));
        }
    }

    public final void d(boolean z) {
        ArrayList arrayList = new ArrayList(this.y);
        this.y.clear();
        if (this.d != null) {
            this.y.add(new bi1(4, false));
            this.y.add(new bi1(1, jh6.M0(2131744471, null)));
            this.y.add(new bi1(0, false));
            this.y.add(new bi1(2, false));
            if (this.d.prepaid_giveaways.size() > 0) {
                this.y.add(new bi1(12, jh6.M0(2131753311, null)));
                int i = 0;
                while (i < this.d.prepaid_giveaways.size()) {
                    TL_stories.PrepaidGiveaway prepaidGiveaway = this.d.prepaid_giveaways.get(i);
                    ArrayList arrayList2 = this.y;
                    boolean z2 = i == this.d.prepaid_giveaways.size() - 1;
                    bi1 bi1Var = new bi1(11, true);
                    bi1Var.e = prepaidGiveaway;
                    bi1Var.f = z2;
                    arrayList2.add(bi1Var);
                    i++;
                }
                this.y.add(new bi1(6, jh6.M0(2131753273, null)));
            }
            this.y.add(new bi1(13, jh6.M0(2131753593, null)));
            if (this.E == 0) {
                if (this.h.isEmpty()) {
                    this.y.add(new bi1(8, false));
                    this.y.add(new bi1(2, false));
                } else {
                    int i2 = 0;
                    while (i2 < this.h.size()) {
                        this.y.add(new bi1((TL_stories.Boost) this.h.get(i2), i2 == this.h.size() - 1 && !this.r, this.E));
                        i2++;
                    }
                    boolean z3 = this.r;
                    ArrayList arrayList3 = this.y;
                    if (z3) {
                        arrayList3.add(new bi1(9, true));
                    } else {
                        arrayList3.add(new bi1(7, false));
                    }
                    this.y.add(new bi1(6, jh6.M0(ve2.V(this.J) ? 2131753592 : 2131753591, null)));
                }
            } else if (this.n.isEmpty()) {
                this.y.add(new bi1(8, false));
                this.y.add(new bi1(2, false));
            } else {
                int i3 = 0;
                while (i3 < this.n.size()) {
                    this.y.add(new bi1((TL_stories.Boost) this.n.get(i3), i3 == this.n.size() - 1 && !this.w, this.E));
                    i3++;
                }
                boolean z4 = this.w;
                ArrayList arrayList4 = this.y;
                if (z4) {
                    arrayList4.add(new bi1(9, true));
                } else {
                    arrayList4.add(new bi1(7, false));
                }
                this.y.add(new bi1(6, jh6.M0(ve2.V(this.J) ? 2131753592 : 2131753591, null)));
            }
            this.y.add(new bi1(1, jh6.M0(2131748641, null)));
            this.y.add(new bi1(3, this.d.boost_url));
            if (li7.s1(this.b).n4.Y1.f && ve2.N(this.J)) {
                this.y.add(new bi1(6, jh6.M0(ve2.V(this.J) ? 2131753256 : 2131753255, null)));
                this.y.add(new bi1(10, true));
                this.y.add(new bi1(6, jh6.M0(ve2.V(this.J) ? 2131753490 : 2131753489, null)));
            }
        }
        ai1 ai1Var = this.F;
        if (z) {
            ai1Var.E(arrayList, this.y);
        } else {
            ai1Var.f();
        }
    }
}
