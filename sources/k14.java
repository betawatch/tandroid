// default package

import j$.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class k14 {
    public final x57 a;
    public final boolean b;
    public final boolean c;
    public final long d;
    public final int e;
    public final r14 f;
    public final qr5 g;
    public final r06 h;
    public long i;

    public k14(j14 j14Var) {
        boolean z = j14Var.b;
        qr5 qr5Var = j14Var.g;
        v2h.p("Audio and video cannot both be removed", (z && j14Var.c) ? false : true);
        if (d(j14Var.a)) {
            v2h.f(j14Var.d != -9223372036854775807L);
            v2h.f(!j14Var.b);
            v2h.f(j14Var.f.a.isEmpty());
            v2h.f(qr5Var == qr5.c);
        }
        qr5Var.getClass();
        this.a = j14Var.a;
        this.b = j14Var.b;
        this.c = j14Var.c;
        this.d = j14Var.d;
        this.e = j14Var.e;
        this.f = j14Var.f;
        this.g = qr5Var;
        this.h = j14Var.h;
        this.i = -9223372036854775807L;
    }

    public static boolean d(x57 x57Var) {
        return Objects.equals(x57Var.a, "androidx-media3-GapMediaItem");
    }

    public static JSONObject e(x57 x57Var) {
        String uri;
        int lastIndexOf;
        JSONObject jSONObject = new JSONObject();
        s57 s57Var = x57Var.b;
        n57 n57Var = x57Var.e;
        jSONObject.put("extension", (s57Var == null || (lastIndexOf = (uri = s57Var.a.toString()).lastIndexOf(46)) <= 0 || lastIndexOf >= uri.length() + (-1)) ? "UNSET" : uri.substring(lastIndexOf + 1));
        if (n57Var.equals(m57.i)) {
            jSONObject.put("clipping", "UNSET");
            return jSONObject;
        }
        long j = n57Var.c;
        String valueOf = j == Long.MIN_VALUE ? "END_OF_SOURCE" : String.valueOf(j);
        jSONObject.put("clippingStartMs", n57Var.a);
        jSONObject.put("clippingEndMs", valueOf);
        return jSONObject;
    }

    public final j14 a() {
        j14 j14Var = new j14();
        j14Var.a = this.a;
        j14Var.b = this.b;
        j14Var.c = this.c;
        j14Var.d = this.d;
        j14Var.e = this.e;
        j14Var.f = this.f;
        j14Var.g = this.g;
        j14Var.h = this.h;
        return j14Var;
    }

    public final long b(long j) {
        long j2;
        boolean z = this.b;
        r14 r14Var = this.f;
        long j3 = -9223372036854775807L;
        if (z) {
            j2 = -9223372036854775807L;
        } else {
            uv4 listIterator = r14Var.a.listIterator(0);
            j2 = j;
            while (listIterator.hasNext()) {
                j2 = ((f50) listIterator.next()).i(j2);
            }
        }
        if (!this.c) {
            uv4 listIterator2 = r14Var.b.listIterator(0);
            while (listIterator2.hasNext()) {
                j = ((q14) listIterator2.next()).g(j);
            }
            j3 = j;
        }
        return Math.max(j2, j3);
    }

    public final long c() {
        long j = this.d;
        v2h.q(j != -9223372036854775807L);
        long j2 = this.i;
        if (j2 != -9223372036854775807L) {
            return j2;
        }
        n57 n57Var = this.a.e;
        boolean equals = n57Var.equals(m57.i);
        long j3 = n57Var.b;
        long j4 = n57Var.d;
        if (!equals) {
            v2h.f(!n57Var.f);
            if (j4 == Long.MIN_VALUE) {
                j -= j3;
            } else {
                v2h.f(j4 <= j);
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
            flf.h("EditedMediaItem", "JSON conversion failed.", e);
            return new JSONObject();
        }
    }

    public final String toString() {
        return f().toString();
    }
}
