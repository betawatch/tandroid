// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class gu2 {
    public final Object a;
    public final od1 b;
    public final l15 c;
    public final Object d;
    public final Throwable e;

    public /* synthetic */ gu2(Object obj, od1 od1Var, l15 l15Var, CancellationException cancellationException, int i) {
        this(obj, (i & 2) != 0 ? null : od1Var, (i & 4) != 0 ? null : l15Var, (Object) null, (i & 16) != 0 ? null : cancellationException);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Throwable] */
    public static gu2 a(gu2 gu2Var, od1 od1Var, CancellationException cancellationException, int i) {
        Object obj = gu2Var.a;
        if ((i & 2) != 0) {
            od1Var = gu2Var.b;
        }
        od1 od1Var2 = od1Var;
        l15 l15Var = gu2Var.c;
        Object obj2 = gu2Var.d;
        CancellationException cancellationException2 = cancellationException;
        if ((i & 16) != 0) {
            cancellationException2 = gu2Var.e;
        }
        return new gu2(obj, od1Var2, l15Var, obj2, cancellationException2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gu2)) {
            return false;
        }
        gu2 gu2Var = (gu2) obj;
        return g46.a(this.a, gu2Var.a) && g46.a(this.b, gu2Var.b) && g46.a(this.c, gu2Var.c) && g46.a(this.d, gu2Var.d) && g46.a(this.e, gu2Var.e);
    }

    public final int hashCode() {
        Object obj = this.a;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        od1 od1Var = this.b;
        int hashCode2 = (hashCode + (od1Var == null ? 0 : od1Var.hashCode())) * 31;
        l15 l15Var = this.c;
        int hashCode3 = (hashCode2 + (l15Var == null ? 0 : l15Var.hashCode())) * 31;
        Object obj2 = this.d;
        int hashCode4 = (hashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.e;
        return hashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }

    public gu2(Object obj, od1 od1Var, l15 l15Var, Object obj2, Throwable th) {
        this.a = obj;
        this.b = od1Var;
        this.c = l15Var;
        this.d = obj2;
        this.e = th;
    }
}
