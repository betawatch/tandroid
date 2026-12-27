// default package

import android.content.Context;
import android.net.Uri;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class uh3 implements ic7 {
    public final iq2 a;
    public final ea7 b;
    public nch c;
    public boolean d;

    public uh3(Context context, pg3 pg3Var) {
        ea7 ea7Var = new ea7(context, (byte) 20);
        nch nchVar = new nch((byte) 18);
        this.b = ea7Var;
        this.c = nchVar;
        iq2 iq2Var = new iq2(pg3Var, nchVar);
        this.a = iq2Var;
        if (ea7Var != ((ea7) iq2Var.e)) {
            iq2Var.e = ea7Var;
            ((HashMap) iq2Var.c).clear();
            ((HashMap) iq2Var.d).clear();
        }
    }

    public static ic7 e(Class cls, ea7 ea7Var) {
        try {
            return (ic7) cls.getConstructor(bc3.class).newInstance(ea7Var);
        } catch (Exception e) {
            pfa.r(e);
            return null;
        }
    }

    @Override // ic7
    public final ic7 a() {
        iq2 iq2Var = this.a;
        synchronized (((pg3) iq2Var.b)) {
        }
        Iterator it = ((HashMap) iq2Var.d).values().iterator();
        while (it.hasNext()) {
            ((ic7) it.next()).a();
        }
        return this;
    }

    @Override // ic7
    public final ic7 b(nch nchVar) {
        this.c = nchVar;
        iq2 iq2Var = this.a;
        iq2Var.f = nchVar;
        pg3 pg3Var = (pg3) iq2Var.b;
        synchronized (pg3Var) {
            pg3Var.b = nchVar;
        }
        Iterator it = ((HashMap) iq2Var.d).values().iterator();
        while (it.hasNext()) {
            ((ic7) it.next()).b(nchVar);
        }
        return this;
    }

    @Override // ic7
    public final ic7 c() {
        synchronized (((pg3) this.a.b)) {
        }
        return this;
    }

    @Override // ic7
    public final kj0 d(x57 x57Var) {
        o57 o57Var;
        x57 x57Var2 = x57Var;
        x57Var2.b.getClass();
        String scheme = x57Var2.b.a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        boolean equals = Objects.equals(x57Var2.b.b, "application/x-image-uri");
        s57 s57Var = x57Var2.b;
        if (equals) {
            long j = s57Var.h;
            String str = ufe.a;
            throw null;
        }
        int O = ufe.O(s57Var.a, s57Var.b);
        if (x57Var2.b.h != -9223372036854775807L) {
            pg3 pg3Var = (pg3) this.a.b;
            synchronized (pg3Var) {
                pg3Var.c = true;
            }
            this.a.F();
        }
        try {
            iq2 iq2Var = this.a;
            HashMap hashMap = (HashMap) iq2Var.d;
            ic7 ic7Var = (ic7) hashMap.get(Integer.valueOf(O));
            if (ic7Var == null) {
                ic7Var = (ic7) iq2Var.p(O).get();
                ic7Var.b((nch) iq2Var.f);
                ic7Var.a();
                ic7Var.c();
                hashMap.put(Integer.valueOf(O), ic7Var);
            }
            q57 a = x57Var2.c.a();
            r57 r57Var = x57Var2.c;
            if (r57Var.a == -9223372036854775807L) {
                a.a = -9223372036854775807L;
            }
            if (r57Var.d == -3.4028235E38f) {
                a.d = -3.4028235E38f;
            }
            if (r57Var.e == -3.4028235E38f) {
                a.e = -3.4028235E38f;
            }
            if (r57Var.b == -9223372036854775807L) {
                a.b = -9223372036854775807L;
            }
            if (r57Var.c == -9223372036854775807L) {
                a.c = -9223372036854775807L;
            }
            r57 r57Var2 = new r57(a);
            if (!r57Var2.equals(x57Var2.c)) {
                k57 k57Var = new k57();
                k57Var.f = x57Var2.e.a();
                k57Var.b = x57Var2.a;
                k57Var.k = x57Var2.d;
                k57Var.l = x57Var2.c.a();
                k57Var.m = x57Var2.f;
                s57 s57Var2 = x57Var2.b;
                if (s57Var2 != null) {
                    k57Var.d = s57Var2.f;
                    k57Var.c = s57Var2.b;
                    k57Var.e = s57Var2.a;
                    k57Var.h = s57Var2.e;
                    k57Var.i = s57Var2.g;
                    p57 p57Var = s57Var2.c;
                    if (p57Var != null) {
                        o57Var = new o57();
                        o57Var.a = p57Var.a;
                        o57Var.b = p57Var.b;
                        o57Var.c = p57Var.c;
                        o57Var.d = p57Var.d;
                        o57Var.e = p57Var.e;
                        o57Var.f = p57Var.f;
                        o57Var.g = p57Var.g;
                        o57Var.h = p57Var.h;
                    } else {
                        o57Var = new o57();
                    }
                    k57Var.g = o57Var;
                    k57Var.j = s57Var2.d;
                    k57Var.a = s57Var2.h;
                }
                k57Var.l = r57Var2.a();
                x57Var2 = k57Var.a();
            }
            kj0 d = ic7Var.d(x57Var2);
            r06 r06Var = x57Var2.b.g;
            if (!r06Var.isEmpty()) {
                kj0[] kj0VarArr = new kj0[r06Var.size() + 1];
                kj0VarArr[0] = d;
                for (int i = 0; i < r06Var.size(); i++) {
                    ax4 ax4Var = new ax4();
                    ax4Var.s = ht7.n(((w57) r06Var.get(i)).b);
                    ax4Var.d = ((w57) r06Var.get(i)).c;
                    ax4Var.e = ((w57) r06Var.get(i)).d;
                    ax4Var.f = ((w57) r06Var.get(i)).e;
                    ax4Var.b = ((w57) r06Var.get(i)).f;
                    ax4Var.a = ((w57) r06Var.get(i)).g;
                    bx4 bx4Var = new bx4(ax4Var);
                    db2 db2Var = new db2((Object) this, (Object) bx4Var, (byte) 23);
                    ea7 ea7Var = this.b;
                    yb8 yb8Var = new yb8(db2Var, (byte) 25);
                    s63 s63Var = new s63((byte) 3);
                    jgg jggVar = new jgg();
                    if (this.c.t(bx4Var)) {
                        ax4 a2 = bx4Var.a();
                        a2.s = ht7.n("application/x-media3-cues");
                        a2.k = bx4Var.t;
                        a2.T = this.c.U0(bx4Var);
                        bx4Var = new bx4(a2);
                    }
                    bx4 bx4Var2 = bx4Var;
                    int i2 = i + 1;
                    String uri = ((w57) r06Var.get(i)).a.toString();
                    l57 l57Var = new l57();
                    o57 o57Var2 = new o57();
                    List list = Collections.EMPTY_LIST;
                    uv4 uv4Var = r06.b;
                    up9 up9Var = up9.e;
                    q57 q57Var = new q57();
                    t57 t57Var = t57.d;
                    Uri parse = uri == null ? null : Uri.parse(uri);
                    v2h.q(o57Var2.b == null || o57Var2.a != null);
                    x57 x57Var3 = new x57("", new n57(l57Var), parse != null ? new s57(parse, null, o57Var2.a != null ? new p57(o57Var2) : null, null, list, null, up9Var, -9223372036854775807L) : null, new r57(q57Var), f67.M, t57Var);
                    x57Var3.b.getClass();
                    kj0VarArr[i2] = new sc9(x57Var3, ea7Var, yb8Var, s63Var.q(x57Var3), jggVar, TLObject.FLAG_20, bx4Var2);
                }
                d = new wf7(kj0VarArr);
            }
            boolean z = this.d;
            n57 n57Var = x57Var2.e;
            if (n57Var.b != 0 || n57Var.d != Long.MIN_VALUE || n57Var.f) {
                w94 w94Var = new w94(d);
                n57 n57Var2 = x57Var2.e;
                v2h.q(!w94Var.c);
                w94Var.e = n57Var2.a();
                v2h.q(!w94Var.c);
                w94Var.b = z;
                w94Var.c = true;
                d = new vn2(w94Var);
            }
            x57Var2.b.getClass();
            if (x57Var2.b.d == null) {
                return d;
            }
            flf.g("DMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
            return d;
        } catch (ClassNotFoundException e) {
            pfa.r(e);
            return null;
        }
    }
}
