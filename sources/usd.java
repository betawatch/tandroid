// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class usd extends htd {
    public final transient htd r;

    public usd(htd htdVar) {
        super((byte) 4);
        this.r = htdVar;
    }

    @Override // htd, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        htd htdVar = this.r;
        ybf.a(i, htdVar.size());
        return htdVar.get((htdVar.size() - 1) - i);
    }

    @Override // htd, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.r.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r1.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // htd, java.util.List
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

    @Override // htd
    public final htd y() {
        return this.r;
    }

    @Override // htd, java.util.List
    /* renamed from: z */
    public final htd subList(int i, int i2) {
        htd htdVar = this.r;
        ybf.b(i, i2, htdVar.size());
        return htdVar.subList(htdVar.size() - i2, htdVar.size() - i).y();
    }
}
