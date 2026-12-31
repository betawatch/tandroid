// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class c35 implements crf {
    public int a;
    public final /* synthetic */ w14 b;
    public final /* synthetic */ j35 c;

    public c35(j35 j35Var, w14 w14Var) {
        this.c = j35Var;
        this.b = w14Var;
        this.a = w14Var.getScrollX();
    }

    @Override // crf
    public final void b(float f, int i, int i2) {
        int scrollX = this.b.getScrollX();
        this.c.h(scrollX - this.a, 0);
        this.a = scrollX;
    }

    @Override // crf
    public final void c(int i) {
        this.c.g++;
    }

    @Override // crf
    public final void a(int i) {
    }
}
