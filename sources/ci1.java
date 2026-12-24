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
import org.telegram.tlgen.TLMethod_premium_getBoostsList;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ci1 extends FrameLayout {
    public int E;
    public final ai1 F;
    public final bi9 G;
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
    public final pdb c;
    public TL_stories.TL_premium_boostsStatus d;
    public final k0c e;
    public ScrollSlidingTextTabStrip f;
    public final ArrayList h;
    public final ArrayList n;
    public boolean r;
    public int s;
    public boolean w;
    public int x;
    public final ArrayList y;

    public ci1(pdb pdbVar, long j, k0c k0cVar) {
        super(pdbVar.getParentActivity());
        int i = znc.t0;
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
        this.c = pdbVar;
        Activity parentActivity = pdbVar.getParentActivity();
        this.e = k0cVar;
        this.a = j;
        this.J = pk7.u1(i).M0(Long.valueOf(-j));
        bi9 bi9Var = new bi9(parentActivity, null);
        this.G = bi9Var;
        bi9Var.setSections(true);
        bi9Var.setCaptureSectionsDecoratorAllowed(true);
        bi9Var.setLayoutManager(new cc6());
        qe3 qe3Var = new qe3();
        qe3Var.m = false;
        qe3Var.C = false;
        bi9Var.setItemAnimator(qe3Var);
        bi9Var.setClipToPadding(false);
        bi9Var.setOnItemClickListener(new yh1(this, parentActivity, j, k0cVar, pdbVar));
        addView(bi9Var);
        pk7.u1(i).G0().a(j, new ah2(this, (byte) 14));
        bi9Var.setAdapter(ai1Var);
        d(false);
        Context context = getContext();
        LinearLayout linearLayout = new LinearLayout(context);
        this.I = linearLayout;
        linearLayout.setOrientation(1);
        fd9 fd9Var = new fd9(context);
        fd9Var.setAutoRepeat(true);
        fd9Var.f(R.raw.statistic_preload, xw7.E1, xw7.E1, null);
        fd9Var.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        int i2 = p0c.xj;
        r1c.X(textView, i2, null);
        textView.setTag(Integer.valueOf(i2));
        textView.setText(wi6.M0(2131748446, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i3 = p0c.yj;
        r1c.X(textView2, i3, null);
        textView2.setTag(Integer.valueOf(i3));
        textView2.setText(wi6.M0(2131748445, null));
        textView2.setGravity(1);
        this.I.addView(fd9Var, n6f.t(xw7.E1, xw7.E1, 1, 0, 0, 0, 20));
        this.I.addView(textView, n6f.t(-2, -2, 1, 0, 0, 0, 10));
        this.I.addView(textView2, n6f.r(-2, -2, 1));
        addView(this.I, n6f.d(xw7.P3, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        this.I.setAlpha(0.0f);
        this.I.animate().alpha(1.0f).setDuration(200L).setStartDelay(500L).start();
        a9b.v(i, false).s();
    }

    public final void a(CountDownLatch countDownLatch, zh1 zh1Var) {
        TLMethod_premium_getBoostsList tLMethod_premium_getBoostsList = new TLMethod_premium_getBoostsList();
        tLMethod_premium_getBoostsList.limit = this.N;
        tLMethod_premium_getBoostsList.offset = this.K;
        int i = this.b;
        tLMethod_premium_getBoostsList.peer = pk7.u1(i).l1(this.a);
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_premium_getBoostsList, new mo0((Object) this, (Object) countDownLatch, (Object) zh1Var, (byte) 13), 2);
    }

    public final void b(CountDownLatch countDownLatch, zh1 zh1Var) {
        TLMethod_premium_getBoostsList tLMethod_premium_getBoostsList = new TLMethod_premium_getBoostsList();
        tLMethod_premium_getBoostsList.limit = this.M;
        tLMethod_premium_getBoostsList.gifts = true;
        tLMethod_premium_getBoostsList.offset = this.L;
        int i = this.b;
        tLMethod_premium_getBoostsList.peer = pk7.u1(i).l1(this.a);
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_premium_getBoostsList, new mo0((Object) this, (Object) countDownLatch, (Object) zh1Var, (byte) 12), 2);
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
            this.y.add(new bi1(1, wi6.M0(2131744376, null)));
            this.y.add(new bi1(0, false));
            this.y.add(new bi1(2, false));
            if (this.d.prepaid_giveaways.size() > 0) {
                this.y.add(new bi1(12, wi6.M0(2131753311, null)));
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
                this.y.add(new bi1(6, wi6.M0(2131753273, null)));
            }
            this.y.add(new bi1(13, wi6.M0(2131753593, null)));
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
                    this.y.add(new bi1(6, wi6.M0(bf2.V(this.J) ? 2131753592 : 2131753591, null)));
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
                this.y.add(new bi1(6, wi6.M0(bf2.V(this.J) ? 2131753592 : 2131753591, null)));
            }
            this.y.add(new bi1(1, wi6.M0(2131748583, null)));
            this.y.add(new bi1(3, this.d.boost_url));
            if (pk7.u1(this.b).n4.d2.f && bf2.N(this.J)) {
                this.y.add(new bi1(6, wi6.M0(bf2.V(this.J) ? 2131753256 : 2131753255, null)));
                this.y.add(new bi1(10, true));
                this.y.add(new bi1(6, wi6.M0(bf2.V(this.J) ? 2131753490 : 2131753489, null)));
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
