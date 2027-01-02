// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class iq7 implements fq7 {
    public final jq7 a;
    public final WeakReference b;
    public final int c;

    public iq7(jq7 jq7Var, fq7 fq7Var) {
        this.a = jq7Var;
        this.b = new WeakReference(fq7Var);
        this.c = System.identityHashCode(fq7Var);
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        fq7 fq7Var = (fq7) this.b.get();
        if (fq7Var != null) {
            fq7Var.didReceivedNotification(i, i2, objArr);
        } else {
            this.a.n(this, i);
        }
    }

    public final boolean equals(Object obj) {
        fq7 fq7Var;
        if (this != obj) {
            return (obj instanceof iq7) && (fq7Var = (fq7) this.b.get()) != null && fq7Var == ((iq7) obj).b.get();
        }
        return true;
    }

    public final int hashCode() {
        return this.c;
    }
}
