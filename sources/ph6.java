// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ph6 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ th6 b;

    public /* synthetic */ ph6(th6 th6Var, byte b) {
        this.a = b;
        this.b = th6Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        th6 th6Var = this.b;
        switch (b) {
            case 0:
                if (!th6Var.R) {
                    if (editable.toString().equals("0")) {
                        th6Var.J.setText("");
                        break;
                    } else {
                        try {
                            int parseInt = Integer.parseInt(editable.toString());
                            if (parseInt <= 100000) {
                                th6Var.i0(parseInt);
                                break;
                            } else {
                                th6Var.j0();
                                break;
                            }
                        } catch (NumberFormatException unused) {
                            th6Var.j0();
                            return;
                        }
                    }
                }
                break;
            default:
                m14.l(editable, th6Var.O.getPaint().getFontMetricsInt(), false);
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    private final void a(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }
}
