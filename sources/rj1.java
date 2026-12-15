// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class rj1 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sj1 b;

    public /* synthetic */ rj1(sj1 sj1Var, byte b) {
        this.a = b;
        this.b = sj1Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        qj1 qj1Var;
        switch (this.a) {
            case 0:
                sj1 sj1Var = this.b;
                eva evaVar = sj1Var.a;
                if (evaVar != null && sj1Var.i0 == 0 && (qj1Var = sj1Var.c) != null) {
                    evaVar.a(qj1Var.a.length() > 0, true);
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
                sj1 sj1Var = this.b;
                sj1Var.d0(sj1Var.x.getText().toString());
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
