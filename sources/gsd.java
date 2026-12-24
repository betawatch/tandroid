// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class gsd extends hsd {
    public final transient int r;
    public final transient int s;
    public final /* synthetic */ hsd w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gsd(hsd hsdVar, int i, int i2) {
        super((byte) 0);
        this.w = hsdVar;
        this.r = i;
        this.s = i2;
    }

    @Override // esd
    public final int g() {
        return this.w.h() + this.r + this.s;
    }

    @Override // java.util.List
    public final Object get(int i) {
        gsf.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override // esd
    public final int h() {
        return this.w.h() + this.r;
    }

    @Override // esd
    public final Object[] k() {
        return this.w.k();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.s;
    }

    @Override // hsd, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final hsd subList(int i, int i2) {
        gsf.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
