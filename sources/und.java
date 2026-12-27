// default package

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class und implements v6a, a38 {
    public final int a;
    public final boolean b;
    public final HashMap c = new HashMap();
    public boolean d;

    public und(int i, boolean z) {
        this.a = i;
        this.b = z;
        e38.f(i).a(this, e38.W1);
    }

    public final synchronized void a(long j, File file, long j2, long j3) {
        snd sndVar = (snd) this.c.get(Long.valueOf(j));
        if (this.d || sndVar == null || sndVar.e) {
            return;
        }
        e(sndVar);
        sndVar.b = Math.max(sndVar.b, j2 + j3);
        hk4.I(this.a).p(file.getAbsolutePath(), this.b, sndVar.b, 0L, null);
    }

    public final synchronized void b(long j, long j2, File file) {
        snd sndVar = (snd) this.c.get(Long.valueOf(j));
        if (this.d || sndVar == null || sndVar.e) {
            return;
        }
        e(sndVar);
        sndVar.b = Math.max(sndVar.b, j2);
        sndVar.c = j2;
        hk4.I(this.a).p(file.getAbsolutePath(), this.b, sndVar.b, j2, null);
    }

    public final synchronized void c(long j) {
        snd sndVar = (snd) this.c.remove(Long.valueOf(j));
        if (sndVar == null) {
            return;
        }
        sndVar.e = true;
        if (sndVar.d) {
            hk4.I(this.a).b(sndVar.a.getAbsolutePath(), this.b);
        }
    }

    public final synchronized void d(boolean z) {
        if (this.d) {
            return;
        }
        this.d = true;
        e38.f(this.a).n(this, e38.W1);
        if (z) {
            Iterator it = this.c.values().iterator();
            while (it.hasNext()) {
                snd sndVar = (snd) it.next();
                if (sndVar.d && !sndVar.e) {
                    hk4.I(this.a).b(sndVar.a.getAbsolutePath(), this.b);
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
    @Override // a38
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void didReceivedNotification(int i, int i2, Object... objArr) {
        if (this.d || i != e38.W1 || objArr.length < 6) {
            return;
        }
        String str = (String) objArr[0];
        Iterator it = this.c.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            snd sndVar = (snd) it.next();
            if (!sndVar.e && sndVar.a.getAbsolutePath().equals(str)) {
                break;
            }
        }
    }

    public final void e(snd sndVar) {
        if (sndVar.d) {
            return;
        }
        sndVar.d = true;
        hk4.I(this.a).j0(sndVar.a.getAbsolutePath(), this.b, false, 1L, 33554432, false);
    }
}
