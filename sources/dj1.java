// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class dj1 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ej1 b;

    public /* synthetic */ dj1(ej1 ej1Var, byte b) {
        this.a = b;
        this.b = ej1Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        cj1 cj1Var;
        switch (this.a) {
            case 0:
                ej1 ej1Var = this.b;
                soa soaVar = ej1Var.a;
                if (soaVar != null && ej1Var.l0 == 0 && (cj1Var = ej1Var.c) != null) {
                    soaVar.a(cj1Var.a.length() > 0, true);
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
                ej1 ej1Var = this.b;
                ej1Var.j0(ej1Var.x.getText().toString());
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
