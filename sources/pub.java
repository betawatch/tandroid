// default package

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class pub implements fy9, qv7 {
    public final int a;
    public final boolean b;
    public final HashMap c = new HashMap();
    public boolean d;

    public pub(int i, boolean z) {
        this.a = i;
        this.b = z;
        uv7.f(i).a(this, uv7.W1);
    }

    public final synchronized void a(long j, File file, long j2, long j3) {
        nub nubVar = (nub) this.c.get(Long.valueOf(j));
        if (this.d || nubVar == null || nubVar.e) {
            return;
        }
        e(nubVar);
        nubVar.b = Math.max(nubVar.b, j2 + j3);
        xf4.H(this.a).o(file.getAbsolutePath(), this.b, nubVar.b, 0L, null);
    }

    public final synchronized void b(long j, long j2, File file) {
        nub nubVar = (nub) this.c.get(Long.valueOf(j));
        if (this.d || nubVar == null || nubVar.e) {
            return;
        }
        e(nubVar);
        nubVar.b = Math.max(nubVar.b, j2);
        nubVar.c = j2;
        xf4.H(this.a).o(file.getAbsolutePath(), this.b, nubVar.b, j2, null);
    }

    public final synchronized void c(long j) {
        nub nubVar = (nub) this.c.remove(Long.valueOf(j));
        if (nubVar == null) {
            return;
        }
        nubVar.e = true;
        if (nubVar.d) {
            xf4.H(this.a).b(nubVar.a.getAbsolutePath(), this.b);
        }
    }

    public final synchronized void d(boolean z) {
        if (this.d) {
            return;
        }
        this.d = true;
        uv7.f(this.a).n(this, uv7.W1);
        if (z) {
            Iterator it = this.c.values().iterator();
            while (it.hasNext()) {
                nub nubVar = (nub) it.next();
                if (nubVar.d && !nubVar.e) {
                    xf4.H(this.a).b(nubVar.a.getAbsolutePath(), this.b);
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
    @Override // qv7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void didReceivedNotification(int i, int i2, Object... objArr) {
        if (this.d || i != uv7.W1 || objArr.length < 6) {
            return;
        }
        String str = (String) objArr[0];
        Iterator it = this.c.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            nub nubVar = (nub) it.next();
            if (!nubVar.e && nubVar.a.getAbsolutePath().equals(str)) {
                break;
            }
        }
    }

    public final void e(nub nubVar) {
        if (nubVar.d) {
            return;
        }
        nubVar.d = true;
        xf4.H(this.a).i0(nubVar.a.getAbsolutePath(), this.b, false, 1L, 33554432, false);
    }
}
