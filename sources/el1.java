// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class el1 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fl1 b;

    public /* synthetic */ el1(fl1 fl1Var, byte b) {
        this.a = b;
        this.b = fl1Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        dl1 dl1Var;
        switch (this.a) {
            case 0:
                fl1 fl1Var = this.b;
                q4b q4bVar = fl1Var.a;
                if (q4bVar != null && fl1Var.l0 == 0 && (dl1Var = fl1Var.c) != null) {
                    q4bVar.a(dl1Var.a.length() > 0, true);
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
                fl1 fl1Var = this.b;
                fl1Var.k0(fl1Var.x.getText().toString());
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
