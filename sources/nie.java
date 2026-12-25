// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class nie extends uie {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ uie e;

    public nie(uie uieVar, int i, int i2) {
        this.e = uieVar;
        this.c = i;
        this.d = i2;
    }

    @Override // hie
    public final int g() {
        return this.e.h() + this.c + this.d;
    }

    @Override // java.util.List
    public final Object get(int i) {
        gtf.a(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // hie
    public final int h() {
        return this.e.h() + this.c;
    }

    @Override // hie
    public final Object[] l() {
        return this.e.l();
    }

    @Override // uie, java.util.List
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final uie subList(int i, int i2) {
        gtf.b(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
