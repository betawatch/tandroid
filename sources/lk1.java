// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class lk1 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mk1 b;

    public /* synthetic */ lk1(mk1 mk1Var, byte b) {
        this.a = b;
        this.b = mk1Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        kk1 kk1Var;
        switch (this.a) {
            case 0:
                mk1 mk1Var = this.b;
                c3b c3bVar = mk1Var.a;
                if (c3bVar != null && mk1Var.l0 == 0 && (kk1Var = mk1Var.c) != null) {
                    c3bVar.a(kk1Var.a.length() > 0, true);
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
                mk1 mk1Var = this.b;
                mk1Var.j0(mk1Var.x.getText().toString());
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
