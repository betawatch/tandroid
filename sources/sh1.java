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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class sh1 extends FrameLayout {
    public int H;
    public final qh1 I;
    public final rb9 J;
    public boolean K;
    public final LinearLayout L;
    public final iqb M;
    public String N;
    public String O;
    public byte P;
    public byte Q;
    public int R;
    public int S;
    public final long a;
    public final int b;
    public final t4b c;
    public osd d;
    public final wue e;
    public ScrollSlidingTextTabStrip f;
    public final ArrayList h;
    public final ArrayList n;
    public boolean r;
    public int s;
    public boolean w;
    public int x;
    public final ArrayList y;

    public sh1(t4b t4bVar, long j, wue wueVar) {
        super(t4bVar.getParentActivity());
        int i = zhf.w0;
        this.b = i;
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.y = new ArrayList();
        this.H = 0;
        qh1 qh1Var = new qh1(this);
        this.I = qh1Var;
        this.N = "";
        this.O = "";
        this.P = (byte) 5;
        this.Q = (byte) 5;
        this.c = t4bVar;
        Activity parentActivity = t4bVar.getParentActivity();
        this.e = wueVar;
        this.a = j;
        this.M = gg7.w1(i).O0(Long.valueOf(-j));
        rb9 rb9Var = new rb9(parentActivity, null);
        this.J = rb9Var;
        rb9Var.setSections(true);
        rb9Var.setCaptureSectionsDecoratorAllowed(true);
        rb9Var.setLayoutManager(new l86());
        ad3 ad3Var = new ad3();
        ad3Var.m = false;
        ad3Var.C = false;
        rb9Var.setItemAnimator(ad3Var);
        rb9Var.setClipToPadding(false);
        rb9Var.setOnItemClickListener(new oh1(this, parentActivity, j, wueVar, t4bVar));
        addView(rb9Var);
        gg7.w1(i).I0().j(j, new af2(this, (byte) 13));
        rb9Var.setAdapter(qh1Var);
        d(false);
        Context context = getContext();
        LinearLayout linearLayout = new LinearLayout(context);
        this.L = linearLayout;
        linearLayout.setOrientation(1);
        d79 d79Var = new d79(context);
        d79Var.setAutoRepeat(true);
        d79Var.f(R.raw.statistic_preload, ws7.E1, ws7.E1, null);
        d79Var.d();
        TextView k = dd8.k(context, 1, 20.0f);
        k.setTypeface(pm.o());
        int i2 = ave.xj;
        bwe.X(k, i2, null);
        k.setTag(Integer.valueOf(i2));
        k.setText(rf6.M0(2131748413, null));
        k.setGravity(1);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 15.0f);
        int i3 = ave.yj;
        bwe.X(textView, i3, null);
        textView.setTag(Integer.valueOf(i3));
        textView.setText(rf6.M0(2131748412, null));
        textView.setGravity(1);
        this.L.addView(d79Var, g2i.t(ws7.E1, ws7.E1, 1, 0, 0, 0, 20));
        this.L.addView(k, g2i.t(-2, -2, 1, 0, 0, 0, 10));
        this.L.addView(textView, g2i.r(-2, -2, 1));
        addView(this.L, g2i.d(240, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        this.L.setAlpha(0.0f);
        this.L.animate().alpha(1.0f).setDuration(200L).setStartDelay(500L).start();
        l0b.v(i, false).s();
    }

    public final void a(CountDownLatch countDownLatch, ph1 ph1Var) {
        ele eleVar = new ele();
        eleVar.limit = this.Q;
        eleVar.offset = this.N;
        int i = this.b;
        eleVar.peer = gg7.w1(i).n1(this.a);
        ConnectionsManager.getInstance(i).sendRequest(eleVar, new wo0((Object) this, (Object) countDownLatch, (Object) ph1Var, (byte) 13), 2);
    }

    public final void b(CountDownLatch countDownLatch, ph1 ph1Var) {
        ele eleVar = new ele();
        eleVar.limit = this.P;
        eleVar.gifts = true;
        eleVar.offset = this.O;
        int i = this.b;
        eleVar.peer = gg7.w1(i).n1(this.a);
        ConnectionsManager.getInstance(i).sendRequest(eleVar, new wo0((Object) this, (Object) countDownLatch, (Object) ph1Var, (byte) 12), 2);
    }

    public final void c(Boolean bool) {
        if (this.K) {
            return;
        }
        byte b = 1;
        this.K = true;
        if (bool == null) {
            Utilities.e.b(new ph1(this, (byte) 0));
        } else if (bool.booleanValue()) {
            b(null, new ph1(this, b));
        } else {
            a(null, new ph1(this, (byte) 2));
        }
    }

    public final void d(boolean z) {
        ArrayList arrayList = new ArrayList(this.y);
        this.y.clear();
        if (this.d != null) {
            this.y.add(new rh1(4, false));
            this.y.add(new rh1(1, rf6.M0(2131744313, null)));
            this.y.add(new rh1(0, false));
            this.y.add(new rh1(2, false));
            if (this.d.prepaid_giveaways.size() > 0) {
                this.y.add(new rh1(12, rf6.M0(2131753279, null)));
                int i = 0;
                while (i < this.d.prepaid_giveaways.size()) {
                    upc upcVar = this.d.prepaid_giveaways.get(i);
                    ArrayList arrayList2 = this.y;
                    boolean z2 = i == this.d.prepaid_giveaways.size() - 1;
                    rh1 rh1Var = new rh1(11, true);
                    rh1Var.e = upcVar;
                    rh1Var.f = z2;
                    arrayList2.add(rh1Var);
                    i++;
                }
                this.y.add(new rh1(6, rf6.M0(2131753241, null)));
            }
            this.y.add(new rh1(13, rf6.M0(2131753561, null)));
            if (this.H == 0) {
                if (this.h.isEmpty()) {
                    this.y.add(new rh1(8, false));
                    this.y.add(new rh1(2, false));
                } else {
                    int i2 = 0;
                    while (i2 < this.h.size()) {
                        this.y.add(new rh1((glb) this.h.get(i2), i2 == this.h.size() - 1 && !this.r, this.H));
                        i2++;
                    }
                    boolean z3 = this.r;
                    ArrayList arrayList3 = this.y;
                    if (z3) {
                        arrayList3.add(new rh1(9, true));
                    } else {
                        arrayList3.add(new rh1(7, false));
                    }
                    this.y.add(new rh1(6, rf6.M0(gd2.V(this.M) ? 2131753560 : 2131753559, null)));
                }
            } else if (this.n.isEmpty()) {
                this.y.add(new rh1(8, false));
                this.y.add(new rh1(2, false));
            } else {
                int i3 = 0;
                while (i3 < this.n.size()) {
                    this.y.add(new rh1((glb) this.n.get(i3), i3 == this.n.size() - 1 && !this.w, this.H));
                    i3++;
                }
                boolean z4 = this.w;
                ArrayList arrayList4 = this.y;
                if (z4) {
                    arrayList4.add(new rh1(9, true));
                } else {
                    arrayList4.add(new rh1(7, false));
                }
                this.y.add(new rh1(6, rf6.M0(gd2.V(this.M) ? 2131753560 : 2131753559, null)));
            }
            this.y.add(new rh1(1, rf6.M0(2131748550, null)));
            this.y.add(new rh1(3, this.d.boost_url));
            if (gg7.w1(this.b).r4.g2.f && gd2.N(this.M)) {
                this.y.add(new rh1(6, rf6.M0(gd2.V(this.M) ? 2131753224 : 2131753223, null)));
                this.y.add(new rh1(10, true));
                this.y.add(new rh1(6, rf6.M0(gd2.V(this.M) ? 2131753458 : 2131753457, null)));
            }
        }
        qh1 qh1Var = this.I;
        if (z) {
            qh1Var.E(arrayList, this.y);
        } else {
            qh1Var.f();
        }
    }
}
