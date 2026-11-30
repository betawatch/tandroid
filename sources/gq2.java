// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class gq2 {
    public final Object a;
    public final ta1 b;
    public final mt4 c;
    public final Object d;
    public final Throwable e;

    public /* synthetic */ gq2(Object obj, ta1 ta1Var, mt4 mt4Var, CancellationException cancellationException, int i) {
        this(obj, (i & 2) != 0 ? null : ta1Var, (i & 4) != 0 ? null : mt4Var, (Object) null, (i & 16) != 0 ? null : cancellationException);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Throwable] */
    public static gq2 a(gq2 gq2Var, ta1 ta1Var, CancellationException cancellationException, int i) {
        Object obj = gq2Var.a;
        if ((i & 2) != 0) {
            ta1Var = gq2Var.b;
        }
        ta1 ta1Var2 = ta1Var;
        mt4 mt4Var = gq2Var.c;
        Object obj2 = gq2Var.d;
        CancellationException cancellationException2 = cancellationException;
        if ((i & 16) != 0) {
            cancellationException2 = gq2Var.e;
        }
        return new gq2(obj, ta1Var2, mt4Var, obj2, cancellationException2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gq2)) {
            return false;
        }
        gq2 gq2Var = (gq2) obj;
        return xt5.a(this.a, gq2Var.a) && xt5.a(this.b, gq2Var.b) && xt5.a(this.c, gq2Var.c) && xt5.a(this.d, gq2Var.d) && xt5.a(this.e, gq2Var.e);
    }

    public final int hashCode() {
        Object obj = this.a;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        ta1 ta1Var = this.b;
        int hashCode2 = (hashCode + (ta1Var == null ? 0 : ta1Var.hashCode())) * 31;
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

    public gq2(Object obj, ta1 ta1Var, mt4 mt4Var, Object obj2, Throwable th) {
        this.a = obj;
        this.b = ta1Var;
        this.c = mt4Var;
        this.d = obj2;
        this.e = th;
    }
}
