// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class u66 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y66 b;

    public /* synthetic */ u66(y66 y66Var, byte b) {
        this.a = b;
        this.b = y66Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        y66 y66Var = this.b;
        switch (b) {
            case 0:
                if (!y66Var.O) {
                    if (editable.toString().equals("0")) {
                        y66Var.G.setText("");
                        break;
                    } else {
                        try {
                            int parseInt = Integer.parseInt(editable.toString());
                            if (parseInt <= 100000) {
                                y66Var.Z(parseInt);
                                break;
                            } else {
                                y66Var.a0();
                                break;
                            }
                        } catch (NumberFormatException unused) {
                            y66Var.a0();
                            return;
                        }
                    }
                }
                break;
            default:
                yv3.l(editable, y66Var.L.getPaint().getFontMetricsInt(), false);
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
