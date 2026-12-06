// default package

import android.util.Log;
import j$.util.Objects;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class hra {
    public final gia a;
    public final eha b;
    public final dha c;
    public final mzb d;
    public final s93 e;
    public final hv8 f;
    public final oz2 g;
    public tga h;
    public boolean i;
    public boolean j;
    public String k;

    public hra(gia giaVar, eha ehaVar, dha dhaVar, mzb mzbVar, s93 s93Var, hv8 hv8Var, oz2 oz2Var) {
        giaVar.getClass();
        ehaVar.getClass();
        dhaVar.getClass();
        mzbVar.getClass();
        s93Var.getClass();
        hv8Var.getClass();
        oz2Var.getClass();
        this.a = giaVar;
        this.b = ehaVar;
        this.c = dhaVar;
        this.d = mzbVar;
        this.e = s93Var;
        this.f = hv8Var;
        this.g = oz2Var;
        this.k = "";
        e3e.b(cne.a(oz2Var), new dra(this, null, (byte) 0));
    }

    public final void a() {
        this.i = false;
        if (this.h == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f.a());
        e3e.b(cne.a(this.g), new dra(this, null, (byte) 1));
    }

    public final void b() {
        byte b = 1;
        this.i = true;
        tga tgaVar = this.h;
        if (tgaVar == null) {
            this.j = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
            return;
        }
        bz2 bz2Var = null;
        if (tgaVar == null) {
            dw5.e("localSessionData");
            throw null;
        }
        Log.d("FirebaseSessions", "App foregrounded on " + this.f.a());
        if (d(tgaVar) || c(tgaVar)) {
            e3e.b(cne.a(this.g), new km4(this, tgaVar, bz2Var, b));
        }
    }

    public final boolean c(tga tgaVar) {
        Map map = tgaVar.c;
        boolean z = true;
        hv8 hv8Var = this.f;
        if (map == null) {
            Log.d("FirebaseSessions", "No process data for " + hv8Var.a());
            return true;
        }
        hv8Var.getClass();
        fv8 fv8Var = (fv8) map.get(hv8Var.a());
        if (fv8Var != null && fv8Var.a == hv8Var.c && dw5.a(fv8Var.b, (String) hv8Var.d.getValue())) {
            z = false;
        }
        if (z) {
            Log.d("FirebaseSessions", "Process " + hv8Var.a() + " is stale");
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (ju3.c(r8) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0037, code lost:
    
        if (ju3.c(r8) == false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(tga tgaVar) {
        long c;
        izb izbVar = tgaVar.b;
        xga xgaVar = tgaVar.a;
        if (izbVar == null) {
            Log.d("FirebaseSessions", "Session " + xgaVar.a + " has not backgrounded yet");
            return false;
        }
        this.d.getClass();
        izb a = mzb.a();
        int i = ju3.d;
        long d = gse.d(a.a - izbVar.a, nu3.c);
        gia giaVar = this.a;
        ju3 c2 = giaVar.a.c();
        if (c2 != null) {
            c = c2.a;
            if (c > 0) {
            }
        }
        ju3 c3 = giaVar.b.c();
        if (c3 != null) {
            c = c3.a;
            if (c > 0) {
            }
        }
        c = gse.c(30, nu3.e);
        boolean z = ju3.b(d, c) > 0;
        if (z) {
            Log.d("FirebaseSessions", "Session " + xgaVar.a + " is expired");
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(String str, era eraVar, bz2 bz2Var) {
        gra graVar;
        int i;
        String str2;
        if (bz2Var instanceof gra) {
            graVar = (gra) bz2Var;
            int i2 = graVar.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                graVar.e = i2 - TLObject.FLAG_31;
                Object obj = graVar.c;
                xz2 xz2Var = xz2.a;
                i = graVar.e;
                if (i != 0) {
                    i6f.b(obj);
                    if (dw5.a(this.k, str)) {
                        return chc.a;
                    }
                    this.k = str;
                    sm4 sm4Var = sm4.a;
                    graVar.a = str;
                    graVar.b = eraVar;
                    graVar.e = 1;
                    obj = sm4Var.b(graVar);
                    if (obj == xz2Var) {
                        return xz2Var;
                    }
                } else {
                    if (i != 1) {
                        fpb.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    eraVar = graVar.b;
                    str = graVar.a;
                    i6f.b(obj);
                }
                for (v03 v03Var : ((Map) obj).values()) {
                    oha ohaVar = new oha(str);
                    v03Var.getClass();
                    String str3 = "App Quality Sessions session changed: " + ohaVar;
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", str3, null);
                    }
                    f27 f27Var = v03Var.b;
                    synchronized (f27Var) {
                        if (!Objects.equals((String) f27Var.d, str)) {
                            f27.d0((ng4) f27Var.b, (String) f27Var.c, str);
                            f27Var.d = str;
                        }
                    }
                    int ordinal = eraVar.ordinal();
                    if (ordinal == 0) {
                        str2 = "Notified " + nha.a + " of new session " + str;
                    } else {
                        if (ordinal != 1) {
                            throw new ur2();
                        }
                        str2 = "Notified " + nha.a + " of new fallback session " + str;
                    }
                    Log.d("FirebaseSessions", str2);
                }
                return chc.a;
            }
        }
        graVar = new gra(this, bz2Var);
        Object obj2 = graVar.c;
        xz2 xz2Var2 = xz2.a;
        i = graVar.e;
        if (i != 0) {
        }
        while (r5.hasNext()) {
        }
        return chc.a;
    }
}
