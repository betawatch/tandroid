// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class hwg extends fvg {
    public final /* synthetic */ nwg r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hwg(nwg nwgVar) {
        super((byte) 4);
        this.r = nwgVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        uwg uwgVar = this.r.s;
        return new AbstractMap.SimpleImmutableEntry(uwgVar.c.x.get(i), uwgVar.d.get(i));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.r.s.d.size();
    }
}
