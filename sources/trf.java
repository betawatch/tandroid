// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class trf extends gsf {
    public final transient gsf r;

    public trf(gsf gsfVar) {
        super((byte) 4);
        this.r = gsfVar;
    }

    @Override // gsf, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        gsf gsfVar = this.r;
        sbh.a(i, gsfVar.size());
        return gsfVar.get((gsfVar.size() - 1) - i);
    }

    @Override // gsf, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.r.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r1.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // gsf, java.util.List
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

    @Override // gsf
    public final gsf y() {
        return this.r;
    }

    @Override // gsf, java.util.List
    /* renamed from: z */
    public final gsf subList(int i, int i2) {
        gsf gsfVar = this.r;
        sbh.b(i, i2, gsfVar.size());
        return gsfVar.subList(gsfVar.size() - i2, gsfVar.size() - i).y();
    }
}
