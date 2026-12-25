// default package

import android.util.Log;
import j$.util.Objects;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class s1b {
    public final ysa a;
    public final vra b;
    public final ura c;
    public final cbc d;
    public final rc3 e;
    public final q49 f;
    public final i23 g;
    public kra h;
    public boolean i;
    public boolean j;
    public String k;

    public s1b(ysa ysaVar, vra vraVar, ura uraVar, cbc cbcVar, rc3 rc3Var, q49 q49Var, i23 i23Var) {
        ysaVar.getClass();
        vraVar.getClass();
        uraVar.getClass();
        cbcVar.getClass();
        rc3Var.getClass();
        q49Var.getClass();
        i23Var.getClass();
        this.a = ysaVar;
        this.b = vraVar;
        this.c = uraVar;
        this.d = cbcVar;
        this.e = rc3Var;
        this.f = q49Var;
        this.g = i23Var;
        this.k = "";
        the.b(q2f.a(i23Var), new o1b(this, null, (byte) 0));
    }

    public final void a() {
        this.i = false;
        if (this.h == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f.a());
        the.b(q2f.a(this.g), new o1b(this, null, (byte) 1));
    }

    public final void b() {
        byte b = 1;
        this.i = true;
        kra kraVar = this.h;
        if (kraVar == null) {
            this.j = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
            return;
        }
        v13 v13Var = null;
        if (kraVar == null) {
            n46.e("localSessionData");
            throw null;
        }
        Log.d("FirebaseSessions", "App foregrounded on " + this.f.a());
        if (d(kraVar) || c(kraVar)) {
            the.b(q2f.a(this.g), new bs4(this, kraVar, v13Var, b));
        }
    }

    public final boolean c(kra kraVar) {
        Map map = kraVar.c;
        boolean z = true;
        q49 q49Var = this.f;
        if (map == null) {
            Log.d("FirebaseSessions", "No process data for " + q49Var.a());
            return true;
        }
        q49Var.getClass();
        o49 o49Var = (o49) map.get(q49Var.a());
        if (o49Var != null && o49Var.a == q49Var.c && n46.a(o49Var.b, (String) q49Var.d.getValue())) {
            z = false;
        }
        if (z) {
            Log.d("FirebaseSessions", "Process " + q49Var.a() + " is stale");
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (vy3.c(r8) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0037, code lost:
    
        if (vy3.c(r8) == false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(kra kraVar) {
        long c;
        yac yacVar = kraVar.b;
        ora oraVar = kraVar.a;
        if (yacVar == null) {
            Log.d("FirebaseSessions", "Session " + oraVar.a + " has not backgrounded yet");
            return false;
        }
        this.d.getClass();
        yac a = cbc.a();
        int i = vy3.d;
        long d = d7f.d(a.a - yacVar.a, zy3.c);
        ysa ysaVar = this.a;
        vy3 c2 = ysaVar.a.c();
        if (c2 != null) {
            c = c2.a;
            if (c > 0) {
            }
        }
        vy3 c3 = ysaVar.b.c();
        if (c3 != null) {
            c = c3.a;
            if (c > 0) {
            }
        }
        c = d7f.c(30, zy3.e);
        boolean z = vy3.b(d, c) > 0;
        if (z) {
            Log.d("FirebaseSessions", "Session " + oraVar.a + " is expired");
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(String str, p1b p1bVar, v13 v13Var) {
        r1b r1bVar;
        int i;
        String str2;
        if (v13Var instanceof r1b) {
            r1bVar = (r1b) v13Var;
            int i2 = r1bVar.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                r1bVar.e = i2 - TLObject.FLAG_31;
                Object obj = r1bVar.c;
                r23 r23Var = r23.a;
                i = r1bVar.e;
                if (i != 0) {
                    blf.b(obj);
                    if (n46.a(this.k, str)) {
                        return etc.a;
                    }
                    this.k = str;
                    is4 is4Var = is4.a;
                    r1bVar.a = str;
                    r1bVar.b = p1bVar;
                    r1bVar.e = 1;
                    obj = is4Var.b(r1bVar);
                    if (obj == r23Var) {
                        return r23Var;
                    }
                } else {
                    if (i != 1) {
                        qac.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    p1bVar = r1bVar.b;
                    str = r1bVar.a;
                    blf.b(obj);
                }
                for (p33 p33Var : ((Map) obj).values()) {
                    fsa fsaVar = new fsa(str);
                    p33Var.getClass();
                    String str3 = "App Quality Sessions session changed: " + fsaVar;
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", str3, null);
                    }
                    ma7 ma7Var = p33Var.b;
                    synchronized (ma7Var) {
                        if (!Objects.equals((String) ma7Var.d, str)) {
                            ma7.k0((yl4) ma7Var.b, (String) ma7Var.c, str);
                            ma7Var.d = str;
                        }
                    }
                    int ordinal = p1bVar.ordinal();
                    if (ordinal == 0) {
                        str2 = "Notified " + esa.a + " of new session " + str;
                    } else {
                        if (ordinal != 1) {
                            throw new qu2();
                        }
                        str2 = "Notified " + esa.a + " of new fallback session " + str;
                    }
                    Log.d("FirebaseSessions", str2);
                }
                return etc.a;
            }
        }
        r1bVar = new r1b(this, v13Var);
        Object obj2 = r1bVar.c;
        r23 r23Var2 = r23.a;
        i = r1bVar.e;
        if (i != 0) {
        }
        while (r5.hasNext()) {
        }
        return etc.a;
    }
}
