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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class n84 extends on9 {
    public d34 I;
    public boolean J;
    public int K;
    public int L;
    public boolean O;
    public final /* synthetic */ i94 P;
    public final Context c;
    public final boolean d;
    public final p84 e;
    public final int f;
    public int h;
    public TLRPC.User n;
    public String r;
    public boolean s;
    public boolean w;
    public String x;
    public final ArrayList y = new ArrayList();
    public final HashMap H = new HashMap();
    public int M = -1;
    public int N = -1;

    public n84(i94 i94Var, Context context, boolean z, int i) {
        this.P = i94Var;
        this.c = context;
        this.d = z;
        this.f = i;
        this.e = z ? null : new p84(i94Var, context);
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return qo9Var.f == 0;
    }

    public final void E(String str, String str2, boolean z, boolean z2, boolean z3, String str3, TLObject tLObject) {
        i94 i94Var = this.P;
        n64 n64Var = i94Var.l0;
        HashMap hashMap = i94Var.p0;
        n84 n84Var = i94Var.r0;
        if (str == null || !str.equals(this.x)) {
            return;
        }
        this.h = 0;
        if (z3 && (!(tLObject instanceof TLRPC.messages_BotResults) || ((TLRPC.messages_BotResults) tLObject).results.isEmpty())) {
            F(str, str2, z, z2, false);
            return;
        }
        HashMap hashMap2 = this.H;
        boolean z4 = this.d;
        ArrayList arrayList = this.y;
        if (!z4 && TextUtils.isEmpty(str2)) {
            arrayList.clear();
            hashMap2.clear();
            i94Var.s0.d(false);
        }
        if (tLObject instanceof TLRPC.messages_BotResults) {
            int size = arrayList.size();
            TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
            if (!hashMap.containsKey(str3)) {
                hashMap.put(str3, messages_botresults);
            }
            if (!z3 && messages_botresults.cache_time != 0) {
                ms7.b0(i94Var.g1).A1(str3, messages_botresults);
            }
            this.r = messages_botresults.next_offset;
            int i = 0;
            for (int i2 = 0; i2 < messages_botresults.results.size(); i2++) {
                TLRPC.BotInlineResult botInlineResult = messages_botresults.results.get(i2);
                if (!hashMap2.containsKey(botInlineResult.id)) {
                    botInlineResult.query_id = messages_botresults.query_id;
                    arrayList.add(botInlineResult);
                    hashMap2.put(botInlineResult.id, botInlineResult);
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
                            n84Var.getClass();
                            g(i3 + size);
                            int i4 = this.L;
                            n84Var.getClass();
                            p(i4 + size + 1, i);
                        } else {
                            n84Var.getClass();
                            p(i3, i + 1);
                        }
                    } else {
                        if (size != 0) {
                            g(size);
                        }
                        n84Var.getClass();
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
        if (n64Var.getAdapter() != this) {
            n64Var.setAdapter(this);
        }
        if (z2 && !TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            i94Var.m0.g1(0, 0);
            i94Var.C(2);
        }
    }

    public final void F(final String str, final String str2, final boolean z, final boolean z2, final boolean z3) {
        i94 i94Var = this.P;
        HashMap hashMap = i94Var.p0;
        n64 n64Var = i94Var.l0;
        p64 p64Var = i94Var.s0;
        int i = i94Var.g1;
        int i2 = this.h;
        if (i2 != 0) {
            if (i2 >= 0) {
                ConnectionsManager.getInstance(i).cancelRequest(this.h, true);
            }
            this.h = 0;
        }
        this.x = str;
        this.w = z2;
        p84 p84Var = this.e;
        if (p84Var != null) {
            p84Var.a(z2);
        }
        TLObject g2 = wp7.w1(i).g2(wp7.w1(i).u3);
        boolean z4 = g2 instanceof TLRPC.User;
        boolean z5 = this.d;
        if (!z4) {
            if (z) {
                if (!this.J) {
                    this.J = true;
                    f0d f0dVar = new f0d();
                    f0dVar.username = wp7.w1(i).u3;
                    ConnectionsManager.getInstance(i).sendRequest(f0dVar, new sg(this, (byte) 24));
                }
                if (z5) {
                    return;
                }
                p64Var.d(true);
                return;
            }
            return;
        }
        if (!z5 && TextUtils.isEmpty(str2)) {
            p64Var.d(true);
        }
        this.n = (TLRPC.User) g2;
        final String o = cz6.o("gif_search_", str, "_", str2);
        RequestDelegate requestDelegate = new RequestDelegate() { // from class: l84
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                final n84 n84Var = n84.this;
                final String str3 = str;
                final String str4 = str2;
                final boolean z6 = z;
                final boolean z7 = z2;
                final boolean z8 = z3;
                final String str5 = o;
                an.h3(new Runnable() { // from class: m84
                    @Override // java.lang.Runnable
                    public final void run() {
                        n84.this.E(str3, str4, z6, z7, z8, str5, tLObject);
                    }
                });
            }
        };
        if (!z3 && !z5 && z2 && TextUtils.isEmpty(str2)) {
            this.y.clear();
            this.H.clear();
            if (n64Var.getAdapter() != this) {
                n64Var.setAdapter(this);
            }
            f();
            i94Var.m0.g1(0, 0);
            i94Var.C(2);
        }
        if (z3 && hashMap.containsKey(o)) {
            E(str, str2, z, z2, true, o, (TLObject) hashMap.get(o));
            return;
        }
        if (i94Var.o0.a.contains(o)) {
            return;
        }
        if (z3) {
            this.h = -1;
            ms7.b0(i).O(o, requestDelegate);
            return;
        }
        n5d n5dVar = new n5d();
        if (str == null) {
            str = "";
        }
        n5dVar.query = str;
        n5dVar.bot = wp7.w1(i).u1(this.n);
        n5dVar.offset = str2;
        n5dVar.peer = new TLRPC.TL_inputPeerEmpty();
        this.h = ConnectionsManager.getInstance(i).sendRequest(n5dVar, requestDelegate);
    }

    public final void G(String str, boolean z) {
        i94 i94Var = this.P;
        n64 n64Var = i94Var.l0;
        int i = i94Var.g1;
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
        p84 p84Var = this.e;
        if (p84Var != null) {
            p84Var.a(false);
        }
        d34 d34Var = this.I;
        if (d34Var != null) {
            an.r(d34Var);
        }
        if (!TextUtils.isEmpty(str)) {
            String lowerCase = str.toLowerCase();
            this.x = lowerCase;
            if (TextUtils.isEmpty(lowerCase)) {
                return;
            }
            d34 d34Var2 = new d34(this, str, (byte) 8);
            this.I = d34Var2;
            an.i3(d34Var2, z ? 300L : 0L);
            return;
        }
        this.x = null;
        if (this.O) {
            F("", "", true, true, true);
            return;
        }
        int currentPosition = i94Var.t0.getCurrentPosition();
        if (currentPosition != i94Var.v0 && currentPosition != i94Var.w0) {
            H((String) wp7.w1(i).D3.get(currentPosition - i94Var.x0));
            return;
        }
        un9 adapter = n64Var.getAdapter();
        n84 n84Var = i94Var.r0;
        if (adapter != n84Var) {
            n64Var.setAdapter(n84Var);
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

    @Override // un9
    public final int b() {
        return this.K;
    }

    @Override // un9
    public final int d(int i) {
        return this.d ? i == this.M ? 2 : 0 : this.y.isEmpty() ? 3 : 0;
    }

    @Override // un9
    public final void f() {
        int i;
        i94 i94Var = this.P;
        n64 n64Var = i94Var.l0;
        if (this.d && (i = this.f) != 0) {
            if (i == Integer.MAX_VALUE) {
                this.L = i94Var.m1.size();
            } else {
                o84 o84Var = i94Var.m0;
                if (n64Var.getMeasuredWidth() != 0) {
                    int measuredWidth = n64Var.getMeasuredWidth();
                    int i2 = o84Var.J;
                    int M = an.M(100.0f);
                    this.L = 0;
                    int size = i94Var.m1.size();
                    int i3 = i2;
                    int i4 = 0;
                    int i5 = 0;
                    for (int i6 = 0; i6 < size; i6++) {
                        TLRPC.Document document = (TLRPC.Document) i94Var.m1.get(i6);
                        w4b A1 = ve4.A1(o84Var.D1(document, document.attributes));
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

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        if (qo9Var.f != 0) {
            return;
        }
        k13 k13Var = (k13) qo9Var.a;
        int i2 = this.N;
        if (i2 >= 0 && i >= i2) {
            k13Var.e((TLRPC.BotInlineResult) this.y.get(i - i2), this.n, true, false, false, true);
            return;
        }
        TLRPC.Document document = (TLRPC.Document) this.P.m1.get(i);
        k13Var.getClass();
        k13Var.d(0, "gif" + document, document);
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View view;
        if (i != 0) {
            i94 i94Var = this.P;
            if (i == 1) {
                view = new View(i94Var.getContext());
                view.setLayoutParams(new co9(-1, i94Var.f1));
            } else if (i != 2) {
                co9 co9Var = new co9(-1, -2);
                view = this.e;
                view.setLayoutParams(co9Var);
            } else {
                emb embVar = new emb(this.c, false, false, i94Var.d2, i94Var.l2);
                embVar.a(0, oo6.M0(2131750757, null));
                co9 co9Var2 = new co9(-1, -2);
                ((ViewGroup.MarginLayoutParams) co9Var2).topMargin = an.M(2.5f);
                ((ViewGroup.MarginLayoutParams) co9Var2).bottomMargin = an.M(5.5f);
                embVar.setLayoutParams(co9Var2);
                view = embVar;
            }
        } else {
            k13 k13Var = new k13(this.c);
            k13Var.setIsKeyboard(true);
            k13Var.setCanPreviewGif(true);
            view = k13Var;
        }
        return new zm9(view);
    }
}
