// default package

import j$.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class l14 {
    public final l67 a;
    public final boolean b;
    public final boolean c;
    public final long d;
    public final int e;
    public final s14 f;
    public final sr5 g;
    public final t06 h;
    public long i;

    public l14(k14 k14Var) {
        boolean z = k14Var.b;
        sr5 sr5Var = k14Var.g;
        i4h.p("Audio and video cannot both be removed", (z && k14Var.c) ? false : true);
        if (d(k14Var.a)) {
            i4h.f(k14Var.d != -9223372036854775807L);
            i4h.f(!k14Var.b);
            i4h.f(k14Var.f.a.isEmpty());
            i4h.f(sr5Var == sr5.c);
        }
        sr5Var.getClass();
        this.a = k14Var.a;
        this.b = k14Var.b;
        this.c = k14Var.c;
        this.d = k14Var.d;
        this.e = k14Var.e;
        this.f = k14Var.f;
        this.g = sr5Var;
        this.h = k14Var.h;
        this.i = -9223372036854775807L;
    }

    public static boolean d(l67 l67Var) {
        return Objects.equals(l67Var.a, "androidx-media3-GapMediaItem");
    }

    public static JSONObject e(l67 l67Var) {
        String uri;
        int lastIndexOf;
        JSONObject jSONObject = new JSONObject();
        g67 g67Var = l67Var.b;
        b67 b67Var = l67Var.e;
        jSONObject.put("extension", (g67Var == null || (lastIndexOf = (uri = g67Var.a.toString()).lastIndexOf(46)) <= 0 || lastIndexOf >= uri.length() + (-1)) ? "UNSET" : uri.substring(lastIndexOf + 1));
        if (b67Var.equals(a67.i)) {
            jSONObject.put("clipping", "UNSET");
            return jSONObject;
        }
        long j = b67Var.c;
        String valueOf = j == Long.MIN_VALUE ? "END_OF_SOURCE" : String.valueOf(j);
        jSONObject.put("clippingStartMs", b67Var.a);
        jSONObject.put("clippingEndMs", valueOf);
        return jSONObject;
    }

    public final k14 a() {
        k14 k14Var = new k14();
        k14Var.a = this.a;
        k14Var.b = this.b;
        k14Var.c = this.c;
        k14Var.d = this.d;
        k14Var.e = this.e;
        k14Var.f = this.f;
        k14Var.g = this.g;
        k14Var.h = this.h;
        return k14Var;
    }

    public final long b(long j) {
        long j2;
        boolean z = this.b;
        s14 s14Var = this.f;
        long j3 = -9223372036854775807L;
        if (z) {
            j2 = -9223372036854775807L;
        } else {
            vv4 listIterator = s14Var.a.listIterator(0);
            j2 = j;
            while (listIterator.hasNext()) {
                j2 = ((f50) listIterator.next()).i(j2);
            }
        }
        if (!this.c) {
            vv4 listIterator2 = s14Var.b.listIterator(0);
            while (listIterator2.hasNext()) {
                j = ((r14) listIterator2.next()).g(j);
            }
            j3 = j;
        }
        return Math.max(j2, j3);
    }

    public final long c() {
        long j = this.d;
        i4h.q(j != -9223372036854775807L);
        long j2 = this.i;
        if (j2 != -9223372036854775807L) {
            return j2;
        }
        b67 b67Var = this.a.e;
        boolean equals = b67Var.equals(a67.i);
        long j3 = b67Var.b;
        long j4 = b67Var.d;
        if (!equals) {
            i4h.f(!b67Var.f);
            if (j4 == Long.MIN_VALUE) {
                j -= j3;
            } else {
                i4h.f(j4 <= j);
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
            rmf.h("EditedMediaItem", "JSON conversion failed.", e);
            return new JSONObject();
        }
    }

    public final String toString() {
        return f().toString();
    }
}
