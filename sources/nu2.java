// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class nu2 {
    public final Object a;
    public final td1 b;
    public final q15 c;
    public final Object d;
    public final Throwable e;

    public /* synthetic */ nu2(Object obj, td1 td1Var, q15 q15Var, CancellationException cancellationException, int i) {
        this(obj, (i & 2) != 0 ? null : td1Var, (i & 4) != 0 ? null : q15Var, (Object) null, (i & 16) != 0 ? null : cancellationException);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Throwable] */
    public static nu2 a(nu2 nu2Var, td1 td1Var, CancellationException cancellationException, int i) {
        Object obj = nu2Var.a;
        if ((i & 2) != 0) {
            td1Var = nu2Var.b;
        }
        td1 td1Var2 = td1Var;
        q15 q15Var = nu2Var.c;
        Object obj2 = nu2Var.d;
        CancellationException cancellationException2 = cancellationException;
        if ((i & 16) != 0) {
            cancellationException2 = nu2Var.e;
        }
        return new nu2(obj, td1Var2, q15Var, obj2, cancellationException2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nu2)) {
            return false;
        }
        nu2 nu2Var = (nu2) obj;
        return n46.a(this.a, nu2Var.a) && n46.a(this.b, nu2Var.b) && n46.a(this.c, nu2Var.c) && n46.a(this.d, nu2Var.d) && n46.a(this.e, nu2Var.e);
    }

    public final int hashCode() {
        Object obj = this.a;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        td1 td1Var = this.b;
        int hashCode2 = (hashCode + (td1Var == null ? 0 : td1Var.hashCode())) * 31;
        q15 q15Var = this.c;
        int hashCode3 = (hashCode2 + (q15Var == null ? 0 : q15Var.hashCode())) * 31;
        Object obj2 = this.d;
        int hashCode4 = (hashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.e;
        return hashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }

    public nu2(Object obj, td1 td1Var, q15 q15Var, Object obj2, Throwable th) {
        this.a = obj;
        this.b = td1Var;
        this.c = q15Var;
        this.d = obj2;
        this.e = th;
    }
}
