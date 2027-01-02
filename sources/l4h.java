// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class l4h extends s4h {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ s4h e;

    public l4h(s4h s4hVar, int i, int i2) {
        this.e = s4hVar;
        this.c = i;
        this.d = i2;
    }

    @Override // f4h
    public final int g() {
        return this.e.h() + this.c + this.d;
    }

    @Override // java.util.List
    public final Object get(int i) {
        uki.a(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // f4h
    public final int h() {
        return this.e.h() + this.c;
    }

    @Override // f4h
    public final Object[] l() {
        return this.e.l();
    }

    @Override // s4h, java.util.List
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final s4h subList(int i, int i2) {
        uki.b(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
