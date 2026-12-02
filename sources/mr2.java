// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class mr2 {
    public final Object a;
    public final rb1 b;
    public final cv4 c;
    public final Object d;
    public final Throwable e;

    public /* synthetic */ mr2(Object obj, rb1 rb1Var, cv4 cv4Var, CancellationException cancellationException, int i) {
        this(obj, (i & 2) != 0 ? null : rb1Var, (i & 4) != 0 ? null : cv4Var, (Object) null, (i & 16) != 0 ? null : cancellationException);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Throwable] */
    public static mr2 a(mr2 mr2Var, rb1 rb1Var, CancellationException cancellationException, int i) {
        Object obj = mr2Var.a;
        if ((i & 2) != 0) {
            rb1Var = mr2Var.b;
        }
        rb1 rb1Var2 = rb1Var;
        cv4 cv4Var = mr2Var.c;
        Object obj2 = mr2Var.d;
        CancellationException cancellationException2 = cancellationException;
        if ((i & 16) != 0) {
            cancellationException2 = mr2Var.e;
        }
        return new mr2(obj, rb1Var2, cv4Var, obj2, cancellationException2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mr2)) {
            return false;
        }
        mr2 mr2Var = (mr2) obj;
        return pv5.a(this.a, mr2Var.a) && pv5.a(this.b, mr2Var.b) && pv5.a(this.c, mr2Var.c) && pv5.a(this.d, mr2Var.d) && pv5.a(this.e, mr2Var.e);
    }

    public final int hashCode() {
        Object obj = this.a;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        rb1 rb1Var = this.b;
        int hashCode2 = (hashCode + (rb1Var == null ? 0 : rb1Var.hashCode())) * 31;
        cv4 cv4Var = this.c;
        int hashCode3 = (hashCode2 + (cv4Var == null ? 0 : cv4Var.hashCode())) * 31;
        Object obj2 = this.d;
        int hashCode4 = (hashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.e;
        return hashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }

    public mr2(Object obj, rb1 rb1Var, cv4 cv4Var, Object obj2, Throwable th) {
        this.a = obj;
        this.b = rb1Var;
        this.c = cv4Var;
        this.d = obj2;
        this.e = th;
    }
}
