// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class o96 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s96 b;

    public /* synthetic */ o96(s96 s96Var, byte b) {
        this.a = b;
        this.b = s96Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        s96 s96Var = this.b;
        switch (b) {
            case 0:
                if (!s96Var.O) {
                    if (editable.toString().equals("0")) {
                        s96Var.G.setText("");
                        break;
                    } else {
                        try {
                            int parseInt = Integer.parseInt(editable.toString());
                            if (parseInt <= 100000) {
                                s96Var.b0(parseInt);
                                break;
                            } else {
                                s96Var.c0();
                                break;
                            }
                        } catch (NumberFormatException unused) {
                            s96Var.c0();
                            return;
                        }
                    }
                }
                break;
            default:
                sx3.l(editable, s96Var.L.getPaint().getFontMetricsInt(), false);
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
