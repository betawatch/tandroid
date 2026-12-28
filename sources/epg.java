// default package

import java.util.Iterator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class epg extends skg {
    public final transient Object s;

    public epg(Object obj) {
        super((byte) 4);
        this.s = obj;
    }

    @Override // skg
    public final dkg A() {
        Object[] objArr = {this.s};
        for (int i = 0; i < 1; i++) {
            jig jigVar = dkg.n;
            if (objArr[i] == null) {
                i1g.h(emb.j(i, "at index "));
                return null;
            }
        }
        return dkg.A(1, objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.s.equals(obj);
    }

    @Override // skg, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.s.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new mmg(this.s);
    }

    @Override // u1g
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
        return ss6.o("[", this.s.toString(), "]");
    }

    @Override // u1g
    public final b5f u() {
        return new mmg(this.s);
    }
}
