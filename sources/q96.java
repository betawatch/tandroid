// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class q96 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u96 b;

    public /* synthetic */ q96(u96 u96Var, byte b) {
        this.a = b;
        this.b = u96Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        u96 u96Var = this.b;
        switch (b) {
            case 0:
                if (!u96Var.O) {
                    if (editable.toString().equals("0")) {
                        u96Var.G.setText("");
                        break;
                    } else {
                        try {
                            int parseInt = Integer.parseInt(editable.toString());
                            if (parseInt <= 100000) {
                                u96Var.b0(parseInt);
                                break;
                            } else {
                                u96Var.c0();
                                break;
                            }
                        } catch (NumberFormatException unused) {
                            u96Var.c0();
                            return;
                        }
                    }
                }
                break;
            default:
                tx3.l(editable, u96Var.L.getPaint().getFontMetricsInt(), false);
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
