// default package

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class eob implements xs9, hq7 {
    public final int a;
    public final boolean b;
    public final HashMap c = new HashMap();
    public boolean d;

    public eob(int i, boolean z) {
        this.a = i;
        this.b = z;
        lq7.f(i).a(this, lq7.U1);
    }

    public final synchronized void a(long j, File file, long j2, long j3) {
        cob cobVar = (cob) this.c.get(Long.valueOf(j));
        if (this.d || cobVar == null || cobVar.e) {
            return;
        }
        e(cobVar);
        cobVar.b = Math.max(cobVar.b, j2 + j3);
        zc4.H(this.a).o(file.getAbsolutePath(), this.b, cobVar.b, 0L, null);
    }

    public final synchronized void b(long j, long j2, File file) {
        cob cobVar = (cob) this.c.get(Long.valueOf(j));
        if (this.d || cobVar == null || cobVar.e) {
            return;
        }
        e(cobVar);
        cobVar.b = Math.max(cobVar.b, j2);
        cobVar.c = j2;
        zc4.H(this.a).o(file.getAbsolutePath(), this.b, cobVar.b, j2, null);
    }

    public final synchronized void c(long j) {
        cob cobVar = (cob) this.c.remove(Long.valueOf(j));
        if (cobVar == null) {
            return;
        }
        cobVar.e = true;
        if (cobVar.d) {
            zc4.H(this.a).b(cobVar.a.getAbsolutePath(), this.b);
        }
    }

    public final synchronized void d(boolean z) {
        if (this.d) {
            return;
        }
        this.d = true;
        lq7.f(this.a).n(this, lq7.U1);
        if (z) {
            Iterator it = this.c.values().iterator();
            while (it.hasNext()) {
                cob cobVar = (cob) it.next();
                if (cobVar.d && !cobVar.e) {
                    zc4.H(this.a).b(cobVar.a.getAbsolutePath(), this.b);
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
    @Override // hq7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void didReceivedNotification(int i, int i2, Object... objArr) {
        if (this.d || i != lq7.U1 || objArr.length < 6) {
            return;
        }
        String str = (String) objArr[0];
        Iterator it = this.c.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            cob cobVar = (cob) it.next();
            if (!cobVar.e && cobVar.a.getAbsolutePath().equals(str)) {
                break;
            }
        }
    }

    public final void e(cob cobVar) {
        if (cobVar.d) {
            return;
        }
        cobVar.d = true;
        zc4.H(this.a).h0(cobVar.a.getAbsolutePath(), this.b, false, 1L, 33554432, false);
    }
}
