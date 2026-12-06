// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class fa6 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ja6 b;

    public /* synthetic */ fa6(ja6 ja6Var, byte b) {
        this.a = b;
        this.b = ja6Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        ja6 ja6Var = this.b;
        switch (b) {
            case 0:
                if (!ja6Var.O) {
                    if (editable.toString().equals("0")) {
                        ja6Var.G.setText("");
                        break;
                    } else {
                        try {
                            int parseInt = Integer.parseInt(editable.toString());
                            if (parseInt <= 100000) {
                                ja6Var.b0(parseInt);
                                break;
                            } else {
                                ja6Var.c0();
                                break;
                            }
                        } catch (NumberFormatException unused) {
                            ja6Var.c0();
                            return;
                        }
                    }
                }
                break;
            default:
                yx3.l(editable, ja6Var.L.getPaint().getFontMetricsInt(), false);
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
