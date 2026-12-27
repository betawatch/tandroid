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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qj1 extends FrameLayout {
    public int H;
    public final oj1 I;
    public final pn9 J;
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
    public final fkb c;
    public goc d;
    public final bqd e;
    public ScrollSlidingTextTabStrip f;
    public final ArrayList h;
    public final ArrayList n;
    public boolean r;
    public int s;
    public boolean w;
    public int x;
    public final ArrayList y;

    public qj1(fkb fkbVar, long j, bqd bqdVar) {
        super(fkbVar.getParentActivity());
        int i = aee.w0;
        this.b = i;
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.y = new ArrayList();
        this.H = 0;
        oj1 oj1Var = new oj1(this);
        this.I = oj1Var;
        this.N = "";
        this.O = "";
        this.P = (byte) 5;
        this.Q = (byte) 5;
        this.c = fkbVar;
        Activity parentActivity = fkbVar.getParentActivity();
        this.e = bqdVar;
        this.a = j;
        this.M = wp7.w1(i).O0(Long.valueOf(-j));
        pn9 pn9Var = new pn9(parentActivity, null);
        this.J = pn9Var;
        pn9Var.setSections(true);
        pn9Var.setCaptureSectionsDecoratorAllowed(true);
        pn9Var.setLayoutManager(new vh6());
        kh3 kh3Var = new kh3();
        kh3Var.m = false;
        kh3Var.C = false;
        pn9Var.setItemAnimator(kh3Var);
        pn9Var.setClipToPadding(false);
        pn9Var.setOnItemClickListener(new mj1(this, parentActivity, j, bqdVar, fkbVar));
        addView(pn9Var);
        wp7.w1(i).I0().a(j, new xi2(this, (byte) 13));
        pn9Var.setAdapter(oj1Var);
        d(false);
        Context context = getContext();
        LinearLayout linearLayout = new LinearLayout(context);
        this.L = linearLayout;
        linearLayout.setOrientation(1);
        ti9 ti9Var = new ti9(context);
        ti9Var.setAutoRepeat(true);
        ti9Var.f(R.raw.statistic_preload, q28.E1, q28.E1, null);
        ti9Var.d();
        TextView k = dd9.k(context, 1, 20.0f);
        k.setTypeface(an.o());
        int i2 = fqd.xj;
        hrd.X(k, i2, null);
        k.setTag(Integer.valueOf(i2));
        k.setText(oo6.M0(2131748416, null));
        k.setGravity(1);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 15.0f);
        int i3 = fqd.yj;
        hrd.X(textView, i3, null);
        textView.setTag(Integer.valueOf(i3));
        textView.setText(oo6.M0(2131748415, null));
        textView.setGravity(1);
        this.L.addView(ti9Var, hyg.t(q28.E1, q28.E1, 1, 0, 0, 0, 20));
        this.L.addView(k, hyg.t(-2, -2, 1, 0, 0, 0, 10));
        this.L.addView(textView, hyg.r(-2, -2, 1));
        addView(this.L, hyg.d(q28.P3, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        this.L.setAlpha(0.0f);
        this.L.animate().alpha(1.0f).setDuration(200L).setStartDelay(500L).start();
        tfb.v(i, false).s();
    }

    public final void a(CountDownLatch countDownLatch, nj1 nj1Var) {
        yfd yfdVar = new yfd();
        yfdVar.limit = this.Q;
        yfdVar.offset = this.N;
        int i = this.b;
        yfdVar.peer = wp7.w1(i).n1(this.a);
        ConnectionsManager.getInstance(i).sendRequest(yfdVar, new aq0((Object) this, (Object) countDownLatch, (Object) nj1Var, (byte) 13), 2);
    }

    public final void b(CountDownLatch countDownLatch, nj1 nj1Var) {
        yfd yfdVar = new yfd();
        yfdVar.limit = this.P;
        yfdVar.gifts = true;
        yfdVar.offset = this.O;
        int i = this.b;
        yfdVar.peer = wp7.w1(i).n1(this.a);
        ConnectionsManager.getInstance(i).sendRequest(yfdVar, new aq0((Object) this, (Object) countDownLatch, (Object) nj1Var, (byte) 12), 2);
    }

    public final void c(Boolean bool) {
        if (this.K) {
            return;
        }
        byte b = 1;
        this.K = true;
        if (bool == null) {
            Utilities.e.b(new nj1(this, (byte) 0));
        } else if (bool.booleanValue()) {
            b(null, new nj1(this, b));
        } else {
            a(null, new nj1(this, (byte) 2));
        }
    }

    public final void d(boolean z) {
        ArrayList arrayList = new ArrayList(this.y);
        this.y.clear();
        if (this.d != null) {
            this.y.add(new pj1(4, false));
            this.y.add(new pj1(1, oo6.M0(2131744348, null)));
            this.y.add(new pj1(0, false));
            this.y.add(new pj1(2, false));
            if (this.d.prepaid_giveaways.size() > 0) {
                this.y.add(new pj1(12, oo6.M0(2131753279, null)));
                int i = 0;
                while (i < this.d.prepaid_giveaways.size()) {
                    TL_stories.PrepaidGiveaway prepaidGiveaway = this.d.prepaid_giveaways.get(i);
                    ArrayList arrayList2 = this.y;
                    boolean z2 = i == this.d.prepaid_giveaways.size() - 1;
                    pj1 pj1Var = new pj1(11, true);
                    pj1Var.e = prepaidGiveaway;
                    pj1Var.f = z2;
                    arrayList2.add(pj1Var);
                    i++;
                }
                this.y.add(new pj1(6, oo6.M0(2131753241, null)));
            }
            this.y.add(new pj1(13, oo6.M0(2131753561, null)));
            if (this.H == 0) {
                if (this.h.isEmpty()) {
                    this.y.add(new pj1(8, false));
                    this.y.add(new pj1(2, false));
                } else {
                    int i2 = 0;
                    while (i2 < this.h.size()) {
                        this.y.add(new pj1((TL_stories.Boost) this.h.get(i2), i2 == this.h.size() - 1 && !this.r, this.H));
                        i2++;
                    }
                    boolean z3 = this.r;
                    ArrayList arrayList3 = this.y;
                    if (z3) {
                        arrayList3.add(new pj1(9, true));
                    } else {
                        arrayList3.add(new pj1(7, false));
                    }
                    this.y.add(new pj1(6, oo6.M0(xg2.V(this.M) ? 2131753560 : 2131753559, null)));
                }
            } else if (this.n.isEmpty()) {
                this.y.add(new pj1(8, false));
                this.y.add(new pj1(2, false));
            } else {
                int i3 = 0;
                while (i3 < this.n.size()) {
                    this.y.add(new pj1((TL_stories.Boost) this.n.get(i3), i3 == this.n.size() - 1 && !this.w, this.H));
                    i3++;
                }
                boolean z4 = this.w;
                ArrayList arrayList4 = this.y;
                if (z4) {
                    arrayList4.add(new pj1(9, true));
                } else {
                    arrayList4.add(new pj1(7, false));
                }
                this.y.add(new pj1(6, oo6.M0(xg2.V(this.M) ? 2131753560 : 2131753559, null)));
            }
            this.y.add(new pj1(1, oo6.M0(2131748553, null)));
            this.y.add(new pj1(3, this.d.boost_url));
            if (wp7.w1(this.b).r4.e2.f && xg2.N(this.M)) {
                this.y.add(new pj1(6, oo6.M0(xg2.V(this.M) ? 2131753224 : 2131753223, null)));
                this.y.add(new pj1(10, true));
                this.y.add(new pj1(6, oo6.M0(xg2.V(this.M) ? 2131753458 : 2131753457, null)));
            }
        }
        oj1 oj1Var = this.I;
        if (z) {
            oj1Var.E(arrayList, this.y);
        } else {
            oj1Var.f();
        }
    }
}
