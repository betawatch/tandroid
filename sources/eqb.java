// default package

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class eqb implements pu9, zr7 {
    public final int a;
    public final boolean b;
    public final HashMap c = new HashMap();
    public boolean d;

    public eqb(int i, boolean z) {
        this.a = i;
        this.b = z;
        ds7.f(i).a(this, ds7.U1);
    }

    public final synchronized void a(long j, File file, long j2, long j3) {
        cqb cqbVar = (cqb) this.c.get(Long.valueOf(j));
        if (this.d || cqbVar == null || cqbVar.e) {
            return;
        }
        e(cqbVar);
        cqbVar.b = Math.max(cqbVar.b, j2 + j3);
        pe4.H(this.a).o(file.getAbsolutePath(), this.b, cqbVar.b, 0L, null);
    }

    public final synchronized void b(long j, long j2, File file) {
        cqb cqbVar = (cqb) this.c.get(Long.valueOf(j));
        if (this.d || cqbVar == null || cqbVar.e) {
            return;
        }
        e(cqbVar);
        cqbVar.b = Math.max(cqbVar.b, j2);
        cqbVar.c = j2;
        pe4.H(this.a).o(file.getAbsolutePath(), this.b, cqbVar.b, j2, null);
    }

    public final synchronized void c(long j) {
        cqb cqbVar = (cqb) this.c.remove(Long.valueOf(j));
        if (cqbVar == null) {
            return;
        }
        cqbVar.e = true;
        if (cqbVar.d) {
            pe4.H(this.a).b(cqbVar.a.getAbsolutePath(), this.b);
        }
    }

    public final synchronized void d(boolean z) {
        if (this.d) {
            return;
        }
        this.d = true;
        ds7.f(this.a).n(this, ds7.U1);
        if (z) {
            Iterator it = this.c.values().iterator();
            while (it.hasNext()) {
                cqb cqbVar = (cqb) it.next();
                if (cqbVar.d && !cqbVar.e) {
                    pe4.H(this.a).b(cqbVar.a.getAbsolutePath(), this.b);
                }
                it.remove();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0038, code lost:
    
        r0.f = (org.telegram.tgnet.TLRPC.InputFile) r6[1];
        r0.g = (org.telegram.tgnet.TLRPC.InputEncryptedFile) r6[2];
        r0.h = (byte[]) r6[3];
        r0.i = (byte[]) r6[4];
        r0.c = java.lang.Math.max(r0.c, ((java.lang.Long) r6[5]).longValue());
     */
    @Override // zr7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void didReceivedNotification(int i, int i2, Object... objArr) {
        if (this.d || i != ds7.U1 || objArr.length < 6) {
            return;
        }
        String str = (String) objArr[0];
        Iterator it = this.c.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            cqb cqbVar = (cqb) it.next();
            if (!cqbVar.e && cqbVar.a.getAbsolutePath().equals(str)) {
                break;
            }
        }
    }

    public final void e(cqb cqbVar) {
        if (cqbVar.d) {
            return;
        }
        cqbVar.d = true;
        pe4.H(this.a).i0(cqbVar.a.getAbsolutePath(), this.b, false, 1L, 33554432, false);
    }
}
