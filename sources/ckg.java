// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ckg extends mkg {
    public final transient mkg r;

    public ckg(mkg mkgVar) {
        super((byte) 3);
        this.r = mkgVar;
    }

    @Override // mkg, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        mkg mkgVar = this.r;
        ini.a(i, mkgVar.size());
        return mkgVar.get((mkgVar.size() - 1) - i);
    }

    @Override // mkg, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.r.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r1.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // mkg, java.util.List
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

    @Override // mkg
    public final mkg y() {
        return this.r;
    }

    @Override // mkg, java.util.List
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public final mkg subList(int i, int i2) {
        mkg mkgVar = this.r;
        ini.b(i, i2, mkgVar.size());
        return mkgVar.subList(mkgVar.size() - i2, mkgVar.size() - i).y();
    }
}
