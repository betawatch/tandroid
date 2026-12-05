// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class pjd extends zjd {
    public final transient zjd r;

    public pjd(zjd zjdVar) {
        super((byte) 3);
        this.r = zjdVar;
    }

    @Override // zjd, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        zjd zjdVar = this.r;
        jhf.a(i, zjdVar.size());
        return zjdVar.get((zjdVar.size() - 1) - i);
    }

    @Override // zjd, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.r.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r1.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // zjd, java.util.List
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

    @Override // zjd
    public final zjd y() {
        return this.r;
    }

    @Override // zjd, java.util.List
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public final zjd subList(int i, int i2) {
        zjd zjdVar = this.r;
        jhf.b(i, i2, zjdVar.size());
        return zjdVar.subList(zjdVar.size() - i2, zjdVar.size() - i).y();
    }
}
