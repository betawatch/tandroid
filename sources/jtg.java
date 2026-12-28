// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class jtg extends qtg {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ qtg e;

    public jtg(qtg qtgVar, int i, int i2) {
        this.e = qtgVar;
        this.c = i;
        this.d = i2;
    }

    @Override // dtg
    public final int g() {
        return this.e.h() + this.c + this.d;
    }

    @Override // java.util.List
    public final Object get(int i) {
        u4i.a(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // dtg
    public final int h() {
        return this.e.h() + this.c;
    }

    @Override // dtg
    public final Object[] l() {
        return this.e.l();
    }

    @Override // qtg, java.util.List
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final qtg subList(int i, int i2) {
        u4i.b(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
