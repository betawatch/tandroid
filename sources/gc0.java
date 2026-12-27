// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class gc0 extends s63 {
    public final Context a;
    public final xn2 b;
    public final xn2 c;
    public final String d;

    public gc0(Context context, xn2 xn2Var, xn2 xn2Var2, String str) {
        if (context == null) {
            yaf.i("Null applicationContext");
            throw null;
        }
        this.a = context;
        if (xn2Var == null) {
            yaf.i("Null wallClock");
            throw null;
        }
        this.b = xn2Var;
        if (xn2Var2 == null) {
            yaf.i("Null monotonicClock");
            throw null;
        }
        this.c = xn2Var2;
        if (str != null) {
            this.d = str;
        } else {
            yaf.i("Null backendName");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof s63) {
            gc0 gc0Var = (gc0) ((s63) obj);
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
