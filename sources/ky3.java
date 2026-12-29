// default package

import j$.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ky3 {
    public final u07 a;
    public final boolean b;
    public final boolean c;
    public final long d;
    public final int e;
    public final ry3 f;
    public final fm5 g;
    public final fv5 h;
    public long i;

    public ky3(jy3 jy3Var) {
        boolean z = jy3Var.b;
        fm5 fm5Var = jy3Var.g;
        wyh.p("Audio and video cannot both be removed", (z && jy3Var.c) ? false : true);
        if (d(jy3Var.a)) {
            wyh.f(jy3Var.d != -9223372036854775807L);
            wyh.f(!jy3Var.b);
            wyh.f(jy3Var.f.a.isEmpty());
            wyh.f(fm5Var == fm5.d);
        }
        fm5Var.getClass();
        this.a = jy3Var.a;
        this.b = jy3Var.b;
        this.c = jy3Var.c;
        this.d = jy3Var.d;
        this.e = jy3Var.e;
        this.f = jy3Var.f;
        this.g = fm5Var;
        this.h = jy3Var.h;
        this.i = -9223372036854775807L;
    }

    public static boolean d(u07 u07Var) {
        return Objects.equals(u07Var.a, "androidx-media3-GapMediaItem");
    }

    public static JSONObject e(u07 u07Var) {
        String uri;
        int lastIndexOf;
        JSONObject jSONObject = new JSONObject();
        p07 p07Var = u07Var.b;
        k07 k07Var = u07Var.e;
        jSONObject.put("extension", (p07Var == null || (lastIndexOf = (uri = p07Var.a.toString()).lastIndexOf(46)) <= 0 || lastIndexOf >= uri.length() + (-1)) ? "UNSET" : uri.substring(lastIndexOf + 1));
        if (k07Var.equals(j07.i)) {
            jSONObject.put("clipping", "UNSET");
            return jSONObject;
        }
        long j = k07Var.c;
        String valueOf = j == Long.MIN_VALUE ? "END_OF_SOURCE" : String.valueOf(j);
        jSONObject.put("clippingStartMs", k07Var.a);
        jSONObject.put("clippingEndMs", valueOf);
        return jSONObject;
    }

    public final jy3 a() {
        jy3 jy3Var = new jy3();
        jy3Var.a = this.a;
        jy3Var.b = this.b;
        jy3Var.c = this.c;
        jy3Var.d = this.d;
        jy3Var.e = this.e;
        jy3Var.f = this.f;
        jy3Var.g = this.g;
        jy3Var.h = this.h;
        return jy3Var;
    }

    public final long b(long j) {
        long j2;
        boolean z = this.b;
        ry3 ry3Var = this.f;
        long j3 = -9223372036854775807L;
        if (z) {
            j2 = -9223372036854775807L;
        } else {
            yr4 listIterator = ry3Var.a.listIterator(0);
            j2 = j;
            while (listIterator.hasNext()) {
                j2 = ((q40) listIterator.next()).i(j2);
            }
        }
        if (!this.c) {
            yr4 listIterator2 = ry3Var.b.listIterator(0);
            while (listIterator2.hasNext()) {
                j = ((qy3) listIterator2.next()).g(j);
            }
            j3 = j;
        }
        return Math.max(j2, j3);
    }

    public final long c() {
        long j = this.d;
        wyh.q(j != -9223372036854775807L);
        long j2 = this.i;
        if (j2 != -9223372036854775807L) {
            return j2;
        }
        k07 k07Var = this.a.e;
        boolean equals = k07Var.equals(j07.i);
        long j3 = k07Var.b;
        long j4 = k07Var.d;
        if (!equals) {
            wyh.f(!k07Var.f);
            if (j4 == Long.MIN_VALUE) {
                j -= j3;
            } else {
                wyh.f(j4 <= j);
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
            tgg.h("EditedMediaItem", "JSON conversion failed.", e);
            return new JSONObject();
        }
    }

    public final String toString() {
        return f().toString();
    }
}
