// default package

import android.util.Log;
import j$.util.Objects;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class s2b {
    public final yta a;
    public final vsa b;
    public final usa c;
    public final ncc d;
    public final tc3 e;
    public final p59 f;
    public final k23 g;
    public ksa h;
    public boolean i;
    public boolean j;
    public String k;

    public s2b(yta ytaVar, vsa vsaVar, usa usaVar, ncc nccVar, tc3 tc3Var, p59 p59Var, k23 k23Var) {
        ytaVar.getClass();
        vsaVar.getClass();
        usaVar.getClass();
        nccVar.getClass();
        tc3Var.getClass();
        p59Var.getClass();
        k23Var.getClass();
        this.a = ytaVar;
        this.b = vsaVar;
        this.c = usaVar;
        this.d = nccVar;
        this.e = tc3Var;
        this.f = p59Var;
        this.g = k23Var;
        this.k = "";
        bje.b(v3f.a(k23Var), new o2b(this, null, (byte) 0));
    }

    public final void a() {
        this.i = false;
        if (this.h == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f.a());
        bje.b(v3f.a(this.g), new o2b(this, null, (byte) 1));
    }

    public final void b() {
        byte b = 1;
        this.i = true;
        ksa ksaVar = this.h;
        if (ksaVar == null) {
            this.j = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
            return;
        }
        x13 x13Var = null;
        if (ksaVar == null) {
            q46.e("localSessionData");
            throw null;
        }
        Log.d("FirebaseSessions", "App foregrounded on " + this.f.a());
        if (d(ksaVar) || c(ksaVar)) {
            bje.b(v3f.a(this.g), new ds4(this, ksaVar, x13Var, b));
        }
    }

    public final boolean c(ksa ksaVar) {
        Map map = ksaVar.c;
        boolean z = true;
        p59 p59Var = this.f;
        if (map == null) {
            Log.d("FirebaseSessions", "No process data for " + p59Var.a());
            return true;
        }
        p59Var.getClass();
        n59 n59Var = (n59) map.get(p59Var.a());
        if (n59Var != null && n59Var.a == p59Var.c && q46.a(n59Var.b, (String) p59Var.d.getValue())) {
            z = false;
        }
        if (z) {
            Log.d("FirebaseSessions", "Process " + p59Var.a() + " is stale");
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (xy3.c(r8) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0037, code lost:
    
        if (xy3.c(r8) == false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(ksa ksaVar) {
        long c;
        jcc jccVar = ksaVar.b;
        osa osaVar = ksaVar.a;
        if (jccVar == null) {
            Log.d("FirebaseSessions", "Session " + osaVar.a + " has not backgrounded yet");
            return false;
        }
        this.d.getClass();
        jcc a = ncc.a();
        int i = xy3.d;
        long d = i8f.d(a.a - jccVar.a, bz3.c);
        yta ytaVar = this.a;
        xy3 c2 = ytaVar.a.c();
        if (c2 != null) {
            c = c2.a;
            if (c > 0) {
            }
        }
        xy3 c3 = ytaVar.b.c();
        if (c3 != null) {
            c = c3.a;
            if (c > 0) {
            }
        }
        c = i8f.c(30, bz3.e);
        boolean z = xy3.b(d, c) > 0;
        if (z) {
            Log.d("FirebaseSessions", "Session " + osaVar.a + " is expired");
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(String str, p2b p2bVar, x13 x13Var) {
        r2b r2bVar;
        int i;
        String str2;
        if (x13Var instanceof r2b) {
            r2bVar = (r2b) x13Var;
            int i2 = r2bVar.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                r2bVar.e = i2 - TLObject.FLAG_31;
                Object obj = r2bVar.c;
                t23 t23Var = t23.a;
                i = r2bVar.e;
                if (i != 0) {
                    jmf.b(obj);
                    if (q46.a(this.k, str)) {
                        return nuc.a;
                    }
                    this.k = str;
                    ks4 ks4Var = ks4.a;
                    r2bVar.a = str;
                    r2bVar.b = p2bVar;
                    r2bVar.e = 1;
                    obj = ks4Var.b(r2bVar);
                    if (obj == t23Var) {
                        return t23Var;
                    }
                } else {
                    if (i != 1) {
                        w5c.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    p2bVar = r2bVar.b;
                    str = r2bVar.a;
                    jmf.b(obj);
                }
                for (r33 r33Var : ((Map) obj).values()) {
                    fta ftaVar = new fta(str);
                    r33Var.getClass();
                    String str3 = "App Quality Sessions session changed: " + ftaVar;
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", str3, null);
                    }
                    bb7 bb7Var = r33Var.b;
                    synchronized (bb7Var) {
                        if (!Objects.equals((String) bb7Var.d, str)) {
                            bb7.j0((am4) bb7Var.b, (String) bb7Var.c, str);
                            bb7Var.d = str;
                        }
                    }
                    int ordinal = p2bVar.ordinal();
                    if (ordinal == 0) {
                        str2 = "Notified " + eta.a + " of new session " + str;
                    } else {
                        if (ordinal != 1) {
                            throw new su2();
                        }
                        str2 = "Notified " + eta.a + " of new fallback session " + str;
                    }
                    Log.d("FirebaseSessions", str2);
                }
                return nuc.a;
            }
        }
        r2bVar = new r2b(this, x13Var);
        Object obj2 = r2bVar.c;
        t23 t23Var2 = t23.a;
        i = r2bVar.e;
        if (i != 0) {
        }
        while (r5.hasNext()) {
        }
        return nuc.a;
    }
}
