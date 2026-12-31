// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class f5h extends z4h {
    public static final f5h e = new f5h(0, new Object[0]);
    public final transient Object[] c;
    public final transient int d;

    public f5h(int i, Object[] objArr) {
        this.c = objArr;
        this.d = i;
    }

    @Override // z4h, m4h
    public final int c(Object[] objArr) {
        Object[] objArr2 = this.c;
        int i = this.d;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // m4h
    public final int g() {
        return this.d;
    }

    @Override // java.util.List
    public final Object get(int i) {
        jji.a(i, this.d);
        Object obj = this.c[i];
        obj.getClass();
        return obj;
    }

    @Override // m4h
    public final boolean k() {
        return false;
    }

    @Override // m4h
    public final Object[] l() {
        return this.c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
