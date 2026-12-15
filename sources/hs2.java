// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class hs2 {
    public final Object a;
    public final fc1 b;
    public final iw4 c;
    public final Object d;
    public final Throwable e;

    public /* synthetic */ hs2(Object obj, fc1 fc1Var, iw4 iw4Var, CancellationException cancellationException, int i) {
        this(obj, (i & 2) != 0 ? null : fc1Var, (i & 4) != 0 ? null : iw4Var, (Object) null, (i & 16) != 0 ? null : cancellationException);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Throwable] */
    public static hs2 a(hs2 hs2Var, fc1 fc1Var, CancellationException cancellationException, int i) {
        Object obj = hs2Var.a;
        if ((i & 2) != 0) {
            fc1Var = hs2Var.b;
        }
        fc1 fc1Var2 = fc1Var;
        iw4 iw4Var = hs2Var.c;
        Object obj2 = hs2Var.d;
        CancellationException cancellationException2 = cancellationException;
        if ((i & 16) != 0) {
            cancellationException2 = hs2Var.e;
        }
        return new hs2(obj, fc1Var2, iw4Var, obj2, cancellationException2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hs2)) {
            return false;
        }
        hs2 hs2Var = (hs2) obj;
        return dy5.a(this.a, hs2Var.a) && dy5.a(this.b, hs2Var.b) && dy5.a(this.c, hs2Var.c) && dy5.a(this.d, hs2Var.d) && dy5.a(this.e, hs2Var.e);
    }

    public final int hashCode() {
        Object obj = this.a;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        fc1 fc1Var = this.b;
        int hashCode2 = (hashCode + (fc1Var == null ? 0 : fc1Var.hashCode())) * 31;
        iw4 iw4Var = this.c;
        int hashCode3 = (hashCode2 + (iw4Var == null ? 0 : iw4Var.hashCode())) * 31;
        Object obj2 = this.d;
        int hashCode4 = (hashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.e;
        return hashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }

    public hs2(Object obj, fc1 fc1Var, iw4 iw4Var, Object obj2, Throwable th) {
        this.a = obj;
        this.b = fc1Var;
        this.c = iw4Var;
        this.d = obj2;
        this.e = th;
    }
}
