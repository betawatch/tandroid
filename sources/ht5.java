// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class ht5 extends js5 {
    public final /* synthetic */ ss5 c;

    public ht5(ss5 ss5Var) {
        this.c = ss5Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ss5 ss5Var = this.c;
        switch (ss5Var.d) {
            case 0:
                uv7 uv7Var = ((ze9) ss5Var.e).e;
                w2f.j(i, uv7Var.c);
                return new tv7(uv7Var, i);
            default:
                uv7 uv7Var2 = ((ze9) ss5Var.e).e;
                w2f.j(i, uv7Var2.c);
                return uv7Var2.a[i];
        }
    }

    @Override // ds5
    public final boolean m() {
        return this.c.m();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.size();
    }
}
