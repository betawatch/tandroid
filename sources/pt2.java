// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class pt2 implements ms2 {
    public final Context a;
    public final bqd b;
    public final w51 c;
    public final int d;
    public final long e;
    public final TLRPC.Chat f;
    public ot2 h;
    public nt2 i;
    public String k;
    public int l;
    public boolean m;
    public boolean n;
    public long o;
    public int p;
    public df q;
    public int r;
    public final dv6 g = new dv6();
    public final ArrayList j = new ArrayList();

    public pt2(Context context, bqd bqdVar, w51 w51Var, int i, long j) {
        this.a = context;
        this.b = bqdVar;
        this.c = w51Var;
        this.d = i;
        this.e = j;
        this.f = wp7.w1(i).O0(Long.valueOf(j));
        this.o = wp7.w1(i).d4.getLong(cz6.m(j, "community_requests_last_view_time_"), 0L);
    }

    public final void a() {
        this.p = 0;
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (!this.g.d(cm3.n(((b1c) arrayList.get(i)).peer))) {
                if (r3.date <= this.o) {
                    return;
                } else {
                    this.p++;
                }
            }
        }
    }

    public final void b(qce qceVar) {
        if (this.m || this.n || qceVar.i3.M0() + 10 <= qceVar.j3.H.size()) {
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
                b1c b1cVar = (b1c) arrayList2.get(i);
                long n = cm3.n(b1cVar.peer);
                if (!this.g.d(n)) {
                    TLRPC.User b2 = wp7.w1(this.d).b2(Long.valueOf(b1cVar.requested_by));
                    boolean z = !b1cVar.visible;
                    boolean z2 = i < size + (-1);
                    int i2 = os2.b;
                    zae M = zae.M(os2.class);
                    M.H = new ns2(n, b2, z);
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
        arrayList.add(zae.p(29));
    }

    public final void d() {
        if (this.m || this.n || !xg2.y(27, this.f)) {
            return;
        }
        this.m = true;
        wp7 w1 = wp7.w1(this.d);
        String str = this.k;
        mt2 mt2Var = new mt2(this, (byte) 1);
        hzc hzcVar = new hzc();
        hzcVar.community = w1.j1(this.e);
        hzcVar.offset = str;
        hzcVar.limit = 100;
        w1.getConnectionsManager().sendRequestTyped(hzcVar, new oc((byte) 0), new pm7(w1, mt2Var, (byte) 2));
    }

    public final void e() {
        int i = this.d;
        long currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        this.o = currentTime;
        wp7.w1(i).d4.edit().putLong("community_requests_last_view_time_" + this.e, currentTime).apply();
        a();
    }

    public final void f(boolean z, boolean z2) {
        TextView textView;
        if (this.q == null && this.r == 0) {
            byte b = 0;
            if (z2) {
                df M = dl.M(this.a, this.b, oo6.M0(z ? 2131751906 : 2131751858, null), an.X2(oo6.G(this.l, z ? "CommunityAddAllChatsMessage" : "CommunityDeclineAllMessage", new Object[0])), oo6.M0(z ? 2131754479 : 2131751527, null), new zde((byte) 13, this, z));
                M.show();
                if (z || (textView = (TextView) M.d(-1)) == null) {
                    return;
                }
                hrd.X(textView, fqd.k7, null);
                return;
            }
            nt2 nt2Var = this.i;
            if (nt2Var != null) {
                nt2Var.run();
            }
            this.i = null;
            df dfVar = new df(3, this.b, this.a);
            this.q = dfVar;
            dfVar.setOnCancelListener(new tu0(this, (byte) 8));
            this.q.r(500L);
            wp7 w1 = wp7.w1(this.d);
            mt2 mt2Var = new mt2(this, b);
            izc izcVar = new izc();
            long j = this.e;
            izcVar.community = w1.j1(j);
            izcVar.reject = !z;
            this.r = w1.getConnectionsManager().sendRequestTyped(izcVar, new oc(b), new a55((Object) w1, j, (Object) mt2Var, (byte) 2));
        }
    }

    public final void g(long j, boolean z) {
        int i;
        this.g.k(j, null);
        this.l--;
        a();
        ot2 ot2Var = this.h;
        if (ot2Var != null) {
            ot2Var.T();
        }
        int i2 = z ? 2131751803 : 2131751802;
        int i3 = this.d;
        SpannableStringBuilder X2 = an.X2(oo6.a0(null, null, i2, cm3.r(i3, j)));
        nt2 nt2Var = this.i;
        if (nt2Var != null) {
            nt2Var.run();
        }
        this.i = new nt2((Object) this, j, z, (byte) 0);
        bqd bqdVar = this.b;
        Context context = this.a;
        o51 o51Var = new o51(bqdVar, context, false);
        TLObject f2 = wp7.w1(i3).f2(j);
        bf0 bf0Var = o51Var.a;
        if (f2 != null) {
            bf0Var.setCount(1);
            bf0Var.b(0, aee.w0, f2);
            i = 1;
        } else {
            i = 0;
        }
        bf0Var.setTranslationX(an.M(7.0f));
        bf0Var.setScaleX(1.333f);
        bf0Var.setScaleY(1.333f);
        bf0Var.a(false);
        nj6 nj6Var = o51Var.b;
        nj6Var.setSingleLine(false);
        nj6Var.setMaxLines(2);
        nj6Var.setTextSize(1, 14.0f);
        nj6Var.setText(X2);
        if (nj6Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            int M = an.M(74 - ((3 - i) * 12));
            if (oo6.a0) {
                ((ViewGroup.MarginLayoutParams) nj6Var.getLayoutParams()).rightMargin = M;
            } else {
                ((ViewGroup.MarginLayoutParams) nj6Var.getLayoutParams()).leftMargin = M;
            }
        }
        if (oo6.a0) {
            bf0Var.setTranslationX(an.M(32 - ((i - 1) * 12)));
        }
        n51 n51Var = new n51(bqdVar, context, true, true);
        n51Var.e(oo6.M0(2131743334, null));
        n51Var.b = new hv((Object) this, j, (byte) 11);
        n51Var.c = this.i;
        o51Var.setButton(n51Var);
        this.c.b(o51Var, 5000).j();
    }
}
