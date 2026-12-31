// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class dq2 {
    public final Object a;
    public final tb1 b;
    public final xu4 c;
    public final Object d;
    public final Throwable e;

    public /* synthetic */ dq2(Object obj, tb1 tb1Var, xu4 xu4Var, CancellationException cancellationException, int i) {
        this(obj, (i & 2) != 0 ? null : tb1Var, (i & 4) != 0 ? null : xu4Var, (Object) null, (i & 16) != 0 ? null : cancellationException);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Throwable] */
    public static dq2 a(dq2 dq2Var, tb1 tb1Var, CancellationException cancellationException, int i) {
        Object obj = dq2Var.a;
        if ((i & 2) != 0) {
            tb1Var = dq2Var.b;
        }
        tb1 tb1Var2 = tb1Var;
        xu4 xu4Var = dq2Var.c;
        Object obj2 = dq2Var.d;
        CancellationException cancellationException2 = cancellationException;
        if ((i & 16) != 0) {
            cancellationException2 = dq2Var.e;
        }
        return new dq2(obj, tb1Var2, xu4Var, obj2, cancellationException2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dq2)) {
            return false;
        }
        dq2 dq2Var = (dq2) obj;
        return lv5.a(this.a, dq2Var.a) && lv5.a(this.b, dq2Var.b) && lv5.a(this.c, dq2Var.c) && lv5.a(this.d, dq2Var.d) && lv5.a(this.e, dq2Var.e);
    }

    public final int hashCode() {
        Object obj = this.a;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        tb1 tb1Var = this.b;
        int hashCode2 = (hashCode + (tb1Var == null ? 0 : tb1Var.hashCode())) * 31;
        xu4 xu4Var = this.c;
        int hashCode3 = (hashCode2 + (xu4Var == null ? 0 : xu4Var.hashCode())) * 31;
        Object obj2 = this.d;
        int hashCode4 = (hashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.e;
        return hashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }

    public dq2(Object obj, tb1 tb1Var, xu4 xu4Var, Object obj2, Throwable th) {
        this.a = obj;
        this.b = tb1Var;
        this.c = xu4Var;
        this.d = obj2;
        this.e = th;
    }
}
