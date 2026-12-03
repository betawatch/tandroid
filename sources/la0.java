// default package

import android.content.Context;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class la0 extends x33 {
    public final Context a;
    public final el2 b;
    public final el2 c;
    public final String d;

    public la0(Context context, el2 el2Var, el2 el2Var2, String str) {
        if (context == null) {
            h7d.j("Null applicationContext");
            throw null;
        }
        this.a = context;
        if (el2Var == null) {
            h7d.j("Null wallClock");
            throw null;
        }
        this.b = el2Var;
        if (el2Var2 == null) {
            h7d.j("Null monotonicClock");
            throw null;
        }
        this.c = el2Var2;
        if (str != null) {
            this.d = str;
        } else {
            h7d.j("Null backendName");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof x33) {
            la0 la0Var = (la0) ((x33) obj);
            if (this.a.equals(la0Var.a) && this.b.equals(la0Var.b) && this.c.equals(la0Var.c) && this.d.equals(la0Var.d)) {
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
        return z00.k(sb, this.d, "}");
    }
}
