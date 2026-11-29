// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class cr2 {
    public final Object a;
    public final tb1 b;
    public final mt4 c;
    public final Object d;
    public final Throwable e;

    public /* synthetic */ cr2(Object obj, tb1 tb1Var, mt4 mt4Var, CancellationException cancellationException, int i) {
        this(obj, (i & 2) != 0 ? null : tb1Var, (i & 4) != 0 ? null : mt4Var, (Object) null, (i & 16) != 0 ? null : cancellationException);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Throwable] */
    public static cr2 a(cr2 cr2Var, tb1 tb1Var, CancellationException cancellationException, int i) {
        Object obj = cr2Var.a;
        if ((i & 2) != 0) {
            tb1Var = cr2Var.b;
        }
        tb1 tb1Var2 = tb1Var;
        mt4 mt4Var = cr2Var.c;
        Object obj2 = cr2Var.d;
        CancellationException cancellationException2 = cancellationException;
        if ((i & 16) != 0) {
            cancellationException2 = cr2Var.e;
        }
        return new cr2(obj, tb1Var2, mt4Var, obj2, cancellationException2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cr2)) {
            return false;
        }
        cr2 cr2Var = (cr2) obj;
        return pt5.a(this.a, cr2Var.a) && pt5.a(this.b, cr2Var.b) && pt5.a(this.c, cr2Var.c) && pt5.a(this.d, cr2Var.d) && pt5.a(this.e, cr2Var.e);
    }

    public final int hashCode() {
        Object obj = this.a;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        tb1 tb1Var = this.b;
        int hashCode2 = (hashCode + (tb1Var == null ? 0 : tb1Var.hashCode())) * 31;
        mt4 mt4Var = this.c;
        int hashCode3 = (hashCode2 + (mt4Var == null ? 0 : mt4Var.hashCode())) * 31;
        Object obj2 = this.d;
        int hashCode4 = (hashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.e;
        return hashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }

    public cr2(Object obj, tb1 tb1Var, mt4 mt4Var, Object obj2, Throwable th) {
        this.a = obj;
        this.b = tb1Var;
        this.c = mt4Var;
        this.d = obj2;
        this.e = th;
    }
}
