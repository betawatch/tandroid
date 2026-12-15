// default package

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class eub implements zx9, kv7 {
    public final int a;
    public final boolean b;
    public final HashMap c = new HashMap();
    public boolean d;

    public eub(int i, boolean z) {
        this.a = i;
        this.b = z;
        ov7.f(i).a(this, ov7.W1);
    }

    public final synchronized void a(long j, File file, long j2, long j3) {
        cub cubVar = (cub) this.c.get(Long.valueOf(j));
        if (this.d || cubVar == null || cubVar.e) {
            return;
        }
        e(cubVar);
        cubVar.b = Math.max(cubVar.b, j2 + j3);
        uf4.H(this.a).o(file.getAbsolutePath(), this.b, cubVar.b, 0L, null);
    }

    public final synchronized void b(long j, long j2, File file) {
        cub cubVar = (cub) this.c.get(Long.valueOf(j));
        if (this.d || cubVar == null || cubVar.e) {
            return;
        }
        e(cubVar);
        cubVar.b = Math.max(cubVar.b, j2);
        cubVar.c = j2;
        uf4.H(this.a).o(file.getAbsolutePath(), this.b, cubVar.b, j2, null);
    }

    public final synchronized void c(long j) {
        cub cubVar = (cub) this.c.remove(Long.valueOf(j));
        if (cubVar == null) {
            return;
        }
        cubVar.e = true;
        if (cubVar.d) {
            uf4.H(this.a).b(cubVar.a.getAbsolutePath(), this.b);
        }
    }

    public final synchronized void d(boolean z) {
        if (this.d) {
            return;
        }
        this.d = true;
        ov7.f(this.a).n(this, ov7.W1);
        if (z) {
            Iterator it = this.c.values().iterator();
            while (it.hasNext()) {
                cub cubVar = (cub) it.next();
                if (cubVar.d && !cubVar.e) {
                    uf4.H(this.a).b(cubVar.a.getAbsolutePath(), this.b);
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
    @Override // kv7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void didReceivedNotification(int i, int i2, Object... objArr) {
        if (this.d || i != ov7.W1 || objArr.length < 6) {
            return;
        }
        String str = (String) objArr[0];
        Iterator it = this.c.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            cub cubVar = (cub) it.next();
            if (!cubVar.e && cubVar.a.getAbsolutePath().equals(str)) {
                break;
            }
        }
    }

    public final void e(cub cubVar) {
        if (cubVar.d) {
            return;
        }
        cubVar.d = true;
        uf4.H(this.a).i0(cubVar.a.getAbsolutePath(), this.b, false, 1L, 33554432, false);
    }
}
