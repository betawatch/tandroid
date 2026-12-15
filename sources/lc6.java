// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class lc6 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pc6 b;

    public /* synthetic */ lc6(pc6 pc6Var, byte b) {
        this.a = b;
        this.b = pc6Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        pc6 pc6Var = this.b;
        switch (b) {
            case 0:
                if (!pc6Var.O) {
                    if (editable.toString().equals("0")) {
                        pc6Var.G.setText("");
                        break;
                    } else {
                        try {
                            int parseInt = Integer.parseInt(editable.toString());
                            if (parseInt <= 100000) {
                                pc6Var.c0(parseInt);
                                break;
                            } else {
                                pc6Var.d0();
                                break;
                            }
                        } catch (NumberFormatException unused) {
                            pc6Var.d0();
                            return;
                        }
                    }
                }
                break;
            default:
                ry3.l(editable, pc6Var.L.getPaint().getFontMetricsInt(), false);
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
