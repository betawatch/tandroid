// default package

import android.util.Log;
import j$.util.Objects;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class cva {
    public final hma a;
    public final dla b;
    public final cla c;
    public final q4c d;
    public final ea3 e;
    public final xy8 f;
    public final a03 g;
    public ska h;
    public boolean i;
    public boolean j;
    public String k;

    public cva(hma hmaVar, dla dlaVar, cla claVar, q4c q4cVar, ea3 ea3Var, xy8 xy8Var, a03 a03Var) {
        hmaVar.getClass();
        dlaVar.getClass();
        claVar.getClass();
        q4cVar.getClass();
        ea3Var.getClass();
        xy8Var.getClass();
        a03Var.getClass();
        this.a = hmaVar;
        this.b = dlaVar;
        this.c = claVar;
        this.d = q4cVar;
        this.e = ea3Var;
        this.f = xy8Var;
        this.g = a03Var;
        this.k = "";
        y8e.b(use.a(a03Var), new yua(this, null, (byte) 0));
    }

    public final void a() {
        this.i = false;
        if (this.h == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f.a());
        y8e.b(use.a(this.g), new yua(this, null, (byte) 1));
    }

    public final void b() {
        byte b = 1;
        this.i = true;
        ska skaVar = this.h;
        if (skaVar == null) {
            this.j = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
            return;
        }
        nz2 nz2Var = null;
        if (skaVar == null) {
            ry5.e("localSessionData");
            throw null;
        }
        Log.d("FirebaseSessions", "App foregrounded on " + this.f.a());
        if (d(skaVar) || c(skaVar)) {
            y8e.b(use.a(this.g), new zm4(this, skaVar, nz2Var, b));
        }
    }

    public final boolean c(ska skaVar) {
        Map map = skaVar.c;
        boolean z = true;
        xy8 xy8Var = this.f;
        if (map == null) {
            Log.d("FirebaseSessions", "No process data for " + xy8Var.a());
            return true;
        }
        xy8Var.getClass();
        vy8 vy8Var = (vy8) map.get(xy8Var.a());
        if (vy8Var != null && vy8Var.a == xy8Var.c && ry5.a(vy8Var.b, (String) xy8Var.d.getValue())) {
            z = false;
        }
        if (z) {
            Log.d("FirebaseSessions", "Process " + xy8Var.a() + " is stale");
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (dv3.c(r8) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0037, code lost:
    
        if (dv3.c(r8) == false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(ska skaVar) {
        long c;
        m4c m4cVar = skaVar.b;
        wka wkaVar = skaVar.a;
        if (m4cVar == null) {
            Log.d("FirebaseSessions", "Session " + wkaVar.a + " has not backgrounded yet");
            return false;
        }
        this.d.getClass();
        m4c a = q4c.a();
        int i = dv3.d;
        long d = cye.d(a.a - m4cVar.a, hv3.c);
        hma hmaVar = this.a;
        dv3 c2 = hmaVar.a.c();
        if (c2 != null) {
            c = c2.a;
            if (c > 0) {
            }
        }
        dv3 c3 = hmaVar.b.c();
        if (c3 != null) {
            c = c3.a;
            if (c > 0) {
            }
        }
        c = cye.c(30, hv3.e);
        boolean z = dv3.b(d, c) > 0;
        if (z) {
            Log.d("FirebaseSessions", "Session " + wkaVar.a + " is expired");
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(String str, zua zuaVar, nz2 nz2Var) {
        bva bvaVar;
        int i;
        String str2;
        if (nz2Var instanceof bva) {
            bvaVar = (bva) nz2Var;
            int i2 = bvaVar.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                bvaVar.e = i2 - TLObject.FLAG_31;
                Object obj = bvaVar.c;
                j03 j03Var = j03.a;
                i = bvaVar.e;
                if (i != 0) {
                    jcf.b(obj);
                    if (ry5.a(this.k, str)) {
                        return emc.a;
                    }
                    this.k = str;
                    in4 in4Var = in4.a;
                    bvaVar.a = str;
                    bvaVar.b = zuaVar;
                    bvaVar.e = 1;
                    obj = in4Var.b(bvaVar);
                    if (obj == j03Var) {
                        return j03Var;
                    }
                } else {
                    if (i != 1) {
                        cub.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    zuaVar = bvaVar.b;
                    str = bvaVar.a;
                    jcf.b(obj);
                }
                for (h13 h13Var : ((Map) obj).values()) {
                    pla plaVar = new pla(str);
                    h13Var.getClass();
                    String str3 = "App Quality Sessions session changed: " + plaVar;
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", str3, null);
                    }
                    b57 b57Var = h13Var.b;
                    synchronized (b57Var) {
                        if (!Objects.equals((String) b57Var.d, str)) {
                            b57.f0((eh4) b57Var.b, (String) b57Var.c, str);
                            b57Var.d = str;
                        }
                    }
                    int ordinal = zuaVar.ordinal();
                    if (ordinal == 0) {
                        str2 = "Notified " + ola.a + " of new session " + str;
                    } else {
                        if (ordinal != 1) {
                            throw new is2();
                        }
                        str2 = "Notified " + ola.a + " of new fallback session " + str;
                    }
                    Log.d("FirebaseSessions", str2);
                }
                return emc.a;
            }
        }
        bvaVar = new bva(this, nz2Var);
        Object obj2 = bvaVar.c;
        j03 j03Var2 = j03.a;
        i = bvaVar.e;
        if (i != 0) {
        }
        while (r5.hasNext()) {
        }
        return emc.a;
    }
}
