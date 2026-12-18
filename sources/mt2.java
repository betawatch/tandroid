// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class mt2 {
    public final Object a;
    public final wc1 b;
    public final n05 c;
    public final Object d;
    public final Throwable e;

    public /* synthetic */ mt2(Object obj, wc1 wc1Var, n05 n05Var, CancellationException cancellationException, int i) {
        this(obj, (i & 2) != 0 ? null : wc1Var, (i & 4) != 0 ? null : n05Var, (Object) null, (i & 16) != 0 ? null : cancellationException);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Throwable] */
    public static mt2 a(mt2 mt2Var, wc1 wc1Var, CancellationException cancellationException, int i) {
        Object obj = mt2Var.a;
        if ((i & 2) != 0) {
            wc1Var = mt2Var.b;
        }
        wc1 wc1Var2 = wc1Var;
        n05 n05Var = mt2Var.c;
        Object obj2 = mt2Var.d;
        CancellationException cancellationException2 = cancellationException;
        if ((i & 16) != 0) {
            cancellationException2 = mt2Var.e;
        }
        return new mt2(obj, wc1Var2, n05Var, obj2, cancellationException2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mt2)) {
            return false;
        }
        mt2 mt2Var = (mt2) obj;
        return j36.a(this.a, mt2Var.a) && j36.a(this.b, mt2Var.b) && j36.a(this.c, mt2Var.c) && j36.a(this.d, mt2Var.d) && j36.a(this.e, mt2Var.e);
    }

    public final int hashCode() {
        Object obj = this.a;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        wc1 wc1Var = this.b;
        int hashCode2 = (hashCode + (wc1Var == null ? 0 : wc1Var.hashCode())) * 31;
        n05 n05Var = this.c;
        int hashCode3 = (hashCode2 + (n05Var == null ? 0 : n05Var.hashCode())) * 31;
        Object obj2 = this.d;
        int hashCode4 = (hashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.e;
        return hashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }

    public mt2(Object obj, wc1 wc1Var, n05 n05Var, Object obj2, Throwable th) {
        this.a = obj;
        this.b = wc1Var;
        this.c = n05Var;
        this.d = obj2;
        this.e = th;
    }
}
