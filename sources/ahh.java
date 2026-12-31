// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ahh extends ghh {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ ghh w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ahh(ghh ghhVar, int i, int i2) {
        super((byte) 5);
        this.w = ghhVar;
        this.r = i;
        this.s = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        vji.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // edg
    public final int q() {
        return this.w.s() + this.r + this.s;
    }

    @Override // edg
    public final int s() {
        return this.w.s() + this.r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // edg
    public final Object[] x() {
        return this.w.x();
    }

    @Override // ghh, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final ghh subList(int i, int i2) {
        vji.c(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
