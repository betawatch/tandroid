// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class rr2 {
    public final Object a;
    public final xb1 b;
    public final qv4 c;
    public final Object d;
    public final Throwable e;

    public /* synthetic */ rr2(Object obj, xb1 xb1Var, qv4 qv4Var, CancellationException cancellationException, int i) {
        this(obj, (i & 2) != 0 ? null : xb1Var, (i & 4) != 0 ? null : qv4Var, (Object) null, (i & 16) != 0 ? null : cancellationException);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Throwable] */
    public static rr2 a(rr2 rr2Var, xb1 xb1Var, CancellationException cancellationException, int i) {
        Object obj = rr2Var.a;
        if ((i & 2) != 0) {
            xb1Var = rr2Var.b;
        }
        xb1 xb1Var2 = xb1Var;
        qv4 qv4Var = rr2Var.c;
        Object obj2 = rr2Var.d;
        CancellationException cancellationException2 = cancellationException;
        if ((i & 16) != 0) {
            cancellationException2 = rr2Var.e;
        }
        return new rr2(obj, xb1Var2, qv4Var, obj2, cancellationException2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rr2)) {
            return false;
        }
        rr2 rr2Var = (rr2) obj;
        return dw5.a(this.a, rr2Var.a) && dw5.a(this.b, rr2Var.b) && dw5.a(this.c, rr2Var.c) && dw5.a(this.d, rr2Var.d) && dw5.a(this.e, rr2Var.e);
    }

    public final int hashCode() {
        Object obj = this.a;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        xb1 xb1Var = this.b;
        int hashCode2 = (hashCode + (xb1Var == null ? 0 : xb1Var.hashCode())) * 31;
        qv4 qv4Var = this.c;
        int hashCode3 = (hashCode2 + (qv4Var == null ? 0 : qv4Var.hashCode())) * 31;
        Object obj2 = this.d;
        int hashCode4 = (hashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.e;
        return hashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }

    public rr2(Object obj, xb1 xb1Var, qv4 qv4Var, Object obj2, Throwable th) {
        this.a = obj;
        this.b = xb1Var;
        this.c = qv4Var;
        this.d = obj2;
        this.e = th;
    }
}
