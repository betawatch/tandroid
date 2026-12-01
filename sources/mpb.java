// default package

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class mpb implements au9, kr7 {
    public final int a;
    public final boolean b;
    public final HashMap c = new HashMap();
    public boolean d;

    public mpb(int i, boolean z) {
        this.a = i;
        this.b = z;
        or7.f(i).a(this, or7.U1);
    }

    public final synchronized void a(long j, File file, long j2, long j3) {
        kpb kpbVar = (kpb) this.c.get(Long.valueOf(j));
        if (this.d || kpbVar == null || kpbVar.e) {
            return;
        }
        e(kpbVar);
        kpbVar.b = Math.max(kpbVar.b, j2 + j3);
        ud4.H(this.a).o(file.getAbsolutePath(), this.b, kpbVar.b, 0L, null);
    }

    public final synchronized void b(long j, long j2, File file) {
        kpb kpbVar = (kpb) this.c.get(Long.valueOf(j));
        if (this.d || kpbVar == null || kpbVar.e) {
            return;
        }
        e(kpbVar);
        kpbVar.b = Math.max(kpbVar.b, j2);
        kpbVar.c = j2;
        ud4.H(this.a).o(file.getAbsolutePath(), this.b, kpbVar.b, j2, null);
    }

    public final synchronized void c(long j) {
        kpb kpbVar = (kpb) this.c.remove(Long.valueOf(j));
        if (kpbVar == null) {
            return;
        }
        kpbVar.e = true;
        if (kpbVar.d) {
            ud4.H(this.a).b(kpbVar.a.getAbsolutePath(), this.b);
        }
    }

    public final synchronized void d(boolean z) {
        if (this.d) {
            return;
        }
        this.d = true;
        or7.f(this.a).n(this, or7.U1);
        if (z) {
            Iterator it = this.c.values().iterator();
            while (it.hasNext()) {
                kpb kpbVar = (kpb) it.next();
                if (kpbVar.d && !kpbVar.e) {
                    ud4.H(this.a).b(kpbVar.a.getAbsolutePath(), this.b);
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
    @Override // kr7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void didReceivedNotification(int i, int i2, Object... objArr) {
        if (this.d || i != or7.U1 || objArr.length < 6) {
            return;
        }
        String str = (String) objArr[0];
        Iterator it = this.c.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            kpb kpbVar = (kpb) it.next();
            if (!kpbVar.e && kpbVar.a.getAbsolutePath().equals(str)) {
                break;
            }
        }
    }

    public final void e(kpb kpbVar) {
        if (kpbVar.d) {
            return;
        }
        kpbVar.d = true;
        ud4.H(this.a).i0(kpbVar.a.getAbsolutePath(), this.b, false, 1L, 33554432, false);
    }
}
