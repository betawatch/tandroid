// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class b76 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f76 b;

    public /* synthetic */ b76(f76 f76Var, byte b) {
        this.a = b;
        this.b = f76Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        f76 f76Var = this.b;
        switch (b) {
            case 0:
                if (!f76Var.R) {
                    if (editable.toString().equals("0")) {
                        f76Var.J.setText("");
                        break;
                    } else {
                        try {
                            int parseInt = Integer.parseInt(editable.toString());
                            if (parseInt <= 100000) {
                                f76Var.h0(parseInt);
                                break;
                            } else {
                                f76Var.i0();
                                break;
                            }
                        } catch (NumberFormatException unused) {
                            f76Var.i0();
                            return;
                        }
                    }
                }
                break;
            default:
                lw3.l(editable, f76Var.O.getPaint().getFontMetricsInt(), false);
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
