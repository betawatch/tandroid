// default package

import java.io.Serializable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class d26 implements ru4, Serializable {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public d26(int i) {
        this.a = i;
    }

    @Override // ru4
    public final int getArity() {
        return this.a;
    }

    public final String toString() {
        ld9.a.getClass();
        return md9.a(this);
    }
}
