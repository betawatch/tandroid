// default package

import java.util.Iterator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class f0h extends uvg {
    public final transient Object s;

    public f0h(Object obj) {
        super((byte) 4);
        this.s = obj;
    }

    @Override // uvg
    public final fvg A() {
        Object[] objArr = {this.s};
        for (int i = 0; i < 1; i++) {
            ltg ltgVar = fvg.n;
            if (objArr[i] == null) {
                tag.j(dja.j(i, "at index "));
                return null;
            }
        }
        return fvg.A(1, objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.s.equals(obj);
    }

    @Override // uvg, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.s.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new nxg(this.s);
    }

    @Override // adg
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
        return tm6.p("[", this.s.toString(), "]");
    }

    @Override // adg
    public final ugf u() {
        return new nxg(this.s);
    }
}
