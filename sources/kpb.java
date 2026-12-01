// default package

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class kpb implements zt9, jr7 {
    public final int a;
    public final boolean b;
    public final HashMap c = new HashMap();
    public boolean d;

    public kpb(int i, boolean z) {
        this.a = i;
        this.b = z;
        nr7.f(i).a(this, nr7.U1);
    }

    public final synchronized void a(long j, File file, long j2, long j3) {
        ipb ipbVar = (ipb) this.c.get(Long.valueOf(j));
        if (this.d || ipbVar == null || ipbVar.e) {
            return;
        }
        e(ipbVar);
        ipbVar.b = Math.max(ipbVar.b, j2 + j3);
        vd4.H(this.a).o(file.getAbsolutePath(), this.b, ipbVar.b, 0L, null);
    }

    public final synchronized void b(long j, long j2, File file) {
        ipb ipbVar = (ipb) this.c.get(Long.valueOf(j));
        if (this.d || ipbVar == null || ipbVar.e) {
            return;
        }
        e(ipbVar);
        ipbVar.b = Math.max(ipbVar.b, j2);
        ipbVar.c = j2;
        vd4.H(this.a).o(file.getAbsolutePath(), this.b, ipbVar.b, j2, null);
    }

    public final synchronized void c(long j) {
        ipb ipbVar = (ipb) this.c.remove(Long.valueOf(j));
        if (ipbVar == null) {
            return;
        }
        ipbVar.e = true;
        if (ipbVar.d) {
            vd4.H(this.a).b(ipbVar.a.getAbsolutePath(), this.b);
        }
    }

    public final synchronized void d(boolean z) {
        if (this.d) {
            return;
        }
        this.d = true;
        nr7.f(this.a).n(this, nr7.U1);
        if (z) {
            Iterator it = this.c.values().iterator();
            while (it.hasNext()) {
                ipb ipbVar = (ipb) it.next();
                if (ipbVar.d && !ipbVar.e) {
                    vd4.H(this.a).b(ipbVar.a.getAbsolutePath(), this.b);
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
    @Override // jr7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void didReceivedNotification(int i, int i2, Object... objArr) {
        if (this.d || i != nr7.U1 || objArr.length < 6) {
            return;
        }
        String str = (String) objArr[0];
        Iterator it = this.c.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ipb ipbVar = (ipb) it.next();
            if (!ipbVar.e && ipbVar.a.getAbsolutePath().equals(str)) {
                break;
            }
        }
    }

    public final void e(ipb ipbVar) {
        if (ipbVar.d) {
            return;
        }
        ipbVar.d = true;
        vd4.H(this.a).i0(ipbVar.a.getAbsolutePath(), this.b, false, 1L, 33554432, false);
    }
}
