// default package

import android.util.Log;
import j$.util.Objects;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class dsa {
    public final bja a;
    public final zha b;
    public final yha c;
    public final g0c d;
    public final x93 e;
    public final mw8 f;
    public final tz2 g;
    public oha h;
    public boolean i;
    public boolean j;
    public String k;

    public dsa(bja bjaVar, zha zhaVar, yha yhaVar, g0c g0cVar, x93 x93Var, mw8 mw8Var, tz2 tz2Var) {
        bjaVar.getClass();
        zhaVar.getClass();
        yhaVar.getClass();
        g0cVar.getClass();
        x93Var.getClass();
        mw8Var.getClass();
        tz2Var.getClass();
        this.a = bjaVar;
        this.b = zhaVar;
        this.c = yhaVar;
        this.d = g0cVar;
        this.e = x93Var;
        this.f = mw8Var;
        this.g = tz2Var;
        this.k = "";
        x3e.b(vne.a(tz2Var), new zra(this, null, (byte) 0));
    }

    public final void a() {
        this.i = false;
        if (this.h == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f.a());
        x3e.b(vne.a(this.g), new zra(this, null, (byte) 1));
    }

    public final void b() {
        byte b = 1;
        this.i = true;
        oha ohaVar = this.h;
        if (ohaVar == null) {
            this.j = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
            return;
        }
        gz2 gz2Var = null;
        if (ohaVar == null) {
            hx5.e("localSessionData");
            throw null;
        }
        Log.d("FirebaseSessions", "App foregrounded on " + this.f.a());
        if (d(ohaVar) || c(ohaVar)) {
            x3e.b(vne.a(this.g), new om4(this, ohaVar, gz2Var, b));
        }
    }

    public final boolean c(oha ohaVar) {
        Map map = ohaVar.c;
        boolean z = true;
        mw8 mw8Var = this.f;
        if (map == null) {
            Log.d("FirebaseSessions", "No process data for " + mw8Var.a());
            return true;
        }
        mw8Var.getClass();
        kw8 kw8Var = (kw8) map.get(mw8Var.a());
        if (kw8Var != null && kw8Var.a == mw8Var.c && hx5.a(kw8Var.b, (String) mw8Var.d.getValue())) {
            z = false;
        }
        if (z) {
            Log.d("FirebaseSessions", "Process " + mw8Var.a() + " is stale");
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (nu3.c(r8) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0037, code lost:
    
        if (nu3.c(r8) == false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(oha ohaVar) {
        long c;
        c0c c0cVar = ohaVar.b;
        sha shaVar = ohaVar.a;
        if (c0cVar == null) {
            Log.d("FirebaseSessions", "Session " + shaVar.a + " has not backgrounded yet");
            return false;
        }
        this.d.getClass();
        c0c a = g0c.a();
        int i = nu3.d;
        long d = zse.d(a.a - c0cVar.a, ru3.c);
        bja bjaVar = this.a;
        nu3 c2 = bjaVar.a.c();
        if (c2 != null) {
            c = c2.a;
            if (c > 0) {
            }
        }
        nu3 c3 = bjaVar.b.c();
        if (c3 != null) {
            c = c3.a;
            if (c > 0) {
            }
        }
        c = zse.c(30, ru3.e);
        boolean z = nu3.b(d, c) > 0;
        if (z) {
            Log.d("FirebaseSessions", "Session " + shaVar.a + " is expired");
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(String str, asa asaVar, gz2 gz2Var) {
        csa csaVar;
        int i;
        String str2;
        if (gz2Var instanceof csa) {
            csaVar = (csa) gz2Var;
            int i2 = csaVar.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                csaVar.e = i2 - TLObject.FLAG_31;
                Object obj = csaVar.c;
                c03 c03Var = c03.a;
                i = csaVar.e;
                if (i != 0) {
                    f7f.b(obj);
                    if (hx5.a(this.k, str)) {
                        return whc.a;
                    }
                    this.k = str;
                    wm4 wm4Var = wm4.a;
                    csaVar.a = str;
                    csaVar.b = asaVar;
                    csaVar.e = 1;
                    obj = wm4Var.b(csaVar);
                    if (obj == c03Var) {
                        return c03Var;
                    }
                } else {
                    if (i != 1) {
                        bqb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    asaVar = csaVar.b;
                    str = csaVar.a;
                    f7f.b(obj);
                }
                for (a13 a13Var : ((Map) obj).values()) {
                    jia jiaVar = new jia(str);
                    a13Var.getClass();
                    String str3 = "App Quality Sessions session changed: " + jiaVar;
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", str3, null);
                    }
                    j37 j37Var = a13Var.b;
                    synchronized (j37Var) {
                        if (!Objects.equals((String) j37Var.d, str)) {
                            j37.g0((rg4) j37Var.b, (String) j37Var.c, str);
                            j37Var.d = str;
                        }
                    }
                    int ordinal = asaVar.ordinal();
                    if (ordinal == 0) {
                        str2 = "Notified " + iia.a + " of new session " + str;
                    } else {
                        if (ordinal != 1) {
                            throw new zr2();
                        }
                        str2 = "Notified " + iia.a + " of new fallback session " + str;
                    }
                    Log.d("FirebaseSessions", str2);
                }
                return whc.a;
            }
        }
        csaVar = new csa(this, gz2Var);
        Object obj2 = csaVar.c;
        c03 c03Var2 = c03.a;
        i = csaVar.e;
        if (i != 0) {
        }
        while (r5.hasNext()) {
        }
        return whc.a;
    }
}
