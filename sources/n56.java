// default package

import java.io.Serializable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class n56 implements qw4, Serializable {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public n56(int i) {
        this.a = i;
    }

    @Override // qw4
    public final int getArity() {
        return this.a;
    }

    public final String toString() {
        rh9.a.getClass();
        return sh9.a(this);
    }
}
