// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class jc6 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nc6 b;

    public /* synthetic */ jc6(nc6 nc6Var, byte b) {
        this.a = b;
        this.b = nc6Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        nc6 nc6Var = this.b;
        switch (b) {
            case 0:
                if (!nc6Var.O) {
                    if (editable.toString().equals("0")) {
                        nc6Var.G.setText("");
                        break;
                    } else {
                        try {
                            int parseInt = Integer.parseInt(editable.toString());
                            if (parseInt <= 100000) {
                                nc6Var.c0(parseInt);
                                break;
                            } else {
                                nc6Var.d0();
                                break;
                            }
                        } catch (NumberFormatException unused) {
                            nc6Var.d0();
                            return;
                        }
                    }
                }
                break;
            default:
                ry3.l(editable, nc6Var.L.getPaint().getFontMetricsInt(), false);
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
