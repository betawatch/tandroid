// default package

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class inb implements yr9, kp7 {
    public final int a;
    public final boolean b;
    public final HashMap c = new HashMap();
    public boolean d;

    public inb(int i, boolean z) {
        this.a = i;
        this.b = z;
        op7.f(i).a(this, op7.U1);
    }

    public final synchronized void a(long j, File file, long j2, long j3) {
        gnb gnbVar = (gnb) this.c.get(Long.valueOf(j));
        if (this.d || gnbVar == null || gnbVar.e) {
            return;
        }
        e(gnbVar);
        gnbVar.b = Math.max(gnbVar.b, j2 + j3);
        ad4.G(this.a).n(file.getAbsolutePath(), this.b, gnbVar.b, 0L, null);
    }

    public final synchronized void b(long j, long j2, File file) {
        gnb gnbVar = (gnb) this.c.get(Long.valueOf(j));
        if (this.d || gnbVar == null || gnbVar.e) {
            return;
        }
        e(gnbVar);
        gnbVar.b = Math.max(gnbVar.b, j2);
        gnbVar.c = j2;
        ad4.G(this.a).n(file.getAbsolutePath(), this.b, gnbVar.b, j2, null);
    }

    public final synchronized void c(long j) {
        gnb gnbVar = (gnb) this.c.remove(Long.valueOf(j));
        if (gnbVar == null) {
            return;
        }
        gnbVar.e = true;
        if (gnbVar.d) {
            ad4.G(this.a).b(gnbVar.a.getAbsolutePath(), this.b);
        }
    }

    public final synchronized void d(boolean z) {
        if (this.d) {
            return;
        }
        this.d = true;
        op7.f(this.a).n(this, op7.U1);
        if (z) {
            Iterator it = this.c.values().iterator();
            while (it.hasNext()) {
                gnb gnbVar = (gnb) it.next();
                if (gnbVar.d && !gnbVar.e) {
                    ad4.G(this.a).b(gnbVar.a.getAbsolutePath(), this.b);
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
    @Override // kp7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void didReceivedNotification(int i, int i2, Object... objArr) {
        if (this.d || i != op7.U1 || objArr.length < 6) {
            return;
        }
        String str = (String) objArr[0];
        Iterator it = this.c.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            gnb gnbVar = (gnb) it.next();
            if (!gnbVar.e && gnbVar.a.getAbsolutePath().equals(str)) {
                break;
            }
        }
    }

    public final void e(gnb gnbVar) {
        if (gnbVar.d) {
            return;
        }
        gnbVar.d = true;
        ad4.G(this.a).g0(gnbVar.a.getAbsolutePath(), this.b, false, 1L, 33554432, false);
    }
}
