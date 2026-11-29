// default package

import android.util.Log;
import j$.util.Objects;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class tma {
    public final uda a;
    public final sca b;
    public final rca c;
    public final uub d;
    public final w83 e;
    public final xq8 f;
    public final sy2 g;
    public hca h;
    public boolean i;
    public boolean j;
    public String k;

    public tma(uda udaVar, sca scaVar, rca rcaVar, uub uubVar, w83 w83Var, xq8 xq8Var, sy2 sy2Var) {
        udaVar.getClass();
        scaVar.getClass();
        rcaVar.getClass();
        uubVar.getClass();
        w83Var.getClass();
        xq8Var.getClass();
        sy2Var.getClass();
        this.a = udaVar;
        this.b = scaVar;
        this.c = rcaVar;
        this.d = uubVar;
        this.e = w83Var;
        this.f = xq8Var;
        this.g = sy2Var;
        this.k = "";
        vxd.b(nhe.a(sy2Var), new pma(this, null, (byte) 0));
    }

    public final void a() {
        this.i = false;
        if (this.h == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f.a());
        vxd.b(nhe.a(this.g), new pma(this, null, (byte) 1));
    }

    public final void b() {
        byte b = 1;
        this.i = true;
        hca hcaVar = this.h;
        if (hcaVar == null) {
            this.j = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
            return;
        }
        fy2 fy2Var = null;
        if (hcaVar == null) {
            pt5.e("localSessionData");
            throw null;
        }
        Log.d("FirebaseSessions", "App foregrounded on " + this.f.a());
        if (d(hcaVar) || c(hcaVar)) {
            vxd.b(nhe.a(this.g), new kk4(this, hcaVar, fy2Var, b));
        }
    }

    public final boolean c(hca hcaVar) {
        Map map = hcaVar.c;
        boolean z = true;
        xq8 xq8Var = this.f;
        if (map == null) {
            Log.d("FirebaseSessions", "No process data for " + xq8Var.a());
            return true;
        }
        xq8Var.getClass();
        vq8 vq8Var = (vq8) map.get(xq8Var.a());
        if (vq8Var != null && vq8Var.a == xq8Var.c && pt5.a(vq8Var.b, (String) xq8Var.d.getValue())) {
            z = false;
        }
        if (z) {
            Log.d("FirebaseSessions", "Process " + xq8Var.a() + " is stale");
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (kt3.c(r8) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0037, code lost:
    
        if (kt3.c(r8) == false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(hca hcaVar) {
        long c;
        qub qubVar = hcaVar.b;
        lca lcaVar = hcaVar.a;
        if (qubVar == null) {
            Log.d("FirebaseSessions", "Session " + lcaVar.a + " has not backgrounded yet");
            return false;
        }
        this.d.getClass();
        qub a = uub.a();
        int i = kt3.d;
        long d = wme.d(a.a - qubVar.a, ot3.c);
        uda udaVar = this.a;
        kt3 c2 = udaVar.a.c();
        if (c2 != null) {
            c = c2.a;
            if (c > 0) {
            }
        }
        kt3 c3 = udaVar.b.c();
        if (c3 != null) {
            c = c3.a;
            if (c > 0) {
            }
        }
        c = wme.c(30, ot3.e);
        boolean z = kt3.b(d, c) > 0;
        if (z) {
            Log.d("FirebaseSessions", "Session " + lcaVar.a + " is expired");
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(String str, qma qmaVar, fy2 fy2Var) {
        sma smaVar;
        int i;
        String str2;
        if (fy2Var instanceof sma) {
            smaVar = (sma) fy2Var;
            int i2 = smaVar.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                smaVar.e = i2 - TLObject.FLAG_31;
                Object obj = smaVar.c;
                bz2 bz2Var = bz2.a;
                i = smaVar.e;
                if (i != 0) {
                    w0f.b(obj);
                    if (pt5.a(this.k, str)) {
                        return icc.a;
                    }
                    this.k = str;
                    sk4 sk4Var = sk4.a;
                    smaVar.a = str;
                    smaVar.b = qmaVar;
                    smaVar.e = 1;
                    obj = sk4Var.b(smaVar);
                    if (obj == bz2Var) {
                        return bz2Var;
                    }
                } else {
                    if (i != 1) {
                        okb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    qmaVar = smaVar.b;
                    str = smaVar.a;
                    w0f.b(obj);
                }
                for (zz2 zz2Var : ((Map) obj).values()) {
                    cda cdaVar = new cda(str);
                    zz2Var.getClass();
                    String str3 = "App Quality Sessions session changed: " + cdaVar;
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", str3, null);
                    }
                    oz6 oz6Var = zz2Var.b;
                    synchronized (oz6Var) {
                        if (!Objects.equals((String) oz6Var.d, str)) {
                            oz6.b0((je4) oz6Var.b, (String) oz6Var.c, str);
                            oz6Var.d = str;
                        }
                    }
                    int ordinal = qmaVar.ordinal();
                    if (ordinal == 0) {
                        str2 = "Notified " + bda.a + " of new session " + str;
                    } else {
                        if (ordinal != 1) {
                            throw new fr2();
                        }
                        str2 = "Notified " + bda.a + " of new fallback session " + str;
                    }
                    Log.d("FirebaseSessions", str2);
                }
                return icc.a;
            }
        }
        smaVar = new sma(this, fy2Var);
        Object obj2 = smaVar.c;
        bz2 bz2Var2 = bz2.a;
        i = smaVar.e;
        if (i != 0) {
        }
        while (r5.hasNext()) {
        }
        return icc.a;
    }
}
