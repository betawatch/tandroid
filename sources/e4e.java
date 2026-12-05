// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class e4e extends l4e {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ l4e e;

    public e4e(l4e l4eVar, int i, int i2) {
        this.e = l4eVar;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        mef.a(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // y3e
    public final int i() {
        return this.e.j() + this.c + this.d;
    }

    @Override // y3e
    public final int j() {
        return this.e.j() + this.c;
    }

    @Override // y3e
    public final Object[] l() {
        return this.e.l();
    }

    @Override // l4e, java.util.List
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final l4e subList(int i, int i2) {
        mef.b(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
