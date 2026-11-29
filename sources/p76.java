// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class p76 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t76 b;

    public /* synthetic */ p76(t76 t76Var, byte b) {
        this.a = b;
        this.b = t76Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        t76 t76Var = this.b;
        switch (b) {
            case 0:
                if (!t76Var.O) {
                    if (editable.toString().equals("0")) {
                        t76Var.G.setText("");
                        break;
                    } else {
                        try {
                            int parseInt = Integer.parseInt(editable.toString());
                            if (parseInt <= 100000) {
                                t76Var.b0(parseInt);
                                break;
                            } else {
                                t76Var.c0();
                                break;
                            }
                        } catch (NumberFormatException unused) {
                            t76Var.c0();
                            return;
                        }
                    }
                }
                break;
            default:
                uw3.l(editable, t76Var.L.getPaint().getFontMetricsInt(), false);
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
