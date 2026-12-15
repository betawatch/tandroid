// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class gc6 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kc6 b;

    public /* synthetic */ gc6(kc6 kc6Var, byte b) {
        this.a = b;
        this.b = kc6Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        kc6 kc6Var = this.b;
        switch (b) {
            case 0:
                if (!kc6Var.O) {
                    if (editable.toString().equals("0")) {
                        kc6Var.G.setText("");
                        break;
                    } else {
                        try {
                            int parseInt = Integer.parseInt(editable.toString());
                            if (parseInt <= 100000) {
                                kc6Var.c0(parseInt);
                                break;
                            } else {
                                kc6Var.d0();
                                break;
                            }
                        } catch (NumberFormatException unused) {
                            kc6Var.d0();
                            return;
                        }
                    }
                }
                break;
            default:
                oy3.l(editable, kc6Var.L.getPaint().getFontMetricsInt(), false);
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
