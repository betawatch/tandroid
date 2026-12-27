// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class jtf extends gsf {
    public final /* synthetic */ ptf r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jtf(ptf ptfVar) {
        super((byte) 4);
        this.r = ptfVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        xtf xtfVar = this.r.s;
        return new AbstractMap.SimpleImmutableEntry(xtfVar.c.x.get(i), xtfVar.d.get(i));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.r.s.d.size();
    }
}
