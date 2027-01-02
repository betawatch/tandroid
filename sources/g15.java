// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class g15 implements brf {
    public int a;
    public final /* synthetic */ g04 b;
    public final /* synthetic */ n15 c;

    public g15(n15 n15Var, g04 g04Var) {
        this.c = n15Var;
        this.b = g04Var;
        this.a = g04Var.getScrollX();
    }

    @Override // brf
    public final void b(float f, int i, int i2) {
        int scrollX = this.b.getScrollX();
        this.c.h(scrollX - this.a, 0);
        this.a = scrollX;
    }

    @Override // brf
    public final void c(int i) {
        this.c.g++;
    }

    @Override // brf
    public final void a(int i) {
    }
}
