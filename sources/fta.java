// default package

import android.util.Log;
import j$.util.Objects;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class fta {
    public final cla a;
    public final zja b;
    public final yja c;
    public final upe d;
    public final p93 e;
    public final ny8 f;
    public final jz2 g;
    public oja h;
    public boolean i;
    public boolean j;
    public String k;

    public fta(cla claVar, zja zjaVar, yja yjaVar, upe upeVar, p93 p93Var, ny8 ny8Var, jz2 jz2Var) {
        claVar.getClass();
        zjaVar.getClass();
        yjaVar.getClass();
        upeVar.getClass();
        p93Var.getClass();
        ny8Var.getClass();
        jz2Var.getClass();
        this.a = claVar;
        this.b = zjaVar;
        this.c = yjaVar;
        this.d = upeVar;
        this.e = p93Var;
        this.f = ny8Var;
        this.g = jz2Var;
        this.k = "";
        uwg.b(pih.a(jz2Var), new bta(this, null, (byte) 0));
    }

    public final void a() {
        this.i = false;
        if (this.h == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f.a());
        uwg.b(pih.a(this.g), new bta(this, null, (byte) 1));
    }

    public final void b() {
        byte b = 1;
        this.i = true;
        oja ojaVar = this.h;
        if (ojaVar == null) {
            this.j = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
            return;
        }
        wy2 wy2Var = null;
        if (ojaVar == null) {
            vy5.f("localSessionData");
            throw null;
        }
        Log.d("FirebaseSessions", "App foregrounded on " + this.f.a());
        if (d(ojaVar) || c(ojaVar)) {
            uwg.b(pih.a(this.g), new ao4(this, ojaVar, wy2Var, b));
        }
    }

    public final boolean c(oja ojaVar) {
        Map map = ojaVar.c;
        boolean z = true;
        ny8 ny8Var = this.f;
        if (map == null) {
            Log.d("FirebaseSessions", "No process data for " + ny8Var.a());
            return true;
        }
        ny8Var.getClass();
        ly8 ly8Var = (ly8) map.get(ny8Var.a());
        if (ly8Var != null && ly8Var.a == ny8Var.c && vy5.a(ly8Var.b, (String) ny8Var.d.getValue())) {
            z = false;
        }
        if (z) {
            Log.d("FirebaseSessions", "Process " + ny8Var.a() + " is stale");
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (rv3.c(r8) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0037, code lost:
    
        if (rv3.c(r8) == false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(oja ojaVar) {
        long c;
        qpe qpeVar = ojaVar.b;
        sja sjaVar = ojaVar.a;
        if (qpeVar == null) {
            Log.d("FirebaseSessions", "Session " + sjaVar.a + " has not backgrounded yet");
            return false;
        }
        this.d.getClass();
        qpe a = upe.a();
        int i = rv3.d;
        long d = imh.d(a.a - qpeVar.a, vv3.c);
        cla claVar = this.a;
        rv3 c2 = claVar.a.c();
        if (c2 != null) {
            c = c2.a;
            if (c > 0) {
            }
        }
        rv3 c3 = claVar.b.c();
        if (c3 != null) {
            c = c3.a;
            if (c > 0) {
            }
        }
        c = imh.c(30, vv3.e);
        boolean z = rv3.b(d, c) > 0;
        if (z) {
            Log.d("FirebaseSessions", "Session " + sjaVar.a + " is expired");
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(String str, cta ctaVar, wy2 wy2Var) {
        eta etaVar;
        int i;
        String str2;
        if (wy2Var instanceof eta) {
            etaVar = (eta) wy2Var;
            int i2 = etaVar.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                etaVar.e = i2 - TLObject.FLAG_31;
                Object obj = etaVar.c;
                sz2 sz2Var = sz2.a;
                i = etaVar.e;
                if (i != 0) {
                    wzh.b(obj);
                    if (vy5.a(this.k, str)) {
                        return a8f.a;
                    }
                    this.k = str;
                    ho4 ho4Var = ho4.a;
                    etaVar.a = str;
                    etaVar.b = ctaVar;
                    etaVar.e = 1;
                    obj = ho4Var.b(etaVar);
                    if (obj == sz2Var) {
                        return sz2Var;
                    }
                } else {
                    if (i != 1) {
                        rfe.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ctaVar = etaVar.b;
                    str = etaVar.a;
                    wzh.b(obj);
                }
                for (q03 q03Var : ((Map) obj).values()) {
                    jka jkaVar = new jka(str);
                    q03Var.getClass();
                    String str3 = "App Quality Sessions session changed: " + jkaVar;
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", str3, null);
                    }
                    d57 d57Var = q03Var.b;
                    synchronized (d57Var) {
                        if (!Objects.equals((String) d57Var.d, str)) {
                            d57.X((bi4) d57Var.b, (String) d57Var.c, str);
                            d57Var.d = str;
                        }
                    }
                    int ordinal = ctaVar.ordinal();
                    if (ordinal == 0) {
                        str2 = "Notified " + ika.a + " of new session " + str;
                    } else {
                        if (ordinal != 1) {
                            throw new wr2();
                        }
                        str2 = "Notified " + ika.a + " of new fallback session " + str;
                    }
                    Log.d("FirebaseSessions", str2);
                }
                return a8f.a;
            }
        }
        etaVar = new eta(this, wy2Var);
        Object obj2 = etaVar.c;
        sz2 sz2Var2 = sz2.a;
        i = etaVar.e;
        if (i != 0) {
        }
        while (r5.hasNext()) {
        }
        return a8f.a;
    }
}
