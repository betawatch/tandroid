// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class p96 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t96 b;

    public /* synthetic */ p96(t96 t96Var, byte b) {
        this.a = b;
        this.b = t96Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        t96 t96Var = this.b;
        switch (b) {
            case 0:
                if (!t96Var.O) {
                    if (editable.toString().equals("0")) {
                        t96Var.G.setText("");
                        break;
                    } else {
                        try {
                            int parseInt = Integer.parseInt(editable.toString());
                            if (parseInt <= 100000) {
                                t96Var.b0(parseInt);
                                break;
                            } else {
                                t96Var.c0();
                                break;
                            }
                        } catch (NumberFormatException unused) {
                            t96Var.c0();
                            return;
                        }
                    }
                }
                break;
            default:
                sx3.l(editable, t96Var.L.getPaint().getFontMetricsInt(), false);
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
