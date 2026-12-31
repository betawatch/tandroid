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
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class e34 extends qb9 {
    public ly3 I;
    public boolean J;
    public int K;
    public int L;
    public boolean O;
    public final /* synthetic */ w34 P;
    public final Context c;
    public final boolean d;
    public final g34 e;
    public final int f;
    public int h;
    public s8d n;
    public String r;
    public boolean s;
    public boolean w;
    public String x;
    public final ArrayList y = new ArrayList();
    public final HashMap H = new HashMap();
    public int M = -1;
    public int N = -1;

    public e34(w34 w34Var, Context context, boolean z, int i) {
        this.P = w34Var;
        this.c = context;
        this.d = z;
        this.f = i;
        this.e = z ? null : new g34(w34Var, context);
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        return rc9Var.f == 0;
    }

    public final void E(String str, String str2, boolean z, boolean z2, boolean z3, String str3, TLObject tLObject) {
        w34 w34Var = this.P;
        q14 q14Var = w34Var.l0;
        HashMap hashMap = w34Var.p0;
        e34 e34Var = w34Var.r0;
        if (str == null || !str.equals(this.x)) {
            return;
        }
        this.h = 0;
        if (z3 && (!(tLObject instanceof kld) || ((kld) tLObject).results.isEmpty())) {
            F(str, str2, z, z2, false);
            return;
        }
        HashMap hashMap2 = this.H;
        boolean z4 = this.d;
        ArrayList arrayList = this.y;
        if (!z4 && TextUtils.isEmpty(str2)) {
            arrayList.clear();
            hashMap2.clear();
            w34Var.s0.d(false);
        }
        if (tLObject instanceof kld) {
            int size = arrayList.size();
            kld kldVar = (kld) tLObject;
            if (!hashMap.containsKey(str3)) {
                hashMap.put(str3, kldVar);
            }
            if (!z3 && kldVar.cache_time != 0) {
                wi7.c0(w34Var.g1).B1(str3, kldVar);
            }
            this.r = kldVar.next_offset;
            int i = 0;
            for (int i2 = 0; i2 < kldVar.results.size(); i2++) {
                pmb pmbVar = kldVar.results.get(i2);
                if (!hashMap2.containsKey(pmbVar.id)) {
                    pmbVar.query_id = kldVar.query_id;
                    arrayList.add(pmbVar);
                    hashMap2.put(pmbVar.id, pmbVar);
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
                            e34Var.getClass();
                            g(i3 + size);
                            int i4 = this.L;
                            e34Var.getClass();
                            p(i4 + size + 1, i);
                        } else {
                            e34Var.getClass();
                            p(i3, i + 1);
                        }
                    } else {
                        if (size != 0) {
                            g(size);
                        }
                        e34Var.getClass();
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
        if (q14Var.getAdapter() != this) {
            q14Var.setAdapter(this);
        }
        if (z2 && !TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            w34Var.m0.g1(0, 0);
            w34Var.C(2);
        }
    }

    public final void F(final String str, final String str2, final boolean z, final boolean z2, final boolean z3) {
        w34 w34Var = this.P;
        HashMap hashMap = w34Var.p0;
        q14 q14Var = w34Var.l0;
        o14 o14Var = w34Var.s0;
        int i = w34Var.g1;
        int i2 = this.h;
        if (i2 != 0) {
            if (i2 >= 0) {
                ConnectionsManager.getInstance(i).cancelRequest(this.h, true);
            }
            this.h = 0;
        }
        this.x = str;
        this.w = z2;
        g34 g34Var = this.e;
        if (g34Var != null) {
            g34Var.c(z2);
        }
        TLObject g2 = gg7.w1(i).g2(gg7.w1(i).u3);
        boolean z4 = g2 instanceof s8d;
        boolean z5 = this.d;
        if (!z4) {
            if (z) {
                if (!this.J) {
                    this.J = true;
                    n5e n5eVar = new n5e();
                    n5eVar.username = gg7.w1(i).u3;
                    ConnectionsManager.getInstance(i).sendRequest(n5eVar, new hg(this, (byte) 24));
                }
                if (z5) {
                    return;
                }
                o14Var.d(true);
                return;
            }
            return;
        }
        if (!z5 && TextUtils.isEmpty(str2)) {
            o14Var.d(true);
        }
        this.n = (s8d) g2;
        final String p = zo6.p("gif_search_", str, "_", str2);
        RequestDelegate requestDelegate = new RequestDelegate() { // from class: c34
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, jxb jxbVar) {
                final e34 e34Var = e34.this;
                final String str3 = str;
                final String str4 = str2;
                final boolean z6 = z;
                final boolean z7 = z2;
                final boolean z8 = z3;
                final String str5 = p;
                pm.h3(new Runnable() { // from class: d34
                    @Override // java.lang.Runnable
                    public final void run() {
                        e34.this.E(str3, str4, z6, z7, z8, str5, tLObject);
                    }
                });
            }
        };
        if (!z3 && !z5 && z2 && TextUtils.isEmpty(str2)) {
            this.y.clear();
            this.H.clear();
            if (q14Var.getAdapter() != this) {
                q14Var.setAdapter(this);
            }
            f();
            w34Var.m0.g1(0, 0);
            w34Var.C(2);
        }
        if (z3 && hashMap.containsKey(p)) {
            E(str, str2, z, z2, true, p, (TLObject) hashMap.get(p));
            return;
        }
        if (((ArrayList) w34Var.o0.b).contains(p)) {
            return;
        }
        if (z3) {
            this.h = -1;
            wi7.c0(i).P(p, requestDelegate);
            return;
        }
        sae saeVar = new sae();
        if (str == null) {
            str = "";
        }
        saeVar.query = str;
        saeVar.bot = gg7.w1(i).u1(this.n);
        saeVar.offset = str2;
        saeVar.peer = new p4c();
        this.h = ConnectionsManager.getInstance(i).sendRequest(saeVar, requestDelegate);
    }

    public final void G(String str, boolean z) {
        w34 w34Var = this.P;
        q14 q14Var = w34Var.l0;
        int i = w34Var.g1;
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
        g34 g34Var = this.e;
        if (g34Var != null) {
            g34Var.c(false);
        }
        ly3 ly3Var = this.I;
        if (ly3Var != null) {
            pm.r(ly3Var);
        }
        if (!TextUtils.isEmpty(str)) {
            String lowerCase = str.toLowerCase();
            this.x = lowerCase;
            if (TextUtils.isEmpty(lowerCase)) {
                return;
            }
            ly3 ly3Var2 = new ly3(this, str, (byte) 8);
            this.I = ly3Var2;
            pm.i3(ly3Var2, z ? 300L : 0L);
            return;
        }
        this.x = null;
        if (this.O) {
            F("", "", true, true, true);
            return;
        }
        int currentPosition = w34Var.t0.getCurrentPosition();
        if (currentPosition != w34Var.v0 && currentPosition != w34Var.w0) {
            H((String) gg7.w1(i).D3.get(currentPosition - w34Var.x0));
            return;
        }
        vb9 adapter = q14Var.getAdapter();
        e34 e34Var = w34Var.r0;
        if (adapter != e34Var) {
            q14Var.setAdapter(e34Var);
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

    @Override // vb9
    public final int b() {
        return this.K;
    }

    @Override // vb9
    public final int d(int i) {
        return this.d ? i == this.M ? 2 : 0 : this.y.isEmpty() ? 3 : 0;
    }

    @Override // vb9
    public final void f() {
        int i;
        w34 w34Var = this.P;
        q14 q14Var = w34Var.l0;
        if (this.d && (i = this.f) != 0) {
            if (i == Integer.MAX_VALUE) {
                this.L = w34Var.m1.size();
            } else {
                f34 f34Var = w34Var.m0;
                if (q14Var.getMeasuredWidth() != 0) {
                    int measuredWidth = q14Var.getMeasuredWidth();
                    int i2 = f34Var.J;
                    int M = pm.M(100.0f);
                    this.L = 0;
                    int size = w34Var.m1.size();
                    int i3 = i2;
                    int i4 = 0;
                    int i5 = 0;
                    for (int i6 = 0; i6 < size; i6++) {
                        TLRPC.Document document = (TLRPC.Document) w34Var.m1.get(i6);
                        xpa A1 = h94.A1(f34Var.D1(document, document.attributes));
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

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        if (rc9Var.f != 0) {
            return;
        }
        dx2 dx2Var = (dx2) rc9Var.a;
        int i2 = this.N;
        if (i2 >= 0 && i >= i2) {
            dx2Var.e((pmb) this.y.get(i - i2), this.n, true, false, false, true);
            return;
        }
        TLRPC.Document document = (TLRPC.Document) this.P.m1.get(i);
        dx2Var.getClass();
        dx2Var.d(0, "gif" + document, document);
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        View view;
        if (i != 0) {
            w34 w34Var = this.P;
            if (i == 1) {
                view = new View(w34Var.getContext());
                view.setLayoutParams(new dc9(-1, w34Var.f1));
            } else if (i != 2) {
                dc9 dc9Var = new dc9(-1, -2);
                view = this.e;
                view.setLayoutParams(dc9Var);
            } else {
                n6b n6bVar = new n6b(this.c, false, false, w34Var.d2, w34Var.l2);
                n6bVar.a(0, rf6.M0(2131750757, null));
                dc9 dc9Var2 = new dc9(-1, -2);
                ((ViewGroup.MarginLayoutParams) dc9Var2).topMargin = pm.M(2.5f);
                ((ViewGroup.MarginLayoutParams) dc9Var2).bottomMargin = pm.M(5.5f);
                n6bVar.setLayoutParams(dc9Var2);
                view = n6bVar;
            }
        } else {
            dx2 dx2Var = new dx2(this.c);
            dx2Var.setIsKeyboard(true);
            dx2Var.setCanPreviewGif(true);
            view = dx2Var;
        }
        return new bb9(view);
    }
}
