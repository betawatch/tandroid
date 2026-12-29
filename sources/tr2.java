// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class tr2 {
    public final Object a;
    public final ic1 b;
    public final nx4 c;
    public final Object d;
    public final Throwable e;

    public /* synthetic */ tr2(Object obj, ic1 ic1Var, nx4 nx4Var, CancellationException cancellationException, int i) {
        this(obj, (i & 2) != 0 ? null : ic1Var, (i & 4) != 0 ? null : nx4Var, (Object) null, (i & 16) != 0 ? null : cancellationException);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Throwable] */
    public static tr2 a(tr2 tr2Var, ic1 ic1Var, CancellationException cancellationException, int i) {
        Object obj = tr2Var.a;
        if ((i & 2) != 0) {
            ic1Var = tr2Var.b;
        }
        ic1 ic1Var2 = ic1Var;
        nx4 nx4Var = tr2Var.c;
        Object obj2 = tr2Var.d;
        CancellationException cancellationException2 = cancellationException;
        if ((i & 16) != 0) {
            cancellationException2 = tr2Var.e;
        }
        return new tr2(obj, ic1Var2, nx4Var, obj2, cancellationException2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tr2)) {
            return false;
        }
        tr2 tr2Var = (tr2) obj;
        return vy5.a(this.a, tr2Var.a) && vy5.a(this.b, tr2Var.b) && vy5.a(this.c, tr2Var.c) && vy5.a(this.d, tr2Var.d) && vy5.a(this.e, tr2Var.e);
    }

    public final int hashCode() {
        Object obj = this.a;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        ic1 ic1Var = this.b;
        int hashCode2 = (hashCode + (ic1Var == null ? 0 : ic1Var.hashCode())) * 31;
        nx4 nx4Var = this.c;
        int hashCode3 = (hashCode2 + (nx4Var == null ? 0 : nx4Var.hashCode())) * 31;
        Object obj2 = this.d;
        int hashCode4 = (hashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.e;
        return hashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }

    public tr2(Object obj, ic1 ic1Var, nx4 nx4Var, Object obj2, Throwable th) {
        this.a = obj;
        this.b = ic1Var;
        this.c = nx4Var;
        this.d = obj2;
        this.e = th;
    }
}
