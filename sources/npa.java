// default package

import android.util.Log;
import j$.util.Objects;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class npa {
    public final oga a;
    public final mfa b;
    public final lfa c;
    public final oxb d;
    public final o93 e;
    public final st8 f;
    public final kz2 g;
    public bfa h;
    public boolean i;
    public boolean j;
    public String k;

    public npa(oga ogaVar, mfa mfaVar, lfa lfaVar, oxb oxbVar, o93 o93Var, st8 st8Var, kz2 kz2Var) {
        ogaVar.getClass();
        mfaVar.getClass();
        lfaVar.getClass();
        oxbVar.getClass();
        o93Var.getClass();
        st8Var.getClass();
        kz2Var.getClass();
        this.a = ogaVar;
        this.b = mfaVar;
        this.c = lfaVar;
        this.d = oxbVar;
        this.e = o93Var;
        this.f = st8Var;
        this.g = kz2Var;
        this.k = "";
        j1e.b(hle.a(kz2Var), new jpa(this, null, (byte) 0));
    }

    public final void a() {
        this.i = false;
        if (this.h == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f.a());
        j1e.b(hle.a(this.g), new jpa(this, null, (byte) 1));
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
        xy2 xy2Var = null;
        if (bfaVar == null) {
            qv5.e("localSessionData");
            throw null;
        }
        Log.d("FirebaseSessions", "App foregrounded on " + this.f.a());
        if (d(bfaVar) || c(bfaVar)) {
            j1e.b(hle.a(this.g), new zl4(this, bfaVar, xy2Var, b));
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
        if (qt8Var != null && qt8Var.a == st8Var.c && qv5.a(qt8Var.b, (String) st8Var.d.getValue())) {
            z = false;
        }
        if (z) {
            Log.d("FirebaseSessions", "Process " + st8Var.a() + " is stale");
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (eu3.c(r8) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0037, code lost:
    
        if (eu3.c(r8) == false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(bfa bfaVar) {
        long c;
        kxb kxbVar = bfaVar.b;
        ffa ffaVar = bfaVar.a;
        if (kxbVar == null) {
            Log.d("FirebaseSessions", "Session " + ffaVar.a + " has not backgrounded yet");
            return false;
        }
        this.d.getClass();
        kxb a = oxb.a();
        int i = eu3.d;
        long d = lqe.d(a.a - kxbVar.a, iu3.c);
        oga ogaVar = this.a;
        eu3 c2 = ogaVar.a.c();
        if (c2 != null) {
            c = c2.a;
            if (c > 0) {
            }
        }
        eu3 c3 = ogaVar.b.c();
        if (c3 != null) {
            c = c3.a;
            if (c > 0) {
            }
        }
        c = lqe.c(30, iu3.e);
        boolean z = eu3.b(d, c) > 0;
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
    public final Object e(String str, kpa kpaVar, xy2 xy2Var) {
        mpa mpaVar;
        int i;
        String str2;
        if (xy2Var instanceof mpa) {
            mpaVar = (mpa) xy2Var;
            int i2 = mpaVar.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                mpaVar.e = i2 - TLObject.FLAG_31;
                Object obj = mpaVar.c;
                tz2 tz2Var = tz2.a;
                i = mpaVar.e;
                if (i != 0) {
                    j4f.b(obj);
                    if (qv5.a(this.k, str)) {
                        return gfc.a;
                    }
                    this.k = str;
                    hm4 hm4Var = hm4.a;
                    mpaVar.a = str;
                    mpaVar.b = kpaVar;
                    mpaVar.e = 1;
                    obj = hm4Var.b(mpaVar);
                    if (obj == tz2Var) {
                        return tz2Var;
                    }
                } else {
                    if (i != 1) {
                        knb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kpaVar = mpaVar.b;
                    str = mpaVar.a;
                    j4f.b(obj);
                }
                for (r03 r03Var : ((Map) obj).values()) {
                    wfa wfaVar = new wfa(str);
                    r03Var.getClass();
                    String str3 = "App Quality Sessions session changed: " + wfaVar;
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", str3, null);
                    }
                    p17 p17Var = r03Var.b;
                    synchronized (p17Var) {
                        if (!Objects.equals((String) p17Var.d, str)) {
                            p17.g0((ag4) p17Var.b, (String) p17Var.c, str);
                            p17Var.d = str;
                        }
                    }
                    int ordinal = kpaVar.ordinal();
                    if (ordinal == 0) {
                        str2 = "Notified " + vfa.a + " of new session " + str;
                    } else {
                        if (ordinal != 1) {
                            throw new qr2();
                        }
                        str2 = "Notified " + vfa.a + " of new fallback session " + str;
                    }
                    Log.d("FirebaseSessions", str2);
                }
                return gfc.a;
            }
        }
        mpaVar = new mpa(this, xy2Var);
        Object obj2 = mpaVar.c;
        tz2 tz2Var2 = tz2.a;
        i = mpaVar.e;
        if (i != 0) {
        }
        while (r5.hasNext()) {
        }
        return gfc.a;
    }
}
