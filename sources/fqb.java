// default package

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class fqb implements qu9, as7 {
    public final int a;
    public final boolean b;
    public final HashMap c = new HashMap();
    public boolean d;

    public fqb(int i, boolean z) {
        this.a = i;
        this.b = z;
        es7.f(i).a(this, es7.U1);
    }

    public final synchronized void a(long j, File file, long j2, long j3) {
        dqb dqbVar = (dqb) this.c.get(Long.valueOf(j));
        if (this.d || dqbVar == null || dqbVar.e) {
            return;
        }
        e(dqbVar);
        dqbVar.b = Math.max(dqbVar.b, j2 + j3);
        qe4.H(this.a).o(file.getAbsolutePath(), this.b, dqbVar.b, 0L, null);
    }

    public final synchronized void b(long j, long j2, File file) {
        dqb dqbVar = (dqb) this.c.get(Long.valueOf(j));
        if (this.d || dqbVar == null || dqbVar.e) {
            return;
        }
        e(dqbVar);
        dqbVar.b = Math.max(dqbVar.b, j2);
        dqbVar.c = j2;
        qe4.H(this.a).o(file.getAbsolutePath(), this.b, dqbVar.b, j2, null);
    }

    public final synchronized void c(long j) {
        dqb dqbVar = (dqb) this.c.remove(Long.valueOf(j));
        if (dqbVar == null) {
            return;
        }
        dqbVar.e = true;
        if (dqbVar.d) {
            qe4.H(this.a).b(dqbVar.a.getAbsolutePath(), this.b);
        }
    }

    public final synchronized void d(boolean z) {
        if (this.d) {
            return;
        }
        this.d = true;
        es7.f(this.a).n(this, es7.U1);
        if (z) {
            Iterator it = this.c.values().iterator();
            while (it.hasNext()) {
                dqb dqbVar = (dqb) it.next();
                if (dqbVar.d && !dqbVar.e) {
                    qe4.H(this.a).b(dqbVar.a.getAbsolutePath(), this.b);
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
    @Override // as7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void didReceivedNotification(int i, int i2, Object... objArr) {
        if (this.d || i != es7.U1 || objArr.length < 6) {
            return;
        }
        String str = (String) objArr[0];
        Iterator it = this.c.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            dqb dqbVar = (dqb) it.next();
            if (!dqbVar.e && dqbVar.a.getAbsolutePath().equals(str)) {
                break;
            }
        }
    }

    public final void e(dqb dqbVar) {
        if (dqbVar.d) {
            return;
        }
        dqbVar.d = true;
        qe4.H(this.a).i0(dqbVar.a.getAbsolutePath(), this.b, false, 1L, 33554432, false);
    }
}
