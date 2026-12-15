// default package

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class nub implements dy9, ov7 {
    public final int a;
    public final boolean b;
    public final HashMap c = new HashMap();
    public boolean d;

    public nub(int i, boolean z) {
        this.a = i;
        this.b = z;
        sv7.f(i).a(this, sv7.W1);
    }

    public final synchronized void a(long j, File file, long j2, long j3) {
        lub lubVar = (lub) this.c.get(Long.valueOf(j));
        if (this.d || lubVar == null || lubVar.e) {
            return;
        }
        e(lubVar);
        lubVar.b = Math.max(lubVar.b, j2 + j3);
        xf4.H(this.a).o(file.getAbsolutePath(), this.b, lubVar.b, 0L, null);
    }

    public final synchronized void b(long j, long j2, File file) {
        lub lubVar = (lub) this.c.get(Long.valueOf(j));
        if (this.d || lubVar == null || lubVar.e) {
            return;
        }
        e(lubVar);
        lubVar.b = Math.max(lubVar.b, j2);
        lubVar.c = j2;
        xf4.H(this.a).o(file.getAbsolutePath(), this.b, lubVar.b, j2, null);
    }

    public final synchronized void c(long j) {
        lub lubVar = (lub) this.c.remove(Long.valueOf(j));
        if (lubVar == null) {
            return;
        }
        lubVar.e = true;
        if (lubVar.d) {
            xf4.H(this.a).b(lubVar.a.getAbsolutePath(), this.b);
        }
    }

    public final synchronized void d(boolean z) {
        if (this.d) {
            return;
        }
        this.d = true;
        sv7.f(this.a).n(this, sv7.W1);
        if (z) {
            Iterator it = this.c.values().iterator();
            while (it.hasNext()) {
                lub lubVar = (lub) it.next();
                if (lubVar.d && !lubVar.e) {
                    xf4.H(this.a).b(lubVar.a.getAbsolutePath(), this.b);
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
    @Override // ov7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void didReceivedNotification(int i, int i2, Object... objArr) {
        if (this.d || i != sv7.W1 || objArr.length < 6) {
            return;
        }
        String str = (String) objArr[0];
        Iterator it = this.c.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            lub lubVar = (lub) it.next();
            if (!lubVar.e && lubVar.a.getAbsolutePath().equals(str)) {
                break;
            }
        }
    }

    public final void e(lub lubVar) {
        if (lubVar.d) {
            return;
        }
        lubVar.d = true;
        xf4.H(this.a).i0(lubVar.a.getAbsolutePath(), this.b, false, 1L, 33554432, false);
    }
}
