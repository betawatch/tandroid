// default package

import j$.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class tw3 {
    public final ww6 a;
    public final boolean b;
    public final boolean c;
    public final long d;
    public final int e;
    public final ax3 f;
    public final bj5 g;
    public final vr5 h;
    public long i;

    public tw3(sw3 sw3Var) {
        boolean z = sw3Var.b;
        bj5 bj5Var = sw3Var.g;
        a7i.p("Audio and video cannot both be removed", (z && sw3Var.c) ? false : true);
        if (d(sw3Var.a)) {
            a7i.f(sw3Var.d != -9223372036854775807L);
            a7i.f(!sw3Var.b);
            a7i.f(sw3Var.f.a.isEmpty());
            a7i.f(bj5Var == bj5.d);
        }
        bj5Var.getClass();
        this.a = sw3Var.a;
        this.b = sw3Var.b;
        this.c = sw3Var.c;
        this.d = sw3Var.d;
        this.e = sw3Var.e;
        this.f = sw3Var.f;
        this.g = bj5Var;
        this.h = sw3Var.h;
        this.i = -9223372036854775807L;
    }

    public static boolean d(ww6 ww6Var) {
        return Objects.equals(ww6Var.a, "androidx-media3-GapMediaItem");
    }

    public static JSONObject e(ww6 ww6Var) {
        String uri;
        int lastIndexOf;
        JSONObject jSONObject = new JSONObject();
        sw6 sw6Var = ww6Var.b;
        nw6 nw6Var = ww6Var.e;
        jSONObject.put("extension", (sw6Var == null || (lastIndexOf = (uri = sw6Var.a.toString()).lastIndexOf(46)) <= 0 || lastIndexOf >= uri.length() + (-1)) ? "UNSET" : uri.substring(lastIndexOf + 1));
        if (nw6Var.equals(mw6.i)) {
            jSONObject.put("clipping", "UNSET");
            return jSONObject;
        }
        long j = nw6Var.c;
        String valueOf = j == Long.MIN_VALUE ? "END_OF_SOURCE" : String.valueOf(j);
        jSONObject.put("clippingStartMs", nw6Var.a);
        jSONObject.put("clippingEndMs", valueOf);
        return jSONObject;
    }

    public final sw3 a() {
        sw3 sw3Var = new sw3();
        sw3Var.a = this.a;
        sw3Var.b = this.b;
        sw3Var.c = this.c;
        sw3Var.d = this.d;
        sw3Var.e = this.e;
        sw3Var.f = this.f;
        sw3Var.g = this.g;
        sw3Var.h = this.h;
        return sw3Var;
    }

    public final long b(long j) {
        long j2;
        boolean z = this.b;
        ax3 ax3Var = this.f;
        long j3 = -9223372036854775807L;
        if (z) {
            j2 = -9223372036854775807L;
        } else {
            mp4 listIterator = ax3Var.a.listIterator(0);
            j2 = j;
            while (listIterator.hasNext()) {
                j2 = ((l40) listIterator.next()).j(j2);
            }
        }
        if (!this.c) {
            mp4 listIterator2 = ax3Var.b.listIterator(0);
            while (listIterator2.hasNext()) {
                j = ((zw3) listIterator2.next()).g(j);
            }
            j3 = j;
        }
        return Math.max(j2, j3);
    }

    public final long c() {
        long j = this.d;
        a7i.q(j != -9223372036854775807L);
        long j2 = this.i;
        if (j2 != -9223372036854775807L) {
            return j2;
        }
        nw6 nw6Var = this.a.e;
        boolean equals = nw6Var.equals(mw6.i);
        long j3 = nw6Var.b;
        long j4 = nw6Var.d;
        if (!equals) {
            a7i.f(!nw6Var.f);
            if (j4 == Long.MIN_VALUE) {
                j -= j3;
            } else {
                a7i.f(j4 <= j);
                j = j4 - j3;
            }
        }
        this.i = j;
        long b = b(j);
        this.i = b;
        return b;
    }

    public final JSONObject f() {
        long j = this.d;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mediaItem", e(this.a));
            jSONObject.put("effects", this.f.a());
            jSONObject.put("removeAudio", this.b);
            jSONObject.put("removeVideo", this.c);
            jSONObject.put("durationUs", j);
            jSONObject.put("presentationDuration", j != -9223372036854775807L ? Long.valueOf(c()) : "N/A");
            return jSONObject;
        } catch (JSONException e) {
            log.h("EditedMediaItem", "JSON conversion failed.", e);
            return new JSONObject();
        }
    }

    public final String toString() {
        return f().toString();
    }
}
