// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class hu2 {
    public final Object a;
    public final pd1 b;
    public final m15 c;
    public final Object d;
    public final Throwable e;

    public /* synthetic */ hu2(Object obj, pd1 pd1Var, m15 m15Var, CancellationException cancellationException, int i) {
        this(obj, (i & 2) != 0 ? null : pd1Var, (i & 4) != 0 ? null : m15Var, (Object) null, (i & 16) != 0 ? null : cancellationException);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Throwable] */
    public static hu2 a(hu2 hu2Var, pd1 pd1Var, CancellationException cancellationException, int i) {
        Object obj = hu2Var.a;
        if ((i & 2) != 0) {
            pd1Var = hu2Var.b;
        }
        pd1 pd1Var2 = pd1Var;
        m15 m15Var = hu2Var.c;
        Object obj2 = hu2Var.d;
        CancellationException cancellationException2 = cancellationException;
        if ((i & 16) != 0) {
            cancellationException2 = hu2Var.e;
        }
        return new hu2(obj, pd1Var2, m15Var, obj2, cancellationException2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hu2)) {
            return false;
        }
        hu2 hu2Var = (hu2) obj;
        return i46.a(this.a, hu2Var.a) && i46.a(this.b, hu2Var.b) && i46.a(this.c, hu2Var.c) && i46.a(this.d, hu2Var.d) && i46.a(this.e, hu2Var.e);
    }

    public final int hashCode() {
        Object obj = this.a;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        pd1 pd1Var = this.b;
        int hashCode2 = (hashCode + (pd1Var == null ? 0 : pd1Var.hashCode())) * 31;
        m15 m15Var = this.c;
        int hashCode3 = (hashCode2 + (m15Var == null ? 0 : m15Var.hashCode())) * 31;
        Object obj2 = this.d;
        int hashCode4 = (hashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.e;
        return hashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }

    public hu2(Object obj, pd1 pd1Var, m15 m15Var, Object obj2, Throwable th) {
        this.a = obj;
        this.b = pd1Var;
        this.c = m15Var;
        this.d = obj2;
        this.e = th;
    }
}
