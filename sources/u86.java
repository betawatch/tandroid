// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class u86 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y86 b;

    public /* synthetic */ u86(y86 y86Var, byte b) {
        this.a = b;
        this.b = y86Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        y86 y86Var = this.b;
        switch (b) {
            case 0:
                if (!y86Var.O) {
                    if (editable.toString().equals("0")) {
                        y86Var.G.setText("");
                        break;
                    } else {
                        try {
                            int parseInt = Integer.parseInt(editable.toString());
                            if (parseInt <= 100000) {
                                y86Var.b0(parseInt);
                                break;
                            } else {
                                y86Var.c0();
                                break;
                            }
                        } catch (NumberFormatException unused) {
                            y86Var.c0();
                            return;
                        }
                    }
                }
                break;
            default:
                yw3.l(editable, y86Var.L.getPaint().getFontMetricsInt(), false);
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
