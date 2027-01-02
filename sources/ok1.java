// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ok1 extends vk1 {
    public final vk1 a;
    public final vk1 b;

    public ok1(vk1 vk1Var, vk1 vk1Var2) {
        this.a = vk1Var;
        vk1Var2.getClass();
        this.b = vk1Var2;
    }

    @Override // vk1
    public final boolean b(char c) {
        return this.a.b(c) && this.b.b(c);
    }

    public final String toString() {
        return this.a + ".and(" + this.b + ")";
    }
}
