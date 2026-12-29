// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class sc6 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wc6 b;

    public /* synthetic */ sc6(wc6 wc6Var, byte b) {
        this.a = b;
        this.b = wc6Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        wc6 wc6Var = this.b;
        switch (b) {
            case 0:
                if (!wc6Var.R) {
                    if (editable.toString().equals("0")) {
                        wc6Var.J.setText("");
                        break;
                    } else {
                        try {
                            int parseInt = Integer.parseInt(editable.toString());
                            if (parseInt <= 100000) {
                                wc6Var.j0(parseInt);
                                break;
                            } else {
                                wc6Var.k0();
                                break;
                            }
                        } catch (NumberFormatException unused) {
                            wc6Var.k0();
                            return;
                        }
                    }
                }
                break;
            default:
                oz3.l(editable, wc6Var.O.getPaint().getFontMetricsInt(), false);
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
