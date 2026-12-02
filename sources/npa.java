// default package

import android.util.Log;
import j$.util.Objects;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class npa {
    public final oga a;
    public final mfa b;
    public final lfa c;
    public final pxb d;
    public final n93 e;
    public final st8 f;
    public final jz2 g;
    public bfa h;
    public boolean i;
    public boolean j;
    public String k;

    public npa(oga ogaVar, mfa mfaVar, lfa lfaVar, pxb pxbVar, n93 n93Var, st8 st8Var, jz2 jz2Var) {
        ogaVar.getClass();
        mfaVar.getClass();
        lfaVar.getClass();
        pxbVar.getClass();
        n93Var.getClass();
        st8Var.getClass();
        jz2Var.getClass();
        this.a = ogaVar;
        this.b = mfaVar;
        this.c = lfaVar;
        this.d = pxbVar;
        this.e = n93Var;
        this.f = st8Var;
        this.g = jz2Var;
        this.k = "";
        k1e.b(ile.a(jz2Var), new jpa(this, null, (byte) 0));
    }

    public final void a() {
        this.i = false;
        if (this.h == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f.a());
        k1e.b(ile.a(this.g), new jpa(this, null, (byte) 1));
    }

    public final void b() {
        byte b = 1;
        this.i = true;
        bfa bfaVar = this.h;
        if (bfaVar == null) {
            this.j = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
            return;
        }
        wy2 wy2Var = null;
        if (bfaVar == null) {
            pv5.e("localSessionData");
            throw null;
        }
        Log.d("FirebaseSessions", "App foregrounded on " + this.f.a());
        if (d(bfaVar) || c(bfaVar)) {
            k1e.b(ile.a(this.g), new zl4(this, bfaVar, wy2Var, b));
        }
    }

    public final boolean c(bfa bfaVar) {
        Map map = bfaVar.c;
        boolean z = true;
        st8 st8Var = this.f;
        if (map == null) {
            Log.d("FirebaseSessions", "No process data for " + st8Var.a());
            return true;
        }
        st8Var.getClass();
        qt8 qt8Var = (qt8) map.get(st8Var.a());
        if (qt8Var != null && qt8Var.a == st8Var.c && pv5.a(qt8Var.b, (String) st8Var.d.getValue())) {
            z = false;
        }
        if (z) {
            Log.d("FirebaseSessions", "Process " + st8Var.a() + " is stale");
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
    public final boolean d(bfa bfaVar) {
        long c;
        lxb lxbVar = bfaVar.b;
        ffa ffaVar = bfaVar.a;
        if (lxbVar == null) {
            Log.d("FirebaseSessions", "Session " + ffaVar.a + " has not backgrounded yet");
            return false;
        }
        this.d.getClass();
        lxb a = pxb.a();
        int i = du3.d;
        long d = mqe.d(a.a - lxbVar.a, hu3.c);
        oga ogaVar = this.a;
        du3 c2 = ogaVar.a.c();
        if (c2 != null) {
            c = c2.a;
            if (c > 0) {
            }
        }
        du3 c3 = ogaVar.b.c();
        if (c3 != null) {
            c = c3.a;
            if (c > 0) {
            }
        }
        c = mqe.c(30, hu3.e);
        boolean z = du3.b(d, c) > 0;
        if (z) {
            Log.d("FirebaseSessions", "Session " + ffaVar.a + " is expired");
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(String str, kpa kpaVar, wy2 wy2Var) {
        mpa mpaVar;
        int i;
        String str2;
        if (wy2Var instanceof mpa) {
            mpaVar = (mpa) wy2Var;
            int i2 = mpaVar.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                mpaVar.e = i2 - TLObject.FLAG_31;
                Object obj = mpaVar.c;
                sz2 sz2Var = sz2.a;
                i = mpaVar.e;
                if (i != 0) {
                    k4f.b(obj);
                    if (pv5.a(this.k, str)) {
                        return gfc.a;
                    }
                    this.k = str;
                    hm4 hm4Var = hm4.a;
                    mpaVar.a = str;
                    mpaVar.b = kpaVar;
                    mpaVar.e = 1;
                    obj = hm4Var.b(mpaVar);
                    if (obj == sz2Var) {
                        return sz2Var;
                    }
                } else {
                    if (i != 1) {
                        knb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kpaVar = mpaVar.b;
                    str = mpaVar.a;
                    k4f.b(obj);
                }
                for (q03 q03Var : ((Map) obj).values()) {
                    wfa wfaVar = new wfa(str);
                    q03Var.getClass();
                    String str3 = "App Quality Sessions session changed: " + wfaVar;
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", str3, null);
                    }
                    o17 o17Var = q03Var.b;
                    synchronized (o17Var) {
                        if (!Objects.equals((String) o17Var.d, str)) {
                            o17.g0((zf4) o17Var.b, (String) o17Var.c, str);
                            o17Var.d = str;
                        }
                    }
                    int ordinal = kpaVar.ordinal();
                    if (ordinal == 0) {
                        str2 = "Notified " + vfa.a + " of new session " + str;
                    } else {
                        if (ordinal != 1) {
                            throw new pr2();
                        }
                        str2 = "Notified " + vfa.a + " of new fallback session " + str;
                    }
                    Log.d("FirebaseSessions", str2);
                }
                return gfc.a;
            }
        }
        mpaVar = new mpa(this, wy2Var);
        Object obj2 = mpaVar.c;
        sz2 sz2Var2 = sz2.a;
        i = mpaVar.e;
        if (i != 0) {
        }
        while (r5.hasNext()) {
        }
        return gfc.a;
    }
}
