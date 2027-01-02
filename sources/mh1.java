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
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class mh1 extends FrameLayout {
    public int H;
    public final kh1 I;
    public final a89 J;
    public boolean K;
    public final LinearLayout L;
    public final jlb M;
    public String N;
    public String O;
    public byte P;
    public byte Q;
    public int R;
    public int S;
    public final long a;
    public final int b;
    public final tza c;
    public usd d;
    public final ave e;
    public ScrollSlidingTextTabStrip f;
    public final ArrayList h;
    public final ArrayList n;
    public boolean r;
    public int s;
    public boolean w;
    public int x;
    public final ArrayList y;

    public mh1(tza tzaVar, long j, ave aveVar) {
        super(tzaVar.getParentActivity());
        int i = yhf.w0;
        this.b = i;
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.y = new ArrayList();
        this.H = 0;
        kh1 kh1Var = new kh1(this);
        this.I = kh1Var;
        this.N = "";
        this.O = "";
        this.P = (byte) 5;
        this.Q = (byte) 5;
        this.c = tzaVar;
        Activity parentActivity = tzaVar.getParentActivity();
        this.e = aveVar;
        this.a = j;
        this.M = rd7.w1(i).O0(Long.valueOf(-j));
        a89 a89Var = new a89(parentActivity, null);
        this.J = a89Var;
        a89Var.setSections(true);
        a89Var.setCaptureSectionsDecoratorAllowed(true);
        a89Var.setLayoutManager(new h66());
        wb3 wb3Var = new wb3();
        wb3Var.m = false;
        wb3Var.C = false;
        a89Var.setItemAnimator(wb3Var);
        a89Var.setClipToPadding(false);
        a89Var.setOnItemClickListener(new ih1(this, parentActivity, j, aveVar, tzaVar));
        addView(a89Var);
        rd7.w1(i).I0().B(j, new fe2(this, (byte) 13));
        a89Var.setAdapter(kh1Var);
        d(false);
        Context context = getContext();
        LinearLayout linearLayout = new LinearLayout(context);
        this.L = linearLayout;
        linearLayout.setOrientation(1);
        p39 p39Var = new p39(context);
        p39Var.setAutoRepeat(true);
        p39Var.f(R.raw.statistic_preload, jq7.E1, jq7.E1, null);
        p39Var.d();
        TextView k = s98.k(context, 1, 20.0f);
        k.setTypeface(pm.o());
        int i2 = eve.xj;
        fwe.X(k, i2, null);
        k.setTag(Integer.valueOf(i2));
        k.setText(md6.M0(2131748413, null));
        k.setGravity(1);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 15.0f);
        int i3 = eve.yj;
        fwe.X(textView, i3, null);
        textView.setTag(Integer.valueOf(i3));
        textView.setText(md6.M0(2131748412, null));
        textView.setGravity(1);
        this.L.addView(p39Var, f2i.t(jq7.E1, jq7.E1, 1, 0, 0, 0, 20));
        this.L.addView(k, f2i.t(-2, -2, 1, 0, 0, 0, 10));
        this.L.addView(textView, f2i.r(-2, -2, 1));
        addView(this.L, f2i.d(240, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        this.L.setAlpha(0.0f);
        this.L.animate().alpha(1.0f).setDuration(200L).setStartDelay(500L).start();
        nva.v(i, false).s();
    }

    public final void a(CountDownLatch countDownLatch, jh1 jh1Var) {
        mle mleVar = new mle();
        mleVar.limit = this.Q;
        mleVar.offset = this.N;
        int i = this.b;
        mleVar.peer = rd7.w1(i).n1(this.a);
        ConnectionsManager.getInstance(i).sendRequest(mleVar, new to0((Object) this, (Object) countDownLatch, (Object) jh1Var, (byte) 13), 2);
    }

    public final void b(CountDownLatch countDownLatch, jh1 jh1Var) {
        mle mleVar = new mle();
        mleVar.limit = this.P;
        mleVar.gifts = true;
        mleVar.offset = this.O;
        int i = this.b;
        mleVar.peer = rd7.w1(i).n1(this.a);
        ConnectionsManager.getInstance(i).sendRequest(mleVar, new to0((Object) this, (Object) countDownLatch, (Object) jh1Var, (byte) 12), 2);
    }

    public final void c(Boolean bool) {
        if (this.K) {
            return;
        }
        byte b = 1;
        this.K = true;
        if (bool == null) {
            Utilities.e.b(new jh1(this, (byte) 0));
        } else if (bool.booleanValue()) {
            b(null, new jh1(this, b));
        } else {
            a(null, new jh1(this, (byte) 2));
        }
    }

    public final void d(boolean z) {
        ArrayList arrayList = new ArrayList(this.y);
        this.y.clear();
        if (this.d != null) {
            this.y.add(new lh1(4, false));
            this.y.add(new lh1(1, md6.M0(2131744303, null)));
            this.y.add(new lh1(0, false));
            this.y.add(new lh1(2, false));
            if (this.d.prepaid_giveaways.size() > 0) {
                this.y.add(new lh1(12, md6.M0(2131753279, null)));
                int i = 0;
                while (i < this.d.prepaid_giveaways.size()) {
                    dpc dpcVar = this.d.prepaid_giveaways.get(i);
                    ArrayList arrayList2 = this.y;
                    boolean z2 = i == this.d.prepaid_giveaways.size() - 1;
                    lh1 lh1Var = new lh1(11, true);
                    lh1Var.e = dpcVar;
                    lh1Var.f = z2;
                    arrayList2.add(lh1Var);
                    i++;
                }
                this.y.add(new lh1(6, md6.M0(2131753241, null)));
            }
            this.y.add(new lh1(13, md6.M0(2131753561, null)));
            if (this.H == 0) {
                if (this.h.isEmpty()) {
                    this.y.add(new lh1(8, false));
                    this.y.add(new lh1(2, false));
                } else {
                    int i2 = 0;
                    while (i2 < this.h.size()) {
                        this.y.add(new lh1((yfb) this.h.get(i2), i2 == this.h.size() - 1 && !this.r, this.H));
                        i2++;
                    }
                    boolean z3 = this.r;
                    ArrayList arrayList3 = this.y;
                    if (z3) {
                        arrayList3.add(new lh1(9, true));
                    } else {
                        arrayList3.add(new lh1(7, false));
                    }
                    this.y.add(new lh1(6, md6.M0(lc2.V(this.M) ? 2131753560 : 2131753559, null)));
                }
            } else if (this.n.isEmpty()) {
                this.y.add(new lh1(8, false));
                this.y.add(new lh1(2, false));
            } else {
                int i3 = 0;
                while (i3 < this.n.size()) {
                    this.y.add(new lh1((yfb) this.n.get(i3), i3 == this.n.size() - 1 && !this.w, this.H));
                    i3++;
                }
                boolean z4 = this.w;
                ArrayList arrayList4 = this.y;
                if (z4) {
                    arrayList4.add(new lh1(9, true));
                } else {
                    arrayList4.add(new lh1(7, false));
                }
                this.y.add(new lh1(6, md6.M0(lc2.V(this.M) ? 2131753560 : 2131753559, null)));
            }
            this.y.add(new lh1(1, md6.M0(2131748550, null)));
            this.y.add(new lh1(3, this.d.boost_url));
            if (rd7.w1(this.b).r4.g2.f && lc2.N(this.M)) {
                this.y.add(new lh1(6, md6.M0(lc2.V(this.M) ? 2131753224 : 2131753223, null)));
                this.y.add(new lh1(10, true));
                this.y.add(new lh1(6, md6.M0(lc2.V(this.M) ? 2131753458 : 2131753457, null)));
            }
        }
        kh1 kh1Var = this.I;
        if (z) {
            kh1Var.E(arrayList, this.y);
        } else {
            kh1Var.f();
        }
    }
}
