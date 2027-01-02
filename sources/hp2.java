// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class hp2 {
    public final Object a;
    public final nb1 b;
    public final dt4 c;
    public final Object d;
    public final Throwable e;

    public /* synthetic */ hp2(Object obj, nb1 nb1Var, dt4 dt4Var, CancellationException cancellationException, int i) {
        this(obj, (i & 2) != 0 ? null : nb1Var, (i & 4) != 0 ? null : dt4Var, (Object) null, (i & 16) != 0 ? null : cancellationException);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Throwable] */
    public static hp2 a(hp2 hp2Var, nb1 nb1Var, CancellationException cancellationException, int i) {
        Object obj = hp2Var.a;
        if ((i & 2) != 0) {
            nb1Var = hp2Var.b;
        }
        nb1 nb1Var2 = nb1Var;
        dt4 dt4Var = hp2Var.c;
        Object obj2 = hp2Var.d;
        CancellationException cancellationException2 = cancellationException;
        if ((i & 16) != 0) {
            cancellationException2 = hp2Var.e;
        }
        return new hp2(obj, nb1Var2, dt4Var, obj2, cancellationException2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hp2)) {
            return false;
        }
        hp2 hp2Var = (hp2) obj;
        return mt5.a(this.a, hp2Var.a) && mt5.a(this.b, hp2Var.b) && mt5.a(this.c, hp2Var.c) && mt5.a(this.d, hp2Var.d) && mt5.a(this.e, hp2Var.e);
    }

    public final int hashCode() {
        Object obj = this.a;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        nb1 nb1Var = this.b;
        int hashCode2 = (hashCode + (nb1Var == null ? 0 : nb1Var.hashCode())) * 31;
        dt4 dt4Var = this.c;
        int hashCode3 = (hashCode2 + (dt4Var == null ? 0 : dt4Var.hashCode())) * 31;
        Object obj2 = this.d;
        int hashCode4 = (hashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.e;
        return hashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }

    public hp2(Object obj, nb1 nb1Var, dt4 dt4Var, Object obj2, Throwable th) {
        this.a = obj;
        this.b = nb1Var;
        this.c = dt4Var;
        this.d = obj2;
        this.e = th;
    }
}
