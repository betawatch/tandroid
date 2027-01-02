// default package

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class p40 {
    public final d50 b;
    public volatile boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public final Handler a = new Handler(Looper.getMainLooper());
    public final Object c = new Object();
    public final HashMap d = new HashMap();
    public final HashSet e = new HashSet();
    public int f = 1;

    public p40(Context context, File file, ya3 ya3Var) {
        boolean z = false;
        x40 x40Var = new x40(context, (byte) 0);
        x40Var.c = file;
        z40 z40Var = (z40) oqg.a.a();
        if (z40Var == null) {
            ld6.l("Noise suppression mode is required");
            throw null;
        }
        x40Var.d = z40Var;
        x40Var.a = false;
        x40Var.e = new yg2(this, ya3Var, (byte) 6);
        x40Var.f = new xy6(this, ya3Var, z, (byte) 5);
        x40Var.g = new fh5((byte) 14);
        this.b = new d50(x40Var);
    }

    public final boolean a() {
        d50 d50Var = this.b;
        d50Var.getClass();
        d50.s();
        h40 h40Var = null;
        h40Var = null;
        h40Var = null;
        h40Var = null;
        h40Var = null;
        if (d50Var.G == 5 && d50Var.z != null && d50Var.r == 0 && d50Var.s == d50Var.k()) {
            d50Var.r();
            a50 a50Var = d50Var.z;
            long k = d50Var.k();
            long length = a50Var.b.length();
            d50Var.a(a50Var, length);
            synchronized (d50Var.l) {
                if (a50Var.d && !a50Var.e) {
                    a50Var.e = true;
                    d50Var.k.execute(new s40(d50Var, a50Var, length, k, (byte) 2));
                    File file = a50Var.b;
                    byte[] bArr = d50Var.B;
                    d50Var.C = new h40(file, k, bArr != null ? (byte[]) bArr.clone() : null);
                    d50Var.u(8);
                    d50Var.c();
                    d50Var.v();
                    d50Var.m("detached_preview");
                    h40Var = d50Var.C;
                }
            }
        }
        if (h40Var == null) {
            return false;
        }
        this.b.q();
        this.i = true;
        return true;
    }

    public final boolean b() {
        d50 d50Var = this.b;
        d50Var.getClass();
        d50.s();
        return d50Var.e().a == 5;
    }

    public final boolean c(long j, File file) {
        d50 d50Var = this.b;
        d50Var.getClass();
        d50.s();
        byte b = 0;
        if (d50Var.G != 1 || j <= 0 || !file.isFile() || !d50Var.g()) {
            return false;
        }
        d50Var.h.b("restore requested: file=" + file.getName() + ", durationMs=" + j);
        synchronized (d50Var.m) {
            d50Var.m.add(file);
        }
        long j2 = d50Var.t;
        d50Var.t = 1 + j2;
        a50 a50Var = new a50(j2, file);
        a50Var.c = file.length();
        synchronized (d50Var.l) {
            d50Var.z = a50Var;
            d50Var.k.execute(new q40(d50Var, a50Var, file, b));
        }
        long j3 = (j * 48000) / 1000;
        d50Var.p = j3;
        d50Var.r = 0L;
        d50Var.s = d50.t(j3);
        d50Var.u(4);
        d50Var.p();
        return true;
    }
}
