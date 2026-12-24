// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class fs2 {
    public final Object a;
    public final cc1 b;
    public final qw4 c;
    public final Object d;
    public final Throwable e;

    public /* synthetic */ fs2(Object obj, cc1 cc1Var, qw4 qw4Var, CancellationException cancellationException, int i) {
        this(obj, (i & 2) != 0 ? null : cc1Var, (i & 4) != 0 ? null : qw4Var, (Object) null, (i & 16) != 0 ? null : cancellationException);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Throwable] */
    public static fs2 a(fs2 fs2Var, cc1 cc1Var, CancellationException cancellationException, int i) {
        Object obj = fs2Var.a;
        if ((i & 2) != 0) {
            cc1Var = fs2Var.b;
        }
        cc1 cc1Var2 = cc1Var;
        qw4 qw4Var = fs2Var.c;
        Object obj2 = fs2Var.d;
        CancellationException cancellationException2 = cancellationException;
        if ((i & 16) != 0) {
            cancellationException2 = fs2Var.e;
        }
        return new fs2(obj, cc1Var2, qw4Var, obj2, cancellationException2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fs2)) {
            return false;
        }
        fs2 fs2Var = (fs2) obj;
        return ry5.a(this.a, fs2Var.a) && ry5.a(this.b, fs2Var.b) && ry5.a(this.c, fs2Var.c) && ry5.a(this.d, fs2Var.d) && ry5.a(this.e, fs2Var.e);
    }

    public final int hashCode() {
        Object obj = this.a;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        cc1 cc1Var = this.b;
        int hashCode2 = (hashCode + (cc1Var == null ? 0 : cc1Var.hashCode())) * 31;
        qw4 qw4Var = this.c;
        int hashCode3 = (hashCode2 + (qw4Var == null ? 0 : qw4Var.hashCode())) * 31;
        Object obj2 = this.d;
        int hashCode4 = (hashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.e;
        return hashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }

    public fs2(Object obj, cc1 cc1Var, qw4 qw4Var, Object obj2, Throwable th) {
        this.a = obj;
        this.b = cc1Var;
        this.c = qw4Var;
        this.d = obj2;
        this.e = th;
    }
}
