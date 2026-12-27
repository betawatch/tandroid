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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class o84 extends no9 {
    public e34 I;
    public boolean J;
    public int K;
    public int L;
    public boolean O;
    public final /* synthetic */ j94 P;
    public final Context c;
    public final boolean d;
    public final q84 e;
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

    public o84(j94 j94Var, Context context, boolean z, int i) {
        this.P = j94Var;
        this.c = context;
        this.d = z;
        this.f = i;
        this.e = z ? null : new q84(j94Var, context);
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return pp9Var.f == 0;
    }

    public final void E(String str, String str2, boolean z, boolean z2, boolean z3, String str3, TLObject tLObject) {
        j94 j94Var = this.P;
        o64 o64Var = j94Var.l0;
        HashMap hashMap = j94Var.p0;
        o84 o84Var = j94Var.r0;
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
            j94Var.s0.d(false);
        }
        if (tLObject instanceof TLRPC.messages_BotResults) {
            int size = arrayList.size();
            TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
            if (!hashMap.containsKey(str3)) {
                hashMap.put(str3, messages_botresults);
            }
            if (!z3 && messages_botresults.cache_time != 0) {
                at7.b0(j94Var.g1).A1(str3, messages_botresults);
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
                            o84Var.getClass();
                            g(i3 + size);
                            int i4 = this.L;
                            o84Var.getClass();
                            p(i4 + size + 1, i);
                        } else {
                            o84Var.getClass();
                            p(i3, i + 1);
                        }
                    } else {
                        if (size != 0) {
                            g(size);
                        }
                        o84Var.getClass();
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
        if (o64Var.getAdapter() != this) {
            o64Var.setAdapter(this);
        }
        if (z2 && !TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            j94Var.m0.g1(0, 0);
            j94Var.C(2);
        }
    }

    public final void F(final String str, final String str2, final boolean z, final boolean z2, final boolean z3) {
        j94 j94Var = this.P;
        HashMap hashMap = j94Var.p0;
        o64 o64Var = j94Var.l0;
        q64 q64Var = j94Var.s0;
        int i = j94Var.g1;
        int i2 = this.h;
        if (i2 != 0) {
            if (i2 >= 0) {
                ConnectionsManager.getInstance(i).cancelRequest(this.h, true);
            }
            this.h = 0;
        }
        this.x = str;
        this.w = z2;
        q84 q84Var = this.e;
        if (q84Var != null) {
            q84Var.a(z2);
        }
        TLObject g2 = kq7.w1(i).g2(kq7.w1(i).u3);
        boolean z4 = g2 instanceof TLRPC.User;
        boolean z5 = this.d;
        if (!z4) {
            if (z) {
                if (!this.J) {
                    this.J = true;
                    n1d n1dVar = new n1d();
                    n1dVar.username = kq7.w1(i).u3;
                    ConnectionsManager.getInstance(i).sendRequest(n1dVar, new sg(this, (byte) 24));
                }
                if (z5) {
                    return;
                }
                q64Var.d(true);
                return;
            }
            return;
        }
        if (!z5 && TextUtils.isEmpty(str2)) {
            q64Var.d(true);
        }
        this.n = (TLRPC.User) g2;
        final String o = qz6.o("gif_search_", str, "_", str2);
        RequestDelegate requestDelegate = new RequestDelegate() { // from class: m84
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                final o84 o84Var = o84.this;
                final String str3 = str;
                final String str4 = str2;
                final boolean z6 = z;
                final boolean z7 = z2;
                final boolean z8 = z3;
                final String str5 = o;
                an.h3(new Runnable() { // from class: n84
                    @Override // java.lang.Runnable
                    public final void run() {
                        o84.this.E(str3, str4, z6, z7, z8, str5, tLObject);
                    }
                });
            }
        };
        if (!z3 && !z5 && z2 && TextUtils.isEmpty(str2)) {
            this.y.clear();
            this.H.clear();
            if (o64Var.getAdapter() != this) {
                o64Var.setAdapter(this);
            }
            f();
            j94Var.m0.g1(0, 0);
            j94Var.C(2);
        }
        if (z3 && hashMap.containsKey(o)) {
            E(str, str2, z, z2, true, o, (TLObject) hashMap.get(o));
            return;
        }
        if (j94Var.o0.a.contains(o)) {
            return;
        }
        if (z3) {
            this.h = -1;
            at7.b0(i).O(o, requestDelegate);
            return;
        }
        v6d v6dVar = new v6d();
        if (str == null) {
            str = "";
        }
        v6dVar.query = str;
        v6dVar.bot = kq7.w1(i).u1(this.n);
        v6dVar.offset = str2;
        v6dVar.peer = new TLRPC.TL_inputPeerEmpty();
        this.h = ConnectionsManager.getInstance(i).sendRequest(v6dVar, requestDelegate);
    }

    public final void G(String str, boolean z) {
        j94 j94Var = this.P;
        o64 o64Var = j94Var.l0;
        int i = j94Var.g1;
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
        q84 q84Var = this.e;
        if (q84Var != null) {
            q84Var.a(false);
        }
        e34 e34Var = this.I;
        if (e34Var != null) {
            an.r(e34Var);
        }
        if (!TextUtils.isEmpty(str)) {
            String lowerCase = str.toLowerCase();
            this.x = lowerCase;
            if (TextUtils.isEmpty(lowerCase)) {
                return;
            }
            e34 e34Var2 = new e34(this, str, (byte) 8);
            this.I = e34Var2;
            an.i3(e34Var2, z ? 300L : 0L);
            return;
        }
        this.x = null;
        if (this.O) {
            F("", "", true, true, true);
            return;
        }
        int currentPosition = j94Var.t0.getCurrentPosition();
        if (currentPosition != j94Var.v0 && currentPosition != j94Var.w0) {
            H((String) kq7.w1(i).D3.get(currentPosition - j94Var.x0));
            return;
        }
        to9 adapter = o64Var.getAdapter();
        o84 o84Var = j94Var.r0;
        if (adapter != o84Var) {
            o64Var.setAdapter(o84Var);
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

    @Override // to9
    public final int b() {
        return this.K;
    }

    @Override // to9
    public final int d(int i) {
        return this.d ? i == this.M ? 2 : 0 : this.y.isEmpty() ? 3 : 0;
    }

    @Override // to9
    public final void f() {
        int i;
        j94 j94Var = this.P;
        o64 o64Var = j94Var.l0;
        if (this.d && (i = this.f) != 0) {
            if (i == Integer.MAX_VALUE) {
                this.L = j94Var.m1.size();
            } else {
                p84 p84Var = j94Var.m0;
                if (o64Var.getMeasuredWidth() != 0) {
                    int measuredWidth = o64Var.getMeasuredWidth();
                    int i2 = p84Var.J;
                    int M = an.M(100.0f);
                    this.L = 0;
                    int size = j94Var.m1.size();
                    int i3 = i2;
                    int i4 = 0;
                    int i5 = 0;
                    for (int i6 = 0; i6 < size; i6++) {
                        TLRPC.Document document = (TLRPC.Document) j94Var.m1.get(i6);
                        v5b A1 = we4.A1(p84Var.D1(document, document.attributes));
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

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        if (pp9Var.f != 0) {
            return;
        }
        l13 l13Var = (l13) pp9Var.a;
        int i2 = this.N;
        if (i2 >= 0 && i >= i2) {
            l13Var.e((TLRPC.BotInlineResult) this.y.get(i - i2), this.n, true, false, false, true);
            return;
        }
        TLRPC.Document document = (TLRPC.Document) this.P.m1.get(i);
        l13Var.getClass();
        l13Var.d(0, "gif" + document, document);
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        View view;
        if (i != 0) {
            j94 j94Var = this.P;
            if (i == 1) {
                view = new View(j94Var.getContext());
                view.setLayoutParams(new bp9(-1, j94Var.f1));
            } else if (i != 2) {
                bp9 bp9Var = new bp9(-1, -2);
                view = this.e;
                view.setLayoutParams(bp9Var);
            } else {
                dnb dnbVar = new dnb(this.c, false, false, j94Var.d2, j94Var.l2);
                dnbVar.a(0, qo6.M0(2131750757, null));
                bp9 bp9Var2 = new bp9(-1, -2);
                ((ViewGroup.MarginLayoutParams) bp9Var2).topMargin = an.M(2.5f);
                ((ViewGroup.MarginLayoutParams) bp9Var2).bottomMargin = an.M(5.5f);
                dnbVar.setLayoutParams(bp9Var2);
                view = dnbVar;
            }
        } else {
            l13 l13Var = new l13(this.c);
            l13Var.setIsKeyboard(true);
            l13Var.setCanPreviewGif(true);
            view = l13Var;
        }
        return new yn9(view);
    }
}
