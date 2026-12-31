// default package

import j$.util.Objects;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class cvg extends tsg {
    public static final cvg e = new cvg(0, new Object[0]);
    public final transient Object[] c;
    public final transient int d;

    public cvg(int i, Object[] objArr) {
        this.c = objArr;
        this.d = i;
    }

    @Override // tsg, csg
    public final int c(Object[] objArr) {
        Object[] objArr2 = this.c;
        int i = this.d;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // csg
    public final int g() {
        return this.d;
    }

    @Override // java.util.List
    public final Object get(int i) {
        bgi.a(i, this.d);
        Object obj = this.c[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // csg
    public final int h() {
        return 0;
    }

    @Override // csg
    public final boolean l() {
        return false;
    }

    @Override // csg
    public final Object[] m() {
        return this.c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
