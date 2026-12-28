// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class oc6 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sc6 b;

    public /* synthetic */ oc6(sc6 sc6Var, byte b) {
        this.a = b;
        this.b = sc6Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        sc6 sc6Var = this.b;
        switch (b) {
            case 0:
                if (!sc6Var.R) {
                    if (editable.toString().equals("0")) {
                        sc6Var.J.setText("");
                        break;
                    } else {
                        try {
                            int parseInt = Integer.parseInt(editable.toString());
                            if (parseInt <= 100000) {
                                sc6Var.j0(parseInt);
                                break;
                            } else {
                                sc6Var.k0();
                                break;
                            }
                        } catch (NumberFormatException unused) {
                            sc6Var.k0();
                            return;
                        }
                    }
                }
                break;
            default:
                nz3.l(editable, sc6Var.O.getPaint().getFontMetricsInt(), false);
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
