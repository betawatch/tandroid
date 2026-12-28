// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class q48 extends jf9 {
    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        return true;
    }

    @Override // of9
    public final int b() {
        return p48.a().size();
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        f48 f48Var = (f48) kg9Var.a;
        p48 p48Var = (p48) p48.a().get(i);
        f48Var.getClass();
        f48Var.setTypeface(p48Var.b());
        String str = p48Var.c;
        if (str == null) {
            str = ki6.N0(p48Var.b);
        }
        f48Var.setText(str);
    }
}
