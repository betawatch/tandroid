// default package

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class uod {
    public static final String v;
    public final cl6 a;
    public final String b;
    public cn9 c;
    public final List d;
    public long e;
    public o67 f;
    public Long g;
    public s89 h;
    public int i;
    public final qpd j;
    public final qpd k;
    public final qpd l;
    public final qpd m;
    public final qpd n;
    public final qpd o;
    public final qpd p;
    public final qpd q;
    public final qpd r;
    public final qpd s;
    public final qpd t;
    public final qpd u;

    static {
        Pattern pattern = ef1.a;
        v = "urn:x-cast:com.google.cast.media";
    }

    public uod() {
        String str = v;
        ef1.b(str);
        this.b = str;
        this.a = new cl6("MediaControlChannel", null);
        this.d = DesugarCollections.synchronizedList(new ArrayList());
        this.i = -1;
        qpd qpdVar = new qpd(86400000L, "load");
        this.j = qpdVar;
        qpd qpdVar2 = new qpd(86400000L, "pause");
        this.k = qpdVar2;
        qpd qpdVar3 = new qpd(86400000L, "play");
        this.l = qpdVar3;
        qpd qpdVar4 = new qpd(86400000L, "stop");
        qpd qpdVar5 = new qpd(10000L, "seek");
        this.m = qpdVar5;
        qpd qpdVar6 = new qpd(86400000L, "volume");
        this.n = qpdVar6;
        qpd qpdVar7 = new qpd(86400000L, "mute");
        this.o = qpdVar7;
        qpd qpdVar8 = new qpd(86400000L, "status");
        this.p = qpdVar8;
        qpd qpdVar9 = new qpd(86400000L, "activeTracks");
        qpd qpdVar10 = new qpd(86400000L, "trackStyle");
        qpd qpdVar11 = new qpd(86400000L, "queueInsert");
        qpd qpdVar12 = new qpd(86400000L, "queueUpdate");
        this.q = qpdVar12;
        qpd qpdVar13 = new qpd(86400000L, "queueRemove");
        qpd qpdVar14 = new qpd(86400000L, "queueReorder");
        qpd qpdVar15 = new qpd(86400000L, "queueFetchItemIds");
        this.r = qpdVar15;
        qpd qpdVar16 = new qpd(86400000L, "queueFetchItemRange");
        this.t = qpdVar16;
        this.s = new qpd(86400000L, "queueFetchItems");
        qpd qpdVar17 = new qpd(86400000L, "setPlaybackRate");
        this.u = qpdVar17;
        qpd qpdVar18 = new qpd(86400000L, "skipAd");
        k(qpdVar);
        k(qpdVar2);
        k(qpdVar3);
        k(qpdVar4);
        k(qpdVar5);
        k(qpdVar6);
        k(qpdVar7);
        k(qpdVar8);
        k(qpdVar9);
        k(qpdVar10);
        k(qpdVar11);
        k(qpdVar12);
        k(qpdVar13);
        k(qpdVar14);
        k(qpdVar15);
        k(qpdVar16);
        k(qpdVar16);
        k(qpdVar17);
        k(qpdVar18);
        d();
    }

    public static mod c(JSONObject jSONObject) {
        MediaError.b(jSONObject);
        mod modVar = new mod();
        Pattern pattern = ef1.a;
        if (jSONObject.has("customData")) {
            jSONObject.optJSONObject("customData");
        }
        return modVar;
    }

    public static int[] j(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        int[] iArr = new int[jSONArray.length()];
        for (int i = 0; i < jSONArray.length(); i++) {
            iArr[i] = jSONArray.getInt(i);
        }
        return iArr;
    }

    public final void a(bpd bpdVar, int i, Integer num) {
        JSONObject jSONObject = new JSONObject();
        long l = l();
        try {
            jSONObject.put("requestId", l);
            jSONObject.put(TeXSymbolParser.TYPE_ATTR, "QUEUE_UPDATE");
            jSONObject.put("mediaSessionId", p());
            if (i != 0) {
                jSONObject.put("jump", i);
            }
            String b = s4f.b(num);
            if (b != null) {
                jSONObject.put("repeatMode", b);
            }
            int i2 = this.i;
            if (i2 != -1) {
                jSONObject.put("sequenceNumber", i2);
            }
        } catch (JSONException unused) {
        }
        n(l, jSONObject.toString());
        this.q.a(l, new fza(this, bpdVar, false, (byte) 14));
    }

    public final long b(double d, long j, long j2) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.e;
        if (elapsedRealtime < 0) {
            elapsedRealtime = 0;
        }
        if (elapsedRealtime == 0) {
            return j;
        }
        long j3 = j + ((long) (elapsedRealtime * d));
        if (j2 > 0 && j3 > j2) {
            return j2;
        }
        if (j3 >= 0) {
            return j3;
        }
        return 0L;
    }

    public final void d() {
        this.e = 0L;
        this.f = null;
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            ((qpd) it.next()).f(2002);
        }
    }

    public final void e(String str, JSONObject jSONObject) {
        if (jSONObject.has("sequenceNumber")) {
            this.i = jSONObject.optInt("sequenceNumber", -1);
        } else {
            cl6 cl6Var = this.a;
            Log.w(cl6Var.a, cl6Var.d(str.concat(" message is missing a sequence number."), new Object[0]));
        }
    }

    public final void f() {
        s89 s89Var = this.h;
        if (s89Var != null) {
            vi9 vi9Var = (vi9) s89Var.b;
            Iterator it = vi9Var.h.iterator();
            if (it.hasNext()) {
                throw e37.l(it);
            }
            Iterator it2 = vi9Var.i.iterator();
            while (it2.hasNext()) {
                ((ui9) it2.next()).c();
            }
        }
    }

    public final void g() {
        s89 s89Var = this.h;
        if (s89Var != null) {
            vi9 vi9Var = (vi9) s89Var.b;
            Iterator it = vi9Var.h.iterator();
            if (it.hasNext()) {
                throw e37.l(it);
            }
            Iterator it2 = vi9Var.i.iterator();
            while (it2.hasNext()) {
                ((ui9) it2.next()).d();
            }
        }
    }

    public final void h() {
        s89 s89Var = this.h;
        if (s89Var != null) {
            vi9 vi9Var = (vi9) s89Var.b;
            Iterator it = vi9Var.h.iterator();
            if (it.hasNext()) {
                throw e37.l(it);
            }
            Iterator it2 = vi9Var.i.iterator();
            while (it2.hasNext()) {
                ((ui9) it2.next()).e();
            }
        }
    }

    public final void i() {
        s89 s89Var = this.h;
        if (s89Var != null) {
            vi9 vi9Var = (vi9) s89Var.b;
            Iterator it = vi9Var.j.values().iterator();
            if (!it.hasNext()) {
                Iterator it2 = vi9Var.h.iterator();
                if (it2.hasNext()) {
                    throw e37.l(it2);
                }
                Iterator it3 = vi9Var.i.iterator();
                while (it3.hasNext()) {
                    ((ui9) it3.next()).g();
                }
                return;
            }
            if (it.next() != null) {
                pfc.e();
            } else {
                if (vi9Var.h()) {
                    throw null;
                }
                if (!vi9Var.h()) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void k(qpd qpdVar) {
        this.d.add(qpdVar);
    }

    public final long l() {
        cn9 cn9Var = this.c;
        if (cn9Var != null) {
            return ((AtomicLong) cn9Var.c).getAndIncrement();
        }
        cl6 cl6Var = this.a;
        Log.e(cl6Var.a, cl6Var.d("Attempt to generate requestId without a sink", new Object[0]));
        return 0L;
    }

    public final void m() {
        synchronized (this.d) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((qpd) it.next()).f(2002);
            }
        }
        d();
    }

    public final void n(long j, String str) {
        cn9 cn9Var = this.c;
        if (cn9Var == null) {
            cl6 cl6Var = this.a;
            Log.e(cl6Var.a, cl6Var.d("Attempt to send text message without a sink", new Object[0]));
            return;
        }
        uud uudVar = (uud) cn9Var.b;
        if (uudVar == null) {
            trb.b("Device is not connected");
            return;
        }
        String str2 = this.b;
        ef1.b(str2);
        if (TextUtils.isEmpty(str)) {
            hi6.j("The message payload cannot be null or empty");
            return;
        }
        if (str.length() > 524288) {
            cl6 cl6Var2 = uud.H;
            Log.w(cl6Var2.a, cl6Var2.d("Message send failed. Message exceeds maximum size", new Object[0]));
            hi6.j("Message exceeds maximum size524288");
        } else {
            aub b = bub.b();
            b.a = new bsd(uudVar, str2, str, (byte) 1);
            b.d = (char) 8405;
            uudVar.e(1, b.a()).addOnFailureListener(new jj2(cn9Var, j, (byte) 10));
        }
    }

    public final long o() {
        oz6 oz6Var;
        o67 o67Var = this.f;
        MediaInfo mediaInfo = o67Var == null ? null : o67Var.a;
        if (mediaInfo != null && o67Var != null) {
            Long l = this.g;
            if (l != null) {
                if (l.equals(4294967296000L)) {
                    o67 o67Var2 = this.f;
                    if (o67Var2.L != null) {
                        long longValue = l.longValue();
                        o67 o67Var3 = this.f;
                        if (o67Var3 != null && (oz6Var = o67Var3.L) != null) {
                            long j = oz6Var.b;
                            r3 = !oz6Var.d ? b(1.0d, j, -1L) : j;
                        }
                        return Math.min(longValue, r3);
                    }
                    MediaInfo mediaInfo2 = o67Var2 == null ? null : o67Var2.a;
                    if ((mediaInfo2 != null ? mediaInfo2.e : 0L) >= 0) {
                        long longValue2 = l.longValue();
                        o67 o67Var4 = this.f;
                        MediaInfo mediaInfo3 = o67Var4 != null ? o67Var4.a : null;
                        return Math.min(longValue2, mediaInfo3 != null ? mediaInfo3.e : 0L);
                    }
                }
                return l.longValue();
            }
            if (this.e != 0) {
                double d = o67Var.d;
                long j2 = o67Var.h;
                return (d == 0.0d || o67Var.e != 2) ? j2 : b(d, j2, mediaInfo.e);
            }
        }
        return 0L;
    }

    public final long p() {
        o67 o67Var = this.f;
        if (o67Var != null) {
            return o67Var.b;
        }
        throw new hod();
    }
}
