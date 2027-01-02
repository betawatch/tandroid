// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class hsg extends msg {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ msg e;

    public hsg(msg msgVar, int i, int i2) {
        this.e = msgVar;
        this.c = i;
        this.d = i2;
    }

    @Override // vrg
    public final int g() {
        return this.e.h() + this.c + this.d;
    }

    @Override // java.util.List
    public final Object get(int i) {
        yii.a(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // vrg
    public final int h() {
        return this.e.h() + this.c;
    }

    @Override // vrg
    public final boolean l() {
        return true;
    }

    @Override // vrg
    public final Object[] m() {
        return this.e.m();
    }

    @Override // msg, java.util.List
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public final msg subList(int i, int i2) {
        yii.c(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
