// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class cm0 extends an6 {
    @Override // an6
    public final void e(an6 an6Var) {
        if (an6Var instanceof cm0) {
            this.b = an6Var;
        } else {
            qf6.j("Parent of block must also be block (can not be inline)");
        }
    }
}
