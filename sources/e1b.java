// default package

import android.util.Log;
import j$.util.Objects;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class e1b {
    public final gsa a;
    public final era b;
    public final dra c;
    public final lac d;
    public final pb3 e;
    public final b49 f;
    public final i13 g;
    public tqa h;
    public boolean i;
    public boolean j;
    public String k;

    public e1b(gsa gsaVar, era eraVar, dra draVar, lac lacVar, pb3 pb3Var, b49 b49Var, i13 i13Var) {
        gsaVar.getClass();
        eraVar.getClass();
        draVar.getClass();
        lacVar.getClass();
        pb3Var.getClass();
        b49Var.getClass();
        i13Var.getClass();
        this.a = gsaVar;
        this.b = eraVar;
        this.c = draVar;
        this.d = lacVar;
        this.e = pb3Var;
        this.f = b49Var;
        this.g = i13Var;
        this.k = "";
        lge.b(h1f.a(i13Var), new a1b(this, null, (byte) 0));
    }

    public final void a() {
        this.i = false;
        if (this.h == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f.a());
        lge.b(h1f.a(this.g), new a1b(this, null, (byte) 1));
    }

    public final void b() {
        byte b = 1;
        this.i = true;
        tqa tqaVar = this.h;
        if (tqaVar == null) {
            this.j = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
            return;
        }
        v03 v03Var = null;
        if (tqaVar == null) {
            j36.e("localSessionData");
            throw null;
        }
        Log.d("FirebaseSessions", "App foregrounded on " + this.f.a());
        if (d(tqaVar) || c(tqaVar)) {
            lge.b(h1f.a(this.g), new wq4(this, tqaVar, v03Var, b));
        }
    }

    public final boolean c(tqa tqaVar) {
        Map map = tqaVar.c;
        boolean z = true;
        b49 b49Var = this.f;
        if (map == null) {
            Log.d("FirebaseSessions", "No process data for " + b49Var.a());
            return true;
        }
        b49Var.getClass();
        z39 z39Var = (z39) map.get(b49Var.a());
        if (z39Var != null && z39Var.a == b49Var.c && j36.a(z39Var.b, (String) b49Var.d.getValue())) {
            z = false;
        }
        if (z) {
            Log.d("FirebaseSessions", "Process " + b49Var.a() + " is stale");
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (px3.c(r8) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0037, code lost:
    
        if (px3.c(r8) == false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(tqa tqaVar) {
        long c;
        hac hacVar = tqaVar.b;
        xqa xqaVar = tqaVar.a;
        if (hacVar == null) {
            Log.d("FirebaseSessions", "Session " + xqaVar.a + " has not backgrounded yet");
            return false;
        }
        this.d.getClass();
        hac a = lac.a();
        int i = px3.d;
        long d = v5f.d(a.a - hacVar.a, tx3.c);
        gsa gsaVar = this.a;
        px3 c2 = gsaVar.a.c();
        if (c2 != null) {
            c = c2.a;
            if (c > 0) {
            }
        }
        px3 c3 = gsaVar.b.c();
        if (c3 != null) {
            c = c3.a;
            if (c > 0) {
            }
        }
        c = v5f.c(30, tx3.e);
        boolean z = px3.b(d, c) > 0;
        if (z) {
            Log.d("FirebaseSessions", "Session " + xqaVar.a + " is expired");
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(String str, b1b b1bVar, v03 v03Var) {
        d1b d1bVar;
        int i;
        String str2;
        if (v03Var instanceof d1b) {
            d1bVar = (d1b) v03Var;
            int i2 = d1bVar.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                d1bVar.e = i2 - TLObject.FLAG_31;
                Object obj = d1bVar.c;
                r13 r13Var = r13.a;
                i = d1bVar.e;
                if (i != 0) {
                    wjf.b(obj);
                    if (j36.a(this.k, str)) {
                        return fsc.a;
                    }
                    this.k = str;
                    er4 er4Var = er4.a;
                    d1bVar.a = str;
                    d1bVar.b = b1bVar;
                    d1bVar.e = 1;
                    obj = er4Var.b(d1bVar);
                    if (obj == r13Var) {
                        return r13Var;
                    }
                } else {
                    if (i != 1) {
                        wzb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    b1bVar = d1bVar.b;
                    str = d1bVar.a;
                    wjf.b(obj);
                }
                for (p23 p23Var : ((Map) obj).values()) {
                    ora oraVar = new ora(str);
                    p23Var.getClass();
                    String str3 = "App Quality Sessions session changed: " + oraVar;
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", str3, null);
                    }
                    p97 p97Var = p23Var.b;
                    synchronized (p97Var) {
                        if (!Objects.equals((String) p97Var.d, str)) {
                            p97.h0((wk4) p97Var.b, (String) p97Var.c, str);
                            p97Var.d = str;
                        }
                    }
                    int ordinal = b1bVar.ordinal();
                    if (ordinal == 0) {
                        str2 = "Notified " + nra.a + " of new session " + str;
                    } else {
                        if (ordinal != 1) {
                            throw new pt2();
                        }
                        str2 = "Notified " + nra.a + " of new fallback session " + str;
                    }
                    Log.d("FirebaseSessions", str2);
                }
                return fsc.a;
            }
        }
        d1bVar = new d1b(this, v03Var);
        Object obj2 = d1bVar.c;
        r13 r13Var2 = r13.a;
        i = d1bVar.e;
        if (i != 0) {
        }
        while (r5.hasNext()) {
        }
        return fsc.a;
    }
}
