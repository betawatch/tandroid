// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class jud extends wud {
    public final transient wud r;

    public jud(wud wudVar) {
        super((byte) 4);
        this.r = wudVar;
    }

    @Override // wud, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        wud wudVar = this.r;
        pdf.a(i, wudVar.size());
        return wudVar.get((wudVar.size() - 1) - i);
    }

    @Override // wud, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.r.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r1.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // wud, java.util.List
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

    @Override // wud
    public final wud y() {
        return this.r;
    }

    @Override // wud, java.util.List
    /* renamed from: z */
    public final wud subList(int i, int i2) {
        wud wudVar = this.r;
        pdf.b(i, i2, wudVar.size());
        return wudVar.subList(wudVar.size() - i2, wudVar.size() - i).y();
    }
}
