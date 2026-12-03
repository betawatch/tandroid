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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class jkd {
    public static final String v;
    public final ki6 a;
    public final String b;
    public ys9 c;
    public final List d;
    public long e;
    public h47 f;
    public Long g;
    public gw8 h;
    public int i;
    public final fld j;
    public final fld k;
    public final fld l;
    public final fld m;
    public final fld n;
    public final fld o;
    public final fld p;
    public final fld q;
    public final fld r;
    public final fld s;
    public final fld t;
    public final fld u;

    static {
        Pattern pattern = re1.a;
        v = "urn:x-cast:com.google.cast.media";
    }

    public jkd() {
        String str = v;
        re1.b(str);
        this.b = str;
        this.a = new ki6("MediaControlChannel", null);
        this.d = DesugarCollections.synchronizedList(new ArrayList());
        this.i = -1;
        fld fldVar = new fld(86400000L, "load");
        this.j = fldVar;
        fld fldVar2 = new fld(86400000L, "pause");
        this.k = fldVar2;
        fld fldVar3 = new fld(86400000L, "play");
        this.l = fldVar3;
        fld fldVar4 = new fld(86400000L, "stop");
        fld fldVar5 = new fld(10000L, "seek");
        this.m = fldVar5;
        fld fldVar6 = new fld(86400000L, "volume");
        this.n = fldVar6;
        fld fldVar7 = new fld(86400000L, "mute");
        this.o = fldVar7;
        fld fldVar8 = new fld(86400000L, "status");
        this.p = fldVar8;
        fld fldVar9 = new fld(86400000L, "activeTracks");
        fld fldVar10 = new fld(86400000L, "trackStyle");
        fld fldVar11 = new fld(86400000L, "queueInsert");
        fld fldVar12 = new fld(86400000L, "queueUpdate");
        this.q = fldVar12;
        fld fldVar13 = new fld(86400000L, "queueRemove");
        fld fldVar14 = new fld(86400000L, "queueReorder");
        fld fldVar15 = new fld(86400000L, "queueFetchItemIds");
        this.r = fldVar15;
        fld fldVar16 = new fld(86400000L, "queueFetchItemRange");
        this.t = fldVar16;
        this.s = new fld(86400000L, "queueFetchItems");
        fld fldVar17 = new fld(86400000L, "setPlaybackRate");
        this.u = fldVar17;
        fld fldVar18 = new fld(86400000L, "skipAd");
        k(fldVar);
        k(fldVar2);
        k(fldVar3);
        k(fldVar4);
        k(fldVar5);
        k(fldVar6);
        k(fldVar7);
        k(fldVar8);
        k(fldVar9);
        k(fldVar10);
        k(fldVar11);
        k(fldVar12);
        k(fldVar13);
        k(fldVar14);
        k(fldVar15);
        k(fldVar16);
        k(fldVar16);
        k(fldVar17);
        k(fldVar18);
        d();
    }

    public static bkd c(JSONObject jSONObject) {
        MediaError.b(jSONObject);
        bkd bkdVar = new bkd();
        Pattern pattern = re1.a;
        if (jSONObject.has("customData")) {
            jSONObject.optJSONObject("customData");
        }
        return bkdVar;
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

    public final void a(qkd qkdVar, int i, Integer num) {
        JSONObject jSONObject = new JSONObject();
        long l = l();
        try {
            jSONObject.put("requestId", l);
            jSONObject.put(TeXSymbolParser.TYPE_ATTR, "QUEUE_UPDATE");
            jSONObject.put("mediaSessionId", p());
            if (i != 0) {
                jSONObject.put("jump", i);
            }
            String b = d0f.b(num);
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
        this.q.a(l, new jpb(this, qkdVar, (byte) 11));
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
            ((fld) it.next()).f(2002);
        }
    }

    public final void e(String str, JSONObject jSONObject) {
        if (jSONObject.has("sequenceNumber")) {
            this.i = jSONObject.optInt("sequenceNumber", -1);
        } else {
            ki6 ki6Var = this.a;
            Log.w(ki6Var.a, ki6Var.d(str.concat(" message is missing a sequence number."), new Object[0]));
        }
    }

    public final void f() {
        gw8 gw8Var = this.h;
        if (gw8Var != null) {
            ff9 ff9Var = (ff9) gw8Var.b;
            Iterator it = ff9Var.h.iterator();
            if (it.hasNext()) {
                throw x07.l(it);
            }
            Iterator it2 = ff9Var.i.iterator();
            while (it2.hasNext()) {
                ((ef9) it2.next()).c();
            }
        }
    }

    public final void g() {
        gw8 gw8Var = this.h;
        if (gw8Var != null) {
            ff9 ff9Var = (ff9) gw8Var.b;
            Iterator it = ff9Var.h.iterator();
            if (it.hasNext()) {
                throw x07.l(it);
            }
            Iterator it2 = ff9Var.i.iterator();
            while (it2.hasNext()) {
                ((ef9) it2.next()).d();
            }
        }
    }

    public final void h() {
        gw8 gw8Var = this.h;
        if (gw8Var != null) {
            ff9 ff9Var = (ff9) gw8Var.b;
            Iterator it = ff9Var.h.iterator();
            if (it.hasNext()) {
                throw x07.l(it);
            }
            Iterator it2 = ff9Var.i.iterator();
            while (it2.hasNext()) {
                ((ef9) it2.next()).e();
            }
        }
    }

    public final void i() {
        gw8 gw8Var = this.h;
        if (gw8Var != null) {
            ff9 ff9Var = (ff9) gw8Var.b;
            Iterator it = ff9Var.j.values().iterator();
            if (!it.hasNext()) {
                Iterator it2 = ff9Var.h.iterator();
                if (it2.hasNext()) {
                    throw x07.l(it2);
                }
                Iterator it3 = ff9Var.i.iterator();
                while (it3.hasNext()) {
                    ((ef9) it3.next()).g();
                }
                return;
            }
            if (it.next() != null) {
                rkc.c();
            } else {
                if (ff9Var.h()) {
                    throw null;
                }
                if (!ff9Var.h()) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void k(fld fldVar) {
        this.d.add(fldVar);
    }

    public final long l() {
        ys9 ys9Var = this.c;
        if (ys9Var != null) {
            return ((AtomicLong) ys9Var.c).getAndIncrement();
        }
        ki6 ki6Var = this.a;
        Log.e(ki6Var.a, ki6Var.d("Attempt to generate requestId without a sink", new Object[0]));
        return 0L;
    }

    public final void m() {
        synchronized (this.d) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((fld) it.next()).f(2002);
            }
        }
        d();
    }

    public final void n(long j, String str) {
        ys9 ys9Var = this.c;
        if (ys9Var == null) {
            ki6 ki6Var = this.a;
            Log.e(ki6Var.a, ki6Var.d("Attempt to send text message without a sink", new Object[0]));
            return;
        }
        kqd kqdVar = (kqd) ys9Var.b;
        if (kqdVar == null) {
            knb.g("Device is not connected");
            return;
        }
        String str2 = this.b;
        re1.b(str2);
        if (TextUtils.isEmpty(str)) {
            pf6.i("The message payload cannot be null or empty");
            return;
        }
        if (str.length() > 524288) {
            ki6 ki6Var2 = kqd.H;
            Log.w(ki6Var2.a, ki6Var2.d("Message send failed. Message exceeds maximum size", new Object[0]));
            pf6.i("Message exceeds maximum size524288");
        } else {
            tpb b = upb.b();
            b.a = new qnd(kqdVar, str2, str, (byte) 1);
            b.d = (char) 8405;
            kqdVar.e(1, b.a()).addOnFailureListener(new pi2(ys9Var, j, (byte) 9));
        }
    }

    public final long o() {
        gx6 gx6Var;
        h47 h47Var = this.f;
        MediaInfo mediaInfo = h47Var == null ? null : h47Var.a;
        if (mediaInfo != null && h47Var != null) {
            Long l = this.g;
            if (l != null) {
                if (l.equals(4294967296000L)) {
                    h47 h47Var2 = this.f;
                    if (h47Var2.L != null) {
                        long longValue = l.longValue();
                        h47 h47Var3 = this.f;
                        if (h47Var3 != null && (gx6Var = h47Var3.L) != null) {
                            long j = gx6Var.b;
                            r3 = !gx6Var.d ? b(1.0d, j, -1L) : j;
                        }
                        return Math.min(longValue, r3);
                    }
                    MediaInfo mediaInfo2 = h47Var2 == null ? null : h47Var2.a;
                    if ((mediaInfo2 != null ? mediaInfo2.e : 0L) >= 0) {
                        long longValue2 = l.longValue();
                        h47 h47Var4 = this.f;
                        MediaInfo mediaInfo3 = h47Var4 != null ? h47Var4.a : null;
                        return Math.min(longValue2, mediaInfo3 != null ? mediaInfo3.e : 0L);
                    }
                }
                return l.longValue();
            }
            if (this.e != 0) {
                double d = h47Var.d;
                long j2 = h47Var.h;
                return (d == 0.0d || h47Var.e != 2) ? j2 : b(d, j2, mediaInfo.e);
            }
        }
        return 0L;
    }

    public final long p() {
        h47 h47Var = this.f;
        if (h47Var != null) {
            return h47Var.b;
        }
        throw new wjd();
    }
}
