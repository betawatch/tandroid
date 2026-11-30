// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class fq2 {
    public final Object a;
    public final ta1 b;
    public final ht4 c;
    public final Object d;
    public final Throwable e;

    public /* synthetic */ fq2(Object obj, ta1 ta1Var, ht4 ht4Var, CancellationException cancellationException, int i) {
        this(obj, (i & 2) != 0 ? null : ta1Var, (i & 4) != 0 ? null : ht4Var, (Object) null, (i & 16) != 0 ? null : cancellationException);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Throwable] */
    public static fq2 a(fq2 fq2Var, ta1 ta1Var, CancellationException cancellationException, int i) {
        Object obj = fq2Var.a;
        if ((i & 2) != 0) {
            ta1Var = fq2Var.b;
        }
        ta1 ta1Var2 = ta1Var;
        ht4 ht4Var = fq2Var.c;
        Object obj2 = fq2Var.d;
        CancellationException cancellationException2 = cancellationException;
        if ((i & 16) != 0) {
            cancellationException2 = fq2Var.e;
        }
        return new fq2(obj, ta1Var2, ht4Var, obj2, cancellationException2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fq2)) {
            return false;
        }
        fq2 fq2Var = (fq2) obj;
        return us5.a(this.a, fq2Var.a) && us5.a(this.b, fq2Var.b) && us5.a(this.c, fq2Var.c) && us5.a(this.d, fq2Var.d) && us5.a(this.e, fq2Var.e);
    }

    public final int hashCode() {
        Object obj = this.a;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        ta1 ta1Var = this.b;
        int hashCode2 = (hashCode + (ta1Var == null ? 0 : ta1Var.hashCode())) * 31;
        ht4 ht4Var = this.c;
        int hashCode3 = (hashCode2 + (ht4Var == null ? 0 : ht4Var.hashCode())) * 31;
        Object obj2 = this.d;
        int hashCode4 = (hashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.e;
        return hashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }

    public fq2(Object obj, ta1 ta1Var, ht4 ht4Var, Object obj2, Throwable th) {
        this.a = obj;
        this.b = ta1Var;
        this.c = ht4Var;
        this.d = obj2;
        this.e = th;
    }
}
