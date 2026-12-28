// default package

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class v40 {
    public final j50 b;
    public volatile boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public final Handler a = new Handler(Looper.getMainLooper());
    public final Object c = new Object();
    public final HashMap d = new HashMap();
    public final HashSet e = new HashSet();
    public int f = 1;

    public v40(Context context, File file, gu6 gu6Var) {
        boolean z = false;
        d50 d50Var = new d50(context, (byte) 0);
        d50Var.c = file;
        f50 f50Var = (f50) kfg.a.a();
        if (f50Var == null) {
            ji6.l("Noise suppression mode is required");
            throw null;
        }
        d50Var.d = f50Var;
        d50Var.a = false;
        d50Var.e = new fj2(this, gu6Var, z, (byte) 7);
        d50Var.f = new v37(this, gu6Var, z, (byte) 5);
        d50Var.g = new dm5((byte) 14);
        this.b = new j50(d50Var);
    }

    public final boolean a() {
        j50 j50Var = this.b;
        j50Var.getClass();
        j50.s();
        n40 n40Var = null;
        n40Var = null;
        n40Var = null;
        n40Var = null;
        n40Var = null;
        if (j50Var.G == 5 && j50Var.z != null && j50Var.r == 0 && j50Var.s == j50Var.k()) {
            j50Var.r();
            g50 g50Var = j50Var.z;
            long k = j50Var.k();
            long length = g50Var.b.length();
            j50Var.a(g50Var, length);
            synchronized (j50Var.l) {
                if (g50Var.d && !g50Var.e) {
                    g50Var.e = true;
                    j50Var.k.execute(new y40(j50Var, g50Var, length, k, (byte) 2));
                    File file = g50Var.b;
                    byte[] bArr = j50Var.B;
                    j50Var.C = new n40(file, k, bArr != null ? (byte[]) bArr.clone() : null);
                    j50Var.u(8);
                    j50Var.c();
                    j50Var.v();
                    j50Var.m("detached_preview");
                    n40Var = j50Var.C;
                }
            }
        }
        if (n40Var == null) {
            return false;
        }
        this.b.q();
        this.i = true;
        return true;
    }

    public final boolean b() {
        j50 j50Var = this.b;
        j50Var.getClass();
        j50.s();
        return j50Var.e().a == 5;
    }

    public final boolean c(long j, File file) {
        j50 j50Var = this.b;
        j50Var.getClass();
        j50.s();
        byte b = 0;
        if (j50Var.G != 1 || j <= 0 || !file.isFile() || !j50Var.g()) {
            return false;
        }
        j50Var.h.b("restore requested: file=" + file.getName() + ", durationMs=" + j);
        synchronized (j50Var.m) {
            j50Var.m.add(file);
        }
        long j2 = j50Var.t;
        j50Var.t = 1 + j2;
        g50 g50Var = new g50(j2, file);
        g50Var.c = file.length();
        synchronized (j50Var.l) {
            j50Var.z = g50Var;
            j50Var.k.execute(new w40(j50Var, g50Var, file, b));
        }
        long j3 = (j * 48000) / 1000;
        j50Var.p = j3;
        j50Var.r = 0L;
        j50Var.s = j50.t(j3);
        j50Var.u(4);
        j50Var.p();
        return true;
    }
}
