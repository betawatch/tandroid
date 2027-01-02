// default package

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class jre implements fq7 {
    public final int a;
    public final boolean b;
    public final HashMap c = new HashMap();
    public boolean d;

    public jre(int i, boolean z) {
        this.a = i;
        this.b = z;
        jq7.f(i).a(this, jq7.W1);
    }

    public final synchronized void a(long j, File file, long j2, long j3) {
        ire ireVar = (ire) this.c.get(Long.valueOf(j));
        if (this.d || ireVar == null || ireVar.e) {
            return;
        }
        e(ireVar);
        ireVar.b = Math.max(ireVar.b, j2 + j3);
        sc4.I(this.a).p(file.getAbsolutePath(), this.b, ireVar.b, 0L, null);
    }

    public final synchronized void b(long j, long j2, File file) {
        ire ireVar = (ire) this.c.get(Long.valueOf(j));
        if (this.d || ireVar == null || ireVar.e) {
            return;
        }
        e(ireVar);
        ireVar.b = Math.max(ireVar.b, j2);
        ireVar.c = j2;
        sc4.I(this.a).p(file.getAbsolutePath(), this.b, ireVar.b, j2, null);
    }

    public final synchronized void c(long j) {
        ire ireVar = (ire) this.c.remove(Long.valueOf(j));
        if (ireVar == null) {
            return;
        }
        ireVar.e = true;
        if (ireVar.d) {
            sc4.I(this.a).b(ireVar.a.getAbsolutePath(), this.b);
        }
    }

    public final synchronized void d(boolean z) {
        if (this.d) {
            return;
        }
        this.d = true;
        jq7.f(this.a).n(this, jq7.W1);
        if (z) {
            Iterator it = this.c.values().iterator();
            while (it.hasNext()) {
                ire ireVar = (ire) it.next();
                if (ireVar.d && !ireVar.e) {
                    sc4.I(this.a).b(ireVar.a.getAbsolutePath(), this.b);
                }
                it.remove();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0038, code lost:
    
        r0.f = (qzb) r6[1];
        r0.g = (kzb) r6[2];
        r0.h = (byte[]) r6[3];
        r0.i = (byte[]) r6[4];
        r0.c = java.lang.Math.max(r0.c, ((java.lang.Long) r6[5]).longValue());
     */
    @Override // fq7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void didReceivedNotification(int i, int i2, Object... objArr) {
        if (this.d || i != jq7.W1 || objArr.length < 6) {
            return;
        }
        String str = (String) objArr[0];
        Iterator it = this.c.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ire ireVar = (ire) it.next();
            if (!ireVar.e && ireVar.a.getAbsolutePath().equals(str)) {
                break;
            }
        }
    }

    public final void e(ire ireVar) {
        if (ireVar.d) {
            return;
        }
        ireVar.d = true;
        sc4.I(this.a).j0(ireVar.a.getAbsolutePath(), this.b, false, 1L, 33554432, false);
    }
}
