// default package

import j$.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class j04 {
    public final g57 a;
    public final boolean b;
    public final boolean c;
    public final long d;
    public final int e;
    public final q04 f;
    public final uq5 g;
    public final uz5 h;
    public long i;

    public j04(i04 i04Var) {
        boolean z = i04Var.b;
        uq5 uq5Var = i04Var.g;
        nif.p("Audio and video cannot both be removed", (z && i04Var.c) ? false : true);
        if (d(i04Var.a)) {
            nif.f(i04Var.d != -9223372036854775807L);
            nif.f(!i04Var.b);
            nif.f(i04Var.f.a.isEmpty());
            nif.f(uq5Var == uq5.c);
        }
        uq5Var.getClass();
        this.a = i04Var.a;
        this.b = i04Var.b;
        this.c = i04Var.c;
        this.d = i04Var.d;
        this.e = i04Var.e;
        this.f = i04Var.f;
        this.g = uq5Var;
        this.h = i04Var.h;
        this.i = -9223372036854775807L;
    }

    public static boolean d(g57 g57Var) {
        return Objects.equals(g57Var.a, "androidx-media3-GapMediaItem");
    }

    public static JSONObject e(g57 g57Var) {
        String uri;
        int lastIndexOf;
        JSONObject jSONObject = new JSONObject();
        b57 b57Var = g57Var.b;
        w47 w47Var = g57Var.e;
        jSONObject.put("extension", (b57Var == null || (lastIndexOf = (uri = b57Var.a.toString()).lastIndexOf(46)) <= 0 || lastIndexOf >= uri.length() + (-1)) ? "UNSET" : uri.substring(lastIndexOf + 1));
        if (w47Var.equals(v47.i)) {
            jSONObject.put("clipping", "UNSET");
            return jSONObject;
        }
        long j = w47Var.c;
        String valueOf = j == Long.MIN_VALUE ? "END_OF_SOURCE" : String.valueOf(j);
        jSONObject.put("clippingStartMs", w47Var.a);
        jSONObject.put("clippingEndMs", valueOf);
        return jSONObject;
    }

    public final i04 a() {
        i04 i04Var = new i04();
        i04Var.a = this.a;
        i04Var.b = this.b;
        i04Var.c = this.c;
        i04Var.d = this.d;
        i04Var.e = this.e;
        i04Var.f = this.f;
        i04Var.g = this.g;
        i04Var.h = this.h;
        return i04Var;
    }

    public final long b(long j) {
        long j2;
        boolean z = this.b;
        q04 q04Var = this.f;
        long j3 = -9223372036854775807L;
        if (z) {
            j2 = -9223372036854775807L;
        } else {
            xu4 listIterator = q04Var.a.listIterator(0);
            j2 = j;
            while (listIterator.hasNext()) {
                j2 = ((g40) listIterator.next()).i(j2);
            }
        }
        if (!this.c) {
            xu4 listIterator2 = q04Var.b.listIterator(0);
            while (listIterator2.hasNext()) {
                j = ((p04) listIterator2.next()).g(j);
            }
            j3 = j;
        }
        return Math.max(j2, j3);
    }

    public final long c() {
        long j = this.d;
        nif.q(j != -9223372036854775807L);
        long j2 = this.i;
        if (j2 != -9223372036854775807L) {
            return j2;
        }
        w47 w47Var = this.a.e;
        boolean equals = w47Var.equals(v47.i);
        long j3 = w47Var.b;
        long j4 = w47Var.d;
        if (!equals) {
            nif.f(!w47Var.f);
            if (j4 == Long.MIN_VALUE) {
                j -= j3;
            } else {
                nif.f(j4 <= j);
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
            v0e.h("EditedMediaItem", "JSON conversion failed.", e);
            return new JSONObject();
        }
    }

    public final String toString() {
        return f().toString();
    }
}
