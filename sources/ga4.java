// default package

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ga4 implements TextWatcher {
    public boolean a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ea4 c;
    public final /* synthetic */ TextView[] d;
    public final /* synthetic */ uxb e;

    public ga4(int i, ea4 ea4Var, TextView[] textViewArr, uxb uxbVar) {
        this.b = i;
        this.c = ea4Var;
        this.d = textViewArr;
        this.e = uxbVar;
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
            ea4 ea4Var = this.c;
            pm.E3(ea4Var);
            try {
                ea4Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            this.a = false;
        }
        TextView[] textViewArr = this.d;
        if (textViewArr[0] != null) {
            if (editable.length() <= 0 && this.e != null) {
                z = false;
            }
            textViewArr[0].setText(rf6.M0(z ? 2131751277 : 2131745852, null));
            textViewArr[0].setTextColor(ave.v0(null, z ? ave.B5 : ave.k7, false));
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
