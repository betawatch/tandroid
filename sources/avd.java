// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class avd extends nvd {
    public final transient nvd r;

    public avd(nvd nvdVar) {
        super((byte) 4);
        this.r = nvdVar;
    }

    @Override // nvd, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        nvd nvdVar = this.r;
        hef.a(i, nvdVar.size());
        return nvdVar.get((nvdVar.size() - 1) - i);
    }

    @Override // nvd, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.r.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r1.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // nvd, java.util.List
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

    @Override // nvd
    public final nvd y() {
        return this.r;
    }

    @Override // nvd, java.util.List
    /* renamed from: z */
    public final nvd subList(int i, int i2) {
        nvd nvdVar = this.r;
        hef.b(i, i2, nvdVar.size());
        return nvdVar.subList(nvdVar.size() - i2, nvdVar.size() - i).y();
    }
}
