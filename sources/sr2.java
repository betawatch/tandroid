// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class sr2 {
    public final Object a;
    public final hc1 b;
    public final mx4 c;
    public final Object d;
    public final Throwable e;

    public /* synthetic */ sr2(Object obj, hc1 hc1Var, mx4 mx4Var, CancellationException cancellationException, int i) {
        this(obj, (i & 2) != 0 ? null : hc1Var, (i & 4) != 0 ? null : mx4Var, (Object) null, (i & 16) != 0 ? null : cancellationException);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Throwable] */
    public static sr2 a(sr2 sr2Var, hc1 hc1Var, CancellationException cancellationException, int i) {
        Object obj = sr2Var.a;
        if ((i & 2) != 0) {
            hc1Var = sr2Var.b;
        }
        hc1 hc1Var2 = hc1Var;
        mx4 mx4Var = sr2Var.c;
        Object obj2 = sr2Var.d;
        CancellationException cancellationException2 = cancellationException;
        if ((i & 16) != 0) {
            cancellationException2 = sr2Var.e;
        }
        return new sr2(obj, hc1Var2, mx4Var, obj2, cancellationException2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sr2)) {
            return false;
        }
        sr2 sr2Var = (sr2) obj;
        return uy5.a(this.a, sr2Var.a) && uy5.a(this.b, sr2Var.b) && uy5.a(this.c, sr2Var.c) && uy5.a(this.d, sr2Var.d) && uy5.a(this.e, sr2Var.e);
    }

    public final int hashCode() {
        Object obj = this.a;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        hc1 hc1Var = this.b;
        int hashCode2 = (hashCode + (hc1Var == null ? 0 : hc1Var.hashCode())) * 31;
        mx4 mx4Var = this.c;
        int hashCode3 = (hashCode2 + (mx4Var == null ? 0 : mx4Var.hashCode())) * 31;
        Object obj2 = this.d;
        int hashCode4 = (hashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.e;
        return hashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }

    public sr2(Object obj, hc1 hc1Var, mx4 mx4Var, Object obj2, Throwable th) {
        this.a = obj;
        this.b = hc1Var;
        this.c = mx4Var;
        this.d = obj2;
        this.e = th;
    }
}
