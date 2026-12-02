// default package

import java.util.Iterator;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class jyd extends wtd {
    public final transient Object s;

    public jyd(Object obj) {
        super((byte) 4);
        this.s = obj;
    }

    @Override // wtd
    public final htd A() {
        Object[] objArr = {this.s};
        for (int i = 0; i < 1; i++) {
            nrd nrdVar = htd.n;
            if (objArr[i] == null) {
                h7d.j(dn9.k(i, "at index "));
                return null;
            }
        }
        return htd.A(1, objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.s.equals(obj);
    }

    @Override // wtd, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.s.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new qvd(this.s);
    }

    @Override // tad
    public final int p(Object[] objArr) {
        objArr[0] = this.s;
        return 1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return jg4.y("[", this.s.toString(), "]");
    }

    @Override // tad
    public final vfc u() {
        return new qvd(this.s);
    }
}
