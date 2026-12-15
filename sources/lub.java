// default package

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class lub implements cy9, nv7 {
    public final int a;
    public final boolean b;
    public final HashMap c = new HashMap();
    public boolean d;

    public lub(int i, boolean z) {
        this.a = i;
        this.b = z;
        rv7.f(i).a(this, rv7.W1);
    }

    public final synchronized void a(long j, File file, long j2, long j3) {
        jub jubVar = (jub) this.c.get(Long.valueOf(j));
        if (this.d || jubVar == null || jubVar.e) {
            return;
        }
        e(jubVar);
        jubVar.b = Math.max(jubVar.b, j2 + j3);
        wf4.H(this.a).o(file.getAbsolutePath(), this.b, jubVar.b, 0L, null);
    }

    public final synchronized void b(long j, long j2, File file) {
        jub jubVar = (jub) this.c.get(Long.valueOf(j));
        if (this.d || jubVar == null || jubVar.e) {
            return;
        }
        e(jubVar);
        jubVar.b = Math.max(jubVar.b, j2);
        jubVar.c = j2;
        wf4.H(this.a).o(file.getAbsolutePath(), this.b, jubVar.b, j2, null);
    }

    public final synchronized void c(long j) {
        jub jubVar = (jub) this.c.remove(Long.valueOf(j));
        if (jubVar == null) {
            return;
        }
        jubVar.e = true;
        if (jubVar.d) {
            wf4.H(this.a).b(jubVar.a.getAbsolutePath(), this.b);
        }
    }

    public final synchronized void d(boolean z) {
        if (this.d) {
            return;
        }
        this.d = true;
        rv7.f(this.a).n(this, rv7.W1);
        if (z) {
            Iterator it = this.c.values().iterator();
            while (it.hasNext()) {
                jub jubVar = (jub) it.next();
                if (jubVar.d && !jubVar.e) {
                    wf4.H(this.a).b(jubVar.a.getAbsolutePath(), this.b);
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
    @Override // nv7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void didReceivedNotification(int i, int i2, Object... objArr) {
        if (this.d || i != rv7.W1 || objArr.length < 6) {
            return;
        }
        String str = (String) objArr[0];
        Iterator it = this.c.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            jub jubVar = (jub) it.next();
            if (!jubVar.e && jubVar.a.getAbsolutePath().equals(str)) {
                break;
            }
        }
    }

    public final void e(jub jubVar) {
        if (jubVar.d) {
            return;
        }
        jubVar.d = true;
        wf4.H(this.a).i0(jubVar.a.getAbsolutePath(), this.b, false, 1L, 33554432, false);
    }
}
