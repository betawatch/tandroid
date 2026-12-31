// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class np2 {
    public final Context a;
    public final wue b;
    public final j41 c;
    public final int d;
    public final long e;
    public final iqb f;
    public mp2 h;
    public lp2 i;
    public String k;
    public int l;
    public boolean m;
    public boolean n;
    public long o;
    public int p;
    public bf q;
    public int r;
    public final bm6 g = new bm6();
    public final ArrayList j = new ArrayList();

    public np2(Context context, wue wueVar, j41 j41Var, int i, long j) {
        this.a = context;
        this.b = wueVar;
        this.c = j41Var;
        this.d = i;
        this.e = j;
        this.f = gg7.w1(i).O0(Long.valueOf(j));
        this.o = gg7.w1(i).d4.getLong(zo6.n(j, "community_requests_last_view_time_"), 0L);
    }

    public final void a() {
        this.p = 0;
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (!this.g.d(nth.n(((fub) arrayList.get(i)).peer))) {
                if (r3.date <= this.o) {
                    return;
                } else {
                    this.p++;
                }
            }
        }
    }

    public final void b(pgf pgfVar) {
        if (this.m || this.n || pgfVar.i3.M0() + 10 <= pgfVar.j3.H.size()) {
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
                fub fubVar = (fub) arrayList2.get(i);
                long n = nth.n(fubVar.peer);
                if (!this.g.d(n)) {
                    s8d b2 = gg7.w1(this.d).b2(Long.valueOf(fubVar.requested_by));
                    boolean z = !fubVar.visible;
                    boolean z2 = i < size + (-1);
                    int i2 = mo2.b;
                    aff M = aff.M(mo2.class);
                    M.H = new lo2(n, b2, z);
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
        arrayList.add(aff.p(29));
    }

    public final void d() {
        if (this.m || this.n || !gd2.y(27, this.f)) {
            return;
        }
        this.m = true;
        gg7 w1 = gg7.w1(this.d);
        String str = this.k;
        kp2 kp2Var = new kp2(this, (byte) 1);
        p4e p4eVar = new p4e();
        p4eVar.community = w1.j1(this.e);
        p4eVar.offset = str;
        p4eVar.limit = 100;
        w1.getConnectionsManager().sendRequestTyped(p4eVar, new mc((byte) 0), new cd7(w1, kp2Var, (byte) 2));
    }

    public final void e() {
        int i = this.d;
        long currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        this.o = currentTime;
        gg7.w1(i).d4.edit().putLong("community_requests_last_view_time_" + this.e, currentTime).apply();
        a();
    }

    public final void f(boolean z, boolean z2) {
        TextView textView;
        if (this.q == null && this.r == 0) {
            byte b = 0;
            if (z2) {
                bf M = sk.M(this.a, this.b, rf6.M0(z ? 2131751906 : 2131751858, null), pm.X2(rf6.G(this.l, z ? "CommunityAddAllChatsMessage" : "CommunityDeclineAllMessage", new Object[0])), rf6.M0(z ? 2131754479 : 2131751527, null), new yhf(this, z, (byte) 13));
                M.show();
                if (z || (textView = (TextView) M.d(-1)) == null) {
                    return;
                }
                bwe.X(textView, ave.k7, null);
                return;
            }
            lp2 lp2Var = this.i;
            if (lp2Var != null) {
                lp2Var.run();
            }
            this.i = null;
            bf bfVar = new bf(3, this.b, this.a);
            this.q = bfVar;
            bfVar.setOnCancelListener(new kt0(this, (byte) 8));
            this.q.r(500L);
            gg7 w1 = gg7.w1(this.d);
            kp2 kp2Var = new kp2(this, b);
            q4e q4eVar = new q4e();
            long j = this.e;
            q4eVar.community = w1.j1(j);
            q4eVar.reject = !z;
            this.r = w1.getConnectionsManager().sendRequestTyped(q4eVar, new mc(b), new ly4((Object) w1, j, (Object) kp2Var, (byte) 2));
        }
    }

    public final void g(long j, boolean z) {
        int i;
        this.g.k(j, null);
        this.l--;
        a();
        mp2 mp2Var = this.h;
        if (mp2Var != null) {
            mp2Var.D0();
        }
        int i2 = z ? 2131751803 : 2131751802;
        int i3 = this.d;
        SpannableStringBuilder X2 = pm.X2(rf6.a0(null, null, i2, nth.r(i3, j)));
        lp2 lp2Var = this.i;
        if (lp2Var != null) {
            lp2Var.run();
        }
        this.i = new lp2((Object) this, j, z, (byte) 0);
        wue wueVar = this.b;
        Context context = this.a;
        b41 b41Var = new b41(wueVar, context, false);
        TLObject f2 = gg7.w1(i3).f2(j);
        de0 de0Var = b41Var.a;
        if (f2 != null) {
            de0Var.setCount(1);
            de0Var.b(0, zhf.w0, f2);
            i = 1;
        } else {
            i = 0;
        }
        de0Var.setTranslationX(pm.M(7.0f));
        de0Var.setScaleX(1.333f);
        de0Var.setScaleY(1.333f);
        de0Var.a(false);
        aa6 aa6Var = b41Var.b;
        aa6Var.setSingleLine(false);
        aa6Var.setMaxLines(2);
        aa6Var.setTextSize(1, 14.0f);
        aa6Var.setText(X2);
        if (aa6Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            int M = pm.M(74 - ((3 - i) * 12));
            if (rf6.a0) {
                ((ViewGroup.MarginLayoutParams) aa6Var.getLayoutParams()).rightMargin = M;
            } else {
                ((ViewGroup.MarginLayoutParams) aa6Var.getLayoutParams()).leftMargin = M;
            }
        }
        if (rf6.a0) {
            de0Var.setTranslationX(pm.M(32 - ((i - 1) * 12)));
        }
        a41 a41Var = new a41(wueVar, context, true, true);
        a41Var.e(rf6.M0(2131743298, null));
        a41Var.b = new uu(this, j, (byte) 11);
        a41Var.c = this.i;
        b41Var.setButton(a41Var);
        this.c.b(b41Var, 5000).j();
    }
}
