// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class kb0 extends e13 {
    public final Context a;
    public final aj2 b;
    public final aj2 c;
    public final String d;

    public kb0(Context context, aj2 aj2Var, aj2 aj2Var2, String str) {
        if (context == null) {
            tag.j("Null applicationContext");
            throw null;
        }
        this.a = context;
        if (aj2Var == null) {
            tag.j("Null wallClock");
            throw null;
        }
        this.b = aj2Var;
        if (aj2Var2 == null) {
            tag.j("Null monotonicClock");
            throw null;
        }
        this.c = aj2Var2;
        if (str != null) {
            this.d = str;
        } else {
            tag.j("Null backendName");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e13) {
            kb0 kb0Var = (kb0) ((e13) obj);
            if (this.a.equals(kb0Var.a) && this.b.equals(kb0Var.b) && this.c.equals(kb0Var.c) && this.d.equals(kb0Var.d)) {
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
        return b50.k(sb, this.d, "}");
    }
}
