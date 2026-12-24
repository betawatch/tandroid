// default package

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class p4c implements c7a, f38 {
    public final int a;
    public final boolean b;
    public final HashMap c = new HashMap();
    public boolean d;

    public p4c(int i, boolean z) {
        this.a = i;
        this.b = z;
        j38.f(i).a(this, j38.W1);
    }

    public final synchronized void a(long j, File file, long j2, long j3) {
        n4c n4cVar = (n4c) this.c.get(Long.valueOf(j));
        if (this.d || n4cVar == null || n4cVar.e) {
            return;
        }
        e(n4cVar);
        n4cVar.b = Math.max(n4cVar.b, j2 + j3);
        ok4.I(this.a).p(file.getAbsolutePath(), this.b, n4cVar.b, 0L, null);
    }

    public final synchronized void b(long j, long j2, File file) {
        n4c n4cVar = (n4c) this.c.get(Long.valueOf(j));
        if (this.d || n4cVar == null || n4cVar.e) {
            return;
        }
        e(n4cVar);
        n4cVar.b = Math.max(n4cVar.b, j2);
        n4cVar.c = j2;
        ok4.I(this.a).p(file.getAbsolutePath(), this.b, n4cVar.b, j2, null);
    }

    public final synchronized void c(long j) {
        n4c n4cVar = (n4c) this.c.remove(Long.valueOf(j));
        if (n4cVar == null) {
            return;
        }
        n4cVar.e = true;
        if (n4cVar.d) {
            ok4.I(this.a).b(n4cVar.a.getAbsolutePath(), this.b);
        }
    }

    public final synchronized void d(boolean z) {
        if (this.d) {
            return;
        }
        this.d = true;
        j38.f(this.a).n(this, j38.W1);
        if (z) {
            Iterator it = this.c.values().iterator();
            while (it.hasNext()) {
                n4c n4cVar = (n4c) it.next();
                if (n4cVar.d && !n4cVar.e) {
                    ok4.I(this.a).b(n4cVar.a.getAbsolutePath(), this.b);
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
    @Override // f38
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void didReceivedNotification(int i, int i2, Object... objArr) {
        if (this.d || i != j38.W1 || objArr.length < 6) {
            return;
        }
        String str = (String) objArr[0];
        Iterator it = this.c.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            n4c n4cVar = (n4c) it.next();
            if (!n4cVar.e && n4cVar.a.getAbsolutePath().equals(str)) {
                break;
            }
        }
    }

    public final void e(n4c n4cVar) {
        if (n4cVar.d) {
            return;
        }
        n4cVar.d = true;
        ok4.I(this.a).j0(n4cVar.a.getAbsolutePath(), this.b, false, 1L, 33554432, false);
    }
}
