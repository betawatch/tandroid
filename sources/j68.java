// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class j68 extends bh9 {
    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        return true;
    }

    @Override // gh9
    public final int b() {
        return i68.a().size();
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        y58 y58Var = (y58) ci9Var.a;
        i68 i68Var = (i68) i68.a().get(i);
        y58Var.getClass();
        y58Var.setTypeface(i68Var.b());
        String str = i68Var.c;
        if (str == null) {
            str = fj6.N0(i68Var.b);
        }
        y58Var.setText(str);
    }
}
