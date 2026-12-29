// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class uj1 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vj1 b;

    public /* synthetic */ uj1(vj1 vj1Var, byte b) {
        this.a = b;
        this.b = vj1Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        tj1 tj1Var;
        switch (this.a) {
            case 0:
                vj1 vj1Var = this.b;
                jva jvaVar = vj1Var.a;
                if (jvaVar != null && vj1Var.l0 == 0 && (tj1Var = vj1Var.c) != null) {
                    jvaVar.a(tj1Var.a.length() > 0, true);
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
                vj1 vj1Var = this.b;
                vj1Var.k0(vj1Var.x.getText().toString());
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
