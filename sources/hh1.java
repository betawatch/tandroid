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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class hh1 extends FrameLayout {
    public int E;
    public final fh1 F;
    public final ub9 G;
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
    public final w6b c;
    public TL_stories.TL_premium_boostsStatus d;
    public final atb e;
    public ScrollSlidingTextTabStrip f;
    public final ArrayList h;
    public final ArrayList n;
    public boolean r;
    public int s;
    public boolean w;
    public int x;
    public final ArrayList y;

    public hh1(w6b w6bVar, long j, atb atbVar) {
        super(w6bVar.getParentActivity());
        int i = dgc.t0;
        this.b = i;
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.y = new ArrayList();
        this.E = 0;
        fh1 fh1Var = new fh1(this);
        this.F = fh1Var;
        this.K = "";
        this.L = "";
        this.M = (byte) 5;
        this.N = (byte) 5;
        this.c = w6bVar;
        Activity parentActivity = w6bVar.getParentActivity();
        this.e = atbVar;
        this.a = j;
        this.J = fg7.s1(i).M0(Long.valueOf(-j));
        ub9 ub9Var = new ub9(parentActivity, null);
        this.G = ub9Var;
        ub9Var.setSections(true);
        ub9Var.setCaptureSectionsDecoratorAllowed(true);
        ub9Var.setLayoutManager(new a86());
        fd3 fd3Var = new fd3();
        fd3Var.m = false;
        fd3Var.C = false;
        ub9Var.setItemAnimator(fd3Var);
        ub9Var.setClipToPadding(false);
        ub9Var.setOnItemClickListener(new dh1(this, parentActivity, j, atbVar, w6bVar));
        addView(ub9Var);
        fg7.s1(i).G0().a(j, new wf2(this, (byte) 14));
        ub9Var.setAdapter(fh1Var);
        d(false);
        Context context = getContext();
        LinearLayout linearLayout = new LinearLayout(context);
        this.I = linearLayout;
        linearLayout.setOrientation(1);
        w69 w69Var = new w69(context);
        w69Var.setAutoRepeat(true);
        w69Var.f(R.raw.statistic_preload, or7.E1, or7.E1, null);
        w69Var.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(gl.o());
        int i2 = etb.Fj;
        cub.X(textView, i2, null);
        textView.setTag(Integer.valueOf(i2));
        textView.setText(ue6.M0(2131748520, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i3 = etb.Gj;
        cub.X(textView2, i3, null);
        textView2.setTag(Integer.valueOf(i3));
        textView2.setText(ue6.M0(2131748519, null));
        textView2.setGravity(1);
        this.I.addView(w69Var, vxe.t(or7.E1, or7.E1, 1, 0, 0, 0, 20));
        this.I.addView(textView, vxe.t(-2, -2, 1, 0, 0, 0, 10));
        this.I.addView(textView2, vxe.r(-2, -2, 1));
        addView(this.I, vxe.d(or7.O3, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        this.I.setAlpha(0.0f);
        this.I.animate().alpha(1.0f).setDuration(200L).setStartDelay(500L).start();
        j2b.v(i, false).s();
    }

    public final void a(CountDownLatch countDownLatch, eh1 eh1Var) {
        TL_stories.TL_premium_getBoostsList tL_premium_getBoostsList = new TL_stories.TL_premium_getBoostsList();
        tL_premium_getBoostsList.limit = this.N;
        tL_premium_getBoostsList.offset = this.K;
        int i = this.b;
        tL_premium_getBoostsList.peer = fg7.s1(i).j1(this.a);
        ConnectionsManager.getInstance(i).sendRequest(tL_premium_getBoostsList, new qn0((Object) this, (Object) countDownLatch, (Object) eh1Var, (byte) 13), 2);
    }

    public final void b(CountDownLatch countDownLatch, eh1 eh1Var) {
        TL_stories.TL_premium_getBoostsList tL_premium_getBoostsList = new TL_stories.TL_premium_getBoostsList();
        tL_premium_getBoostsList.limit = this.M;
        tL_premium_getBoostsList.gifts = true;
        tL_premium_getBoostsList.offset = this.L;
        int i = this.b;
        tL_premium_getBoostsList.peer = fg7.s1(i).j1(this.a);
        ConnectionsManager.getInstance(i).sendRequest(tL_premium_getBoostsList, new qn0((Object) this, (Object) countDownLatch, (Object) eh1Var, (byte) 12), 2);
    }

    public final void c(Boolean bool) {
        if (this.H) {
            return;
        }
        byte b = 1;
        this.H = true;
        if (bool == null) {
            Utilities.e.c(new eh1(this, (byte) 0));
        } else if (bool.booleanValue()) {
            b(null, new eh1(this, b));
        } else {
            a(null, new eh1(this, (byte) 2));
        }
    }

    public final void d(boolean z) {
        ArrayList arrayList = new ArrayList(this.y);
        this.y.clear();
        if (this.d != null) {
            this.y.add(new gh1(4, false));
            this.y.add(new gh1(1, ue6.M0(2131744539, null)));
            this.y.add(new gh1(0, false));
            this.y.add(new gh1(2, false));
            if (this.d.prepaid_giveaways.size() > 0) {
                this.y.add(new gh1(12, ue6.M0(2131753309, null)));
                int i = 0;
                while (i < this.d.prepaid_giveaways.size()) {
                    TL_stories.PrepaidGiveaway prepaidGiveaway = this.d.prepaid_giveaways.get(i);
                    ArrayList arrayList2 = this.y;
                    boolean z2 = i == this.d.prepaid_giveaways.size() - 1;
                    gh1 gh1Var = new gh1(11, true);
                    gh1Var.e = prepaidGiveaway;
                    gh1Var.f = z2;
                    arrayList2.add(gh1Var);
                    i++;
                }
                this.y.add(new gh1(6, ue6.M0(2131753271, null)));
            }
            this.y.add(new gh1(13, ue6.M0(2131753591, null)));
            if (this.E == 0) {
                if (this.h.isEmpty()) {
                    this.y.add(new gh1(8, false));
                    this.y.add(new gh1(2, false));
                } else {
                    int i2 = 0;
                    while (i2 < this.h.size()) {
                        this.y.add(new gh1((TL_stories.Boost) this.h.get(i2), i2 == this.h.size() - 1 && !this.r, this.E));
                        i2++;
                    }
                    boolean z3 = this.r;
                    ArrayList arrayList3 = this.y;
                    if (z3) {
                        arrayList3.add(new gh1(9, true));
                    } else {
                        arrayList3.add(new gh1(7, false));
                    }
                    this.y.add(new gh1(6, ue6.M0(ae2.V(this.J) ? 2131753590 : 2131753589, null)));
                }
            } else if (this.n.isEmpty()) {
                this.y.add(new gh1(8, false));
                this.y.add(new gh1(2, false));
            } else {
                int i3 = 0;
                while (i3 < this.n.size()) {
                    this.y.add(new gh1((TL_stories.Boost) this.n.get(i3), i3 == this.n.size() - 1 && !this.w, this.E));
                    i3++;
                }
                boolean z4 = this.w;
                ArrayList arrayList4 = this.y;
                if (z4) {
                    arrayList4.add(new gh1(9, true));
                } else {
                    arrayList4.add(new gh1(7, false));
                }
                this.y.add(new gh1(6, ue6.M0(ae2.V(this.J) ? 2131753590 : 2131753589, null)));
            }
            this.y.add(new gh1(1, ue6.M0(2131748657, null)));
            this.y.add(new gh1(3, this.d.boost_url));
            if (fg7.s1(this.b).l4.X1.f && ae2.N(this.J)) {
                this.y.add(new gh1(6, ue6.M0(ae2.V(this.J) ? 2131753254 : 2131753253, null)));
                this.y.add(new gh1(10, true));
                this.y.add(new gh1(6, ue6.M0(ae2.V(this.J) ? 2131753488 : 2131753487, null)));
            }
        }
        fh1 fh1Var = this.F;
        if (z) {
            fh1Var.E(arrayList, this.y);
        } else {
            fh1Var.f();
        }
    }
}
