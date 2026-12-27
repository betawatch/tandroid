// default package

import android.util.Log;
import j$.util.Objects;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class l1b {
    public final rsa a;
    public final ora b;
    public final nra c;
    public final eud d;
    public final kc3 e;
    public final l49 f;
    public final b23 g;
    public dra h;
    public boolean i;
    public boolean j;
    public String k;

    public l1b(rsa rsaVar, ora oraVar, nra nraVar, eud eudVar, kc3 kc3Var, l49 l49Var, b23 b23Var) {
        rsaVar.getClass();
        oraVar.getClass();
        nraVar.getClass();
        eudVar.getClass();
        kc3Var.getClass();
        l49Var.getClass();
        b23Var.getClass();
        this.a = rsaVar;
        this.b = oraVar;
        this.c = nraVar;
        this.d = eudVar;
        this.e = kc3Var;
        this.f = l49Var;
        this.g = b23Var;
        this.k = "";
        z0g.b(amg.a(b23Var), new h1b(this, null, (byte) 0));
    }

    public final void a() {
        this.i = false;
        if (this.h == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f.a());
        z0g.b(amg.a(this.g), new h1b(this, null, (byte) 1));
    }

    public final void b() {
        byte b = 1;
        this.i = true;
        dra draVar = this.h;
        if (draVar == null) {
            this.j = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
            return;
        }
        o13 o13Var = null;
        if (draVar == null) {
            g46.f("localSessionData");
            throw null;
        }
        Log.d("FirebaseSessions", "App foregrounded on " + this.f.a());
        if (d(draVar) || c(draVar)) {
            z0g.b(amg.a(this.g), new tr4(this, draVar, o13Var, b));
        }
    }

    public final boolean c(dra draVar) {
        Map map = draVar.c;
        boolean z = true;
        l49 l49Var = this.f;
        if (map == null) {
            Log.d("FirebaseSessions", "No process data for " + l49Var.a());
            return true;
        }
        l49Var.getClass();
        j49 j49Var = (j49) map.get(l49Var.a());
        if (j49Var != null && j49Var.a == l49Var.c && g46.a(j49Var.b, (String) l49Var.d.getValue())) {
            z = false;
        }
        if (z) {
            Log.d("FirebaseSessions", "Process " + l49Var.a() + " is stale");
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (qy3.c(r8) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0037, code lost:
    
        if (qy3.c(r8) == false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(dra draVar) {
        long c;
        aud audVar = draVar.b;
        hra hraVar = draVar.a;
        if (audVar == null) {
            Log.d("FirebaseSessions", "Session " + hraVar.a + " has not backgrounded yet");
            return false;
        }
        this.d.getClass();
        aud a = eud.a();
        int i = qy3.d;
        long d = eqg.d(a.a - audVar.a, uy3.c);
        rsa rsaVar = this.a;
        qy3 c2 = rsaVar.a.c();
        if (c2 != null) {
            c = c2.a;
            if (c > 0) {
            }
        }
        qy3 c3 = rsaVar.b.c();
        if (c3 != null) {
            c = c3.a;
            if (c > 0) {
            }
        }
        c = eqg.c(30, uy3.e);
        boolean z = qy3.b(d, c) > 0;
        if (z) {
            Log.d("FirebaseSessions", "Session " + hraVar.a + " is expired");
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(String str, i1b i1bVar, o13 o13Var) {
        k1b k1bVar;
        int i;
        String str2;
        if (o13Var instanceof k1b) {
            k1bVar = (k1b) o13Var;
            int i2 = k1bVar.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                k1bVar.e = i2 - TLObject.FLAG_31;
                Object obj = k1bVar.c;
                k23 k23Var = k23.a;
                i = k1bVar.e;
                if (i != 0) {
                    c4h.b(obj);
                    if (g46.a(this.k, str)) {
                        return fce.a;
                    }
                    this.k = str;
                    bs4 bs4Var = bs4.a;
                    k1bVar.a = str;
                    k1bVar.b = i1bVar;
                    k1bVar.e = 1;
                    obj = bs4Var.b(k1bVar);
                    if (obj == k23Var) {
                        return k23Var;
                    }
                } else {
                    if (i != 1) {
                        ujd.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    i1bVar = k1bVar.b;
                    str = k1bVar.a;
                    c4h.b(obj);
                }
                for (i33 i33Var : ((Map) obj).values()) {
                    yra yraVar = new yra(str);
                    i33Var.getClass();
                    String str3 = "App Quality Sessions session changed: " + yraVar;
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", str3, null);
                    }
                    fa7 fa7Var = i33Var.b;
                    synchronized (fa7Var) {
                        if (!Objects.equals((String) fa7Var.d, str)) {
                            fa7.h0((sl4) fa7Var.b, (String) fa7Var.c, str);
                            fa7Var.d = str;
                        }
                    }
                    int ordinal = i1bVar.ordinal();
                    if (ordinal == 0) {
                        str2 = "Notified " + xra.a + " of new session " + str;
                    } else {
                        if (ordinal != 1) {
                            throw new ju2();
                        }
                        str2 = "Notified " + xra.a + " of new fallback session " + str;
                    }
                    Log.d("FirebaseSessions", str2);
                }
                return fce.a;
            }
        }
        k1bVar = new k1b(this, o13Var);
        Object obj2 = k1bVar.c;
        k23 k23Var2 = k23.a;
        i = k1bVar.e;
        if (i != 0) {
        }
        while (r5.hasNext()) {
        }
        return fce.a;
    }
}
