// default package

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class cie implements ax7 {
    public final int a;
    public final boolean b;
    public final HashMap c = new HashMap();
    public boolean d;

    public cie(int i, boolean z) {
        this.a = i;
        this.b = z;
        ex7.f(i).a(this, ex7.W1);
    }

    public final synchronized void a(long j, File file, long j2, long j3) {
        bie bieVar = (bie) this.c.get(Long.valueOf(j));
        if (this.d || bieVar == null || bieVar.e) {
            return;
        }
        e(bieVar);
        bieVar.b = Math.max(bieVar.b, j2 + j3);
        pg4.I(this.a).p(file.getAbsolutePath(), this.b, bieVar.b, 0L, null);
    }

    public final synchronized void b(long j, long j2, File file) {
        bie bieVar = (bie) this.c.get(Long.valueOf(j));
        if (this.d || bieVar == null || bieVar.e) {
            return;
        }
        e(bieVar);
        bieVar.b = Math.max(bieVar.b, j2);
        bieVar.c = j2;
        pg4.I(this.a).p(file.getAbsolutePath(), this.b, bieVar.b, j2, null);
    }

    public final synchronized void c(long j) {
        bie bieVar = (bie) this.c.remove(Long.valueOf(j));
        if (bieVar == null) {
            return;
        }
        bieVar.e = true;
        if (bieVar.d) {
            pg4.I(this.a).b(bieVar.a.getAbsolutePath(), this.b);
        }
    }

    public final synchronized void d(boolean z) {
        if (this.d) {
            return;
        }
        this.d = true;
        ex7.f(this.a).n(this, ex7.W1);
        if (z) {
            Iterator it = this.c.values().iterator();
            while (it.hasNext()) {
                bie bieVar = (bie) it.next();
                if (bieVar.d && !bieVar.e) {
                    pg4.I(this.a).b(bieVar.a.getAbsolutePath(), this.b);
                }
                it.remove();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0038, code lost:
    
        r0.f = (g6c) r6[1];
        r0.g = (b6c) r6[2];
        r0.h = (byte[]) r6[3];
        r0.i = (byte[]) r6[4];
        r0.c = java.lang.Math.max(r0.c, ((java.lang.Long) r6[5]).longValue());
     */
    @Override // ax7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void didReceivedNotification(int i, int i2, Object... objArr) {
        if (this.d || i != ex7.W1 || objArr.length < 6) {
            return;
        }
        String str = (String) objArr[0];
        Iterator it = this.c.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            bie bieVar = (bie) it.next();
            if (!bieVar.e && bieVar.a.getAbsolutePath().equals(str)) {
                break;
            }
        }
    }

    public final void e(bie bieVar) {
        if (bieVar.d) {
            return;
        }
        bieVar.d = true;
        pg4.I(this.a).j0(bieVar.a.getAbsolutePath(), this.b, false, 1L, 33554432, false);
    }
}
