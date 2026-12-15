// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ic6 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mc6 b;

    public /* synthetic */ ic6(mc6 mc6Var, byte b) {
        this.a = b;
        this.b = mc6Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        mc6 mc6Var = this.b;
        switch (b) {
            case 0:
                if (!mc6Var.O) {
                    if (editable.toString().equals("0")) {
                        mc6Var.G.setText("");
                        break;
                    } else {
                        try {
                            int parseInt = Integer.parseInt(editable.toString());
                            if (parseInt <= 100000) {
                                mc6Var.c0(parseInt);
                                break;
                            } else {
                                mc6Var.d0();
                                break;
                            }
                        } catch (NumberFormatException unused) {
                            mc6Var.d0();
                            return;
                        }
                    }
                }
                break;
            default:
                qy3.l(editable, mc6Var.L.getPaint().getFontMetricsInt(), false);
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
