// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class jz7 extends z79 {
    @Override // z79
    public final boolean D(z89 z89Var) {
        return true;
    }

    @Override // d89
    public final int b() {
        return iz7.a().size();
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        yy7 yy7Var = (yy7) z89Var.a;
        iz7 iz7Var = (iz7) iz7.a().get(i);
        yy7Var.getClass();
        yy7Var.setTypeface(iz7Var.b());
        String str = iz7Var.c;
        if (str == null) {
            str = md6.N0(iz7Var.b);
        }
        yy7Var.setText(str);
    }
}
