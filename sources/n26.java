// default package

import java.io.Serializable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class n26 implements fv4, Serializable {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public n26(int i) {
        this.a = i;
    }

    @Override // fv4
    public final int getArity() {
        return this.a;
    }

    public final String toString() {
        fd9.a.getClass();
        return gd9.a(this);
    }
}
