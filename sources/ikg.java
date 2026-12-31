// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ikg extends skg {
    public final transient skg r;

    public ikg(skg skgVar) {
        super((byte) 3);
        this.r = skgVar;
    }

    @Override // skg, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        skg skgVar = this.r;
        ami.a(i, skgVar.size());
        return skgVar.get((skgVar.size() - 1) - i);
    }

    @Override // skg, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.r.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r1.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // skg, java.util.List
    public final int lastIndexOf(Object obj) {
        int indexOf = this.r.indexOf(obj);
        if (indexOf >= 0) {
            return (r1.size() - 1) - indexOf;
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.r.size();
    }

    @Override // skg
    public final skg y() {
        return this.r;
    }

    @Override // skg, java.util.List
    /* renamed from: z */
    public final skg subList(int i, int i2) {
        skg skgVar = this.r;
        ami.b(i, i2, skgVar.size());
        return skgVar.subList(skgVar.size() - i2, skgVar.size() - i).y();
    }
}
