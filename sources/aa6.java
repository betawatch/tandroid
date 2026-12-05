// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class aa6 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ea6 b;

    public /* synthetic */ aa6(ea6 ea6Var, byte b) {
        this.a = b;
        this.b = ea6Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        ea6 ea6Var = this.b;
        switch (b) {
            case 0:
                if (!ea6Var.O) {
                    if (editable.toString().equals("0")) {
                        ea6Var.G.setText("");
                        break;
                    } else {
                        try {
                            int parseInt = Integer.parseInt(editable.toString());
                            if (parseInt <= 100000) {
                                ea6Var.b0(parseInt);
                                break;
                            } else {
                                ea6Var.c0();
                                break;
                            }
                        } catch (NumberFormatException unused) {
                            ea6Var.c0();
                            return;
                        }
                    }
                }
                break;
            default:
                ux3.l(editable, ea6Var.L.getPaint().getFontMetricsInt(), false);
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
