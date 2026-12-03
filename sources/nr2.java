// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class nr2 {
    public final Object a;
    public final sb1 b;
    public final dv4 c;
    public final Object d;
    public final Throwable e;

    public /* synthetic */ nr2(Object obj, sb1 sb1Var, dv4 dv4Var, CancellationException cancellationException, int i) {
        this(obj, (i & 2) != 0 ? null : sb1Var, (i & 4) != 0 ? null : dv4Var, (Object) null, (i & 16) != 0 ? null : cancellationException);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Throwable] */
    public static nr2 a(nr2 nr2Var, sb1 sb1Var, CancellationException cancellationException, int i) {
        Object obj = nr2Var.a;
        if ((i & 2) != 0) {
            sb1Var = nr2Var.b;
        }
        sb1 sb1Var2 = sb1Var;
        dv4 dv4Var = nr2Var.c;
        Object obj2 = nr2Var.d;
        CancellationException cancellationException2 = cancellationException;
        if ((i & 16) != 0) {
            cancellationException2 = nr2Var.e;
        }
        return new nr2(obj, sb1Var2, dv4Var, obj2, cancellationException2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nr2)) {
            return false;
        }
        nr2 nr2Var = (nr2) obj;
        return qv5.a(this.a, nr2Var.a) && qv5.a(this.b, nr2Var.b) && qv5.a(this.c, nr2Var.c) && qv5.a(this.d, nr2Var.d) && qv5.a(this.e, nr2Var.e);
    }

    public final int hashCode() {
        Object obj = this.a;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        sb1 sb1Var = this.b;
        int hashCode2 = (hashCode + (sb1Var == null ? 0 : sb1Var.hashCode())) * 31;
        dv4 dv4Var = this.c;
        int hashCode3 = (hashCode2 + (dv4Var == null ? 0 : dv4Var.hashCode())) * 31;
        Object obj2 = this.d;
        int hashCode4 = (hashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.e;
        return hashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }

    public nr2(Object obj, sb1 sb1Var, dv4 dv4Var, Object obj2, Throwable th) {
        this.a = obj;
        this.b = sb1Var;
        this.c = dv4Var;
        this.d = obj2;
        this.e = th;
    }
}
