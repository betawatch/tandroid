// default package

import android.util.Log;
import j$.util.Objects;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class rna {
    public final uea a;
    public final sda b;
    public final rda c;
    public final pvb d;
    public final a83 e;
    public final yr8 f;
    public final xx2 g;
    public hda h;
    public boolean i;
    public boolean j;
    public String k;

    public rna(uea ueaVar, sda sdaVar, rda rdaVar, pvb pvbVar, a83 a83Var, yr8 yr8Var, xx2 xx2Var) {
        ueaVar.getClass();
        sdaVar.getClass();
        rdaVar.getClass();
        pvbVar.getClass();
        a83Var.getClass();
        yr8Var.getClass();
        xx2Var.getClass();
        this.a = ueaVar;
        this.b = sdaVar;
        this.c = rdaVar;
        this.d = pvbVar;
        this.e = a83Var;
        this.f = yr8Var;
        this.g = xx2Var;
        this.k = "";
        czd.b(yie.a(xx2Var), new nna(this, null, (byte) 0));
    }

    public final void a() {
        this.i = false;
        if (this.h == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f.a());
        czd.b(yie.a(this.g), new nna(this, null, (byte) 1));
    }

    public final void b() {
        byte b = 1;
        this.i = true;
        hda hdaVar = this.h;
        if (hdaVar == null) {
            this.j = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
            return;
        }
        kx2 kx2Var = null;
        if (hdaVar == null) {
            xt5.e("localSessionData");
            throw null;
        }
        Log.d("FirebaseSessions", "App foregrounded on " + this.f.a());
        if (d(hdaVar) || c(hdaVar)) {
            czd.b(yie.a(this.g), new ik4(this, hdaVar, kx2Var, b));
        }
    }

    public final boolean c(hda hdaVar) {
        Map map = hdaVar.c;
        boolean z = true;
        yr8 yr8Var = this.f;
        if (map == null) {
            Log.d("FirebaseSessions", "No process data for " + yr8Var.a());
            return true;
        }
        yr8Var.getClass();
        wr8 wr8Var = (wr8) map.get(yr8Var.a());
        if (wr8Var != null && wr8Var.a == yr8Var.c && xt5.a(wr8Var.b, (String) yr8Var.d.getValue())) {
            z = false;
        }
        if (z) {
            Log.d("FirebaseSessions", "Process " + yr8Var.a() + " is stale");
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (ps3.c(r8) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0037, code lost:
    
        if (ps3.c(r8) == false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(hda hdaVar) {
        long c;
        lvb lvbVar = hdaVar.b;
        lda ldaVar = hdaVar.a;
        if (lvbVar == null) {
            Log.d("FirebaseSessions", "Session " + ldaVar.a + " has not backgrounded yet");
            return false;
        }
        this.d.getClass();
        lvb a = pvb.a();
        int i = ps3.d;
        long d = goe.d(a.a - lvbVar.a, ts3.c);
        uea ueaVar = this.a;
        ps3 c2 = ueaVar.a.c();
        if (c2 != null) {
            c = c2.a;
            if (c > 0) {
            }
        }
        ps3 c3 = ueaVar.b.c();
        if (c3 != null) {
            c = c3.a;
            if (c > 0) {
            }
        }
        c = goe.c(30, ts3.e);
        boolean z = ps3.b(d, c) > 0;
        if (z) {
            Log.d("FirebaseSessions", "Session " + ldaVar.a + " is expired");
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(String str, ona onaVar, kx2 kx2Var) {
        qna qnaVar;
        int i;
        String str2;
        if (kx2Var instanceof qna) {
            qnaVar = (qna) kx2Var;
            int i2 = qnaVar.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                qnaVar.e = i2 - TLObject.FLAG_31;
                Object obj = qnaVar.c;
                gy2 gy2Var = gy2.a;
                i = qnaVar.e;
                if (i != 0) {
                    e2f.b(obj);
                    if (xt5.a(this.k, str)) {
                        return edc.a;
                    }
                    this.k = str;
                    pk4 pk4Var = pk4.a;
                    qnaVar.a = str;
                    qnaVar.b = onaVar;
                    qnaVar.e = 1;
                    obj = pk4Var.b(qnaVar);
                    if (obj == gy2Var) {
                        return gy2Var;
                    }
                } else {
                    if (i != 1) {
                        llb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    onaVar = qnaVar.b;
                    str = qnaVar.a;
                    e2f.b(obj);
                }
                for (ez2 ez2Var : ((Map) obj).values()) {
                    cea ceaVar = new cea(str);
                    ez2Var.getClass();
                    String str3 = "App Quality Sessions session changed: " + ceaVar;
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", str3, null);
                    }
                    wz6 wz6Var = ez2Var.b;
                    synchronized (wz6Var) {
                        if (!Objects.equals((String) wz6Var.d, str)) {
                            wz6.b0((ie4) wz6Var.b, (String) wz6Var.c, str);
                            wz6Var.d = str;
                        }
                    }
                    int ordinal = onaVar.ordinal();
                    if (ordinal == 0) {
                        str2 = "Notified " + bea.a + " of new session " + str;
                    } else {
                        if (ordinal != 1) {
                            throw new jq2();
                        }
                        str2 = "Notified " + bea.a + " of new fallback session " + str;
                    }
                    Log.d("FirebaseSessions", str2);
                }
                return edc.a;
            }
        }
        qnaVar = new qna(this, kx2Var);
        Object obj2 = qnaVar.c;
        gy2 gy2Var2 = gy2.a;
        i = qnaVar.e;
        if (i != 0) {
        }
        while (r5.hasNext()) {
        }
        return edc.a;
    }
}
