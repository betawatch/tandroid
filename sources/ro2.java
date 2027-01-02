// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ro2 {
    public final Context a;
    public final ave b;
    public final d41 c;
    public final int d;
    public final long e;
    public final jlb f;
    public qo2 h;
    public po2 i;
    public String k;
    public int l;
    public boolean m;
    public boolean n;
    public long o;
    public int p;
    public bf q;
    public int r;
    public final xj6 g = new xj6();
    public final ArrayList j = new ArrayList();

    public ro2(Context context, ave aveVar, d41 d41Var, int i, long j) {
        this.a = context;
        this.b = aveVar;
        this.c = d41Var;
        this.d = i;
        this.e = j;
        this.f = rd7.w1(i).O0(Long.valueOf(j));
        this.o = rd7.w1(i).d4.getLong(tm6.o(j, "community_requests_last_view_time_"), 0L);
    }

    public final void a() {
        this.p = 0;
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (!this.g.d(pth.n(((lpb) arrayList.get(i)).peer))) {
                if (r3.date <= this.o) {
                    return;
                } else {
                    this.p++;
                }
            }
        }
    }

    public final void b(ogf ogfVar) {
        if (this.m || this.n || ogfVar.i3.M0() + 10 <= ogfVar.j3.H.size()) {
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
                lpb lpbVar = (lpb) arrayList2.get(i);
                long n = pth.n(lpbVar.peer);
                if (!this.g.d(n)) {
                    w8d b2 = rd7.w1(this.d).b2(Long.valueOf(lpbVar.requested_by));
                    boolean z = !lpbVar.visible;
                    boolean z2 = i < size + (-1);
                    int i2 = qn2.b;
                    zef M = zef.M(qn2.class);
                    M.H = new pn2(n, b2, z);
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
        arrayList.add(zef.p(29));
    }

    public final void d() {
        if (this.m || this.n || !lc2.y(27, this.f)) {
            return;
        }
        this.m = true;
        rd7 w1 = rd7.w1(this.d);
        String str = this.k;
        oo2 oo2Var = new oo2(this, (byte) 1);
        u4e u4eVar = new u4e();
        u4eVar.community = w1.j1(this.e);
        u4eVar.offset = str;
        u4eVar.limit = 100;
        w1.getConnectionsManager().sendRequestTyped(u4eVar, new mc((byte) 0), new pa7(w1, oo2Var, (byte) 2));
    }

    public final void e() {
        int i = this.d;
        long currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        this.o = currentTime;
        rd7.w1(i).d4.edit().putLong("community_requests_last_view_time_" + this.e, currentTime).apply();
        a();
    }

    public final void f(boolean z, boolean z2) {
        TextView textView;
        if (this.q == null && this.r == 0) {
            byte b = 0;
            if (z2) {
                bf M = sk.M(this.a, this.b, md6.M0(z ? 2131751906 : 2131751858, null), pm.X2(md6.G(this.l, z ? "CommunityAddAllChatsMessage" : "CommunityDeclineAllMessage", new Object[0])), md6.M0(z ? 2131754479 : 2131751527, null), new xhf(this, z, (byte) 13));
                M.show();
                if (z || (textView = (TextView) M.d(-1)) == null) {
                    return;
                }
                fwe.X(textView, eve.k7, null);
                return;
            }
            po2 po2Var = this.i;
            if (po2Var != null) {
                po2Var.run();
            }
            this.i = null;
            bf bfVar = new bf(3, this.b, this.a);
            this.q = bfVar;
            bfVar.setOnCancelListener(new ht0(this, (byte) 8));
            this.q.r(500L);
            rd7 w1 = rd7.w1(this.d);
            oo2 oo2Var = new oo2(this, b);
            v4e v4eVar = new v4e();
            long j = this.e;
            v4eVar.community = w1.j1(j);
            v4eVar.reject = !z;
            this.r = w1.getConnectionsManager().sendRequestTyped(v4eVar, new mc(b), new rw4((Object) w1, j, (Object) oo2Var, (byte) 2));
        }
    }

    public final void g(long j, boolean z) {
        int i;
        this.g.k(j, null);
        this.l--;
        a();
        qo2 qo2Var = this.h;
        if (qo2Var != null) {
            qo2Var.X();
        }
        int i2 = z ? 2131751803 : 2131751802;
        int i3 = this.d;
        SpannableStringBuilder X2 = pm.X2(md6.a0(null, null, i2, pth.r(i3, j)));
        po2 po2Var = this.i;
        if (po2Var != null) {
            po2Var.run();
        }
        this.i = new po2((Object) this, j, z, (byte) 0);
        ave aveVar = this.b;
        Context context = this.a;
        v31 v31Var = new v31(aveVar, context, false);
        TLObject f2 = rd7.w1(i3).f2(j);
        ce0 ce0Var = v31Var.a;
        if (f2 != null) {
            ce0Var.setCount(1);
            ce0Var.b(0, yhf.w0, f2);
            i = 1;
        } else {
            i = 0;
        }
        ce0Var.setTranslationX(pm.M(7.0f));
        ce0Var.setScaleX(1.333f);
        ce0Var.setScaleY(1.333f);
        ce0Var.a(false);
        x76 x76Var = v31Var.b;
        x76Var.setSingleLine(false);
        x76Var.setMaxLines(2);
        x76Var.setTextSize(1, 14.0f);
        x76Var.setText(X2);
        if (x76Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            int M = pm.M(74 - ((3 - i) * 12));
            if (md6.a0) {
                ((ViewGroup.MarginLayoutParams) x76Var.getLayoutParams()).rightMargin = M;
            } else {
                ((ViewGroup.MarginLayoutParams) x76Var.getLayoutParams()).leftMargin = M;
            }
        }
        if (md6.a0) {
            ce0Var.setTranslationX(pm.M(32 - ((i - 1) * 12)));
        }
        u31 u31Var = new u31(aveVar, context, true, true);
        u31Var.e(md6.M0(2131743236, null));
        u31Var.b = new uu((Object) this, j, (byte) 11);
        u31Var.c = this.i;
        v31Var.setButton(u31Var);
        this.c.b(v31Var, 5000).j();
    }
}
