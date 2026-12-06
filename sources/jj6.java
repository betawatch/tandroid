// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class jj6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uk6 b;

    public /* synthetic */ jj6(uk6 uk6Var, byte b) {
        this.a = b;
        this.b = uk6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uk6 uk6Var = this.b;
        switch (b) {
            case 0:
                uk6Var.N.m();
                break;
            case 1:
                uk6Var.O = null;
                uk6Var.P = null;
                uk6Var.o(true);
                uk6Var.e.n(null, null, uk6Var.f, null);
                kj1 kj1Var = uk6Var.n;
                d99 d99Var = uk6Var.K;
                kj1Var.setAnimation(d99Var);
                d99Var.I(0);
                uk6Var.M = true;
                break;
            case 2:
                uk6Var.M = true;
                break;
            default:
                EditTextBoldCursor editTextBoldCursor = uk6Var.c;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    ul.G3(editTextBoldCursor);
                    break;
                }
                break;
        }
    }
}
