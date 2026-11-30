// default package

import android.util.Log;
import j$.util.Objects;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class kma {
    public final oda a;
    public final mca b;
    public final lca c;
    public final iub d;
    public final x73 e;
    public final qq8 f;
    public final vx2 g;
    public bca h;
    public boolean i;
    public boolean j;
    public String k;

    public kma(oda odaVar, mca mcaVar, lca lcaVar, iub iubVar, x73 x73Var, qq8 qq8Var, vx2 vx2Var) {
        odaVar.getClass();
        mcaVar.getClass();
        lcaVar.getClass();
        iubVar.getClass();
        x73Var.getClass();
        qq8Var.getClass();
        vx2Var.getClass();
        this.a = odaVar;
        this.b = mcaVar;
        this.c = lcaVar;
        this.d = iubVar;
        this.e = x73Var;
        this.f = qq8Var;
        this.g = vx2Var;
        this.k = "";
        cxd.b(uge.a(vx2Var), new gma(this, null, (byte) 0));
    }

    public final void a() {
        this.i = false;
        if (this.h == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f.a());
        cxd.b(uge.a(this.g), new gma(this, null, (byte) 1));
    }

    public final void b() {
        byte b = 1;
        this.i = true;
        bca bcaVar = this.h;
        if (bcaVar == null) {
            this.j = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
            return;
        }
        ix2 ix2Var = null;
        if (bcaVar == null) {
            us5.e("localSessionData");
            throw null;
        }
        Log.d("FirebaseSessions", "App foregrounded on " + this.f.a());
        if (d(bcaVar) || c(bcaVar)) {
            cxd.b(uge.a(this.g), new ck4(this, bcaVar, ix2Var, b));
        }
    }

    public final boolean c(bca bcaVar) {
        Map map = bcaVar.c;
        boolean z = true;
        qq8 qq8Var = this.f;
        if (map == null) {
            Log.d("FirebaseSessions", "No process data for " + qq8Var.a());
            return true;
        }
        qq8Var.getClass();
        oq8 oq8Var = (oq8) map.get(qq8Var.a());
        if (oq8Var != null && oq8Var.a == qq8Var.c && us5.a(oq8Var.b, (String) qq8Var.d.getValue())) {
            z = false;
        }
        if (z) {
            Log.d("FirebaseSessions", "Process " + qq8Var.a() + " is stale");
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (ls3.c(r8) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0037, code lost:
    
        if (ls3.c(r8) == false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(bca bcaVar) {
        long c;
        eub eubVar = bcaVar.b;
        fca fcaVar = bcaVar.a;
        if (eubVar == null) {
            Log.d("FirebaseSessions", "Session " + fcaVar.a + " has not backgrounded yet");
            return false;
        }
        this.d.getClass();
        eub a = iub.a();
        int i = ls3.d;
        long d = jme.d(a.a - eubVar.a, ps3.c);
        oda odaVar = this.a;
        ls3 c2 = odaVar.a.c();
        if (c2 != null) {
            c = c2.a;
            if (c > 0) {
            }
        }
        ls3 c3 = odaVar.b.c();
        if (c3 != null) {
            c = c3.a;
            if (c > 0) {
            }
        }
        c = jme.c(30, ps3.e);
        boolean z = ls3.b(d, c) > 0;
        if (z) {
            Log.d("FirebaseSessions", "Session " + fcaVar.a + " is expired");
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(String str, hma hmaVar, ix2 ix2Var) {
        jma jmaVar;
        int i;
        String str2;
        if (ix2Var instanceof jma) {
            jmaVar = (jma) ix2Var;
            int i2 = jmaVar.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                jmaVar.e = i2 - TLObject.FLAG_31;
                Object obj = jmaVar.c;
                ey2 ey2Var = ey2.a;
                i = jmaVar.e;
                if (i != 0) {
                    k0f.b(obj);
                    if (us5.a(this.k, str)) {
                        return xbc.a;
                    }
                    this.k = str;
                    kk4 kk4Var = kk4.a;
                    jmaVar.a = str;
                    jmaVar.b = hmaVar;
                    jmaVar.e = 1;
                    obj = kk4Var.b(jmaVar);
                    if (obj == ey2Var) {
                        return ey2Var;
                    }
                } else {
                    if (i != 1) {
                        wtb.i("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hmaVar = jmaVar.b;
                    str = jmaVar.a;
                    k0f.b(obj);
                }
                for (cz2 cz2Var : ((Map) obj).values()) {
                    wca wcaVar = new wca(str);
                    cz2Var.getClass();
                    String str3 = "App Quality Sessions session changed: " + wcaVar;
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", str3, null);
                    }
                    vy6 vy6Var = cz2Var.b;
                    synchronized (vy6Var) {
                        if (!Objects.equals((String) vy6Var.d, str)) {
                            vy6.d0((ce4) vy6Var.b, (String) vy6Var.c, str);
                            vy6Var.d = str;
                        }
                    }
                    int ordinal = hmaVar.ordinal();
                    if (ordinal == 0) {
                        str2 = "Notified " + vca.a + " of new session " + str;
                    } else {
                        if (ordinal != 1) {
                            throw new iq2();
                        }
                        str2 = "Notified " + vca.a + " of new fallback session " + str;
                    }
                    Log.d("FirebaseSessions", str2);
                }
                return xbc.a;
            }
        }
        jmaVar = new jma(this, ix2Var);
        Object obj2 = jmaVar.c;
        ey2 ey2Var2 = ey2.a;
        i = jmaVar.e;
        if (i != 0) {
        }
        while (r5.hasNext()) {
        }
        return xbc.a;
    }
}
