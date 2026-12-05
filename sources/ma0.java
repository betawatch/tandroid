// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ma0 extends x33 {
    public final Context a;
    public final el2 b;
    public final el2 c;
    public final String d;

    public ma0(Context context, el2 el2Var, el2 el2Var2, String str) {
        if (context == null) {
            b8d.i("Null applicationContext");
            throw null;
        }
        this.a = context;
        if (el2Var == null) {
            b8d.i("Null wallClock");
            throw null;
        }
        this.b = el2Var;
        if (el2Var2 == null) {
            b8d.i("Null monotonicClock");
            throw null;
        }
        this.c = el2Var2;
        if (str != null) {
            this.d = str;
        } else {
            b8d.i("Null backendName");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof x33) {
            ma0 ma0Var = (ma0) ((x33) obj);
            if (this.a.equals(ma0Var.a) && this.b.equals(ma0Var.b) && this.c.equals(ma0Var.c) && this.d.equals(ma0Var.d)) {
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
        return a10.k(sb, this.d, "}");
    }
}
