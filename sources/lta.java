// default package

import android.util.Log;
import j$.util.Objects;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class lta {
    public final kka a;
    public final hja b;
    public final gja c;
    public final d2c d;
    public final ja3 e;
    public final ix8 f;
    public final d03 g;
    public wia h;
    public boolean i;
    public boolean j;
    public String k;

    public lta(kka kkaVar, hja hjaVar, gja gjaVar, d2c d2cVar, ja3 ja3Var, ix8 ix8Var, d03 d03Var) {
        kkaVar.getClass();
        hjaVar.getClass();
        gjaVar.getClass();
        d2cVar.getClass();
        ja3Var.getClass();
        ix8Var.getClass();
        d03Var.getClass();
        this.a = kkaVar;
        this.b = hjaVar;
        this.c = gjaVar;
        this.d = d2cVar;
        this.e = ja3Var;
        this.f = ix8Var;
        this.g = d03Var;
        this.k = "";
        w5e.b(zpe.a(d03Var), new hta(this, null, (byte) 0));
    }

    public final void a() {
        this.i = false;
        if (this.h == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f.a());
        w5e.b(zpe.a(this.g), new hta(this, null, (byte) 1));
    }

    public final void b() {
        byte b = 1;
        this.i = true;
        wia wiaVar = this.h;
        if (wiaVar == null) {
            this.j = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
            return;
        }
        qz2 qz2Var = null;
        if (wiaVar == null) {
            gy5.e("localSessionData");
            throw null;
        }
        Log.d("FirebaseSessions", "App foregrounded on " + this.f.a());
        if (d(wiaVar) || c(wiaVar)) {
            w5e.b(zpe.a(this.g), new fn4(this, wiaVar, qz2Var, b));
        }
    }

    public final boolean c(wia wiaVar) {
        Map map = wiaVar.c;
        boolean z = true;
        ix8 ix8Var = this.f;
        if (map == null) {
            Log.d("FirebaseSessions", "No process data for " + ix8Var.a());
            return true;
        }
        ix8Var.getClass();
        gx8 gx8Var = (gx8) map.get(ix8Var.a());
        if (gx8Var != null && gx8Var.a == ix8Var.c && gy5.a(gx8Var.b, (String) ix8Var.d.getValue())) {
            z = false;
        }
        if (z) {
            Log.d("FirebaseSessions", "Process " + ix8Var.a() + " is stale");
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (cv3.c(r8) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0037, code lost:
    
        if (cv3.c(r8) == false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(wia wiaVar) {
        long c;
        z1c z1cVar = wiaVar.b;
        aja ajaVar = wiaVar.a;
        if (z1cVar == null) {
            Log.d("FirebaseSessions", "Session " + ajaVar.a + " has not backgrounded yet");
            return false;
        }
        this.d.getClass();
        z1c a = d2c.a();
        int i = cv3.d;
        long d = eve.d(a.a - z1cVar.a, gv3.c);
        kka kkaVar = this.a;
        cv3 c2 = kkaVar.a.c();
        if (c2 != null) {
            c = c2.a;
            if (c > 0) {
            }
        }
        cv3 c3 = kkaVar.b.c();
        if (c3 != null) {
            c = c3.a;
            if (c > 0) {
            }
        }
        c = eve.c(30, gv3.e);
        boolean z = cv3.b(d, c) > 0;
        if (z) {
            Log.d("FirebaseSessions", "Session " + ajaVar.a + " is expired");
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(String str, ita itaVar, qz2 qz2Var) {
        kta ktaVar;
        int i;
        String str2;
        if (qz2Var instanceof kta) {
            ktaVar = (kta) qz2Var;
            int i2 = ktaVar.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ktaVar.e = i2 - TLObject.FLAG_31;
                Object obj = ktaVar.c;
                m03 m03Var = m03.a;
                i = ktaVar.e;
                if (i != 0) {
                    e9f.b(obj);
                    if (gy5.a(this.k, str)) {
                        return qjc.a;
                    }
                    this.k = str;
                    mn4 mn4Var = mn4.a;
                    ktaVar.a = str;
                    ktaVar.b = itaVar;
                    ktaVar.e = 1;
                    obj = mn4Var.b(ktaVar);
                    if (obj == m03Var) {
                        return m03Var;
                    }
                } else {
                    if (i != 1) {
                        vrb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    itaVar = ktaVar.b;
                    str = ktaVar.a;
                    e9f.b(obj);
                }
                for (k13 k13Var : ((Map) obj).values()) {
                    sja sjaVar = new sja(str);
                    k13Var.getClass();
                    String str3 = "App Quality Sessions session changed: " + sjaVar;
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", str3, null);
                    }
                    y37 y37Var = k13Var.b;
                    synchronized (y37Var) {
                        if (!Objects.equals((String) y37Var.d, str)) {
                            y37.c0((hh4) y37Var.b, (String) y37Var.c, str);
                            y37Var.d = str;
                        }
                    }
                    int ordinal = itaVar.ordinal();
                    if (ordinal == 0) {
                        str2 = "Notified " + rja.a + " of new session " + str;
                    } else {
                        if (ordinal != 1) {
                            throw new ks2();
                        }
                        str2 = "Notified " + rja.a + " of new fallback session " + str;
                    }
                    Log.d("FirebaseSessions", str2);
                }
                return qjc.a;
            }
        }
        ktaVar = new kta(this, qz2Var);
        Object obj2 = ktaVar.c;
        m03 m03Var2 = m03.a;
        i = ktaVar.e;
        if (i != 0) {
        }
        while (r5.hasNext()) {
        }
        return qjc.a;
    }
}
