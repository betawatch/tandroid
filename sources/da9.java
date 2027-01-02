// default package

import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class da9 extends xp5 {
    public static final da9 e = new da9(0, new Object[0]);
    public final transient Object[] c;
    public final transient int d;

    public da9(int i, Object[] objArr) {
        this.c = objArr;
        this.d = i;
    }

    @Override // xp5, tp5
    public final int g(int i, Object[] objArr) {
        Object[] objArr2 = this.c;
        int i2 = this.d;
        System.arraycopy(objArr2, 0, objArr, i, i2);
        return i + i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        d7i.j(i, this.d);
        Object obj = this.c[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // tp5
    public final Object[] h() {
        return this.c;
    }

    @Override // tp5
    public final int k() {
        return this.d;
    }

    @Override // tp5
    public final int l() {
        return 0;
    }

    @Override // tp5
    public final boolean m() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
