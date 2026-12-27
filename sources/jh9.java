// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class jh9 implements TextView.OnEditorActionListener {
    public final /* synthetic */ j72 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ph9 c;
    public final /* synthetic */ TextView d;
    public final /* synthetic */ bx0 e;
    public final /* synthetic */ ege f;
    public final /* synthetic */ df[] g;
    public final /* synthetic */ View h;

    public jh9(j72 j72Var, int i, ph9 ph9Var, TextView textView, bx0 bx0Var, ege egeVar, df[] dfVarArr, View view) {
        this.a = j72Var;
        this.b = i;
        this.c = ph9Var;
        this.d = textView;
        this.e = bx0Var;
        this.f = egeVar;
        this.g = dfVarArr;
        this.h = view;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        j72 j72Var = this.a;
        String obj = j72Var.getText().toString();
        if (obj.length() <= 0 || obj.length() > 32) {
            an.E3(j72Var);
            return true;
        }
        qh9 f = qh9.f(this.b);
        ph9 ph9Var = this.c;
        int i2 = ph9Var == null ? -1 : ph9Var.a;
        ph9 d = f.d(obj);
        if (d != null && d.a != i2) {
            an.E3(j72Var);
            this.d.setText(oo6.M0(2131752605, null));
            this.e.a(Boolean.TRUE);
            return true;
        }
        this.f.a(obj);
        df[] dfVarArr = this.g;
        df dfVar = dfVarArr[0];
        if (dfVar != null) {
            dfVar.dismiss();
        }
        if (dfVarArr[0] == mh9.f) {
            mh9.f = null;
        }
        View view = this.h;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
