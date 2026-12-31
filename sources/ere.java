// default package

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ere implements ss7 {
    public final int a;
    public final boolean b;
    public final HashMap c = new HashMap();
    public boolean d;

    public ere(int i, boolean z) {
        this.a = i;
        this.b = z;
        ws7.f(i).a(this, ws7.W1);
    }

    public final synchronized void a(long j, File file, long j2, long j3) {
        dre dreVar = (dre) this.c.get(Long.valueOf(j));
        if (this.d || dreVar == null || dreVar.e) {
            return;
        }
        e(dreVar);
        dreVar.b = Math.max(dreVar.b, j2 + j3);
        le4.I(this.a).p(file.getAbsolutePath(), this.b, dreVar.b, 0L, null);
    }

    public final synchronized void b(long j, long j2, File file) {
        dre dreVar = (dre) this.c.get(Long.valueOf(j));
        if (this.d || dreVar == null || dreVar.e) {
            return;
        }
        e(dreVar);
        dreVar.b = Math.max(dreVar.b, j2);
        dreVar.c = j2;
        le4.I(this.a).p(file.getAbsolutePath(), this.b, dreVar.b, j2, null);
    }

    public final synchronized void c(long j) {
        dre dreVar = (dre) this.c.remove(Long.valueOf(j));
        if (dreVar == null) {
            return;
        }
        dreVar.e = true;
        if (dreVar.d) {
            le4.I(this.a).b(dreVar.a.getAbsolutePath(), this.b);
        }
    }

    public final synchronized void d(boolean z) {
        if (this.d) {
            return;
        }
        this.d = true;
        ws7.f(this.a).n(this, ws7.W1);
        if (z) {
            Iterator it = this.c.values().iterator();
            while (it.hasNext()) {
                dre dreVar = (dre) it.next();
                if (dreVar.d && !dreVar.e) {
                    le4.I(this.a).b(dreVar.a.getAbsolutePath(), this.b);
                }
                it.remove();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0038, code lost:
    
        r0.f = (k1c) r6[1];
        r0.g = (f1c) r6[2];
        r0.h = (byte[]) r6[3];
        r0.i = (byte[]) r6[4];
        r0.c = java.lang.Math.max(r0.c, ((java.lang.Long) r6[5]).longValue());
     */
    @Override // ss7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void didReceivedNotification(int i, int i2, Object... objArr) {
        if (this.d || i != ws7.W1 || objArr.length < 6) {
            return;
        }
        String str = (String) objArr[0];
        Iterator it = this.c.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            dre dreVar = (dre) it.next();
            if (!dreVar.e && dreVar.a.getAbsolutePath().equals(str)) {
                break;
            }
        }
    }

    public final void e(dre dreVar) {
        if (dreVar.d) {
            return;
        }
        dreVar.d = true;
        le4.I(this.a).j0(dreVar.a.getAbsolutePath(), this.b, false, 1L, 33554432, false);
    }
}
