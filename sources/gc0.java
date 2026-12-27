// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class gc0 extends r63 {
    public final Context a;
    public final wn2 b;
    public final wn2 c;
    public final String d;

    public gc0(Context context, wn2 wn2Var, wn2 wn2Var2, String str) {
        if (context == null) {
            j9f.i("Null applicationContext");
            throw null;
        }
        this.a = context;
        if (wn2Var == null) {
            j9f.i("Null wallClock");
            throw null;
        }
        this.b = wn2Var;
        if (wn2Var2 == null) {
            j9f.i("Null monotonicClock");
            throw null;
        }
        this.c = wn2Var2;
        if (str != null) {
            this.d = str;
        } else {
            j9f.i("Null backendName");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof r63) {
            gc0 gc0Var = (gc0) ((r63) obj);
            if (this.a.equals(gc0Var.a) && this.b.equals(gc0Var.b) && this.c.equals(gc0Var.c) && this.d.equals(gc0Var.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CreationContext{applicationContext=");
        sb.append(this.a);
        sb.append(", wallClock=");
        sb.append(this.b);
        sb.append(", monotonicClock=");
        sb.append(this.c);
        sb.append(", backendName=");
        return w50.k(sb, this.d, "}");
    }
}
