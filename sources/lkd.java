// default package

import java.io.Serializable;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class lkd extends n3 implements Serializable {
    public final Object b;
    public final m3 c;

    public lkd(Object obj, m3 m3Var) {
        super((byte) 2, false);
        this.b = obj;
        this.c = m3Var;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.b;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.c;
    }

    @Override // n3, java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }
}
