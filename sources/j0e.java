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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class j0e {
    public static final String v;
    public final pr6 a;
    public final String b;
    public x3e c;
    public final List d;
    public long e;
    public ed7 f;
    public Long g;
    public mkd h;
    public int i;
    public final f1e j;
    public final f1e k;
    public final f1e l;
    public final f1e m;
    public final f1e n;
    public final f1e o;
    public final f1e p;
    public final f1e q;
    public final f1e r;
    public final f1e s;
    public final f1e t;
    public final f1e u;

    static {
        Pattern pattern = tg1.a;
        v = "urn:x-cast:com.google.cast.media";
    }

    public j0e() {
        String str = v;
        tg1.b(str);
        this.b = str;
        this.a = new pr6("MediaControlChannel", null);
        this.d = DesugarCollections.synchronizedList(new ArrayList());
        this.i = -1;
        f1e f1eVar = new f1e(86400000L, "load");
        this.j = f1eVar;
        f1e f1eVar2 = new f1e(86400000L, "pause");
        this.k = f1eVar2;
        f1e f1eVar3 = new f1e(86400000L, "play");
        this.l = f1eVar3;
        f1e f1eVar4 = new f1e(86400000L, "stop");
        f1e f1eVar5 = new f1e(10000L, "seek");
        this.m = f1eVar5;
        f1e f1eVar6 = new f1e(86400000L, "volume");
        this.n = f1eVar6;
        f1e f1eVar7 = new f1e(86400000L, "mute");
        this.o = f1eVar7;
        f1e f1eVar8 = new f1e(86400000L, "status");
        this.p = f1eVar8;
        f1e f1eVar9 = new f1e(86400000L, "activeTracks");
        f1e f1eVar10 = new f1e(86400000L, "trackStyle");
        f1e f1eVar11 = new f1e(86400000L, "queueInsert");
        f1e f1eVar12 = new f1e(86400000L, "queueUpdate");
        this.q = f1eVar12;
        f1e f1eVar13 = new f1e(86400000L, "queueRemove");
        f1e f1eVar14 = new f1e(86400000L, "queueReorder");
        f1e f1eVar15 = new f1e(86400000L, "queueFetchItemIds");
        this.r = f1eVar15;
        f1e f1eVar16 = new f1e(86400000L, "queueFetchItemRange");
        this.t = f1eVar16;
        this.s = new f1e(86400000L, "queueFetchItems");
        f1e f1eVar17 = new f1e(86400000L, "setPlaybackRate");
        this.u = f1eVar17;
        f1e f1eVar18 = new f1e(86400000L, "skipAd");
        k(f1eVar);
        k(f1eVar2);
        k(f1eVar3);
        k(f1eVar4);
        k(f1eVar5);
        k(f1eVar6);
        k(f1eVar7);
        k(f1eVar8);
        k(f1eVar9);
        k(f1eVar10);
        k(f1eVar11);
        k(f1eVar12);
        k(f1eVar13);
        k(f1eVar14);
        k(f1eVar15);
        k(f1eVar16);
        k(f1eVar16);
        k(f1eVar17);
        k(f1eVar18);
        d();
    }

    public static dod c(JSONObject jSONObject) {
        MediaError.b(jSONObject);
        dod dodVar = new dod();
        Pattern pattern = tg1.a;
        if (jSONObject.has("customData")) {
            jSONObject.optJSONObject("customData");
        }
        return dodVar;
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

    public final void a(q0e q0eVar, int i, Integer num) {
        JSONObject jSONObject = new JSONObject();
        long l = l();
        try {
            jSONObject.put("requestId", l);
            jSONObject.put(TeXSymbolParser.TYPE_ATTR, "QUEUE_UPDATE");
            jSONObject.put("mediaSessionId", p());
            if (i != 0) {
                jSONObject.put("jump", i);
            }
            String b = qgf.b(num);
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
        this.q.a(l, new f5b(this, q0eVar, false, (byte) 15));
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
            ((f1e) it.next()).f(2002);
        }
    }

    public final void e(String str, JSONObject jSONObject) {
        if (jSONObject.has("sequenceNumber")) {
            this.i = jSONObject.optInt("sequenceNumber", -1);
        } else {
            pr6 pr6Var = this.a;
            Log.w(pr6Var.a, pr6Var.d(str.concat(" message is missing a sequence number."), new Object[0]));
        }
    }

    public final void f() {
        mkd mkdVar = this.h;
        if (mkdVar != null) {
            lq9 lq9Var = (lq9) mkdVar.b;
            Iterator it = lq9Var.h.iterator();
            if (it.hasNext()) {
                throw jz6.k(it);
            }
            Iterator it2 = lq9Var.i.iterator();
            while (it2.hasNext()) {
                ((kq9) it2.next()).c();
            }
        }
    }

    public final void g() {
        mkd mkdVar = this.h;
        if (mkdVar != null) {
            lq9 lq9Var = (lq9) mkdVar.b;
            Iterator it = lq9Var.h.iterator();
            if (it.hasNext()) {
                throw jz6.k(it);
            }
            Iterator it2 = lq9Var.i.iterator();
            while (it2.hasNext()) {
                ((kq9) it2.next()).d();
            }
        }
    }

    public final void h() {
        mkd mkdVar = this.h;
        if (mkdVar != null) {
            lq9 lq9Var = (lq9) mkdVar.b;
            Iterator it = lq9Var.h.iterator();
            if (it.hasNext()) {
                throw jz6.k(it);
            }
            Iterator it2 = lq9Var.i.iterator();
            while (it2.hasNext()) {
                ((kq9) it2.next()).e();
            }
        }
    }

    public final void i() {
        mkd mkdVar = this.h;
        if (mkdVar != null) {
            lq9 lq9Var = (lq9) mkdVar.b;
            Iterator it = lq9Var.j.values().iterator();
            if (!it.hasNext()) {
                Iterator it2 = lq9Var.h.iterator();
                if (it2.hasNext()) {
                    throw jz6.k(it2);
                }
                Iterator it3 = lq9Var.i.iterator();
                while (it3.hasNext()) {
                    ((kq9) it3.next()).g();
                }
                return;
            }
            if (it.next() != null) {
                qac.n();
            } else {
                if (lq9Var.h()) {
                    throw null;
                }
                if (!lq9Var.h()) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void k(f1e f1eVar) {
        this.d.add(f1eVar);
    }

    public final long l() {
        x3e x3eVar = this.c;
        if (x3eVar != null) {
            return ((AtomicLong) x3eVar.c).getAndIncrement();
        }
        pr6 pr6Var = this.a;
        Log.e(pr6Var.a, pr6Var.d("Attempt to generate requestId without a sink", new Object[0]));
        return 0L;
    }

    public final void m() {
        synchronized (this.d) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((f1e) it.next()).f(2002);
            }
        }
        d();
    }

    public final void n(long j, String str) {
        x3e x3eVar = this.c;
        if (x3eVar == null) {
            pr6 pr6Var = this.a;
            Log.e(pr6Var.a, pr6Var.d("Attempt to send text message without a sink", new Object[0]));
            return;
        }
        i6e i6eVar = (i6e) x3eVar.b;
        if (i6eVar == null) {
            qac.g("Device is not connected");
            return;
        }
        String str2 = this.b;
        tg1.b(str2);
        if (TextUtils.isEmpty(str)) {
            to6.k("The message payload cannot be null or empty");
            return;
        }
        if (str.length() > 524288) {
            pr6 pr6Var2 = i6e.H;
            Log.w(pr6Var2.a, pr6Var2.d("Message send failed. Message exceeds maximum size", new Object[0]));
            to6.k("Message exceeds maximum size524288");
        } else {
            z2c b = a3c.b();
            b.a = new p3e(i6eVar, str2, str, (byte) 1);
            b.d = (char) 8405;
            i6eVar.e(1, b.a()).addOnFailureListener(new nl2(x3eVar, j, (byte) 12));
        }
    }

    public final long o() {
        g67 g67Var;
        ed7 ed7Var = this.f;
        MediaInfo mediaInfo = ed7Var == null ? null : ed7Var.a;
        if (mediaInfo != null && ed7Var != null) {
            Long l = this.g;
            if (l != null) {
                if (l.equals(4294967296000L)) {
                    ed7 ed7Var2 = this.f;
                    if (ed7Var2.O != null) {
                        long longValue = l.longValue();
                        ed7 ed7Var3 = this.f;
                        if (ed7Var3 != null && (g67Var = ed7Var3.O) != null) {
                            long j = g67Var.b;
                            r3 = !g67Var.d ? b(1.0d, j, -1L) : j;
                        }
                        return Math.min(longValue, r3);
                    }
                    MediaInfo mediaInfo2 = ed7Var2 == null ? null : ed7Var2.a;
                    if ((mediaInfo2 != null ? mediaInfo2.e : 0L) >= 0) {
                        long longValue2 = l.longValue();
                        ed7 ed7Var4 = this.f;
                        MediaInfo mediaInfo3 = ed7Var4 != null ? ed7Var4.a : null;
                        return Math.min(longValue2, mediaInfo3 != null ? mediaInfo3.e : 0L);
                    }
                }
                return l.longValue();
            }
            if (this.e != 0) {
                double d = ed7Var.d;
                long j2 = ed7Var.h;
                return (d == 0.0d || ed7Var.e != 2) ? j2 : b(d, j2, mediaInfo.e);
            }
        }
        return 0L;
    }

    public final long p() {
        ed7 ed7Var = this.f;
        if (ed7Var != null) {
            return ed7Var.b;
        }
        throw new yzd();
    }
}
