// default package

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class k50 {
    public final y50 b;
    public volatile boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public final Handler a = new Handler(Looper.getMainLooper());
    public final Object c = new Object();
    public final HashMap d = new HashMap();
    public final HashSet e = new HashSet();
    public int f = 1;

    public k50(Context context, File file, q07 q07Var) {
        boolean z = false;
        s50 s50Var = new s50(context, (byte) 0);
        s50Var.c = file;
        u50 u50Var = (u50) pnf.a.a();
        if (u50Var == null) {
            no6.j("Noise suppression mode is required");
            throw null;
        }
        s50Var.d = u50Var;
        s50Var.a = false;
        s50Var.e = new rl2(this, q07Var, (byte) 6);
        s50Var.f = new ea7(this, q07Var, z, (byte) 5);
        s50Var.g = new qr5();
        this.b = new y50(s50Var);
    }

    public final boolean a() {
        y50 y50Var = this.b;
        y50Var.getClass();
        y50.s();
        c50 c50Var = null;
        c50Var = null;
        c50Var = null;
        c50Var = null;
        c50Var = null;
        if (y50Var.G == 5 && y50Var.z != null && y50Var.r == 0 && y50Var.s == y50Var.k()) {
            y50Var.r();
            v50 v50Var = y50Var.z;
            long k = y50Var.k();
            long length = v50Var.b.length();
            y50Var.a(v50Var, length);
            synchronized (y50Var.l) {
                if (v50Var.d && !v50Var.e) {
                    v50Var.e = true;
                    y50Var.k.execute(new n50(y50Var, v50Var, length, k, (byte) 2));
                    File file = v50Var.b;
                    byte[] bArr = y50Var.B;
                    y50Var.C = new c50(file, k, bArr != null ? (byte[]) bArr.clone() : null);
                    y50Var.u(8);
                    y50Var.c();
                    y50Var.v();
                    y50Var.m("detached_preview");
                    c50Var = y50Var.C;
                }
            }
        }
        if (c50Var == null) {
            return false;
        }
        this.b.q();
        this.i = true;
        return true;
    }

    public final boolean b() {
        y50 y50Var = this.b;
        y50Var.getClass();
        y50.s();
        return y50Var.e().a == 5;
    }

    public final boolean c(long j, File file) {
        y50 y50Var = this.b;
        y50Var.getClass();
        y50.s();
        byte b = 0;
        if (y50Var.G != 1 || j <= 0 || !file.isFile() || !y50Var.g()) {
            return false;
        }
        y50Var.h.b("restore requested: file=" + file.getName() + ", durationMs=" + j);
        synchronized (y50Var.m) {
            y50Var.m.add(file);
        }
        long j2 = y50Var.t;
        y50Var.t = 1 + j2;
        v50 v50Var = new v50(j2, file);
        v50Var.c = file.length();
        synchronized (y50Var.l) {
            y50Var.z = v50Var;
            y50Var.k.execute(new l50(y50Var, v50Var, file, b));
        }
        long j3 = (j * 48000) / 1000;
        y50Var.p = j3;
        y50Var.r = 0L;
        y50Var.s = y50.t(j3);
        y50Var.u(4);
        y50Var.p();
        return true;
    }
}
