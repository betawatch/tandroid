// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class lb6 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pb6 b;

    public /* synthetic */ lb6(pb6 pb6Var, byte b) {
        this.a = b;
        this.b = pb6Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        pb6 pb6Var = this.b;
        switch (b) {
            case 0:
                if (!pb6Var.O) {
                    if (editable.toString().equals("0")) {
                        pb6Var.G.setText("");
                        break;
                    } else {
                        try {
                            int parseInt = Integer.parseInt(editable.toString());
                            if (parseInt <= 100000) {
                                pb6Var.b0(parseInt);
                                break;
                            } else {
                                pb6Var.c0();
                                break;
                            }
                        } catch (NumberFormatException unused) {
                            pb6Var.c0();
                            return;
                        }
                    }
                }
                break;
            default:
                dy3.l(editable, pb6Var.L.getPaint().getFontMetricsInt(), false);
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
