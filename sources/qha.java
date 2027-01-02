// default package

import android.util.Log;
import j$.util.Objects;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class qha {
    public final faa a;
    public final e9a b;
    public final d9a c;
    public final uye d;
    public final w63 e;
    public final kq8 f;
    public final uw2 g;
    public t8a h;
    public boolean i;
    public boolean j;
    public String k;

    public qha(faa faaVar, e9a e9aVar, d9a d9aVar, uye uyeVar, w63 w63Var, kq8 kq8Var, uw2 uw2Var) {
        faaVar.getClass();
        e9aVar.getClass();
        d9aVar.getClass();
        uyeVar.getClass();
        w63Var.getClass();
        kq8Var.getClass();
        uw2Var.getClass();
        this.a = faaVar;
        this.b = e9aVar;
        this.c = d9aVar;
        this.d = uyeVar;
        this.e = w63Var;
        this.f = kq8Var;
        this.g = uw2Var;
        this.k = "";
        v4h.b(uqh.a(uw2Var), new mha(this, null, (byte) 0));
    }

    public final void a() {
        this.i = false;
        if (this.h == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f.a());
        v4h.b(uqh.a(this.g), new mha(this, null, (byte) 1));
    }

    public final void b() {
        byte b = 1;
        this.i = true;
        t8a t8aVar = this.h;
        if (t8aVar == null) {
            this.j = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
            return;
        }
        iw2 iw2Var = null;
        if (t8aVar == null) {
            mt5.e("localSessionData");
            throw null;
        }
        Log.d("FirebaseSessions", "App foregrounded on " + this.f.a());
        if (d(t8aVar) || c(t8aVar)) {
            v4h.b(uqh.a(this.g), new tj4(this, t8aVar, iw2Var, b));
        }
    }

    public final boolean c(t8a t8aVar) {
        Map map = t8aVar.c;
        boolean z = true;
        kq8 kq8Var = this.f;
        if (map == null) {
            Log.d("FirebaseSessions", "No process data for " + kq8Var.a());
            return true;
        }
        kq8Var.getClass();
        iq8 iq8Var = (iq8) map.get(kq8Var.a());
        if (iq8Var != null && iq8Var.a == kq8Var.c && mt5.a(iq8Var.b, (String) kq8Var.d.getValue())) {
            z = false;
        }
        if (z) {
            Log.d("FirebaseSessions", "Process " + kq8Var.a() + " is stale");
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (rs3.c(r8) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0037, code lost:
    
        if (rs3.c(r8) == false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(t8a t8aVar) {
        long c;
        qye qyeVar = t8aVar.b;
        x8a x8aVar = t8aVar.a;
        if (qyeVar == null) {
            Log.d("FirebaseSessions", "Session " + x8aVar.a + " has not backgrounded yet");
            return false;
        }
        this.d.getClass();
        qye a = uye.a();
        int i = rs3.d;
        long d = qvh.d(a.a - qyeVar.a, vs3.c);
        faa faaVar = this.a;
        rs3 c2 = faaVar.a.c();
        if (c2 != null) {
            c = c2.a;
            if (c > 0) {
            }
        }
        rs3 c3 = faaVar.b.c();
        if (c3 != null) {
            c = c3.a;
            if (c > 0) {
            }
        }
        c = qvh.c(30, vs3.e);
        boolean z = rs3.b(d, c) > 0;
        if (z) {
            Log.d("FirebaseSessions", "Session " + x8aVar.a + " is expired");
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(String str, nha nhaVar, iw2 iw2Var) {
        pha phaVar;
        int i;
        String str2;
        if (iw2Var instanceof pha) {
            phaVar = (pha) iw2Var;
            int i2 = phaVar.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                phaVar.e = i2 - TLObject.FLAG_31;
                Object obj = phaVar.c;
                dx2 dx2Var = dx2.a;
                i = phaVar.e;
                if (i != 0) {
                    d8i.b(obj);
                    if (mt5.a(this.k, str)) {
                        return egf.a;
                    }
                    this.k = str;
                    bk4 bk4Var = bk4.a;
                    phaVar.a = str;
                    phaVar.b = nhaVar;
                    phaVar.e = 1;
                    obj = bk4Var.b(phaVar);
                    if (obj == dx2Var) {
                        return dx2Var;
                    }
                } else {
                    if (i != 1) {
                        fce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    nhaVar = phaVar.b;
                    str = phaVar.a;
                    d8i.b(obj);
                }
                for (by2 by2Var : ((Map) obj).values()) {
                    o9a o9aVar = new o9a(str);
                    by2Var.getClass();
                    String str3 = "App Quality Sessions session changed: " + o9aVar;
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", str3, null);
                    }
                    yy6 yy6Var = by2Var.b;
                    synchronized (yy6Var) {
                        if (!Objects.equals((String) yy6Var.d, str)) {
                            yy6.g0((ee4) yy6Var.b, (String) yy6Var.c, str);
                            yy6Var.d = str;
                        }
                    }
                    int ordinal = nhaVar.ordinal();
                    if (ordinal == 0) {
                        str2 = "Notified " + n9a.a + " of new session " + str;
                    } else {
                        if (ordinal != 1) {
                            throw new kp2();
                        }
                        str2 = "Notified " + n9a.a + " of new fallback session " + str;
                    }
                    Log.d("FirebaseSessions", str2);
                }
                return egf.a;
            }
        }
        phaVar = new pha(this, iw2Var);
        Object obj2 = phaVar.c;
        dx2 dx2Var2 = dx2.a;
        i = phaVar.e;
        if (i != 0) {
        }
        while (r5.hasNext()) {
        }
        return egf.a;
    }
}
