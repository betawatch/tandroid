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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class kjf {
    public static final String v;
    public final jr6 a;
    public final String b;
    public ymf c;
    public final List d;
    public long e;
    public xc7 f;
    public Long g;
    public h8a h;
    public int i;
    public final gkf j;
    public final gkf k;
    public final gkf l;
    public final gkf m;
    public final gkf n;
    public final gkf o;
    public final gkf p;
    public final gkf q;
    public final gkf r;
    public final gkf s;
    public final gkf t;
    public final gkf u;

    static {
        Pattern pattern = og1.a;
        v = "urn:x-cast:com.google.cast.media";
    }

    public kjf() {
        String str = v;
        og1.b(str);
        this.b = str;
        this.a = new jr6("MediaControlChannel", null);
        this.d = DesugarCollections.synchronizedList(new ArrayList());
        this.i = -1;
        gkf gkfVar = new gkf(86400000L, "load");
        this.j = gkfVar;
        gkf gkfVar2 = new gkf(86400000L, "pause");
        this.k = gkfVar2;
        gkf gkfVar3 = new gkf(86400000L, "play");
        this.l = gkfVar3;
        gkf gkfVar4 = new gkf(86400000L, "stop");
        gkf gkfVar5 = new gkf(10000L, "seek");
        this.m = gkfVar5;
        gkf gkfVar6 = new gkf(86400000L, "volume");
        this.n = gkfVar6;
        gkf gkfVar7 = new gkf(86400000L, "mute");
        this.o = gkfVar7;
        gkf gkfVar8 = new gkf(86400000L, "status");
        this.p = gkfVar8;
        gkf gkfVar9 = new gkf(86400000L, "activeTracks");
        gkf gkfVar10 = new gkf(86400000L, "trackStyle");
        gkf gkfVar11 = new gkf(86400000L, "queueInsert");
        gkf gkfVar12 = new gkf(86400000L, "queueUpdate");
        this.q = gkfVar12;
        gkf gkfVar13 = new gkf(86400000L, "queueRemove");
        gkf gkfVar14 = new gkf(86400000L, "queueReorder");
        gkf gkfVar15 = new gkf(86400000L, "queueFetchItemIds");
        this.r = gkfVar15;
        gkf gkfVar16 = new gkf(86400000L, "queueFetchItemRange");
        this.t = gkfVar16;
        this.s = new gkf(86400000L, "queueFetchItems");
        gkf gkfVar17 = new gkf(86400000L, "setPlaybackRate");
        this.u = gkfVar17;
        gkf gkfVar18 = new gkf(86400000L, "skipAd");
        k(gkfVar);
        k(gkfVar2);
        k(gkfVar3);
        k(gkfVar4);
        k(gkfVar5);
        k(gkfVar6);
        k(gkfVar7);
        k(gkfVar8);
        k(gkfVar9);
        k(gkfVar10);
        k(gkfVar11);
        k(gkfVar12);
        k(gkfVar13);
        k(gkfVar14);
        k(gkfVar15);
        k(gkfVar16);
        k(gkfVar16);
        k(gkfVar17);
        k(gkfVar18);
        d();
    }

    public static d7f c(JSONObject jSONObject) {
        MediaError.b(jSONObject);
        d7f d7fVar = new d7f();
        Pattern pattern = og1.a;
        if (jSONObject.has("customData")) {
            jSONObject.optJSONObject("customData");
        }
        return d7fVar;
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

    public final void a(rjf rjfVar, int i, Integer num) {
        JSONObject jSONObject = new JSONObject();
        long l = l();
        try {
            jSONObject.put("requestId", l);
            jSONObject.put(TeXSymbolParser.TYPE_ATTR, "QUEUE_UPDATE");
            jSONObject.put("mediaSessionId", p());
            if (i != 0) {
                jSONObject.put("jump", i);
            }
            String b = rzg.b(num);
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
        this.q.a(l, new y4b(this, rjfVar, false, (byte) 15));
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
            ((gkf) it.next()).f(2002);
        }
    }

    public final void e(String str, JSONObject jSONObject) {
        if (jSONObject.has("sequenceNumber")) {
            this.i = jSONObject.optInt("sequenceNumber", -1);
        } else {
            jr6 jr6Var = this.a;
            Log.w(jr6Var.a, jr6Var.d(str.concat(" message is missing a sequence number."), new Object[0]));
        }
    }

    public final void f() {
        h8a h8aVar = this.h;
        if (h8aVar != null) {
            gq9 gq9Var = (gq9) h8aVar.b;
            Iterator it = gq9Var.h.iterator();
            if (it.hasNext()) {
                throw cz6.k(it);
            }
            Iterator it2 = gq9Var.i.iterator();
            while (it2.hasNext()) {
                ((fq9) it2.next()).c();
            }
        }
    }

    public final void g() {
        h8a h8aVar = this.h;
        if (h8aVar != null) {
            gq9 gq9Var = (gq9) h8aVar.b;
            Iterator it = gq9Var.h.iterator();
            if (it.hasNext()) {
                throw cz6.k(it);
            }
            Iterator it2 = gq9Var.i.iterator();
            while (it2.hasNext()) {
                ((fq9) it2.next()).d();
            }
        }
    }

    public final void h() {
        h8a h8aVar = this.h;
        if (h8aVar != null) {
            gq9 gq9Var = (gq9) h8aVar.b;
            Iterator it = gq9Var.h.iterator();
            if (it.hasNext()) {
                throw cz6.k(it);
            }
            Iterator it2 = gq9Var.i.iterator();
            while (it2.hasNext()) {
                ((fq9) it2.next()).e();
            }
        }
    }

    public final void i() {
        h8a h8aVar = this.h;
        if (h8aVar != null) {
            gq9 gq9Var = (gq9) h8aVar.b;
            Iterator it = gq9Var.j.values().iterator();
            if (!it.hasNext()) {
                Iterator it2 = gq9Var.h.iterator();
                if (it2.hasNext()) {
                    throw cz6.k(it2);
                }
                Iterator it3 = gq9Var.i.iterator();
                while (it3.hasNext()) {
                    ((fq9) it3.next()).g();
                }
                return;
            }
            if (it.next() != null) {
                mvd.f();
            } else {
                if (gq9Var.h()) {
                    throw null;
                }
                if (!gq9Var.h()) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void k(gkf gkfVar) {
        this.d.add(gkfVar);
    }

    public final long l() {
        ymf ymfVar = this.c;
        if (ymfVar != null) {
            return ((AtomicLong) ymfVar.c).getAndIncrement();
        }
        jr6 jr6Var = this.a;
        Log.e(jr6Var.a, jr6Var.d("Attempt to generate requestId without a sink", new Object[0]));
        return 0L;
    }

    public final void m() {
        synchronized (this.d) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((gkf) it.next()).f(2002);
            }
        }
        d();
    }

    public final void n(long j, String str) {
        ymf ymfVar = this.c;
        if (ymfVar == null) {
            jr6 jr6Var = this.a;
            Log.e(jr6Var.a, jr6Var.d("Attempt to send text message without a sink", new Object[0]));
            return;
        }
        jpf jpfVar = (jpf) ymfVar.b;
        if (jpfVar == null) {
            ujd.b("Device is not connected");
            return;
        }
        String str2 = this.b;
        og1.b(str2);
        if (TextUtils.isEmpty(str)) {
            no6.j("The message payload cannot be null or empty");
            return;
        }
        if (str.length() > 524288) {
            jr6 jr6Var2 = jpf.H;
            Log.w(jr6Var2.a, jr6Var2.d("Message send failed. Message exceeds maximum size", new Object[0]));
            no6.j("Message exceeds maximum size524288");
        } else {
            bmd b = cmd.b();
            b.a = new qmf(jpfVar, str2, str, (byte) 1);
            b.d = (char) 8405;
            jpfVar.e(1, b.a()).addOnFailureListener(new fl2(ymfVar, j, (byte) 12));
        }
    }

    public final long o() {
        a67 a67Var;
        xc7 xc7Var = this.f;
        MediaInfo mediaInfo = xc7Var == null ? null : xc7Var.a;
        if (mediaInfo != null && xc7Var != null) {
            Long l = this.g;
            if (l != null) {
                if (l.equals(4294967296000L)) {
                    xc7 xc7Var2 = this.f;
                    if (xc7Var2.O != null) {
                        long longValue = l.longValue();
                        xc7 xc7Var3 = this.f;
                        if (xc7Var3 != null && (a67Var = xc7Var3.O) != null) {
                            long j = a67Var.b;
                            r3 = !a67Var.d ? b(1.0d, j, -1L) : j;
                        }
                        return Math.min(longValue, r3);
                    }
                    MediaInfo mediaInfo2 = xc7Var2 == null ? null : xc7Var2.a;
                    if ((mediaInfo2 != null ? mediaInfo2.e : 0L) >= 0) {
                        long longValue2 = l.longValue();
                        xc7 xc7Var4 = this.f;
                        MediaInfo mediaInfo3 = xc7Var4 != null ? xc7Var4.a : null;
                        return Math.min(longValue2, mediaInfo3 != null ? mediaInfo3.e : 0L);
                    }
                }
                return l.longValue();
            }
            if (this.e != 0) {
                double d = xc7Var.d;
                long j2 = xc7Var.h;
                return (d == 0.0d || xc7Var.e != 2) ? j2 : b(d, j2, mediaInfo.e);
            }
        }
        return 0L;
    }

    public final long p() {
        xc7 xc7Var = this.f;
        if (xc7Var != null) {
            return xc7Var.b;
        }
        throw new zif();
    }
}
