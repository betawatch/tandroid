// default package

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class lmd implements v5a, m28 {
    public final int a;
    public final boolean b;
    public final HashMap c = new HashMap();
    public boolean d;

    public lmd(int i, boolean z) {
        this.a = i;
        this.b = z;
        q28.f(i).a(this, q28.W1);
    }

    public final synchronized void a(long j, File file, long j2, long j3) {
        jmd jmdVar = (jmd) this.c.get(Long.valueOf(j));
        if (this.d || jmdVar == null || jmdVar.e) {
            return;
        }
        e(jmdVar);
        jmdVar.b = Math.max(jmdVar.b, j2 + j3);
        gk4.I(this.a).p(file.getAbsolutePath(), this.b, jmdVar.b, 0L, null);
    }

    public final synchronized void b(long j, long j2, File file) {
        jmd jmdVar = (jmd) this.c.get(Long.valueOf(j));
        if (this.d || jmdVar == null || jmdVar.e) {
            return;
        }
        e(jmdVar);
        jmdVar.b = Math.max(jmdVar.b, j2);
        jmdVar.c = j2;
        gk4.I(this.a).p(file.getAbsolutePath(), this.b, jmdVar.b, j2, null);
    }

    public final synchronized void c(long j) {
        jmd jmdVar = (jmd) this.c.remove(Long.valueOf(j));
        if (jmdVar == null) {
            return;
        }
        jmdVar.e = true;
        if (jmdVar.d) {
            gk4.I(this.a).b(jmdVar.a.getAbsolutePath(), this.b);
        }
    }

    public final synchronized void d(boolean z) {
        if (this.d) {
            return;
        }
        this.d = true;
        q28.f(this.a).n(this, q28.W1);
        if (z) {
            Iterator it = this.c.values().iterator();
            while (it.hasNext()) {
                jmd jmdVar = (jmd) it.next();
                if (jmdVar.d && !jmdVar.e) {
                    gk4.I(this.a).b(jmdVar.a.getAbsolutePath(), this.b);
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
    @Override // m28
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void didReceivedNotification(int i, int i2, Object... objArr) {
        if (this.d || i != q28.W1 || objArr.length < 6) {
            return;
        }
        String str = (String) objArr[0];
        Iterator it = this.c.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            jmd jmdVar = (jmd) it.next();
            if (!jmdVar.e && jmdVar.a.getAbsolutePath().equals(str)) {
                break;
            }
        }
    }

    public final void e(jmd jmdVar) {
        if (jmdVar.d) {
            return;
        }
        jmdVar.d = true;
        gk4.I(this.a).j0(jmdVar.a.getAbsolutePath(), this.b, false, 1L, 33554432, false);
    }
}
