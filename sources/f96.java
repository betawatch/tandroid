// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class f96 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i96 b;

    public /* synthetic */ f96(i96 i96Var, byte b) {
        this.a = b;
        this.b = i96Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        i96 i96Var = this.b;
        switch (b) {
            case 0:
                if (!i96Var.R) {
                    if (editable.toString().equals("0")) {
                        i96Var.J.setText("");
                        break;
                    } else {
                        try {
                            int parseInt = Integer.parseInt(editable.toString());
                            if (parseInt <= 100000) {
                                i96Var.i0(parseInt);
                                break;
                            } else {
                                i96Var.j0();
                                break;
                            }
                        } catch (NumberFormatException unused) {
                            i96Var.j0();
                            return;
                        }
                    }
                }
                break;
            default:
                wx3.l(editable, i96Var.O.getPaint().getFontMetricsInt(), false);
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
