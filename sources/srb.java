// default package

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class srb implements vv9, nt7 {
    public final int a;
    public final boolean b;
    public final HashMap c = new HashMap();
    public boolean d;

    public srb(int i, boolean z) {
        this.a = i;
        this.b = z;
        rt7.f(i).a(this, rt7.W1);
    }

    public final synchronized void a(long j, File file, long j2, long j3) {
        qrb qrbVar = (qrb) this.c.get(Long.valueOf(j));
        if (this.d || qrbVar == null || qrbVar.e) {
            return;
        }
        e(qrbVar);
        qrbVar.b = Math.max(qrbVar.b, j2 + j3);
        ze4.H(this.a).o(file.getAbsolutePath(), this.b, qrbVar.b, 0L, null);
    }

    public final synchronized void b(long j, long j2, File file) {
        qrb qrbVar = (qrb) this.c.get(Long.valueOf(j));
        if (this.d || qrbVar == null || qrbVar.e) {
            return;
        }
        e(qrbVar);
        qrbVar.b = Math.max(qrbVar.b, j2);
        qrbVar.c = j2;
        ze4.H(this.a).o(file.getAbsolutePath(), this.b, qrbVar.b, j2, null);
    }

    public final synchronized void c(long j) {
        qrb qrbVar = (qrb) this.c.remove(Long.valueOf(j));
        if (qrbVar == null) {
            return;
        }
        qrbVar.e = true;
        if (qrbVar.d) {
            ze4.H(this.a).b(qrbVar.a.getAbsolutePath(), this.b);
        }
    }

    public final synchronized void d(boolean z) {
        if (this.d) {
            return;
        }
        this.d = true;
        rt7.f(this.a).n(this, rt7.W1);
        if (z) {
            Iterator it = this.c.values().iterator();
            while (it.hasNext()) {
                qrb qrbVar = (qrb) it.next();
                if (qrbVar.d && !qrbVar.e) {
                    ze4.H(this.a).b(qrbVar.a.getAbsolutePath(), this.b);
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
    @Override // nt7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void didReceivedNotification(int i, int i2, Object... objArr) {
        if (this.d || i != rt7.W1 || objArr.length < 6) {
            return;
        }
        String str = (String) objArr[0];
        Iterator it = this.c.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            qrb qrbVar = (qrb) it.next();
            if (!qrbVar.e && qrbVar.a.getAbsolutePath().equals(str)) {
                break;
            }
        }
    }

    public final void e(qrb qrbVar) {
        if (qrbVar.d) {
            return;
        }
        qrbVar.d = true;
        ze4.H(this.a).i0(qrbVar.a.getAbsolutePath(), this.b, false, 1L, 33554432, false);
    }
}
