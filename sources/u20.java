// default package

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class u20 {
    public final h30 b;
    public boolean g;
    public boolean h;
    public boolean i;
    public final Handler a = new Handler(Looper.getMainLooper());
    public final Object c = new Object();
    public final HashMap d = new HashMap();
    public final HashSet e = new HashSet();
    public int f = 1;

    public u20(Context context, File file, xo6 xo6Var) {
        boolean z = false;
        c30 c30Var = new c30(context, (byte) 0);
        c30Var.c = file;
        e30 e30Var = (e30) mkd.c.a();
        if (e30Var == null) {
            kr5.i("Noise suppression mode is required");
            throw null;
        }
        c30Var.d = e30Var;
        c30Var.a = false;
        c30Var.e = new uy6((Object) this, (Object) xo6Var, (byte) 5);
        c30Var.f = new th2(this, xo6Var, z, (byte) 6);
        c30Var.g = new pmf((byte) 13);
        this.b = new h30(c30Var);
    }

    public final boolean a() {
        h30 h30Var = this.b;
        h30Var.getClass();
        h30.q();
        m20 m20Var = null;
        m20Var = null;
        m20Var = null;
        m20Var = null;
        m20Var = null;
        if (h30Var.G == 5 && h30Var.z != null && h30Var.r == 0 && h30Var.s == h30Var.j()) {
            h30Var.p();
            f30 f30Var = h30Var.z;
            long j = h30Var.j();
            long length = f30Var.b.length();
            h30Var.a(f30Var, length);
            synchronized (h30Var.l) {
                if (f30Var.d && !f30Var.e) {
                    f30Var.e = true;
                    h30Var.k.execute(new v20(h30Var, f30Var, length, j, (byte) 0));
                    File file = f30Var.b;
                    byte[] bArr = h30Var.B;
                    h30Var.C = new m20(file, j, bArr != null ? (byte[]) bArr.clone() : null);
                    h30Var.s(8);
                    h30Var.c();
                    h30Var.t();
                    h30Var.l("detached_preview");
                    m20Var = h30Var.C;
                }
            }
        }
        if (m20Var == null) {
            return false;
        }
        this.b.o();
        this.h = true;
        return true;
    }

    public final boolean b() {
        h30 h30Var = this.b;
        h30Var.getClass();
        h30.q();
        return h30Var.e().a == 5;
    }

    public final boolean c() {
        h30 h30Var = this.b;
        h30Var.getClass();
        h30.q();
        if (h30Var.G != 1) {
            return false;
        }
        File file = h30Var.b;
        if ((!file.isDirectory() && !file.mkdirs()) || !file.canWrite()) {
            h30Var.g(new IllegalStateException("Output directory is not writable: " + file));
            return false;
        }
        h30Var.h.b("start requested");
        h30Var.d();
        h30Var.s(2);
        h30Var.u(0L, -1L, null);
        return true;
    }
}
