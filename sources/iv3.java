// default package

import j$.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class iv3 {
    public final pu6 a;
    public final boolean b;
    public final boolean c;
    public final long d;
    public final int e;
    public final pv3 f;
    public final fh5 g;
    public final xp5 h;
    public long i;

    public iv3(hv3 hv3Var) {
        boolean z = hv3Var.b;
        fh5 fh5Var = hv3Var.g;
        d7i.p("Audio and video cannot both be removed", (z && hv3Var.c) ? false : true);
        if (d(hv3Var.a)) {
            d7i.f(hv3Var.d != -9223372036854775807L);
            d7i.f(!hv3Var.b);
            d7i.f(hv3Var.f.a.isEmpty());
            d7i.f(fh5Var == fh5.d);
        }
        fh5Var.getClass();
        this.a = hv3Var.a;
        this.b = hv3Var.b;
        this.c = hv3Var.c;
        this.d = hv3Var.d;
        this.e = hv3Var.e;
        this.f = hv3Var.f;
        this.g = fh5Var;
        this.h = hv3Var.h;
        this.i = -9223372036854775807L;
    }

    public static boolean d(pu6 pu6Var) {
        return Objects.equals(pu6Var.a, "androidx-media3-GapMediaItem");
    }

    public static JSONObject e(pu6 pu6Var) {
        String uri;
        int lastIndexOf;
        JSONObject jSONObject = new JSONObject();
        ku6 ku6Var = pu6Var.b;
        fu6 fu6Var = pu6Var.e;
        jSONObject.put("extension", (ku6Var == null || (lastIndexOf = (uri = ku6Var.a.toString()).lastIndexOf(46)) <= 0 || lastIndexOf >= uri.length() + (-1)) ? "UNSET" : uri.substring(lastIndexOf + 1));
        if (fu6Var.equals(eu6.i)) {
            jSONObject.put("clipping", "UNSET");
            return jSONObject;
        }
        long j = fu6Var.c;
        String valueOf = j == Long.MIN_VALUE ? "END_OF_SOURCE" : String.valueOf(j);
        jSONObject.put("clippingStartMs", fu6Var.a);
        jSONObject.put("clippingEndMs", valueOf);
        return jSONObject;
    }

    public final hv3 a() {
        hv3 hv3Var = new hv3();
        hv3Var.a = this.a;
        hv3Var.b = this.b;
        hv3Var.c = this.c;
        hv3Var.d = this.d;
        hv3Var.e = this.e;
        hv3Var.f = this.f;
        hv3Var.g = this.g;
        hv3Var.h = this.h;
        return hv3Var;
    }

    public final long b(long j) {
        long j2;
        boolean z = this.b;
        pv3 pv3Var = this.f;
        long j3 = -9223372036854775807L;
        if (z) {
            j2 = -9223372036854775807L;
        } else {
            sn4 listIterator = pv3Var.a.listIterator(0);
            j2 = j;
            while (listIterator.hasNext()) {
                j2 = ((k40) listIterator.next()).j(j2);
            }
        }
        if (!this.c) {
            sn4 listIterator2 = pv3Var.b.listIterator(0);
            while (listIterator2.hasNext()) {
                j = ((ov3) listIterator2.next()).g(j);
            }
            j3 = j;
        }
        return Math.max(j2, j3);
    }

    public final long c() {
        long j = this.d;
        d7i.q(j != -9223372036854775807L);
        long j2 = this.i;
        if (j2 != -9223372036854775807L) {
            return j2;
        }
        fu6 fu6Var = this.a.e;
        boolean equals = fu6Var.equals(eu6.i);
        long j3 = fu6Var.b;
        long j4 = fu6Var.d;
        if (!equals) {
            d7i.f(!fu6Var.f);
            if (j4 == Long.MIN_VALUE) {
                j -= j3;
            } else {
                d7i.f(j4 <= j);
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
            dog.h("EditedMediaItem", "JSON conversion failed.", e);
            return new JSONObject();
        }
    }

    public final String toString() {
        return f().toString();
    }
}
