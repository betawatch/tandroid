// default package

import android.util.Log;
import j$.util.Objects;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class jta {
    public final ika a;
    public final fja b;
    public final eja c;
    public final b2c d;
    public final ja3 e;
    public final gx8 f;
    public final d03 g;
    public uia h;
    public boolean i;
    public boolean j;
    public String k;

    public jta(ika ikaVar, fja fjaVar, eja ejaVar, b2c b2cVar, ja3 ja3Var, gx8 gx8Var, d03 d03Var) {
        ikaVar.getClass();
        fjaVar.getClass();
        ejaVar.getClass();
        b2cVar.getClass();
        ja3Var.getClass();
        gx8Var.getClass();
        d03Var.getClass();
        this.a = ikaVar;
        this.b = fjaVar;
        this.c = ejaVar;
        this.d = b2cVar;
        this.e = ja3Var;
        this.f = gx8Var;
        this.g = d03Var;
        this.k = "";
        u5e.b(xpe.a(d03Var), new fta(this, null, (byte) 0));
    }

    public final void a() {
        this.i = false;
        if (this.h == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f.a());
        u5e.b(xpe.a(this.g), new fta(this, null, (byte) 1));
    }

    public final void b() {
        byte b = 1;
        this.i = true;
        uia uiaVar = this.h;
        if (uiaVar == null) {
            this.j = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
            return;
        }
        qz2 qz2Var = null;
        if (uiaVar == null) {
            ey5.e("localSessionData");
            throw null;
        }
        Log.d("FirebaseSessions", "App foregrounded on " + this.f.a());
        if (d(uiaVar) || c(uiaVar)) {
            u5e.b(xpe.a(this.g), new fn4(this, uiaVar, qz2Var, b));
        }
    }

    public final boolean c(uia uiaVar) {
        Map map = uiaVar.c;
        boolean z = true;
        gx8 gx8Var = this.f;
        if (map == null) {
            Log.d("FirebaseSessions", "No process data for " + gx8Var.a());
            return true;
        }
        gx8Var.getClass();
        ex8 ex8Var = (ex8) map.get(gx8Var.a());
        if (ex8Var != null && ex8Var.a == gx8Var.c && ey5.a(ex8Var.b, (String) gx8Var.d.getValue())) {
            z = false;
        }
        if (z) {
            Log.d("FirebaseSessions", "Process " + gx8Var.a() + " is stale");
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
    public final boolean d(uia uiaVar) {
        long c;
        x1c x1cVar = uiaVar.b;
        yia yiaVar = uiaVar.a;
        if (x1cVar == null) {
            Log.d("FirebaseSessions", "Session " + yiaVar.a + " has not backgrounded yet");
            return false;
        }
        this.d.getClass();
        x1c a = b2c.a();
        int i = cv3.d;
        long d = cve.d(a.a - x1cVar.a, gv3.c);
        ika ikaVar = this.a;
        cv3 c2 = ikaVar.a.c();
        if (c2 != null) {
            c = c2.a;
            if (c > 0) {
            }
        }
        cv3 c3 = ikaVar.b.c();
        if (c3 != null) {
            c = c3.a;
            if (c > 0) {
            }
        }
        c = cve.c(30, gv3.e);
        boolean z = cv3.b(d, c) > 0;
        if (z) {
            Log.d("FirebaseSessions", "Session " + yiaVar.a + " is expired");
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(String str, gta gtaVar, qz2 qz2Var) {
        ita itaVar;
        int i;
        String str2;
        if (qz2Var instanceof ita) {
            itaVar = (ita) qz2Var;
            int i2 = itaVar.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                itaVar.e = i2 - TLObject.FLAG_31;
                Object obj = itaVar.c;
                m03 m03Var = m03.a;
                i = itaVar.e;
                if (i != 0) {
                    c9f.b(obj);
                    if (ey5.a(this.k, str)) {
                        return ojc.a;
                    }
                    this.k = str;
                    mn4 mn4Var = mn4.a;
                    itaVar.a = str;
                    itaVar.b = gtaVar;
                    itaVar.e = 1;
                    obj = mn4Var.b(itaVar);
                    if (obj == m03Var) {
                        return m03Var;
                    }
                } else {
                    if (i != 1) {
                        trb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    gtaVar = itaVar.b;
                    str = itaVar.a;
                    c9f.b(obj);
                }
                for (k13 k13Var : ((Map) obj).values()) {
                    qja qjaVar = new qja(str);
                    k13Var.getClass();
                    String str3 = "App Quality Sessions session changed: " + qjaVar;
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", str3, null);
                    }
                    w37 w37Var = k13Var.b;
                    synchronized (w37Var) {
                        if (!Objects.equals((String) w37Var.d, str)) {
                            w37.c0((hh4) w37Var.b, (String) w37Var.c, str);
                            w37Var.d = str;
                        }
                    }
                    int ordinal = gtaVar.ordinal();
                    if (ordinal == 0) {
                        str2 = "Notified " + pja.a + " of new session " + str;
                    } else {
                        if (ordinal != 1) {
                            throw new ks2();
                        }
                        str2 = "Notified " + pja.a + " of new fallback session " + str;
                    }
                    Log.d("FirebaseSessions", str2);
                }
                return ojc.a;
            }
        }
        itaVar = new ita(this, qz2Var);
        Object obj2 = itaVar.c;
        m03 m03Var2 = m03.a;
        i = itaVar.e;
        if (i != 0) {
        }
        while (r5.hasNext()) {
        }
        return ojc.a;
    }
}
