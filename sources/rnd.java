// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class rnd extends qnd {
    public rnd() {
    }

    @Override // qnd, snd
    public void c(int i, u16 u16Var) {
        this.c.setInsets(bod.a(i), u16Var.d());
    }

    @Override // qnd, snd
    public void d(int i, u16 u16Var) {
        this.c.setInsetsIgnoringVisibility(bod.a(i), u16Var.d());
    }

    @Override // qnd, snd
    public void j(int i, boolean z) {
        this.c.setVisible(bod.a(i), z);
    }

    public rnd(cod codVar) {
        super(codVar);
    }
}
