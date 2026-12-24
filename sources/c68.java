// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class c68 extends ai9 {
    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        return true;
    }

    @Override // gi9
    public final int b() {
        return b68.a().size();
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        q58 q58Var = (q58) cj9Var.a;
        b68 b68Var = (b68) b68.a().get(i);
        q58Var.getClass();
        q58Var.setTypeface(b68Var.b());
        String str = b68Var.c;
        if (str == null) {
            str = wi6.N0(b68Var.b);
        }
        q58Var.setText(str);
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        q58 q58Var = new q58(viewGroup.getContext());
        q58Var.setLayoutParams(new oi9(-1, -2));
        return new lh9(q58Var);
    }
}
