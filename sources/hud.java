// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class hud extends mud {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ mud e;

    public hud(mud mudVar, int i, int i2) {
        this.e = mudVar;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        uff.a(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // vtd
    public final int i() {
        return this.e.j() + this.c + this.d;
    }

    @Override // vtd
    public final int j() {
        return this.e.j() + this.c;
    }

    @Override // vtd
    public final boolean l() {
        return true;
    }

    @Override // vtd
    public final Object[] m() {
        return this.e.m();
    }

    @Override // mud, java.util.List
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public final mud subList(int i, int i2) {
        uff.c(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
