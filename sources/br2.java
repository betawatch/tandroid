// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class br2 implements yp2 {
    public final Context a;
    public final wie b;
    public final u41 c;
    public final int d;
    public final long e;
    public final tub f;
    public ar2 h;
    public zq2 i;
    public String k;
    public int l;
    public boolean m;
    public boolean n;
    public long o;
    public int p;
    public ze q;
    public int r;
    public final xo6 g = new xo6();
    public final ArrayList j = new ArrayList();

    public br2(Context context, wie wieVar, u41 u41Var, int i, long j) {
        this.a = context;
        this.b = wieVar;
        this.c = u41Var;
        this.d = i;
        this.e = j;
        this.f = gj7.w1(i).O0(Long.valueOf(j));
        this.o = gj7.w1(i).d4.getLong(ss6.n(j, "community_requests_last_view_time_"), 0L);
    }

    public final void a() {
        this.p = 0;
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (!this.g.d(fj3.n(((nxb) arrayList.get(i)).peer))) {
                if (r3.date <= this.o) {
                    return;
                } else {
                    this.p++;
                }
            }
        }
    }

    public final void b(t4f t4fVar) {
        if (this.m || this.n || t4fVar.i3.M0() + 10 <= t4fVar.j3.H.size()) {
            return;
        }
        d();
    }

    public final void c(ArrayList arrayList) {
        ArrayList arrayList2 = this.j;
        if (arrayList2.isEmpty()) {
            return;
        }
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                nxb nxbVar = (nxb) arrayList2.get(i);
                long n = fj3.n(nxbVar.peer);
                if (!this.g.d(n)) {
                    qzc b2 = gj7.w1(this.d).b2(Long.valueOf(nxbVar.requested_by));
                    boolean z = !nxbVar.visible;
                    boolean z2 = i < size + (-1);
                    int i2 = aq2.b;
                    d3f M = d3f.M(aq2.class);
                    M.H = new zp2(n, b2, z);
                    M.I = this;
                    M.j = !z2;
                    arrayList.add(M);
                }
                i++;
            }
        }
        if (this.n) {
            return;
        }
        arrayList.add(d3f.p(29));
    }

    public final void d() {
        if (this.m || this.n || !pe2.y(27, this.f)) {
            return;
        }
        this.m = true;
        gj7 w1 = gj7.w1(this.d);
        String str = this.k;
        yq2 yq2Var = new yq2(this, (byte) 1);
        ssd ssdVar = new ssd();
        ssdVar.community = w1.j1(this.e);
        ssdVar.offset = str;
        ssdVar.limit = 100;
        w1.getConnectionsManager().sendRequestTyped(ssdVar, new lc((byte) 0), new yf7(w1, yq2Var, (byte) 2));
    }

    public final void e() {
        int i = this.d;
        long currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        this.o = currentTime;
        gj7.w1(i).d4.edit().putLong("community_requests_last_view_time_" + this.e, currentTime).apply();
        a();
    }

    public final void f(boolean z, boolean z2) {
        TextView textView;
        if (this.q == null && this.r == 0) {
            byte b = 0;
            if (z2) {
                ze M = qk.M(this.a, this.b, ki6.M0(z ? 2131751906 : 2131751858, null), nm.X2(ki6.G(this.l, z ? "CommunityAddAllChatsMessage" : "CommunityDeclineAllMessage", new Object[0])), ki6.M0(z ? 2131754479 : 2131751527, null), new a6f(this, z, (byte) 13));
                M.show();
                if (z || (textView = (TextView) M.d(-1)) == null) {
                    return;
                }
                cke.X(textView, aje.k7, null);
                return;
            }
            zq2 zq2Var = this.i;
            if (zq2Var != null) {
                zq2Var.run();
            }
            this.i = null;
            ze zeVar = new ze(3, this.b, this.a);
            this.q = zeVar;
            zeVar.setOnCancelListener(new vt0(this, (byte) 8));
            this.q.r(500L);
            gj7 w1 = gj7.w1(this.d);
            yq2 yq2Var = new yq2(this, b);
            tsd tsdVar = new tsd();
            long j = this.e;
            tsdVar.community = w1.j1(j);
            tsdVar.reject = !z;
            this.r = w1.getConnectionsManager().sendRequestTyped(tsdVar, new lc(b), new a15((Object) w1, j, (Object) yq2Var, (byte) 2));
        }
    }

    public final void g(long j, boolean z) {
        int i;
        this.g.k(j, null);
        this.l--;
        a();
        ar2 ar2Var = this.h;
        if (ar2Var != null) {
            ar2Var.O();
        }
        int i2 = z ? 2131751803 : 2131751802;
        int i3 = this.d;
        SpannableStringBuilder X2 = nm.X2(ki6.a0(null, null, i2, fj3.r(i3, j)));
        zq2 zq2Var = this.i;
        if (zq2Var != null) {
            zq2Var.run();
        }
        this.i = new zq2((Object) this, j, z, (byte) 0);
        wie wieVar = this.b;
        Context context = this.a;
        m41 m41Var = new m41(wieVar, context, false);
        TLObject f2 = gj7.w1(i3).f2(j);
        ie0 ie0Var = m41Var.a;
        if (f2 != null) {
            ie0Var.setCount(1);
            ie0Var.b(0, b6f.w0, f2);
            i = 1;
        } else {
            i = 0;
        }
        ie0Var.setTranslationX(nm.M(7.0f));
        ie0Var.setScaleX(1.333f);
        ie0Var.setScaleY(1.333f);
        ie0Var.a(false);
        kd6 kd6Var = m41Var.b;
        kd6Var.setSingleLine(false);
        kd6Var.setMaxLines(2);
        kd6Var.setTextSize(1, 14.0f);
        kd6Var.setText(X2);
        if (kd6Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            int M = nm.M(74 - ((3 - i) * 12));
            if (ki6.a0) {
                ((ViewGroup.MarginLayoutParams) kd6Var.getLayoutParams()).rightMargin = M;
            } else {
                ((ViewGroup.MarginLayoutParams) kd6Var.getLayoutParams()).leftMargin = M;
            }
        }
        if (ki6.a0) {
            ie0Var.setTranslationX(nm.M(32 - ((i - 1) * 12)));
        }
        l41 l41Var = new l41(wieVar, context, true, true);
        l41Var.e(ki6.M0(2131743334, null));
        l41Var.b = new tu((Object) this, j, (byte) 11);
        l41Var.c = this.i;
        m41Var.setButton(l41Var);
        this.c.b(m41Var, 5000).j();
    }
}
