// default package

import android.util.Log;
import j$.util.Objects;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class k2b {
    public final rta a;
    public final nsa b;
    public final msa c;
    public final rvd d;
    public final lc3 e;
    public final k59 f;
    public final c23 g;
    public csa h;
    public boolean i;
    public boolean j;
    public String k;

    public k2b(rta rtaVar, nsa nsaVar, msa msaVar, rvd rvdVar, lc3 lc3Var, k59 k59Var, c23 c23Var) {
        rtaVar.getClass();
        nsaVar.getClass();
        msaVar.getClass();
        rvdVar.getClass();
        lc3Var.getClass();
        k59Var.getClass();
        c23Var.getClass();
        this.a = rtaVar;
        this.b = nsaVar;
        this.c = msaVar;
        this.d = rvdVar;
        this.e = lc3Var;
        this.f = k59Var;
        this.g = c23Var;
        this.k = "";
        i2g.b(fng.a(c23Var), new g2b(this, null, (byte) 0));
    }

    public final void a() {
        this.i = false;
        if (this.h == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f.a());
        i2g.b(fng.a(this.g), new g2b(this, null, (byte) 1));
    }

    public final void b() {
        byte b = 1;
        this.i = true;
        csa csaVar = this.h;
        if (csaVar == null) {
            this.j = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
            return;
        }
        p13 p13Var = null;
        if (csaVar == null) {
            i46.f("localSessionData");
            throw null;
        }
        Log.d("FirebaseSessions", "App foregrounded on " + this.f.a());
        if (d(csaVar) || c(csaVar)) {
            i2g.b(fng.a(this.g), new ur4(this, csaVar, p13Var, b));
        }
    }

    public final boolean c(csa csaVar) {
        Map map = csaVar.c;
        boolean z = true;
        k59 k59Var = this.f;
        if (map == null) {
            Log.d("FirebaseSessions", "No process data for " + k59Var.a());
            return true;
        }
        k59Var.getClass();
        i59 i59Var = (i59) map.get(k59Var.a());
        if (i59Var != null && i59Var.a == k59Var.c && i46.a(i59Var.b, (String) k59Var.d.getValue())) {
            z = false;
        }
        if (z) {
            Log.d("FirebaseSessions", "Process " + k59Var.a() + " is stale");
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (ry3.c(r8) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0037, code lost:
    
        if (ry3.c(r8) == false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(csa csaVar) {
        long c;
        nvd nvdVar = csaVar.b;
        gsa gsaVar = csaVar.a;
        if (nvdVar == null) {
            Log.d("FirebaseSessions", "Session " + gsaVar.a + " has not backgrounded yet");
            return false;
        }
        this.d.getClass();
        nvd a = rvd.a();
        int i = ry3.d;
        long d = srg.d(a.a - nvdVar.a, vy3.c);
        rta rtaVar = this.a;
        ry3 c2 = rtaVar.a.c();
        if (c2 != null) {
            c = c2.a;
            if (c > 0) {
            }
        }
        ry3 c3 = rtaVar.b.c();
        if (c3 != null) {
            c = c3.a;
            if (c > 0) {
            }
        }
        c = srg.c(30, vy3.e);
        boolean z = ry3.b(d, c) > 0;
        if (z) {
            Log.d("FirebaseSessions", "Session " + gsaVar.a + " is expired");
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(String str, h2b h2bVar, p13 p13Var) {
        j2b j2bVar;
        int i;
        String str2;
        if (p13Var instanceof j2b) {
            j2bVar = (j2b) p13Var;
            int i2 = j2bVar.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                j2bVar.e = i2 - TLObject.FLAG_31;
                Object obj = j2bVar.c;
                l23 l23Var = l23.a;
                i = j2bVar.e;
                if (i != 0) {
                    q5h.b(obj);
                    if (i46.a(this.k, str)) {
                        return rde.a;
                    }
                    this.k = str;
                    cs4 cs4Var = cs4.a;
                    j2bVar.a = str;
                    j2bVar.b = h2bVar;
                    j2bVar.e = 1;
                    obj = cs4Var.b(j2bVar);
                    if (obj == l23Var) {
                        return l23Var;
                    }
                } else {
                    if (i != 1) {
                        dld.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    h2bVar = j2bVar.b;
                    str = j2bVar.a;
                    q5h.b(obj);
                }
                for (j33 j33Var : ((Map) obj).values()) {
                    xsa xsaVar = new xsa(str);
                    j33Var.getClass();
                    String str3 = "App Quality Sessions session changed: " + xsaVar;
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", str3, null);
                    }
                    ta7 ta7Var = j33Var.b;
                    synchronized (ta7Var) {
                        if (!Objects.equals((String) ta7Var.d, str)) {
                            ta7.h0((tl4) ta7Var.b, (String) ta7Var.c, str);
                            ta7Var.d = str;
                        }
                    }
                    int ordinal = h2bVar.ordinal();
                    if (ordinal == 0) {
                        str2 = "Notified " + wsa.a + " of new session " + str;
                    } else {
                        if (ordinal != 1) {
                            throw new ku2();
                        }
                        str2 = "Notified " + wsa.a + " of new fallback session " + str;
                    }
                    Log.d("FirebaseSessions", str2);
                }
                return rde.a;
            }
        }
        j2bVar = new j2b(this, p13Var);
        Object obj2 = j2bVar.c;
        l23 l23Var2 = l23.a;
        i = j2bVar.e;
        if (i != 0) {
        }
        while (r5.hasNext()) {
        }
        return rde.a;
    }
}
