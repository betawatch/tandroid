// default package

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class j3c implements c6a, r28 {
    public final int a;
    public final boolean b;
    public final HashMap c = new HashMap();
    public boolean d;

    public j3c(int i, boolean z) {
        this.a = i;
        this.b = z;
        v28.f(i).a(this, v28.W1);
    }

    public final synchronized void a(long j, File file, long j2, long j3) {
        h3c h3cVar = (h3c) this.c.get(Long.valueOf(j));
        if (this.d || h3cVar == null || h3cVar.e) {
            return;
        }
        e(h3cVar);
        h3cVar.b = Math.max(h3cVar.b, j2 + j3);
        mk4.I(this.a).p(file.getAbsolutePath(), this.b, h3cVar.b, 0L, null);
    }

    public final synchronized void b(long j, long j2, File file) {
        h3c h3cVar = (h3c) this.c.get(Long.valueOf(j));
        if (this.d || h3cVar == null || h3cVar.e) {
            return;
        }
        e(h3cVar);
        h3cVar.b = Math.max(h3cVar.b, j2);
        h3cVar.c = j2;
        mk4.I(this.a).p(file.getAbsolutePath(), this.b, h3cVar.b, j2, null);
    }

    public final synchronized void c(long j) {
        h3c h3cVar = (h3c) this.c.remove(Long.valueOf(j));
        if (h3cVar == null) {
            return;
        }
        h3cVar.e = true;
        if (h3cVar.d) {
            mk4.I(this.a).b(h3cVar.a.getAbsolutePath(), this.b);
        }
    }

    public final synchronized void d(boolean z) {
        if (this.d) {
            return;
        }
        this.d = true;
        v28.f(this.a).n(this, v28.W1);
        if (z) {
            Iterator it = this.c.values().iterator();
            while (it.hasNext()) {
                h3c h3cVar = (h3c) it.next();
                if (h3cVar.d && !h3cVar.e) {
                    mk4.I(this.a).b(h3cVar.a.getAbsolutePath(), this.b);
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
    @Override // r28
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void didReceivedNotification(int i, int i2, Object... objArr) {
        if (this.d || i != v28.W1 || objArr.length < 6) {
            return;
        }
        String str = (String) objArr[0];
        Iterator it = this.c.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            h3c h3cVar = (h3c) it.next();
            if (!h3cVar.e && h3cVar.a.getAbsolutePath().equals(str)) {
                break;
            }
        }
    }

    public final void e(h3c h3cVar) {
        if (h3cVar.d) {
            return;
        }
        h3cVar.d = true;
        mk4.I(this.a).j0(h3cVar.a.getAbsolutePath(), this.b, false, 1L, 33554432, false);
    }
}
