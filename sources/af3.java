// default package

import android.content.Context;
import android.net.Uri;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class af3 implements z57 {
    public final un2 a;
    public final fj2 b;
    public egi c;
    public boolean d;

    public af3(Context context, td3 td3Var) {
        fj2 fj2Var = new fj2(context, (byte) 24);
        egi egiVar = new egi((byte) 18);
        this.b = fj2Var;
        this.c = egiVar;
        un2 un2Var = new un2(td3Var, egiVar);
        this.a = un2Var;
        if (fj2Var != ((fj2) un2Var.e)) {
            un2Var.e = fj2Var;
            ((HashMap) un2Var.c).clear();
            ((HashMap) un2Var.d).clear();
        }
    }

    public static z57 e(Class cls, fj2 fj2Var) {
        try {
            return (z57) cls.getConstructor(f93.class).newInstance(fj2Var);
        } catch (Exception e) {
            t6a.q(e);
            return null;
        }
    }

    @Override // z57
    public final z57 a() {
        un2 un2Var = this.a;
        synchronized (((td3) un2Var.b)) {
        }
        Iterator it = ((HashMap) un2Var.d).values().iterator();
        while (it.hasNext()) {
            ((z57) it.next()).a();
        }
        return this;
    }

    @Override // z57
    public final z57 b() {
        synchronized (((td3) this.a.b)) {
        }
        return this;
    }

    @Override // z57
    public final z57 c(egi egiVar) {
        this.c = egiVar;
        un2 un2Var = this.a;
        un2Var.f = egiVar;
        td3 td3Var = (td3) un2Var.b;
        synchronized (td3Var) {
            td3Var.b = egiVar;
        }
        Iterator it = ((HashMap) un2Var.d).values().iterator();
        while (it.hasNext()) {
            ((z57) it.next()).c(egiVar);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // z57
    public final ri0 d(nz6 nz6Var) {
        iz6 iz6Var;
        ez6 ez6Var;
        nz6 nz6Var2 = nz6Var;
        nz6Var2.b.getClass();
        String scheme = nz6Var2.b.a.getScheme();
        Uri uri = null;
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        boolean equals = Objects.equals(nz6Var2.b.b, "application/x-image-uri");
        iz6 iz6Var2 = nz6Var2.b;
        if (equals) {
            long j = iz6Var2.h;
            String str = t7f.a;
            throw null;
        }
        int O = t7f.O(iz6Var2.a, iz6Var2.b);
        if (nz6Var2.b.h != -9223372036854775807L) {
            td3 td3Var = (td3) this.a.b;
            synchronized (td3Var) {
                td3Var.c = true;
            }
            this.a.J();
        }
        try {
            un2 un2Var = this.a;
            HashMap hashMap = (HashMap) un2Var.d;
            z57 z57Var = (z57) hashMap.get(Integer.valueOf(O));
            if (z57Var == null) {
                z57Var = (z57) un2Var.u(O).get();
                z57Var.c((egi) un2Var.f);
                z57Var.a();
                z57Var.b();
                hashMap.put(Integer.valueOf(O), z57Var);
            }
            gz6 a = nz6Var2.c.a();
            hz6 hz6Var = nz6Var2.c;
            if (hz6Var.a == -9223372036854775807L) {
                a.a = -9223372036854775807L;
            }
            if (hz6Var.d == -3.4028235E38f) {
                a.d = -3.4028235E38f;
            }
            if (hz6Var.e == -3.4028235E38f) {
                a.e = -3.4028235E38f;
            }
            if (hz6Var.b == -9223372036854775807L) {
                a.b = -9223372036854775807L;
            }
            if (hz6Var.c == -9223372036854775807L) {
                a.c = -9223372036854775807L;
            }
            hz6 hz6Var2 = new hz6(a);
            if (!hz6Var2.equals(nz6Var2.c)) {
                az6 az6Var = new az6();
                az6Var.f = nz6Var2.e.a();
                az6Var.b = nz6Var2.a;
                az6Var.k = nz6Var2.d;
                az6Var.l = nz6Var2.c.a();
                az6Var.m = nz6Var2.f;
                iz6 iz6Var3 = nz6Var2.b;
                if (iz6Var3 != null) {
                    az6Var.d = iz6Var3.f;
                    az6Var.c = iz6Var3.b;
                    az6Var.e = iz6Var3.a;
                    az6Var.h = iz6Var3.e;
                    az6Var.i = iz6Var3.g;
                    fz6 fz6Var = iz6Var3.c;
                    if (fz6Var != null) {
                        ez6Var = new ez6();
                        ez6Var.a = fz6Var.a;
                        ez6Var.b = fz6Var.b;
                        ez6Var.c = fz6Var.c;
                        ez6Var.d = fz6Var.d;
                        ez6Var.e = fz6Var.e;
                        ez6Var.f = fz6Var.f;
                        ez6Var.g = fz6Var.g;
                        ez6Var.h = fz6Var.h;
                    } else {
                        ez6Var = new ez6();
                    }
                    az6Var.g = ez6Var;
                    az6Var.j = iz6Var3.d;
                    az6Var.a = iz6Var3.h;
                }
                az6Var.l = hz6Var2.a();
                nz6Var2 = az6Var.a();
            }
            ri0 d = z57Var.d(nz6Var2);
            dv5 dv5Var = nz6Var2.b.g;
            if (!dv5Var.isEmpty()) {
                ri0[] ri0VarArr = new ri0[dv5Var.size() + 1];
                ri0VarArr[0] = d;
                int i = 0;
                while (i < dv5Var.size()) {
                    ct4 ct4Var = new ct4();
                    ct4Var.s = sm7.n(((mz6) dv5Var.get(i)).b);
                    ct4Var.d = ((mz6) dv5Var.get(i)).c;
                    ct4Var.e = ((mz6) dv5Var.get(i)).d;
                    ct4Var.f = ((mz6) dv5Var.get(i)).e;
                    ct4Var.b = ((mz6) dv5Var.get(i)).f;
                    ct4Var.a = ((mz6) dv5Var.get(i)).g;
                    dt4 dt4Var = new dt4(ct4Var);
                    e92 e92Var = new e92((Object) this, (Object) dt4Var, (byte) 23);
                    fj2 fj2Var = this.b;
                    e58 e58Var = new e58(e92Var, (byte) 25);
                    bl2 bl2Var = new bl2((byte) 6);
                    k4i k4iVar = new k4i((byte) 18);
                    if (this.c.h(dt4Var)) {
                        ct4 a2 = dt4Var.a();
                        a2.s = sm7.n("application/x-media3-cues");
                        a2.k = dt4Var.t;
                        a2.T = this.c.x(dt4Var);
                        dt4Var = new dt4(a2);
                    }
                    dt4 dt4Var2 = dt4Var;
                    int i2 = i + 1;
                    String uri2 = ((mz6) dv5Var.get(i)).a.toString();
                    bz6 bz6Var = new bz6();
                    ez6 ez6Var2 = new ez6();
                    List list = Collections.EMPTY_LIST;
                    xr4 xr4Var = dv5.b;
                    oh9 oh9Var = oh9.e;
                    Uri uri3 = uri;
                    gz6 gz6Var = new gz6();
                    jz6 jz6Var = jz6.d;
                    Uri parse = uri2 == null ? uri3 : Uri.parse(uri2);
                    evh.q(ez6Var2.b == null || ez6Var2.a != null);
                    if (parse != null) {
                        iz6Var = new iz6(parse, null, ez6Var2.a != null ? new fz6(ez6Var2) : uri3, null, list, null, oh9Var, -9223372036854775807L);
                    } else {
                        iz6Var = uri3;
                    }
                    nz6 nz6Var3 = new nz6("", new dz6(bz6Var), iz6Var, new hz6(gz6Var), vz6.M, jz6Var);
                    nz6Var3.b.getClass();
                    ri0VarArr[i2] = new v49(nz6Var3, fj2Var, e58Var, bl2Var.s(nz6Var3), k4iVar, TLObject.FLAG_20, dt4Var2);
                    i++;
                    uri = uri3;
                }
                d = new m97(ri0VarArr);
            }
            boolean z = this.d;
            dz6 dz6Var = nz6Var2.e;
            if (dz6Var.b != 0 || dz6Var.d != Long.MIN_VALUE || dz6Var.f) {
                h64 h64Var = new h64(d);
                dz6 dz6Var2 = nz6Var2.e;
                evh.q(!h64Var.c);
                h64Var.e = dz6Var2.a();
                evh.q(!h64Var.c);
                h64Var.b = z;
                h64Var.c = true;
                d = new hl2(h64Var);
            }
            nz6Var2.b.getClass();
            if (nz6Var2.b.d == null) {
                return d;
            }
            cdg.g("DMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
            return d;
        } catch (ClassNotFoundException e) {
            t6a.q(e);
            return null;
        }
    }
}
