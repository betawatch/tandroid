// default package

import android.util.Log;
import j$.util.Objects;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class uqa {
    public final vha a;
    public final tga b;
    public final sga c;
    public final fzb d;
    public final n93 e;
    public final bv8 f;
    public final jz2 g;
    public iga h;
    public boolean i;
    public boolean j;
    public String k;

    public uqa(vha vhaVar, tga tgaVar, sga sgaVar, fzb fzbVar, n93 n93Var, bv8 bv8Var, jz2 jz2Var) {
        vhaVar.getClass();
        tgaVar.getClass();
        sgaVar.getClass();
        fzbVar.getClass();
        n93Var.getClass();
        bv8Var.getClass();
        jz2Var.getClass();
        this.a = vhaVar;
        this.b = tgaVar;
        this.c = sgaVar;
        this.d = fzbVar;
        this.e = n93Var;
        this.f = bv8Var;
        this.g = jz2Var;
        this.k = "";
        z2e.b(wme.a(jz2Var), new qqa(this, null, (byte) 0));
    }

    public final void a() {
        this.i = false;
        if (this.h == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f.a());
        z2e.b(wme.a(this.g), new qqa(this, null, (byte) 1));
    }

    public final void b() {
        byte b = 1;
        this.i = true;
        iga igaVar = this.h;
        if (igaVar == null) {
            this.j = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
            return;
        }
        wy2 wy2Var = null;
        if (igaVar == null) {
            yv5.e("localSessionData");
            throw null;
        }
        Log.d("FirebaseSessions", "App foregrounded on " + this.f.a());
        if (d(igaVar) || c(igaVar)) {
            z2e.b(wme.a(this.g), new im4(this, igaVar, wy2Var, b));
        }
    }

    public final boolean c(iga igaVar) {
        Map map = igaVar.c;
        boolean z = true;
        bv8 bv8Var = this.f;
        if (map == null) {
            Log.d("FirebaseSessions", "No process data for " + bv8Var.a());
            return true;
        }
        bv8Var.getClass();
        zu8 zu8Var = (zu8) map.get(bv8Var.a());
        if (zu8Var != null && zu8Var.a == bv8Var.c && yv5.a(zu8Var.b, (String) bv8Var.d.getValue())) {
            z = false;
        }
        if (z) {
            Log.d("FirebaseSessions", "Process " + bv8Var.a() + " is stale");
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (fu3.c(r8) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0037, code lost:
    
        if (fu3.c(r8) == false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(iga igaVar) {
        long c;
        bzb bzbVar = igaVar.b;
        mga mgaVar = igaVar.a;
        if (bzbVar == null) {
            Log.d("FirebaseSessions", "Session " + mgaVar.a + " has not backgrounded yet");
            return false;
        }
        this.d.getClass();
        bzb a = fzb.a();
        int i = fu3.d;
        long d = bse.d(a.a - bzbVar.a, ju3.c);
        vha vhaVar = this.a;
        fu3 c2 = vhaVar.a.c();
        if (c2 != null) {
            c = c2.a;
            if (c > 0) {
            }
        }
        fu3 c3 = vhaVar.b.c();
        if (c3 != null) {
            c = c3.a;
            if (c > 0) {
            }
        }
        c = bse.c(30, ju3.e);
        boolean z = fu3.b(d, c) > 0;
        if (z) {
            Log.d("FirebaseSessions", "Session " + mgaVar.a + " is expired");
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(String str, rqa rqaVar, wy2 wy2Var) {
        tqa tqaVar;
        int i;
        String str2;
        if (wy2Var instanceof tqa) {
            tqaVar = (tqa) wy2Var;
            int i2 = tqaVar.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                tqaVar.e = i2 - TLObject.FLAG_31;
                Object obj = tqaVar.c;
                sz2 sz2Var = sz2.a;
                i = tqaVar.e;
                if (i != 0) {
                    e6f.b(obj);
                    if (yv5.a(this.k, str)) {
                        return vgc.a;
                    }
                    this.k = str;
                    qm4 qm4Var = qm4.a;
                    tqaVar.a = str;
                    tqaVar.b = rqaVar;
                    tqaVar.e = 1;
                    obj = qm4Var.b(tqaVar);
                    if (obj == sz2Var) {
                        return sz2Var;
                    }
                } else {
                    if (i != 1) {
                        xob.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    rqaVar = tqaVar.b;
                    str = tqaVar.a;
                    e6f.b(obj);
                }
                for (q03 q03Var : ((Map) obj).values()) {
                    dha dhaVar = new dha(str);
                    q03Var.getClass();
                    String str3 = "App Quality Sessions session changed: " + dhaVar;
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", str3, null);
                    }
                    z17 z17Var = q03Var.b;
                    synchronized (z17Var) {
                        if (!Objects.equals((String) z17Var.d, str)) {
                            z17.g0((jg4) z17Var.b, (String) z17Var.c, str);
                            z17Var.d = str;
                        }
                    }
                    int ordinal = rqaVar.ordinal();
                    if (ordinal == 0) {
                        str2 = "Notified " + cha.a + " of new session " + str;
                    } else {
                        if (ordinal != 1) {
                            throw new qr2();
                        }
                        str2 = "Notified " + cha.a + " of new fallback session " + str;
                    }
                    Log.d("FirebaseSessions", str2);
                }
                return vgc.a;
            }
        }
        tqaVar = new tqa(this, wy2Var);
        Object obj2 = tqaVar.c;
        sz2 sz2Var2 = sz2.a;
        i = tqaVar.e;
        if (i != 0) {
        }
        while (r5.hasNext()) {
        }
        return vgc.a;
    }
}
