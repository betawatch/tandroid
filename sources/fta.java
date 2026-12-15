// default package

import android.util.Log;
import j$.util.Objects;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class fta {
    public final eka a;
    public final bja b;
    public final aja c;
    public final s1c d;
    public final ja3 e;
    public final cx8 f;
    public final d03 g;
    public qia h;
    public boolean i;
    public boolean j;
    public String k;

    public fta(eka ekaVar, bja bjaVar, aja ajaVar, s1c s1cVar, ja3 ja3Var, cx8 cx8Var, d03 d03Var) {
        ekaVar.getClass();
        bjaVar.getClass();
        ajaVar.getClass();
        s1cVar.getClass();
        ja3Var.getClass();
        cx8Var.getClass();
        d03Var.getClass();
        this.a = ekaVar;
        this.b = bjaVar;
        this.c = ajaVar;
        this.d = s1cVar;
        this.e = ja3Var;
        this.f = cx8Var;
        this.g = d03Var;
        this.k = "";
        i5e.b(lpe.a(d03Var), new bta(this, null, (byte) 0));
    }

    public final void a() {
        this.i = false;
        if (this.h == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f.a());
        i5e.b(lpe.a(this.g), new bta(this, null, (byte) 1));
    }

    public final void b() {
        byte b = 1;
        this.i = true;
        qia qiaVar = this.h;
        if (qiaVar == null) {
            this.j = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
            return;
        }
        qz2 qz2Var = null;
        if (qiaVar == null) {
            by5.e("localSessionData");
            throw null;
        }
        Log.d("FirebaseSessions", "App foregrounded on " + this.f.a());
        if (d(qiaVar) || c(qiaVar)) {
            i5e.b(lpe.a(this.g), new cn4(this, qiaVar, qz2Var, b));
        }
    }

    public final boolean c(qia qiaVar) {
        Map map = qiaVar.c;
        boolean z = true;
        cx8 cx8Var = this.f;
        if (map == null) {
            Log.d("FirebaseSessions", "No process data for " + cx8Var.a());
            return true;
        }
        cx8Var.getClass();
        ax8 ax8Var = (ax8) map.get(cx8Var.a());
        if (ax8Var != null && ax8Var.a == cx8Var.c && by5.a(ax8Var.b, (String) cx8Var.d.getValue())) {
            z = false;
        }
        if (z) {
            Log.d("FirebaseSessions", "Process " + cx8Var.a() + " is stale");
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (zu3.c(r8) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0037, code lost:
    
        if (zu3.c(r8) == false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(qia qiaVar) {
        long c;
        o1c o1cVar = qiaVar.b;
        uia uiaVar = qiaVar.a;
        if (o1cVar == null) {
            Log.d("FirebaseSessions", "Session " + uiaVar.a + " has not backgrounded yet");
            return false;
        }
        this.d.getClass();
        o1c a = s1c.a();
        int i = zu3.d;
        long d = que.d(a.a - o1cVar.a, dv3.c);
        eka ekaVar = this.a;
        zu3 c2 = ekaVar.a.c();
        if (c2 != null) {
            c = c2.a;
            if (c > 0) {
            }
        }
        zu3 c3 = ekaVar.b.c();
        if (c3 != null) {
            c = c3.a;
            if (c > 0) {
            }
        }
        c = que.c(30, dv3.e);
        boolean z = zu3.b(d, c) > 0;
        if (z) {
            Log.d("FirebaseSessions", "Session " + uiaVar.a + " is expired");
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(String str, cta ctaVar, qz2 qz2Var) {
        eta etaVar;
        int i;
        String str2;
        if (qz2Var instanceof eta) {
            etaVar = (eta) qz2Var;
            int i2 = etaVar.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                etaVar.e = i2 - TLObject.FLAG_31;
                Object obj = etaVar.c;
                m03 m03Var = m03.a;
                i = etaVar.e;
                if (i != 0) {
                    q8f.b(obj);
                    if (by5.a(this.k, str)) {
                        return fjc.a;
                    }
                    this.k = str;
                    jn4 jn4Var = jn4.a;
                    etaVar.a = str;
                    etaVar.b = ctaVar;
                    etaVar.e = 1;
                    obj = jn4Var.b(etaVar);
                    if (obj == m03Var) {
                        return m03Var;
                    }
                } else {
                    if (i != 1) {
                        irb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ctaVar = etaVar.b;
                    str = etaVar.a;
                    q8f.b(obj);
                }
                for (k13 k13Var : ((Map) obj).values()) {
                    mja mjaVar = new mja(str);
                    k13Var.getClass();
                    String str3 = "App Quality Sessions session changed: " + mjaVar;
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", str3, null);
                    }
                    s37 s37Var = k13Var.b;
                    synchronized (s37Var) {
                        if (!Objects.equals((String) s37Var.d, str)) {
                            s37.c0((eh4) s37Var.b, (String) s37Var.c, str);
                            s37Var.d = str;
                        }
                    }
                    int ordinal = ctaVar.ordinal();
                    if (ordinal == 0) {
                        str2 = "Notified " + lja.a + " of new session " + str;
                    } else {
                        if (ordinal != 1) {
                            throw new ks2();
                        }
                        str2 = "Notified " + lja.a + " of new fallback session " + str;
                    }
                    Log.d("FirebaseSessions", str2);
                }
                return fjc.a;
            }
        }
        etaVar = new eta(this, qz2Var);
        Object obj2 = etaVar.c;
        m03 m03Var2 = m03.a;
        i = etaVar.e;
        if (i != 0) {
        }
        while (r5.hasNext()) {
        }
        return fjc.a;
    }
}
