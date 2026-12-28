// default package

import android.util.Log;
import j$.util.Objects;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class mra {
    public final hja a;
    public final fia b;
    public final eia c;
    public final tme d;
    public final o93 e;
    public final ww8 f;
    public final hz2 g;
    public uha h;
    public boolean i;
    public boolean j;
    public String k;

    public mra(hja hjaVar, fia fiaVar, eia eiaVar, tme tmeVar, o93 o93Var, ww8 ww8Var, hz2 hz2Var) {
        hjaVar.getClass();
        fiaVar.getClass();
        eiaVar.getClass();
        tmeVar.getClass();
        o93Var.getClass();
        ww8Var.getClass();
        hz2Var.getClass();
        this.a = hjaVar;
        this.b = fiaVar;
        this.c = eiaVar;
        this.d = tmeVar;
        this.e = o93Var;
        this.f = ww8Var;
        this.g = hz2Var;
        this.k = "";
        atg.b(bfh.a(hz2Var), new ira(this, null, (byte) 0));
    }

    public final void a() {
        this.i = false;
        if (this.h == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f.a());
        atg.b(bfh.a(this.g), new ira(this, null, (byte) 1));
    }

    public final void b() {
        byte b = 1;
        this.i = true;
        uha uhaVar = this.h;
        if (uhaVar == null) {
            this.j = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
            return;
        }
        uy2 uy2Var = null;
        if (uhaVar == null) {
            uy5.f("localSessionData");
            throw null;
        }
        Log.d("FirebaseSessions", "App foregrounded on " + this.f.a());
        if (d(uhaVar) || c(uhaVar)) {
            atg.b(bfh.a(this.g), new zn4(this, uhaVar, uy2Var, b));
        }
    }

    public final boolean c(uha uhaVar) {
        Map map = uhaVar.c;
        boolean z = true;
        ww8 ww8Var = this.f;
        if (map == null) {
            Log.d("FirebaseSessions", "No process data for " + ww8Var.a());
            return true;
        }
        ww8Var.getClass();
        uw8 uw8Var = (uw8) map.get(ww8Var.a());
        if (uw8Var != null && uw8Var.a == ww8Var.c && uy5.a(uw8Var.b, (String) ww8Var.d.getValue())) {
            z = false;
        }
        if (z) {
            Log.d("FirebaseSessions", "Process " + ww8Var.a() + " is stale");
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (qv3.c(r8) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0037, code lost:
    
        if (qv3.c(r8) == false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(uha uhaVar) {
        long c;
        pme pmeVar = uhaVar.b;
        yha yhaVar = uhaVar.a;
        if (pmeVar == null) {
            Log.d("FirebaseSessions", "Session " + yhaVar.a + " has not backgrounded yet");
            return false;
        }
        this.d.getClass();
        pme a = tme.a();
        int i = qv3.d;
        long d = rih.d(a.a - pmeVar.a, uv3.c);
        hja hjaVar = this.a;
        qv3 c2 = hjaVar.a.c();
        if (c2 != null) {
            c = c2.a;
            if (c > 0) {
            }
        }
        qv3 c3 = hjaVar.b.c();
        if (c3 != null) {
            c = c3.a;
            if (c > 0) {
            }
        }
        c = rih.c(30, uv3.e);
        boolean z = qv3.b(d, c) > 0;
        if (z) {
            Log.d("FirebaseSessions", "Session " + yhaVar.a + " is expired");
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(String str, jra jraVar, uy2 uy2Var) {
        lra lraVar;
        int i;
        String str2;
        if (uy2Var instanceof lra) {
            lraVar = (lra) uy2Var;
            int i2 = lraVar.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                lraVar.e = i2 - TLObject.FLAG_31;
                Object obj = lraVar.c;
                qz2 qz2Var = qz2.a;
                i = lraVar.e;
                if (i != 0) {
                    gwh.b(obj);
                    if (uy5.a(this.k, str)) {
                        return j4f.a;
                    }
                    this.k = str;
                    go4 go4Var = go4.a;
                    lraVar.a = str;
                    lraVar.b = jraVar;
                    lraVar.e = 1;
                    obj = go4Var.b(lraVar);
                    if (obj == qz2Var) {
                        return qz2Var;
                    }
                } else {
                    if (i != 1) {
                        vce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jraVar = lraVar.b;
                    str = lraVar.a;
                    gwh.b(obj);
                }
                for (o03 o03Var : ((Map) obj).values()) {
                    pia piaVar = new pia(str);
                    o03Var.getClass();
                    String str3 = "App Quality Sessions session changed: " + piaVar;
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", str3, null);
                    }
                    w37 w37Var = o03Var.b;
                    synchronized (w37Var) {
                        if (!Objects.equals((String) w37Var.d, str)) {
                            w37.X((ai4) w37Var.b, (String) w37Var.c, str);
                            w37Var.d = str;
                        }
                    }
                    int ordinal = jraVar.ordinal();
                    if (ordinal == 0) {
                        str2 = "Notified " + oia.a + " of new session " + str;
                    } else {
                        if (ordinal != 1) {
                            throw new vr2();
                        }
                        str2 = "Notified " + oia.a + " of new fallback session " + str;
                    }
                    Log.d("FirebaseSessions", str2);
                }
                return j4f.a;
            }
        }
        lraVar = new lra(this, uy2Var);
        Object obj2 = lraVar.c;
        qz2 qz2Var2 = qz2.a;
        i = lraVar.e;
        if (i != 0) {
        }
        while (r5.hasNext()) {
        }
        return j4f.a;
    }
}
