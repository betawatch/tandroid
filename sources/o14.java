// default package

import j$.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class o14 {
    public final d67 a;
    public final boolean b;
    public final boolean c;
    public final long d;
    public final int e;
    public final v14 f;
    public final xr5 g;
    public final x06 h;
    public long i;

    public o14(n14 n14Var) {
        boolean z = n14Var.b;
        xr5 xr5Var = n14Var.g;
        tjf.p("Audio and video cannot both be removed", (z && n14Var.c) ? false : true);
        if (d(n14Var.a)) {
            tjf.f(n14Var.d != -9223372036854775807L);
            tjf.f(!n14Var.b);
            tjf.f(n14Var.f.a.isEmpty());
            tjf.f(xr5Var == xr5.c);
        }
        xr5Var.getClass();
        this.a = n14Var.a;
        this.b = n14Var.b;
        this.c = n14Var.c;
        this.d = n14Var.d;
        this.e = n14Var.e;
        this.f = n14Var.f;
        this.g = xr5Var;
        this.h = n14Var.h;
        this.i = -9223372036854775807L;
    }

    public static boolean d(d67 d67Var) {
        return Objects.equals(d67Var.a, "androidx-media3-GapMediaItem");
    }

    public static JSONObject e(d67 d67Var) {
        String uri;
        int lastIndexOf;
        JSONObject jSONObject = new JSONObject();
        y57 y57Var = d67Var.b;
        t57 t57Var = d67Var.e;
        jSONObject.put("extension", (y57Var == null || (lastIndexOf = (uri = y57Var.a.toString()).lastIndexOf(46)) <= 0 || lastIndexOf >= uri.length() + (-1)) ? "UNSET" : uri.substring(lastIndexOf + 1));
        if (t57Var.equals(s57.i)) {
            jSONObject.put("clipping", "UNSET");
            return jSONObject;
        }
        long j = t57Var.c;
        String valueOf = j == Long.MIN_VALUE ? "END_OF_SOURCE" : String.valueOf(j);
        jSONObject.put("clippingStartMs", t57Var.a);
        jSONObject.put("clippingEndMs", valueOf);
        return jSONObject;
    }

    public final n14 a() {
        n14 n14Var = new n14();
        n14Var.a = this.a;
        n14Var.b = this.b;
        n14Var.c = this.c;
        n14Var.d = this.d;
        n14Var.e = this.e;
        n14Var.f = this.f;
        n14Var.g = this.g;
        n14Var.h = this.h;
        return n14Var;
    }

    public final long b(long j) {
        long j2;
        boolean z = this.b;
        v14 v14Var = this.f;
        long j3 = -9223372036854775807L;
        if (z) {
            j2 = -9223372036854775807L;
        } else {
            zv4 listIterator = v14Var.a.listIterator(0);
            j2 = j;
            while (listIterator.hasNext()) {
                j2 = ((h50) listIterator.next()).i(j2);
            }
        }
        if (!this.c) {
            zv4 listIterator2 = v14Var.b.listIterator(0);
            while (listIterator2.hasNext()) {
                j = ((u14) listIterator2.next()).g(j);
            }
            j3 = j;
        }
        return Math.max(j2, j3);
    }

    public final long c() {
        long j = this.d;
        tjf.q(j != -9223372036854775807L);
        long j2 = this.i;
        if (j2 != -9223372036854775807L) {
            return j2;
        }
        t57 t57Var = this.a.e;
        boolean equals = t57Var.equals(s57.i);
        long j3 = t57Var.b;
        long j4 = t57Var.d;
        if (!equals) {
            tjf.f(!t57Var.f);
            if (j4 == Long.MIN_VALUE) {
                j -= j3;
            } else {
                tjf.f(j4 <= j);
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
            b2e.h("EditedMediaItem", "JSON conversion failed.", e);
            return new JSONObject();
        }
    }

    public final String toString() {
        return f().toString();
    }
}
