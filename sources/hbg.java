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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class hbg {
    public static final String v;
    public final el6 a;
    public final String b;
    public y7g c;
    public final List d;
    public long e;
    public o67 f;
    public Long g;
    public vrf h;
    public int i;
    public final dcg j;
    public final dcg k;
    public final dcg l;
    public final dcg m;
    public final dcg n;
    public final dcg o;
    public final dcg p;
    public final dcg q;
    public final dcg r;
    public final dcg s;
    public final dcg t;
    public final dcg u;

    static {
        Pattern pattern = gf1.a;
        v = "urn:x-cast:com.google.cast.media";
    }

    public hbg() {
        String str = v;
        gf1.b(str);
        this.b = str;
        this.a = new el6("MediaControlChannel", null);
        this.d = DesugarCollections.synchronizedList(new ArrayList());
        this.i = -1;
        dcg dcgVar = new dcg(86400000L, "load");
        this.j = dcgVar;
        dcg dcgVar2 = new dcg(86400000L, "pause");
        this.k = dcgVar2;
        dcg dcgVar3 = new dcg(86400000L, "play");
        this.l = dcgVar3;
        dcg dcgVar4 = new dcg(86400000L, "stop");
        dcg dcgVar5 = new dcg(10000L, "seek");
        this.m = dcgVar5;
        dcg dcgVar6 = new dcg(86400000L, "volume");
        this.n = dcgVar6;
        dcg dcgVar7 = new dcg(86400000L, "mute");
        this.o = dcgVar7;
        dcg dcgVar8 = new dcg(86400000L, "status");
        this.p = dcgVar8;
        dcg dcgVar9 = new dcg(86400000L, "activeTracks");
        dcg dcgVar10 = new dcg(86400000L, "trackStyle");
        dcg dcgVar11 = new dcg(86400000L, "queueInsert");
        dcg dcgVar12 = new dcg(86400000L, "queueUpdate");
        this.q = dcgVar12;
        dcg dcgVar13 = new dcg(86400000L, "queueRemove");
        dcg dcgVar14 = new dcg(86400000L, "queueReorder");
        dcg dcgVar15 = new dcg(86400000L, "queueFetchItemIds");
        this.r = dcgVar15;
        dcg dcgVar16 = new dcg(86400000L, "queueFetchItemRange");
        this.t = dcgVar16;
        this.s = new dcg(86400000L, "queueFetchItems");
        dcg dcgVar17 = new dcg(86400000L, "setPlaybackRate");
        this.u = dcgVar17;
        dcg dcgVar18 = new dcg(86400000L, "skipAd");
        k(dcgVar);
        k(dcgVar2);
        k(dcgVar3);
        k(dcgVar4);
        k(dcgVar5);
        k(dcgVar6);
        k(dcgVar7);
        k(dcgVar8);
        k(dcgVar9);
        k(dcgVar10);
        k(dcgVar11);
        k(dcgVar12);
        k(dcgVar13);
        k(dcgVar14);
        k(dcgVar15);
        k(dcgVar16);
        k(dcgVar16);
        k(dcgVar17);
        k(dcgVar18);
        d();
    }

    public static czf c(JSONObject jSONObject) {
        MediaError.b(jSONObject);
        czf czfVar = new czf();
        Pattern pattern = gf1.a;
        if (jSONObject.has("customData")) {
            jSONObject.optJSONObject("customData");
        }
        return czfVar;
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

    public final void a(obg obgVar, int i, Integer num) {
        JSONObject jSONObject = new JSONObject();
        long l = l();
        try {
            jSONObject.put("requestId", l);
            jSONObject.put(TeXSymbolParser.TYPE_ATTR, "QUEUE_UPDATE");
            jSONObject.put("mediaSessionId", p());
            if (i != 0) {
                jSONObject.put("jump", i);
            }
            String b = yrh.b(num);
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
        this.q.a(l, new ck9(this, obgVar, (byte) 21));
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
            ((dcg) it.next()).f(2002);
        }
    }

    public final void e(String str, JSONObject jSONObject) {
        if (jSONObject.has("sequenceNumber")) {
            this.i = jSONObject.optInt("sequenceNumber", -1);
        } else {
            el6 el6Var = this.a;
            Log.w(el6Var.a, el6Var.d(str.concat(" message is missing a sequence number."), new Object[0]));
        }
    }

    public final void f() {
        vrf vrfVar = this.h;
        if (vrfVar != null) {
            ai9 ai9Var = (ai9) vrfVar.b;
            Iterator it = ai9Var.h.iterator();
            if (it.hasNext()) {
                throw ss6.l(it);
            }
            Iterator it2 = ai9Var.i.iterator();
            while (it2.hasNext()) {
                ((zh9) it2.next()).c();
            }
        }
    }

    public final void g() {
        vrf vrfVar = this.h;
        if (vrfVar != null) {
            ai9 ai9Var = (ai9) vrfVar.b;
            Iterator it = ai9Var.h.iterator();
            if (it.hasNext()) {
                throw ss6.l(it);
            }
            Iterator it2 = ai9Var.i.iterator();
            while (it2.hasNext()) {
                ((zh9) it2.next()).d();
            }
        }
    }

    public final void h() {
        vrf vrfVar = this.h;
        if (vrfVar != null) {
            ai9 ai9Var = (ai9) vrfVar.b;
            Iterator it = ai9Var.h.iterator();
            if (it.hasNext()) {
                throw ss6.l(it);
            }
            Iterator it2 = ai9Var.i.iterator();
            while (it2.hasNext()) {
                ((zh9) it2.next()).e();
            }
        }
    }

    public final void i() {
        vrf vrfVar = this.h;
        if (vrfVar != null) {
            ai9 ai9Var = (ai9) vrfVar.b;
            Iterator it = ai9Var.j.values().iterator();
            if (!it.hasNext()) {
                Iterator it2 = ai9Var.h.iterator();
                if (it2.hasNext()) {
                    throw ss6.l(it2);
                }
                Iterator it3 = ai9Var.i.iterator();
                while (it3.hasNext()) {
                    ((zh9) it3.next()).g();
                }
                return;
            }
            if (it.next() != null) {
                wte.g();
            } else {
                if (ai9Var.h()) {
                    throw null;
                }
                if (!ai9Var.h()) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void k(dcg dcgVar) {
        this.d.add(dcgVar);
    }

    public final long l() {
        y7g y7gVar = this.c;
        if (y7gVar != null) {
            return ((AtomicLong) y7gVar.c).getAndIncrement();
        }
        el6 el6Var = this.a;
        Log.e(el6Var.a, el6Var.d("Attempt to generate requestId without a sink", new Object[0]));
        return 0L;
    }

    public final void m() {
        synchronized (this.d) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((dcg) it.next()).f(2002);
            }
        }
        d();
    }

    public final void n(long j, String str) {
        y7g y7gVar = this.c;
        if (y7gVar == null) {
            el6 el6Var = this.a;
            Log.e(el6Var.a, el6Var.d("Attempt to send text message without a sink", new Object[0]));
            return;
        }
        ghg ghgVar = (ghg) y7gVar.b;
        if (ghgVar == null) {
            vce.b("Device is not connected");
            return;
        }
        String str2 = this.b;
        gf1.b(str2);
        if (TextUtils.isEmpty(str)) {
            ji6.l("The message payload cannot be null or empty");
            return;
        }
        if (str.length() > 524288) {
            el6 el6Var2 = ghg.H;
            Log.w(el6Var2.a, el6Var2.d("Message send failed. Message exceeds maximum size", new Object[0]));
            ji6.l("Message exceeds maximum size524288");
        } else {
            xee b = yee.b();
            b.a = new neg(ghgVar, str2, str, (byte) 1);
            b.d = (char) 8405;
            ghgVar.e(1, b.a()).addOnFailureListener(new ti2(y7gVar, j, (byte) 12));
        }
    }

    public final long o() {
        qz6 qz6Var;
        o67 o67Var = this.f;
        MediaInfo mediaInfo = o67Var == null ? null : o67Var.a;
        if (mediaInfo != null && o67Var != null) {
            Long l = this.g;
            if (l != null) {
                if (l.equals(4294967296000L)) {
                    o67 o67Var2 = this.f;
                    if (o67Var2.O != null) {
                        long longValue = l.longValue();
                        o67 o67Var3 = this.f;
                        if (o67Var3 != null && (qz6Var = o67Var3.O) != null) {
                            long j = qz6Var.b;
                            r3 = !qz6Var.d ? b(1.0d, j, -1L) : j;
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
        throw new vag();
    }
}
