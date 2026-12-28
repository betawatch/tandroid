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
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class gi1 extends FrameLayout {
    public int H;
    public final ei1 I;
    public final kf9 J;
    public boolean K;
    public final LinearLayout L;
    public final tub M;
    public String N;
    public String O;
    public byte P;
    public byte Q;
    public int R;
    public int S;
    public final long a;
    public final int b;
    public final z9b c;
    public ahd d;
    public final wie e;
    public ScrollSlidingTextTabStrip f;
    public final ArrayList h;
    public final ArrayList n;
    public boolean r;
    public int s;
    public boolean w;
    public int x;
    public final ArrayList y;

    public gi1(z9b z9bVar, long j, wie wieVar) {
        super(z9bVar.getParentActivity());
        int i = b6f.w0;
        this.b = i;
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.y = new ArrayList();
        this.H = 0;
        ei1 ei1Var = new ei1(this);
        this.I = ei1Var;
        this.N = "";
        this.O = "";
        this.P = (byte) 5;
        this.Q = (byte) 5;
        this.c = z9bVar;
        Activity parentActivity = z9bVar.getParentActivity();
        this.e = wieVar;
        this.a = j;
        this.M = gj7.w1(i).O0(Long.valueOf(-j));
        kf9 kf9Var = new kf9(parentActivity, null);
        this.J = kf9Var;
        kf9Var.setSections(true);
        kf9Var.setCaptureSectionsDecoratorAllowed(true);
        kf9Var.setLayoutManager(new tb6());
        qe3 qe3Var = new qe3();
        qe3Var.m = false;
        qe3Var.C = false;
        kf9Var.setItemAnimator(qe3Var);
        kf9Var.setClipToPadding(false);
        kf9Var.setOnItemClickListener(new ci1(this, parentActivity, j, wieVar, z9bVar));
        addView(kf9Var);
        gj7.w1(i).I0().a(j, new mg2(this, (byte) 13));
        kf9Var.setAdapter(ei1Var);
        d(false);
        Context context = getContext();
        LinearLayout linearLayout = new LinearLayout(context);
        this.L = linearLayout;
        linearLayout.setOrientation(1);
        sa9 sa9Var = new sa9(context);
        sa9Var.setAutoRepeat(true);
        sa9Var.f(R.raw.statistic_preload, yv7.E1, yv7.E1, null);
        sa9Var.d();
        TextView k = g59.k(context, 1, 20.0f);
        k.setTypeface(nm.o());
        int i2 = aje.xj;
        cke.X(k, i2, null);
        k.setTag(Integer.valueOf(i2));
        k.setText(ki6.M0(2131748416, null));
        k.setGravity(1);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 15.0f);
        int i3 = aje.yj;
        cke.X(textView, i3, null);
        textView.setTag(Integer.valueOf(i3));
        textView.setText(ki6.M0(2131748415, null));
        textView.setGravity(1);
        this.L.addView(sa9Var, nqh.t(yv7.E1, yv7.E1, 1, 0, 0, 0, 20));
        this.L.addView(k, nqh.t(-2, -2, 1, 0, 0, 0, 10));
        this.L.addView(textView, nqh.r(-2, -2, 1));
        addView(this.L, nqh.d(yv7.P3, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        this.L.setAlpha(0.0f);
        this.L.animate().alpha(1.0f).setDuration(200L).setStartDelay(500L).start();
        o5b.v(i, false).s();
    }

    public final void a(CountDownLatch countDownLatch, di1 di1Var) {
        g9e g9eVar = new g9e();
        g9eVar.limit = this.Q;
        g9eVar.offset = this.N;
        int i = this.b;
        g9eVar.peer = gj7.w1(i).n1(this.a);
        ConnectionsManager.getInstance(i).sendRequest(g9eVar, new dp0((Object) this, (Object) countDownLatch, (Object) di1Var, (byte) 13), 2);
    }

    public final void b(CountDownLatch countDownLatch, di1 di1Var) {
        g9e g9eVar = new g9e();
        g9eVar.limit = this.P;
        g9eVar.gifts = true;
        g9eVar.offset = this.O;
        int i = this.b;
        g9eVar.peer = gj7.w1(i).n1(this.a);
        ConnectionsManager.getInstance(i).sendRequest(g9eVar, new dp0((Object) this, (Object) countDownLatch, (Object) di1Var, (byte) 12), 2);
    }

    public final void c(Boolean bool) {
        if (this.K) {
            return;
        }
        byte b = 1;
        this.K = true;
        if (bool == null) {
            Utilities.e.b(new di1(this, (byte) 0));
        } else if (bool.booleanValue()) {
            b(null, new di1(this, b));
        } else {
            a(null, new di1(this, (byte) 2));
        }
    }

    public final void d(boolean z) {
        ArrayList arrayList = new ArrayList(this.y);
        this.y.clear();
        if (this.d != null) {
            this.y.add(new fi1(4, false));
            this.y.add(new fi1(1, ki6.M0(2131744348, null)));
            this.y.add(new fi1(0, false));
            this.y.add(new fi1(2, false));
            if (this.d.prepaid_giveaways.size() > 0) {
                this.y.add(new fi1(12, ki6.M0(2131753279, null)));
                int i = 0;
                while (i < this.d.prepaid_giveaways.size()) {
                    gkc gkcVar = this.d.prepaid_giveaways.get(i);
                    ArrayList arrayList2 = this.y;
                    boolean z2 = i == this.d.prepaid_giveaways.size() - 1;
                    fi1 fi1Var = new fi1(11, true);
                    fi1Var.e = gkcVar;
                    fi1Var.f = z2;
                    arrayList2.add(fi1Var);
                    i++;
                }
                this.y.add(new fi1(6, ki6.M0(2131753241, null)));
            }
            this.y.add(new fi1(13, ki6.M0(2131753561, null)));
            if (this.H == 0) {
                if (this.h.isEmpty()) {
                    this.y.add(new fi1(8, false));
                    this.y.add(new fi1(2, false));
                } else {
                    int i2 = 0;
                    while (i2 < this.h.size()) {
                        this.y.add(new fi1((TL_stories.Boost) this.h.get(i2), i2 == this.h.size() - 1 && !this.r, this.H));
                        i2++;
                    }
                    boolean z3 = this.r;
                    ArrayList arrayList3 = this.y;
                    if (z3) {
                        arrayList3.add(new fi1(9, true));
                    } else {
                        arrayList3.add(new fi1(7, false));
                    }
                    this.y.add(new fi1(6, ki6.M0(pe2.V(this.M) ? 2131753560 : 2131753559, null)));
                }
            } else if (this.n.isEmpty()) {
                this.y.add(new fi1(8, false));
                this.y.add(new fi1(2, false));
            } else {
                int i3 = 0;
                while (i3 < this.n.size()) {
                    this.y.add(new fi1((TL_stories.Boost) this.n.get(i3), i3 == this.n.size() - 1 && !this.w, this.H));
                    i3++;
                }
                boolean z4 = this.w;
                ArrayList arrayList4 = this.y;
                if (z4) {
                    arrayList4.add(new fi1(9, true));
                } else {
                    arrayList4.add(new fi1(7, false));
                }
                this.y.add(new fi1(6, ki6.M0(pe2.V(this.M) ? 2131753560 : 2131753559, null)));
            }
            this.y.add(new fi1(1, ki6.M0(2131748553, null)));
            this.y.add(new fi1(3, this.d.boost_url));
            if (gj7.w1(this.b).r4.e2.f && pe2.N(this.M)) {
                this.y.add(new fi1(6, ki6.M0(pe2.V(this.M) ? 2131753224 : 2131753223, null)));
                this.y.add(new fi1(10, true));
                this.y.add(new fi1(6, ki6.M0(pe2.V(this.M) ? 2131753458 : 2131753457, null)));
            }
        }
        ei1 ei1Var = this.I;
        if (z) {
            ei1Var.E(arrayList, this.y);
        } else {
            ei1Var.f();
        }
    }
}
