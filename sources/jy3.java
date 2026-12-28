// default package

import j$.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class jy3 {
    public final nz6 a;
    public final boolean b;
    public final boolean c;
    public final long d;
    public final int e;
    public final qy3 f;
    public final dm5 g;
    public final dv5 h;
    public long i;

    public jy3(iy3 iy3Var) {
        boolean z = iy3Var.b;
        dm5 dm5Var = iy3Var.g;
        evh.p("Audio and video cannot both be removed", (z && iy3Var.c) ? false : true);
        if (d(iy3Var.a)) {
            evh.f(iy3Var.d != -9223372036854775807L);
            evh.f(!iy3Var.b);
            evh.f(iy3Var.f.a.isEmpty());
            evh.f(dm5Var == dm5.d);
        }
        dm5Var.getClass();
        this.a = iy3Var.a;
        this.b = iy3Var.b;
        this.c = iy3Var.c;
        this.d = iy3Var.d;
        this.e = iy3Var.e;
        this.f = iy3Var.f;
        this.g = dm5Var;
        this.h = iy3Var.h;
        this.i = -9223372036854775807L;
    }

    public static boolean d(nz6 nz6Var) {
        return Objects.equals(nz6Var.a, "androidx-media3-GapMediaItem");
    }

    public static JSONObject e(nz6 nz6Var) {
        String uri;
        int lastIndexOf;
        JSONObject jSONObject = new JSONObject();
        iz6 iz6Var = nz6Var.b;
        dz6 dz6Var = nz6Var.e;
        jSONObject.put("extension", (iz6Var == null || (lastIndexOf = (uri = iz6Var.a.toString()).lastIndexOf(46)) <= 0 || lastIndexOf >= uri.length() + (-1)) ? "UNSET" : uri.substring(lastIndexOf + 1));
        if (dz6Var.equals(cz6.i)) {
            jSONObject.put("clipping", "UNSET");
            return jSONObject;
        }
        long j = dz6Var.c;
        String valueOf = j == Long.MIN_VALUE ? "END_OF_SOURCE" : String.valueOf(j);
        jSONObject.put("clippingStartMs", dz6Var.a);
        jSONObject.put("clippingEndMs", valueOf);
        return jSONObject;
    }

    public final iy3 a() {
        iy3 iy3Var = new iy3();
        iy3Var.a = this.a;
        iy3Var.b = this.b;
        iy3Var.c = this.c;
        iy3Var.d = this.d;
        iy3Var.e = this.e;
        iy3Var.f = this.f;
        iy3Var.g = this.g;
        iy3Var.h = this.h;
        return iy3Var;
    }

    public final long b(long j) {
        long j2;
        boolean z = this.b;
        qy3 qy3Var = this.f;
        long j3 = -9223372036854775807L;
        if (z) {
            j2 = -9223372036854775807L;
        } else {
            xr4 listIterator = qy3Var.a.listIterator(0);
            j2 = j;
            while (listIterator.hasNext()) {
                j2 = ((q40) listIterator.next()).i(j2);
            }
        }
        if (!this.c) {
            xr4 listIterator2 = qy3Var.b.listIterator(0);
            while (listIterator2.hasNext()) {
                j = ((py3) listIterator2.next()).g(j);
            }
            j3 = j;
        }
        return Math.max(j2, j3);
    }

    public final long c() {
        long j = this.d;
        evh.q(j != -9223372036854775807L);
        long j2 = this.i;
        if (j2 != -9223372036854775807L) {
            return j2;
        }
        dz6 dz6Var = this.a.e;
        boolean equals = dz6Var.equals(cz6.i);
        long j3 = dz6Var.b;
        long j4 = dz6Var.d;
        if (!equals) {
            evh.f(!dz6Var.f);
            if (j4 == Long.MIN_VALUE) {
                j -= j3;
            } else {
                evh.f(j4 <= j);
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
            cdg.h("EditedMediaItem", "JSON conversion failed.", e);
            return new JSONObject();
        }
    }

    public final String toString() {
        return f().toString();
    }
}
