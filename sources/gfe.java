// default package

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class gfe implements uv7 {
    public final int a;
    public final boolean b;
    public final HashMap c = new HashMap();
    public boolean d;

    public gfe(int i, boolean z) {
        this.a = i;
        this.b = z;
        yv7.f(i).a(this, yv7.W1);
    }

    public final synchronized void a(long j, File file, long j2, long j3) {
        ffe ffeVar = (ffe) this.c.get(Long.valueOf(j));
        if (this.d || ffeVar == null || ffeVar.e) {
            return;
        }
        e(ffeVar);
        ffeVar.b = Math.max(ffeVar.b, j2 + j3);
        og4.I(this.a).p(file.getAbsolutePath(), this.b, ffeVar.b, 0L, null);
    }

    public final synchronized void b(long j, long j2, File file) {
        ffe ffeVar = (ffe) this.c.get(Long.valueOf(j));
        if (this.d || ffeVar == null || ffeVar.e) {
            return;
        }
        e(ffeVar);
        ffeVar.b = Math.max(ffeVar.b, j2);
        ffeVar.c = j2;
        og4.I(this.a).p(file.getAbsolutePath(), this.b, ffeVar.b, j2, null);
    }

    public final synchronized void c(long j) {
        ffe ffeVar = (ffe) this.c.remove(Long.valueOf(j));
        if (ffeVar == null) {
            return;
        }
        ffeVar.e = true;
        if (ffeVar.d) {
            og4.I(this.a).b(ffeVar.a.getAbsolutePath(), this.b);
        }
    }

    public final synchronized void d(boolean z) {
        if (this.d) {
            return;
        }
        this.d = true;
        yv7.f(this.a).n(this, yv7.W1);
        if (z) {
            Iterator it = this.c.values().iterator();
            while (it.hasNext()) {
                ffe ffeVar = (ffe) it.next();
                if (ffeVar.d && !ffeVar.e) {
                    og4.I(this.a).b(ffeVar.a.getAbsolutePath(), this.b);
                }
                it.remove();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0038, code lost:
    
        r0.f = (p3c) r6[1];
        r0.g = (k3c) r6[2];
        r0.h = (byte[]) r6[3];
        r0.i = (byte[]) r6[4];
        r0.c = java.lang.Math.max(r0.c, ((java.lang.Long) r6[5]).longValue());
     */
    @Override // uv7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void didReceivedNotification(int i, int i2, Object... objArr) {
        if (this.d || i != yv7.W1 || objArr.length < 6) {
            return;
        }
        String str = (String) objArr[0];
        Iterator it = this.c.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ffe ffeVar = (ffe) it.next();
            if (!ffeVar.e && ffeVar.a.getAbsolutePath().equals(str)) {
                break;
            }
        }
    }

    public final void e(ffe ffeVar) {
        if (ffeVar.d) {
            return;
        }
        ffeVar.d = true;
        og4.I(this.a).j0(ffeVar.a.getAbsolutePath(), this.b, false, 1L, 33554432, false);
    }
}
