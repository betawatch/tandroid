// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class lb0 extends i23 {
    public final Context a;
    public final wj2 b;
    public final wj2 c;
    public final String d;

    public lb0(Context context, wj2 wj2Var, wj2 wj2Var2, String str) {
        if (context == null) {
            scg.i("Null applicationContext");
            throw null;
        }
        this.a = context;
        if (wj2Var == null) {
            scg.i("Null wallClock");
            throw null;
        }
        this.b = wj2Var;
        if (wj2Var2 == null) {
            scg.i("Null monotonicClock");
            throw null;
        }
        this.c = wj2Var2;
        if (str != null) {
            this.d = str;
        } else {
            scg.i("Null backendName");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i23) {
            lb0 lb0Var = (lb0) ((i23) obj);
            if (this.a.equals(lb0Var.a) && this.b.equals(lb0Var.b) && this.c.equals(lb0Var.c) && this.d.equals(lb0Var.d)) {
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
        return c50.k(sb, this.d, "}");
    }
}
