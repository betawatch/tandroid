// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class sug extends fvg {
    public final transient fvg r;

    public sug(fvg fvgVar) {
        super((byte) 4);
        this.r = fvgVar;
    }

    @Override // fvg, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        fvg fvgVar = this.r;
        kji.a(i, fvgVar.size());
        return fvgVar.get((fvgVar.size() - 1) - i);
    }

    @Override // fvg, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.r.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r1.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // fvg, java.util.List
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

    @Override // fvg
    public final fvg y() {
        return this.r;
    }

    @Override // fvg, java.util.List
    /* renamed from: z */
    public final fvg subList(int i, int i2) {
        fvg fvgVar = this.r;
        kji.b(i, i2, fvgVar.size());
        return fvgVar.subList(fvgVar.size() - i2, fvgVar.size() - i).y();
    }
}
