// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class d69 implements TextView.OnEditorActionListener {
    public final /* synthetic */ n52 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ j69 c;
    public final /* synthetic */ TextView d;
    public final /* synthetic */ iv0 e;
    public final /* synthetic */ pic f;
    public final /* synthetic */ pd[] g;
    public final /* synthetic */ View h;

    public d69(n52 n52Var, int i, j69 j69Var, TextView textView, iv0 iv0Var, pic picVar, pd[] pdVarArr, View view) {
        this.a = n52Var;
        this.b = i;
        this.c = j69Var;
        this.d = textView;
        this.e = iv0Var;
        this.f = picVar;
        this.g = pdVarArr;
        this.h = view;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        n52 n52Var = this.a;
        String obj = n52Var.getText().toString();
        if (obj.length() <= 0 || obj.length() > 32) {
            ol.A3(n52Var);
            return true;
        }
        k69 f = k69.f(this.b);
        j69 j69Var = this.c;
        int i2 = j69Var == null ? -1 : j69Var.a;
        j69 d = f.d(obj);
        if (d != null && d.a != i2) {
            ol.A3(n52Var);
            this.d.setText(of6.M0(2131752635, null));
            this.e.a(Boolean.TRUE);
            return true;
        }
        this.f.a(obj);
        pd[] pdVarArr = this.g;
        pd pdVar = pdVarArr[0];
        if (pdVar != null) {
            pdVar.dismiss();
        }
        if (pdVarArr[0] == g69.f) {
            g69.f = null;
        }
        View view = this.h;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
