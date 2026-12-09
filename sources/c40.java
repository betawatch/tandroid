// default package

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class c40 {
    public final p40 b;
    public boolean g;
    public boolean h;
    public boolean i;
    public final Handler a = new Handler(Looper.getMainLooper());
    public final Object c = new Object();
    public final HashMap d = new HashMap();
    public final HashSet e = new HashSet();
    public int f = 1;

    public c40(Context context, File file, nt6 nt6Var) {
        boolean z = false;
        k40 k40Var = new k40(context, (byte) 0);
        k40Var.c = file;
        m40 m40Var = (m40) xqd.b.a();
        if (m40Var == null) {
            jh6.j("Noise suppression mode is required");
            throw null;
        }
        k40Var.d = m40Var;
        k40Var.a = false;
        k40Var.e = new i37(this, nt6Var, (byte) 5);
        k40Var.f = new jj2(this, nt6Var, z, (byte) 6);
        k40Var.g = new xsf((byte) 13);
        this.b = new p40(k40Var);
    }

    public final boolean a() {
        p40 p40Var = this.b;
        p40Var.getClass();
        p40.q();
        u30 u30Var = null;
        u30Var = null;
        u30Var = null;
        u30Var = null;
        u30Var = null;
        if (p40Var.G == 5 && p40Var.z != null && p40Var.r == 0 && p40Var.s == p40Var.j()) {
            p40Var.p();
            n40 n40Var = p40Var.z;
            long j = p40Var.j();
            long length = n40Var.b.length();
            p40Var.a(n40Var, length);
            synchronized (p40Var.l) {
                if (n40Var.d && !n40Var.e) {
                    n40Var.e = true;
                    p40Var.k.execute(new d40(p40Var, n40Var, length, j, (byte) 0));
                    File file = n40Var.b;
                    byte[] bArr = p40Var.B;
                    p40Var.C = new u30(file, j, bArr != null ? (byte[]) bArr.clone() : null);
                    p40Var.s(8);
                    p40Var.c();
                    p40Var.t();
                    p40Var.l("detached_preview");
                    u30Var = p40Var.C;
                }
            }
        }
        if (u30Var == null) {
            return false;
        }
        this.b.o();
        this.h = true;
        return true;
    }

    public final boolean b() {
        p40 p40Var = this.b;
        p40Var.getClass();
        p40.q();
        return p40Var.e().a == 5;
    }

    public final boolean c() {
        p40 p40Var = this.b;
        p40Var.getClass();
        p40.q();
        if (p40Var.G != 1) {
            return false;
        }
        File file = p40Var.b;
        if ((!file.isDirectory() && !file.mkdirs()) || !file.canWrite()) {
            p40Var.g(new IllegalStateException("Output directory is not writable: " + file));
            return false;
        }
        p40Var.h.b("start requested");
        p40Var.d();
        p40Var.s(2);
        p40Var.u(0L, -1L, null);
        return true;
    }
}
