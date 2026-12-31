// default package

import android.util.Log;
import j$.util.Objects;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class lma {
    public final rea a;
    public final rda b;
    public final qda c;
    public final qye d;
    public final a83 e;
    public final nt8 f;
    public final ux2 g;
    public gda h;
    public boolean i;
    public boolean j;
    public String k;

    public lma(rea reaVar, rda rdaVar, qda qdaVar, qye qyeVar, a83 a83Var, nt8 nt8Var, ux2 ux2Var) {
        reaVar.getClass();
        rdaVar.getClass();
        qdaVar.getClass();
        qyeVar.getClass();
        a83Var.getClass();
        nt8Var.getClass();
        ux2Var.getClass();
        this.a = reaVar;
        this.b = rdaVar;
        this.c = qdaVar;
        this.d = qyeVar;
        this.e = a83Var;
        this.f = nt8Var;
        this.g = ux2Var;
        this.k = "";
        w4h.b(arh.a(ux2Var), new hma(this, null, (byte) 0));
    }

    public final void a() {
        this.i = false;
        if (this.h == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f.a());
        w4h.b(arh.a(this.g), new hma(this, null, (byte) 1));
    }

    public final void b() {
        byte b = 1;
        this.i = true;
        gda gdaVar = this.h;
        if (gdaVar == null) {
            this.j = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
            return;
        }
        hx2 hx2Var = null;
        if (gdaVar == null) {
            lv5.f("localSessionData");
            throw null;
        }
        Log.d("FirebaseSessions", "App foregrounded on " + this.f.a());
        if (d(gdaVar) || c(gdaVar)) {
            w4h.b(arh.a(this.g), new nl4(this, gdaVar, hx2Var, b));
        }
    }

    public final boolean c(gda gdaVar) {
        Map map = gdaVar.c;
        boolean z = true;
        nt8 nt8Var = this.f;
        if (map == null) {
            Log.d("FirebaseSessions", "No process data for " + nt8Var.a());
            return true;
        }
        nt8Var.getClass();
        lt8 lt8Var = (lt8) map.get(nt8Var.a());
        if (lt8Var != null && lt8Var.a == nt8Var.c && lv5.a(lt8Var.b, (String) nt8Var.d.getValue())) {
            z = false;
        }
        if (z) {
            Log.d("FirebaseSessions", "Process " + nt8Var.a() + " is stale");
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (bu3.c(r8) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0037, code lost:
    
        if (bu3.c(r8) == false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(gda gdaVar) {
        long c;
        mye myeVar = gdaVar.b;
        kda kdaVar = gdaVar.a;
        if (myeVar == null) {
            Log.d("FirebaseSessions", "Session " + kdaVar.a + " has not backgrounded yet");
            return false;
        }
        this.d.getClass();
        mye a = qye.a();
        int i = bu3.d;
        long d = lvh.d(a.a - myeVar.a, fu3.c);
        rea reaVar = this.a;
        bu3 c2 = reaVar.a.c();
        if (c2 != null) {
            c = c2.a;
            if (c > 0) {
            }
        }
        bu3 c3 = reaVar.b.c();
        if (c3 != null) {
            c = c3.a;
            if (c > 0) {
            }
        }
        c = lvh.c(30, fu3.e);
        boolean z = bu3.b(d, c) > 0;
        if (z) {
            Log.d("FirebaseSessions", "Session " + kdaVar.a + " is expired");
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(String str, ima imaVar, hx2 hx2Var) {
        kma kmaVar;
        int i;
        String str2;
        if (hx2Var instanceof kma) {
            kmaVar = (kma) hx2Var;
            int i2 = kmaVar.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                kmaVar.e = i2 - TLObject.FLAG_31;
                Object obj = kmaVar.c;
                dy2 dy2Var = dy2.a;
                i = kmaVar.e;
                if (i != 0) {
                    x7i.b(obj);
                    if (lv5.a(this.k, str)) {
                        return fgf.a;
                    }
                    this.k = str;
                    ul4 ul4Var = ul4.a;
                    kmaVar.a = str;
                    kmaVar.b = imaVar;
                    kmaVar.e = 1;
                    obj = ul4Var.b(kmaVar);
                    if (obj == dy2Var) {
                        return dy2Var;
                    }
                } else {
                    if (i != 1) {
                        une.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    imaVar = kmaVar.b;
                    str = kmaVar.a;
                    x7i.b(obj);
                }
                for (bz2 bz2Var : ((Map) obj).values()) {
                    bea beaVar = new bea(str);
                    bz2Var.getClass();
                    String str3 = "App Quality Sessions session changed: " + beaVar;
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", str3, null);
                    }
                    f17 f17Var = bz2Var.b;
                    synchronized (f17Var) {
                        if (!Objects.equals((String) f17Var.d, str)) {
                            f17.e0((xf4) f17Var.b, (String) f17Var.c, str);
                            f17Var.d = str;
                        }
                    }
                    int ordinal = imaVar.ordinal();
                    if (ordinal == 0) {
                        str2 = "Notified " + aea.a + " of new session " + str;
                    } else {
                        if (ordinal != 1) {
                            throw new gq2();
                        }
                        str2 = "Notified " + aea.a + " of new fallback session " + str;
                    }
                    Log.d("FirebaseSessions", str2);
                }
                return fgf.a;
            }
        }
        kmaVar = new kma(this, hx2Var);
        Object obj2 = kmaVar.c;
        dy2 dy2Var2 = dy2.a;
        i = kmaVar.e;
        if (i != 0) {
        }
        while (r5.hasNext()) {
        }
        return fgf.a;
    }
}
