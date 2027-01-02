// default package

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class o84 implements TextWatcher {
    public boolean a;
    public final /* synthetic */ int b;
    public final /* synthetic */ m84 c;
    public final /* synthetic */ TextView[] d;
    public final /* synthetic */ mvb e;

    public o84(int i, m84 m84Var, TextView[] textViewArr, mvb mvbVar) {
        this.b = i;
        this.c = m84Var;
        this.d = textViewArr;
        this.e = mvbVar;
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
            m84 m84Var = this.c;
            pm.E3(m84Var);
            try {
                m84Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            this.a = false;
        }
        TextView[] textViewArr = this.d;
        if (textViewArr[0] != null) {
            if (editable.length() <= 0 && this.e != null) {
                z = false;
            }
            textViewArr[0].setText(md6.M0(z ? 2131751277 : 2131745852, null));
            textViewArr[0].setTextColor(eve.v0(null, z ? eve.B5 : eve.k7, false));
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
