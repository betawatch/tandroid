// default package

import java.io.Serializable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class f16 implements ut4, Serializable {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public f16(int i) {
        this.a = i;
    }

    @Override // ut4
    public final int getArity() {
        return this.a;
    }

    public final String toString() {
        hc9.a.getClass();
        return ic9.a(this);
    }
}
