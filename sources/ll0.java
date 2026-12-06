// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class ll0 extends pn6 {
    @Override // pn6
    public final void e(pn6 pn6Var) {
        if (pn6Var instanceof ll0) {
            this.b = pn6Var;
        } else {
            eg6.i("Parent of block must also be block (can not be inline)");
        }
    }
}
