// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class qt2 implements ns2 {
    public final Context a;
    public final krd b;
    public final x51 c;
    public final int d;
    public final long e;
    public final TLRPC.Chat f;
    public pt2 h;
    public ot2 i;
    public String k;
    public int l;
    public boolean m;
    public boolean n;
    public long o;
    public int p;
    public df q;
    public int r;
    public final fv6 g = new fv6();
    public final ArrayList j = new ArrayList();

    public qt2(Context context, krd krdVar, x51 x51Var, int i, long j) {
        this.a = context;
        this.b = krdVar;
        this.c = x51Var;
        this.d = i;
        this.e = j;
        this.f = kq7.w1(i).O0(Long.valueOf(j));
        this.o = kq7.w1(i).d4.getLong(qz6.m(j, "community_requests_last_view_time_"), 0L);
    }

    public final void a() {
        this.p = 0;
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (!this.g.d(dm3.n(((i2c) arrayList.get(i)).peer))) {
                if (r3.date <= this.o) {
                    return;
                } else {
                    this.p++;
                }
            }
        }
    }

    public final void b(cee ceeVar) {
        if (this.m || this.n || ceeVar.i3.M0() + 10 <= ceeVar.j3.H.size()) {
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
                i2c i2cVar = (i2c) arrayList2.get(i);
                long n = dm3.n(i2cVar.peer);
                if (!this.g.d(n)) {
                    TLRPC.User b2 = kq7.w1(this.d).b2(Long.valueOf(i2cVar.requested_by));
                    boolean z = !i2cVar.visible;
                    boolean z2 = i < size + (-1);
                    int i2 = ps2.b;
                    lce M = lce.M(ps2.class);
                    M.H = new os2(n, b2, z);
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
        arrayList.add(lce.p(29));
    }

    public final void d() {
        if (this.m || this.n || !yg2.y(27, this.f)) {
            return;
        }
        this.m = true;
        kq7 w1 = kq7.w1(this.d);
        String str = this.k;
        nt2 nt2Var = new nt2(this, (byte) 1);
        p0d p0dVar = new p0d();
        p0dVar.community = w1.j1(this.e);
        p0dVar.offset = str;
        p0dVar.limit = 100;
        w1.getConnectionsManager().sendRequestTyped(p0dVar, new oc((byte) 0), new en7(w1, nt2Var, (byte) 2));
    }

    public final void e() {
        int i = this.d;
        long currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        this.o = currentTime;
        kq7.w1(i).d4.edit().putLong("community_requests_last_view_time_" + this.e, currentTime).apply();
        a();
    }

    public final void f(boolean z, boolean z2) {
        TextView textView;
        if (this.q == null && this.r == 0) {
            byte b = 0;
            if (z2) {
                df M = dl.M(this.a, this.b, qo6.M0(z ? 2131751906 : 2131751858, null), an.X2(qo6.G(this.l, z ? "CommunityAddAllChatsMessage" : "CommunityDeclineAllMessage", new Object[0])), qo6.M0(z ? 2131754479 : 2131751527, null), new lfe((byte) 13, this, z));
                M.show();
                if (z || (textView = (TextView) M.d(-1)) == null) {
                    return;
                }
                qsd.X(textView, ord.k7, null);
                return;
            }
            ot2 ot2Var = this.i;
            if (ot2Var != null) {
                ot2Var.run();
            }
            this.i = null;
            df dfVar = new df(3, this.b, this.a);
            this.q = dfVar;
            dfVar.setOnCancelListener(new tu0(this, (byte) 8));
            this.q.r(500L);
            kq7 w1 = kq7.w1(this.d);
            nt2 nt2Var = new nt2(this, b);
            q0d q0dVar = new q0d();
            long j = this.e;
            q0dVar.community = w1.j1(j);
            q0dVar.reject = !z;
            this.r = w1.getConnectionsManager().sendRequestTyped(q0dVar, new oc(b), new b55((Object) w1, j, (Object) nt2Var, (byte) 2));
        }
    }

    public final void g(long j, boolean z) {
        int i;
        this.g.k(j, null);
        this.l--;
        a();
        pt2 pt2Var = this.h;
        if (pt2Var != null) {
            pt2Var.T();
        }
        int i2 = z ? 2131751803 : 2131751802;
        int i3 = this.d;
        SpannableStringBuilder X2 = an.X2(qo6.a0(null, null, i2, dm3.r(i3, j)));
        ot2 ot2Var = this.i;
        if (ot2Var != null) {
            ot2Var.run();
        }
        this.i = new ot2((Object) this, j, z, (byte) 0);
        krd krdVar = this.b;
        Context context = this.a;
        p51 p51Var = new p51(krdVar, context, false);
        TLObject f2 = kq7.w1(i3).f2(j);
        bf0 bf0Var = p51Var.a;
        if (f2 != null) {
            bf0Var.setCount(1);
            bf0Var.b(0, mfe.w0, f2);
            i = 1;
        } else {
            i = 0;
        }
        bf0Var.setTranslationX(an.M(7.0f));
        bf0Var.setScaleX(1.333f);
        bf0Var.setScaleY(1.333f);
        bf0Var.a(false);
        pj6 pj6Var = p51Var.b;
        pj6Var.setSingleLine(false);
        pj6Var.setMaxLines(2);
        pj6Var.setTextSize(1, 14.0f);
        pj6Var.setText(X2);
        if (pj6Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            int M = an.M(74 - ((3 - i) * 12));
            if (qo6.a0) {
                ((ViewGroup.MarginLayoutParams) pj6Var.getLayoutParams()).rightMargin = M;
            } else {
                ((ViewGroup.MarginLayoutParams) pj6Var.getLayoutParams()).leftMargin = M;
            }
        }
        if (qo6.a0) {
            bf0Var.setTranslationX(an.M(32 - ((i - 1) * 12)));
        }
        o51 o51Var = new o51(krdVar, context, true, true);
        o51Var.e(qo6.M0(2131743334, null));
        o51Var.b = new hv(this, j, (byte) 11);
        o51Var.c = this.i;
        p51Var.setButton(o51Var);
        this.c.b(p51Var, 5000).j();
    }
}
