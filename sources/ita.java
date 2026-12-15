// default package

import android.util.Log;
import j$.util.Objects;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ita {
    public final hka a;
    public final eja b;
    public final dja c;
    public final z1c d;
    public final ja3 e;
    public final fx8 f;
    public final d03 g;
    public tia h;
    public boolean i;
    public boolean j;
    public String k;

    public ita(hka hkaVar, eja ejaVar, dja djaVar, z1c z1cVar, ja3 ja3Var, fx8 fx8Var, d03 d03Var) {
        hkaVar.getClass();
        ejaVar.getClass();
        djaVar.getClass();
        z1cVar.getClass();
        ja3Var.getClass();
        fx8Var.getClass();
        d03Var.getClass();
        this.a = hkaVar;
        this.b = ejaVar;
        this.c = djaVar;
        this.d = z1cVar;
        this.e = ja3Var;
        this.f = fx8Var;
        this.g = d03Var;
        this.k = "";
        s5e.b(vpe.a(d03Var), new eta(this, null, (byte) 0));
    }

    public final void a() {
        this.i = false;
        if (this.h == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f.a());
        s5e.b(vpe.a(this.g), new eta(this, null, (byte) 1));
    }

    public final void b() {
        byte b = 1;
        this.i = true;
        tia tiaVar = this.h;
        if (tiaVar == null) {
            this.j = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
            return;
        }
        qz2 qz2Var = null;
        if (tiaVar == null) {
            dy5.e("localSessionData");
            throw null;
        }
        Log.d("FirebaseSessions", "App foregrounded on " + this.f.a());
        if (d(tiaVar) || c(tiaVar)) {
            s5e.b(vpe.a(this.g), new en4(this, tiaVar, qz2Var, b));
        }
    }

    public final boolean c(tia tiaVar) {
        Map map = tiaVar.c;
        boolean z = true;
        fx8 fx8Var = this.f;
        if (map == null) {
            Log.d("FirebaseSessions", "No process data for " + fx8Var.a());
            return true;
        }
        fx8Var.getClass();
        dx8 dx8Var = (dx8) map.get(fx8Var.a());
        if (dx8Var != null && dx8Var.a == fx8Var.c && dy5.a(dx8Var.b, (String) fx8Var.d.getValue())) {
            z = false;
        }
        if (z) {
            Log.d("FirebaseSessions", "Process " + fx8Var.a() + " is stale");
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (bv3.c(r8) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0037, code lost:
    
        if (bv3.c(r8) == false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(tia tiaVar) {
        long c;
        v1c v1cVar = tiaVar.b;
        xia xiaVar = tiaVar.a;
        if (v1cVar == null) {
            Log.d("FirebaseSessions", "Session " + xiaVar.a + " has not backgrounded yet");
            return false;
        }
        this.d.getClass();
        v1c a = z1c.a();
        int i = bv3.d;
        long d = ave.d(a.a - v1cVar.a, fv3.c);
        hka hkaVar = this.a;
        bv3 c2 = hkaVar.a.c();
        if (c2 != null) {
            c = c2.a;
            if (c > 0) {
            }
        }
        bv3 c3 = hkaVar.b.c();
        if (c3 != null) {
            c = c3.a;
            if (c > 0) {
            }
        }
        c = ave.c(30, fv3.e);
        boolean z = bv3.b(d, c) > 0;
        if (z) {
            Log.d("FirebaseSessions", "Session " + xiaVar.a + " is expired");
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(String str, fta ftaVar, qz2 qz2Var) {
        hta htaVar;
        int i;
        String str2;
        if (qz2Var instanceof hta) {
            htaVar = (hta) qz2Var;
            int i2 = htaVar.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                htaVar.e = i2 - TLObject.FLAG_31;
                Object obj = htaVar.c;
                m03 m03Var = m03.a;
                i = htaVar.e;
                if (i != 0) {
                    a9f.b(obj);
                    if (dy5.a(this.k, str)) {
                        return mjc.a;
                    }
                    this.k = str;
                    ln4 ln4Var = ln4.a;
                    htaVar.a = str;
                    htaVar.b = ftaVar;
                    htaVar.e = 1;
                    obj = ln4Var.b(htaVar);
                    if (obj == m03Var) {
                        return m03Var;
                    }
                } else {
                    if (i != 1) {
                        prb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ftaVar = htaVar.b;
                    str = htaVar.a;
                    a9f.b(obj);
                }
                for (k13 k13Var : ((Map) obj).values()) {
                    pja pjaVar = new pja(str);
                    k13Var.getClass();
                    String str3 = "App Quality Sessions session changed: " + pjaVar;
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", str3, null);
                    }
                    v37 v37Var = k13Var.b;
                    synchronized (v37Var) {
                        if (!Objects.equals((String) v37Var.d, str)) {
                            v37.c0((gh4) v37Var.b, (String) v37Var.c, str);
                            v37Var.d = str;
                        }
                    }
                    int ordinal = ftaVar.ordinal();
                    if (ordinal == 0) {
                        str2 = "Notified " + oja.a + " of new session " + str;
                    } else {
                        if (ordinal != 1) {
                            throw new ks2();
                        }
                        str2 = "Notified " + oja.a + " of new fallback session " + str;
                    }
                    Log.d("FirebaseSessions", str2);
                }
                return mjc.a;
            }
        }
        htaVar = new hta(this, qz2Var);
        Object obj2 = htaVar.c;
        m03 m03Var2 = m03.a;
        i = htaVar.e;
        if (i != 0) {
        }
        while (r5.hasNext()) {
        }
        return mjc.a;
    }
}
