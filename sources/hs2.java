// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class hs2 {
    public final Object a;
    public final fc1 b;
    public final jw4 c;
    public final Object d;
    public final Throwable e;

    public /* synthetic */ hs2(Object obj, fc1 fc1Var, jw4 jw4Var, CancellationException cancellationException, int i) {
        this(obj, (i & 2) != 0 ? null : fc1Var, (i & 4) != 0 ? null : jw4Var, (Object) null, (i & 16) != 0 ? null : cancellationException);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Throwable] */
    public static hs2 a(hs2 hs2Var, fc1 fc1Var, CancellationException cancellationException, int i) {
        Object obj = hs2Var.a;
        if ((i & 2) != 0) {
            fc1Var = hs2Var.b;
        }
        fc1 fc1Var2 = fc1Var;
        jw4 jw4Var = hs2Var.c;
        Object obj2 = hs2Var.d;
        CancellationException cancellationException2 = cancellationException;
        if ((i & 16) != 0) {
            cancellationException2 = hs2Var.e;
        }
        return new hs2(obj, fc1Var2, jw4Var, obj2, cancellationException2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hs2)) {
            return false;
        }
        hs2 hs2Var = (hs2) obj;
        return ey5.a(this.a, hs2Var.a) && ey5.a(this.b, hs2Var.b) && ey5.a(this.c, hs2Var.c) && ey5.a(this.d, hs2Var.d) && ey5.a(this.e, hs2Var.e);
    }

    public final int hashCode() {
        Object obj = this.a;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        fc1 fc1Var = this.b;
        int hashCode2 = (hashCode + (fc1Var == null ? 0 : fc1Var.hashCode())) * 31;
        jw4 jw4Var = this.c;
        int hashCode3 = (hashCode2 + (jw4Var == null ? 0 : jw4Var.hashCode())) * 31;
        Object obj2 = this.d;
        int hashCode4 = (hashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.e;
        return hashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }

    public hs2(Object obj, fc1 fc1Var, jw4 jw4Var, Object obj2, Throwable th) {
        this.a = obj;
        this.b = fc1Var;
        this.c = jw4Var;
        this.d = obj2;
        this.e = th;
    }
}
