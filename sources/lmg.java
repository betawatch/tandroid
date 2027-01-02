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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class lmg {
    public static final String v;
    public final dg6 a;
    public final String b;
    public mlf c;
    public final List d;
    public long e;
    public q17 f;
    public Long g;
    public pqf h;
    public int i;
    public final hng j;
    public final hng k;
    public final hng l;
    public final hng m;
    public final hng n;
    public final hng o;
    public final hng p;
    public final hng q;
    public final hng r;
    public final hng s;
    public final hng t;
    public final hng u;

    static {
        Pattern pattern = me1.a;
        v = "urn:x-cast:com.google.cast.media";
    }

    public lmg() {
        String str = v;
        me1.b(str);
        this.b = str;
        this.a = new dg6("MediaControlChannel", null);
        this.d = DesugarCollections.synchronizedList(new ArrayList());
        this.i = -1;
        hng hngVar = new hng(86400000L, "load");
        this.j = hngVar;
        hng hngVar2 = new hng(86400000L, "pause");
        this.k = hngVar2;
        hng hngVar3 = new hng(86400000L, "play");
        this.l = hngVar3;
        hng hngVar4 = new hng(86400000L, "stop");
        hng hngVar5 = new hng(10000L, "seek");
        this.m = hngVar5;
        hng hngVar6 = new hng(86400000L, "volume");
        this.n = hngVar6;
        hng hngVar7 = new hng(86400000L, "mute");
        this.o = hngVar7;
        hng hngVar8 = new hng(86400000L, "status");
        this.p = hngVar8;
        hng hngVar9 = new hng(86400000L, "activeTracks");
        hng hngVar10 = new hng(86400000L, "trackStyle");
        hng hngVar11 = new hng(86400000L, "queueInsert");
        hng hngVar12 = new hng(86400000L, "queueUpdate");
        this.q = hngVar12;
        hng hngVar13 = new hng(86400000L, "queueRemove");
        hng hngVar14 = new hng(86400000L, "queueReorder");
        hng hngVar15 = new hng(86400000L, "queueFetchItemIds");
        this.r = hngVar15;
        hng hngVar16 = new hng(86400000L, "queueFetchItemRange");
        this.t = hngVar16;
        this.s = new hng(86400000L, "queueFetchItems");
        hng hngVar17 = new hng(86400000L, "setPlaybackRate");
        this.u = hngVar17;
        hng hngVar18 = new hng(86400000L, "skipAd");
        k(hngVar);
        k(hngVar2);
        k(hngVar3);
        k(hngVar4);
        k(hngVar5);
        k(hngVar6);
        k(hngVar7);
        k(hngVar8);
        k(hngVar9);
        k(hngVar10);
        k(hngVar11);
        k(hngVar12);
        k(hngVar13);
        k(hngVar14);
        k(hngVar15);
        k(hngVar16);
        k(hngVar16);
        k(hngVar17);
        k(hngVar18);
        d();
    }

    public static rhf c(JSONObject jSONObject) {
        MediaError.b(jSONObject);
        rhf rhfVar = new rhf();
        Pattern pattern = me1.a;
        if (jSONObject.has("customData")) {
            jSONObject.optJSONObject("customData");
        }
        return rhfVar;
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

    public final void a(smg smgVar, int i, Integer num) {
        JSONObject jSONObject = new JSONObject();
        long l = l();
        try {
            jSONObject.put("requestId", l);
            jSONObject.put(TeXSymbolParser.TYPE_ATTR, "QUEUE_UPDATE");
            jSONObject.put("mediaSessionId", p());
            if (i != 0) {
                jSONObject.put("jump", i);
            }
            String b = u3i.b(num);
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
        this.q.a(l, new slg(this, smgVar));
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
            ((hng) it.next()).f(2002);
        }
    }

    public final void e(String str, JSONObject jSONObject) {
        if (jSONObject.has("sequenceNumber")) {
            this.i = jSONObject.optInt("sequenceNumber", -1);
        } else {
            dg6 dg6Var = this.a;
            Log.w(dg6Var.a, dg6Var.d(str.concat(" message is missing a sequence number."), new Object[0]));
        }
    }

    public final void f() {
        pqf pqfVar = this.h;
        if (pqfVar != null) {
            pa9 pa9Var = (pa9) pqfVar.b;
            Iterator it = pa9Var.h.iterator();
            if (it.hasNext()) {
                throw tm6.m(it);
            }
            Iterator it2 = pa9Var.i.iterator();
            while (it2.hasNext()) {
                ((oa9) it2.next()).c();
            }
        }
    }

    public final void g() {
        pqf pqfVar = this.h;
        if (pqfVar != null) {
            pa9 pa9Var = (pa9) pqfVar.b;
            Iterator it = pa9Var.h.iterator();
            if (it.hasNext()) {
                throw tm6.m(it);
            }
            Iterator it2 = pa9Var.i.iterator();
            while (it2.hasNext()) {
                ((oa9) it2.next()).d();
            }
        }
    }

    public final void h() {
        pqf pqfVar = this.h;
        if (pqfVar != null) {
            pa9 pa9Var = (pa9) pqfVar.b;
            Iterator it = pa9Var.h.iterator();
            if (it.hasNext()) {
                throw tm6.m(it);
            }
            Iterator it2 = pa9Var.i.iterator();
            while (it2.hasNext()) {
                ((oa9) it2.next()).e();
            }
        }
    }

    public final void i() {
        pqf pqfVar = this.h;
        if (pqfVar != null) {
            pa9 pa9Var = (pa9) pqfVar.b;
            Iterator it = pa9Var.j.values().iterator();
            if (!it.hasNext()) {
                Iterator it2 = pa9Var.h.iterator();
                if (it2.hasNext()) {
                    throw tm6.m(it2);
                }
                Iterator it3 = pa9Var.i.iterator();
                while (it3.hasNext()) {
                    ((oa9) it3.next()).g();
                }
                return;
            }
            if (it.next() != null) {
                o7f.e();
            } else {
                if (pa9Var.h()) {
                    throw null;
                }
                if (!pa9Var.h()) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void k(hng hngVar) {
        this.d.add(hngVar);
    }

    public final long l() {
        mlf mlfVar = this.c;
        if (mlfVar != null) {
            return ((AtomicLong) mlfVar.c).getAndIncrement();
        }
        dg6 dg6Var = this.a;
        Log.e(dg6Var.a, dg6Var.d("Attempt to generate requestId without a sink", new Object[0]));
        return 0L;
    }

    public final void m() {
        synchronized (this.d) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((hng) it.next()).f(2002);
            }
        }
        d();
    }

    public final void n(long j, String str) {
        mlf mlfVar = this.c;
        if (mlfVar == null) {
            dg6 dg6Var = this.a;
            Log.e(dg6Var.a, dg6Var.d("Attempt to send text message without a sink", new Object[0]));
            return;
        }
        isg isgVar = (isg) mlfVar.b;
        if (isgVar == null) {
            fce.b("Device is not connected");
            return;
        }
        String str2 = this.b;
        me1.b(str2);
        if (TextUtils.isEmpty(str)) {
            ld6.l("The message payload cannot be null or empty");
            return;
        }
        if (str.length() > 524288) {
            dg6 dg6Var2 = isg.H;
            Log.w(dg6Var2.a, dg6Var2.d("Message send failed. Message exceeds maximum size", new Object[0]));
            ld6.l("Message exceeds maximum size524288");
        } else {
            bre b = cre.b();
            b.a = new rpg(isgVar, str2, str, (byte) 1);
            b.d = (char) 8405;
            isgVar.e(1, b.a()).addOnFailureListener(new mg2(mlfVar, j, (byte) 12));
        }
    }

    public final long o() {
        su6 su6Var;
        q17 q17Var = this.f;
        MediaInfo mediaInfo = q17Var == null ? null : q17Var.a;
        if (mediaInfo != null && q17Var != null) {
            Long l = this.g;
            if (l != null) {
                if (l.equals(4294967296000L)) {
                    q17 q17Var2 = this.f;
                    if (q17Var2.O != null) {
                        long longValue = l.longValue();
                        q17 q17Var3 = this.f;
                        if (q17Var3 != null && (su6Var = q17Var3.O) != null) {
                            long j = su6Var.b;
                            r3 = !su6Var.d ? b(1.0d, j, -1L) : j;
                        }
                        return Math.min(longValue, r3);
                    }
                    MediaInfo mediaInfo2 = q17Var2 == null ? null : q17Var2.a;
                    if ((mediaInfo2 != null ? mediaInfo2.e : 0L) >= 0) {
                        long longValue2 = l.longValue();
                        q17 q17Var4 = this.f;
                        MediaInfo mediaInfo3 = q17Var4 != null ? q17Var4.a : null;
                        return Math.min(longValue2, mediaInfo3 != null ? mediaInfo3.e : 0L);
                    }
                }
                return l.longValue();
            }
            if (this.e != 0) {
                double d = q17Var.d;
                long j2 = q17Var.h;
                return (d == 0.0d || q17Var.e != 2) ? j2 : b(d, j2, mediaInfo.e);
            }
        }
        return 0L;
    }

    public final long p() {
        q17 q17Var = this.f;
        if (q17Var != null) {
            return q17Var.b;
        }
        throw new amg();
    }
}
