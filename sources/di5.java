// default package

import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class di5 extends ji0 {
    public final List d;
    public final long e;

    public di5(long j, List list) {
        super(0L, list.size() - 1);
        this.e = j;
        this.d = list;
    }

    @Override // fo6
    public final long F() {
        a();
        qi5 qi5Var = (qi5) this.d.get((int) this.c);
        return this.e + qi5Var.e + qi5Var.c;
    }

    @Override // fo6
    public final long i() {
        a();
        return this.e + ((qi5) this.d.get((int) this.c)).e;
    }
}
