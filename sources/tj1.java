// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class tj1 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uj1 b;

    public /* synthetic */ tj1(uj1 uj1Var, byte b) {
        this.a = b;
        this.b = uj1Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        sj1 sj1Var;
        switch (this.a) {
            case 0:
                uj1 uj1Var = this.b;
                pta ptaVar = uj1Var.a;
                if (ptaVar != null && uj1Var.l0 == 0 && (sj1Var = uj1Var.c) != null) {
                    ptaVar.a(sj1Var.a.length() > 0, true);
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
                uj1 uj1Var = this.b;
                uj1Var.k0(uj1Var.x.getText().toString());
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
