// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class m14 extends z79 {
    public yw3 I;
    public boolean J;
    public int K;
    public int L;
    public boolean O;
    public final /* synthetic */ d24 P;
    public final Context c;
    public final boolean d;
    public final n14 e;
    public final int f;
    public int h;
    public w8d n;
    public String r;
    public boolean s;
    public boolean w;
    public String x;
    public final ArrayList y = new ArrayList();
    public final HashMap H = new HashMap();
    public int M = -1;
    public int N = -1;

    public m14(d24 d24Var, Context context, boolean z, int i) {
        this.P = d24Var;
        this.c = context;
        this.d = z;
        this.f = i;
        this.e = z ? null : new n14(d24Var, context);
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        return z89Var.f == 0;
    }

    public final void E(String str, String str2, boolean z, boolean z2, boolean z3, String str3, TLObject tLObject) {
        d24 d24Var = this.P;
        a04 a04Var = d24Var.l0;
        HashMap hashMap = d24Var.p0;
        m14 m14Var = d24Var.r0;
        if (str == null || !str.equals(this.x)) {
            return;
        }
        this.h = 0;
        if (z3 && (!(tLObject instanceof old) || ((old) tLObject).results.isEmpty())) {
            F(str, str2, z, z2, false);
            return;
        }
        HashMap hashMap2 = this.H;
        boolean z4 = this.d;
        ArrayList arrayList = this.y;
        if (!z4 && TextUtils.isEmpty(str2)) {
            arrayList.clear();
            hashMap2.clear();
            d24Var.s0.d(false);
        }
        if (tLObject instanceof old) {
            int size = arrayList.size();
            old oldVar = (old) tLObject;
            if (!hashMap.containsKey(str3)) {
                hashMap.put(str3, oldVar);
            }
            if (!z3 && oldVar.cache_time != 0) {
                hg7.c0(d24Var.g1).B1(str3, oldVar);
            }
            this.r = oldVar.next_offset;
            int i = 0;
            for (int i2 = 0; i2 < oldVar.results.size(); i2++) {
                ghb ghbVar = oldVar.results.get(i2);
                if (!hashMap2.containsKey(ghbVar.id)) {
                    ghbVar.query_id = oldVar.query_id;
                    arrayList.add(ghbVar);
                    hashMap2.put(ghbVar.id, ghbVar);
                    i++;
                }
            }
            this.s = size == arrayList.size() || TextUtils.isEmpty(this.r);
            if (i != 0) {
                if (z2 && size == 0) {
                    f();
                } else {
                    I();
                    if (z4) {
                        int i3 = this.L;
                        if (size != 0) {
                            m14Var.getClass();
                            g(i3 + size);
                            int i4 = this.L;
                            m14Var.getClass();
                            p(i4 + size + 1, i);
                        } else {
                            m14Var.getClass();
                            p(i3, i + 1);
                        }
                    } else {
                        if (size != 0) {
                            g(size);
                        }
                        m14Var.getClass();
                        p(size, i);
                    }
                }
            } else if (arrayList.isEmpty()) {
                f();
            }
        } else {
            f();
        }
        if (z4) {
            return;
        }
        if (a04Var.getAdapter() != this) {
            a04Var.setAdapter(this);
        }
        if (z2 && !TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            d24Var.m0.g1(0, 0);
            d24Var.C(2);
        }
    }

    public final void F(final String str, final String str2, final boolean z, final boolean z2, final boolean z3) {
        d24 d24Var = this.P;
        HashMap hashMap = d24Var.p0;
        a04 a04Var = d24Var.l0;
        yz3 yz3Var = d24Var.s0;
        int i = d24Var.g1;
        int i2 = this.h;
        if (i2 != 0) {
            if (i2 >= 0) {
                ConnectionsManager.getInstance(i).cancelRequest(this.h, true);
            }
            this.h = 0;
        }
        this.x = str;
        this.w = z2;
        n14 n14Var = this.e;
        if (n14Var != null) {
            n14Var.c(z2);
        }
        TLObject g2 = rd7.w1(i).g2(rd7.w1(i).u3);
        boolean z4 = g2 instanceof w8d;
        boolean z5 = this.d;
        if (!z4) {
            if (z) {
                if (!this.J) {
                    this.J = true;
                    s5e s5eVar = new s5e();
                    s5eVar.username = rd7.w1(i).u3;
                    ConnectionsManager.getInstance(i).sendRequest(s5eVar, new jg(this, (byte) 24));
                }
                if (z5) {
                    return;
                }
                yz3Var.d(true);
                return;
            }
            return;
        }
        if (!z5 && TextUtils.isEmpty(str2)) {
            yz3Var.d(true);
        }
        this.n = (w8d) g2;
        final String q = tm6.q("gif_search_", str, "_", str2);
        RequestDelegate requestDelegate = new RequestDelegate() { // from class: k14
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, bvb bvbVar) {
                final m14 m14Var = m14.this;
                final String str3 = str;
                final String str4 = str2;
                final boolean z6 = z;
                final boolean z7 = z2;
                final boolean z8 = z3;
                final String str5 = q;
                pm.h3(new Runnable() { // from class: l14
                    @Override // java.lang.Runnable
                    public final void run() {
                        m14.this.E(str3, str4, z6, z7, z8, str5, tLObject);
                    }
                });
            }
        };
        if (!z3 && !z5 && z2 && TextUtils.isEmpty(str2)) {
            this.y.clear();
            this.H.clear();
            if (a04Var.getAdapter() != this) {
                a04Var.setAdapter(this);
            }
            f();
            d24Var.m0.g1(0, 0);
            d24Var.C(2);
        }
        if (z3 && hashMap.containsKey(q)) {
            E(str, str2, z, z2, true, q, (TLObject) hashMap.get(q));
            return;
        }
        if (((ArrayList) d24Var.o0.b).contains(q)) {
            return;
        }
        if (z3) {
            this.h = -1;
            hg7.c0(i).P(q, requestDelegate);
            return;
        }
        xae xaeVar = new xae();
        if (str == null) {
            str = "";
        }
        xaeVar.query = str;
        xaeVar.bot = rd7.w1(i).u1(this.n);
        xaeVar.offset = str2;
        xaeVar.peer = new z2c();
        this.h = ConnectionsManager.getInstance(i).sendRequest(xaeVar, requestDelegate);
    }

    public final void G(String str, boolean z) {
        d24 d24Var = this.P;
        a04 a04Var = d24Var.l0;
        int i = d24Var.g1;
        if (this.d) {
            return;
        }
        int i2 = this.h;
        if (i2 != 0) {
            if (i2 >= 0) {
                ConnectionsManager.getInstance(i).cancelRequest(this.h, true);
            }
            this.h = 0;
        }
        this.w = false;
        n14 n14Var = this.e;
        if (n14Var != null) {
            n14Var.c(false);
        }
        yw3 yw3Var = this.I;
        if (yw3Var != null) {
            pm.r(yw3Var);
        }
        if (!TextUtils.isEmpty(str)) {
            String lowerCase = str.toLowerCase();
            this.x = lowerCase;
            if (TextUtils.isEmpty(lowerCase)) {
                return;
            }
            yw3 yw3Var2 = new yw3(this, str, (byte) 8);
            this.I = yw3Var2;
            pm.i3(yw3Var2, z ? 300L : 0L);
            return;
        }
        this.x = null;
        if (this.O) {
            F("", "", true, true, true);
            return;
        }
        int currentPosition = d24Var.t0.getCurrentPosition();
        if (currentPosition != d24Var.v0 && currentPosition != d24Var.w0) {
            H((String) rd7.w1(i).D3.get(currentPosition - d24Var.x0));
            return;
        }
        d89 adapter = a04Var.getAdapter();
        m14 m14Var = d24Var.r0;
        if (adapter != m14Var) {
            a04Var.setAdapter(m14Var);
        }
    }

    public final void H(String str) {
        if (this.w && TextUtils.equals(this.x, str)) {
            this.P.m0.g1(0, 0);
        } else {
            F(str, "", true, true, true);
        }
    }

    public final void I() {
        this.M = -1;
        this.N = -1;
        this.K = 0;
        boolean z = this.d;
        if (z) {
            this.K = this.L;
        }
        ArrayList arrayList = this.y;
        if (arrayList.isEmpty()) {
            if (z) {
                return;
            }
            this.K++;
            return;
        }
        if (z && this.L > 0) {
            int i = this.K;
            this.K = i + 1;
            this.M = i;
        }
        int i2 = this.K;
        this.N = i2;
        this.K = arrayList.size() + i2;
    }

    @Override // d89
    public final int b() {
        return this.K;
    }

    @Override // d89
    public final int d(int i) {
        return this.d ? i == this.M ? 2 : 0 : this.y.isEmpty() ? 3 : 0;
    }

    @Override // d89
    public final void f() {
        int i;
        d24 d24Var = this.P;
        a04 a04Var = d24Var.l0;
        if (this.d && (i = this.f) != 0) {
            if (i == Integer.MAX_VALUE) {
                this.L = d24Var.m1.size();
            } else {
                ax3 ax3Var = d24Var.m0;
                if (a04Var.getMeasuredWidth() != 0) {
                    int measuredWidth = a04Var.getMeasuredWidth();
                    int i2 = ax3Var.J;
                    int M = pm.M(100.0f);
                    this.L = 0;
                    int size = d24Var.m1.size();
                    int i3 = i2;
                    int i4 = 0;
                    int i5 = 0;
                    for (int i6 = 0; i6 < size; i6++) {
                        dsb dsbVar = (dsb) d24Var.m1.get(i6);
                        ala A1 = p74.A1(ax3Var.D1(dsbVar, dsbVar.attributes));
                        int min = Math.min(i2, (int) Math.floor((((A1.a / A1.b) * M) / measuredWidth) * i2));
                        if (i3 < min) {
                            this.L += i4;
                            i5++;
                            if (i5 == i) {
                                break;
                            }
                            i3 = i2;
                            i4 = 0;
                        }
                        i4++;
                        i3 -= min;
                    }
                    if (i5 < i) {
                        this.L += i4;
                    }
                }
            }
        }
        I();
        super.f();
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        if (z89Var.f != 0) {
            return;
        }
        ew2 ew2Var = (ew2) z89Var.a;
        int i2 = this.N;
        if (i2 >= 0 && i >= i2) {
            ew2Var.e((ghb) this.y.get(i - i2), this.n, true, false, false, true);
            return;
        }
        dsb dsbVar = (dsb) this.P.m1.get(i);
        ew2Var.getClass();
        ew2Var.d(0, dsbVar, "gif" + dsbVar);
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        View view;
        if (i != 0) {
            d24 d24Var = this.P;
            if (i == 1) {
                view = new View(d24Var.getContext());
                view.setLayoutParams(new l89(-1, d24Var.f1));
            } else if (i != 2) {
                l89 l89Var = new l89(-1, -2);
                view = this.e;
                view.setLayoutParams(l89Var);
            } else {
                n1b n1bVar = new n1b(this.c, false, false, d24Var.d2, d24Var.l2);
                n1bVar.a(0, md6.M0(2131750757, null));
                l89 l89Var2 = new l89(-1, -2);
                ((ViewGroup.MarginLayoutParams) l89Var2).topMargin = pm.M(2.5f);
                ((ViewGroup.MarginLayoutParams) l89Var2).bottomMargin = pm.M(5.5f);
                n1bVar.setLayoutParams(l89Var2);
                view = n1bVar;
            }
        } else {
            ew2 ew2Var = new ew2(this.c);
            ew2Var.setIsKeyboard(true);
            ew2Var.setCanPreviewGif(true);
            view = ew2Var;
        }
        return new k79(view);
    }
}
