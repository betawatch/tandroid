// default package

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class gc4 implements TextWatcher {
    public boolean a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ec4 c;
    public final /* synthetic */ TextView[] d;
    public final /* synthetic */ g0c e;

    public gc4(int i, ec4 ec4Var, TextView[] textViewArr, g0c g0cVar) {
        this.b = i;
        this.c = ec4Var;
        this.d = textViewArr;
        this.e = g0cVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        if (this.a) {
            return;
        }
        int length = editable.length();
        boolean z = true;
        int i = this.b;
        if (length > i) {
            this.a = true;
            editable.delete(i, editable.length());
            ec4 ec4Var = this.c;
            nm.E3(ec4Var);
            try {
                ec4Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            this.a = false;
        }
        TextView[] textViewArr = this.d;
        if (textViewArr[0] != null) {
            if (editable.length() <= 0 && this.e != null) {
                z = false;
            }
            textViewArr[0].setText(ki6.M0(z ? 2131751277 : 2131745885, null));
            textViewArr[0].setTextColor(aje.v0(null, z ? aje.B5 : aje.k7, false));
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
