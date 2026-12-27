// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class dl1 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ el1 b;

    public /* synthetic */ dl1(el1 el1Var, byte b) {
        this.a = b;
        this.b = el1Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        cl1 cl1Var;
        switch (this.a) {
            case 0:
                el1 el1Var = this.b;
                r3b r3bVar = el1Var.a;
                if (r3bVar != null && el1Var.l0 == 0 && (cl1Var = el1Var.c) != null) {
                    r3bVar.a(cl1Var.a.length() > 0, true);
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
                el1 el1Var = this.b;
                el1Var.k0(el1Var.x.getText().toString());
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
