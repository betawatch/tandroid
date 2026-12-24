// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class pu2 {
    public final Object a;
    public final vd1 b;
    public final s15 c;
    public final Object d;
    public final Throwable e;

    public /* synthetic */ pu2(Object obj, vd1 vd1Var, s15 s15Var, CancellationException cancellationException, int i) {
        this(obj, (i & 2) != 0 ? null : vd1Var, (i & 4) != 0 ? null : s15Var, (Object) null, (i & 16) != 0 ? null : cancellationException);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Throwable] */
    public static pu2 a(pu2 pu2Var, vd1 vd1Var, CancellationException cancellationException, int i) {
        Object obj = pu2Var.a;
        if ((i & 2) != 0) {
            vd1Var = pu2Var.b;
        }
        vd1 vd1Var2 = vd1Var;
        s15 s15Var = pu2Var.c;
        Object obj2 = pu2Var.d;
        CancellationException cancellationException2 = cancellationException;
        if ((i & 16) != 0) {
            cancellationException2 = pu2Var.e;
        }
        return new pu2(obj, vd1Var2, s15Var, obj2, cancellationException2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pu2)) {
            return false;
        }
        pu2 pu2Var = (pu2) obj;
        return q46.a(this.a, pu2Var.a) && q46.a(this.b, pu2Var.b) && q46.a(this.c, pu2Var.c) && q46.a(this.d, pu2Var.d) && q46.a(this.e, pu2Var.e);
    }

    public final int hashCode() {
        Object obj = this.a;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        vd1 vd1Var = this.b;
        int hashCode2 = (hashCode + (vd1Var == null ? 0 : vd1Var.hashCode())) * 31;
        s15 s15Var = this.c;
        int hashCode3 = (hashCode2 + (s15Var == null ? 0 : s15Var.hashCode())) * 31;
        Object obj2 = this.d;
        int hashCode4 = (hashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.e;
        return hashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }

    public pu2(Object obj, vd1 vd1Var, s15 s15Var, Object obj2, Throwable th) {
        this.a = obj;
        this.b = vd1Var;
        this.c = s15Var;
        this.d = obj2;
        this.e = th;
    }
}
