// default package

import android.util.Log;
import j$.util.Objects;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class mpa {
    public final nga a;
    public final lfa b;
    public final kfa c;
    public final oxb d;
    public final n93 e;
    public final rt8 f;
    public final jz2 g;
    public afa h;
    public boolean i;
    public boolean j;
    public String k;

    public mpa(nga ngaVar, lfa lfaVar, kfa kfaVar, oxb oxbVar, n93 n93Var, rt8 rt8Var, jz2 jz2Var) {
        ngaVar.getClass();
        lfaVar.getClass();
        kfaVar.getClass();
        oxbVar.getClass();
        n93Var.getClass();
        rt8Var.getClass();
        jz2Var.getClass();
        this.a = ngaVar;
        this.b = lfaVar;
        this.c = kfaVar;
        this.d = oxbVar;
        this.e = n93Var;
        this.f = rt8Var;
        this.g = jz2Var;
        this.k = "";
        j1e.b(hle.a(jz2Var), new ipa(this, null, (byte) 0));
    }

    public final void a() {
        this.i = false;
        if (this.h == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f.a());
        j1e.b(hle.a(this.g), new ipa(this, null, (byte) 1));
    }

    public final void b() {
        byte b = 1;
        this.i = true;
        afa afaVar = this.h;
        if (afaVar == null) {
            this.j = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
            return;
        }
        wy2 wy2Var = null;
        if (afaVar == null) {
            ov5.e("localSessionData");
            throw null;
        }
        Log.d("FirebaseSessions", "App foregrounded on " + this.f.a());
        if (d(afaVar) || c(afaVar)) {
            j1e.b(hle.a(this.g), new yl4(this, afaVar, wy2Var, b));
        }
    }

    public final boolean c(afa afaVar) {
        Map map = afaVar.c;
        boolean z = true;
        rt8 rt8Var = this.f;
        if (map == null) {
            Log.d("FirebaseSessions", "No process data for " + rt8Var.a());
            return true;
        }
        rt8Var.getClass();
        pt8 pt8Var = (pt8) map.get(rt8Var.a());
        if (pt8Var != null && pt8Var.a == rt8Var.c && ov5.a(pt8Var.b, (String) rt8Var.d.getValue())) {
            z = false;
        }
        if (z) {
            Log.d("FirebaseSessions", "Process " + rt8Var.a() + " is stale");
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (du3.c(r8) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0037, code lost:
    
        if (du3.c(r8) == false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(afa afaVar) {
        long c;
        kxb kxbVar = afaVar.b;
        efa efaVar = afaVar.a;
        if (kxbVar == null) {
            Log.d("FirebaseSessions", "Session " + efaVar.a + " has not backgrounded yet");
            return false;
        }
        this.d.getClass();
        kxb a = oxb.a();
        int i = du3.d;
        long d = lqe.d(a.a - kxbVar.a, hu3.c);
        nga ngaVar = this.a;
        du3 c2 = ngaVar.a.c();
        if (c2 != null) {
            c = c2.a;
            if (c > 0) {
            }
        }
        du3 c3 = ngaVar.b.c();
        if (c3 != null) {
            c = c3.a;
            if (c > 0) {
            }
        }
        c = lqe.c(30, hu3.e);
        boolean z = du3.b(d, c) > 0;
        if (z) {
            Log.d("FirebaseSessions", "Session " + efaVar.a + " is expired");
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(String str, jpa jpaVar, wy2 wy2Var) {
        lpa lpaVar;
        int i;
        String str2;
        if (wy2Var instanceof lpa) {
            lpaVar = (lpa) wy2Var;
            int i2 = lpaVar.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                lpaVar.e = i2 - TLObject.FLAG_31;
                Object obj = lpaVar.c;
                sz2 sz2Var = sz2.a;
                i = lpaVar.e;
                if (i != 0) {
                    j4f.b(obj);
                    if (ov5.a(this.k, str)) {
                        return ffc.a;
                    }
                    this.k = str;
                    gm4 gm4Var = gm4.a;
                    lpaVar.a = str;
                    lpaVar.b = jpaVar;
                    lpaVar.e = 1;
                    obj = gm4Var.b(lpaVar);
                    if (obj == sz2Var) {
                        return sz2Var;
                    }
                } else {
                    if (i != 1) {
                        jnb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jpaVar = lpaVar.b;
                    str = lpaVar.a;
                    j4f.b(obj);
                }
                for (q03 q03Var : ((Map) obj).values()) {
                    vfa vfaVar = new vfa(str);
                    q03Var.getClass();
                    String str3 = "App Quality Sessions session changed: " + vfaVar;
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", str3, null);
                    }
                    n17 n17Var = q03Var.b;
                    synchronized (n17Var) {
                        if (!Objects.equals((String) n17Var.d, str)) {
                            n17.g0((yf4) n17Var.b, (String) n17Var.c, str);
                            n17Var.d = str;
                        }
                    }
                    int ordinal = jpaVar.ordinal();
                    if (ordinal == 0) {
                        str2 = "Notified " + ufa.a + " of new session " + str;
                    } else {
                        if (ordinal != 1) {
                            throw new pr2();
                        }
                        str2 = "Notified " + ufa.a + " of new fallback session " + str;
                    }
                    Log.d("FirebaseSessions", str2);
                }
                return ffc.a;
            }
        }
        lpaVar = new lpa(this, wy2Var);
        Object obj2 = lpaVar.c;
        sz2 sz2Var2 = sz2.a;
        i = lpaVar.e;
        if (i != 0) {
        }
        while (r5.hasNext()) {
        }
        return ffc.a;
    }
}
