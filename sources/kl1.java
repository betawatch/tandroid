// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class kl1 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ll1 b;

    public /* synthetic */ kl1(ll1 ll1Var, byte b) {
        this.a = b;
        this.b = ll1Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        jl1 jl1Var;
        switch (this.a) {
            case 0:
                ll1 ll1Var = this.b;
                y4b y4bVar = ll1Var.a;
                if (y4bVar != null && ll1Var.l0 == 0 && (jl1Var = ll1Var.c) != null) {
                    y4bVar.a(jl1Var.a.length() > 0, true);
                    break;
                }
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.a) {
            case 0:
                break;
            default:
                ll1 ll1Var = this.b;
                ll1Var.j0(ll1Var.x.getText().toString());
                break;
        }
    }

    private final void a(Editable editable) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }
}
