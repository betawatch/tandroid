// default package

import android.net.Uri;
import j$.util.Objects;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class p9b {
    public final int a;
    public final long b;
    public final Uri c;
    public final rs5 d;
    public final rs5 e;

    public p9b(int i, long j, Uri uri, yf9 yf9Var, yf9 yf9Var2) {
        this.a = i;
        this.b = j;
        this.c = uri;
        this.d = rs5.q(yf9Var);
        this.e = rs5.q(yf9Var2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p9b)) {
            return false;
        }
        p9b p9bVar = (p9b) obj;
        return this.a == p9bVar.a && this.b == p9bVar.b && Objects.equals(this.c, p9bVar.c) && Objects.equals(this.d, p9bVar.d) && Objects.equals(this.e, p9bVar.e);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Long.valueOf(this.b), this.c, this.d, this.e);
    }
}
