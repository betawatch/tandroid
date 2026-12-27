// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ii9 implements TextView.OnEditorActionListener {
    public final /* synthetic */ k72 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ oi9 c;
    public final /* synthetic */ TextView d;
    public final /* synthetic */ bx0 e;
    public final /* synthetic */ qhe f;
    public final /* synthetic */ df[] g;
    public final /* synthetic */ View h;

    public ii9(k72 k72Var, int i, oi9 oi9Var, TextView textView, bx0 bx0Var, qhe qheVar, df[] dfVarArr, View view) {
        this.a = k72Var;
        this.b = i;
        this.c = oi9Var;
        this.d = textView;
        this.e = bx0Var;
        this.f = qheVar;
        this.g = dfVarArr;
        this.h = view;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        k72 k72Var = this.a;
        String obj = k72Var.getText().toString();
        if (obj.length() <= 0 || obj.length() > 32) {
            an.E3(k72Var);
            return true;
        }
        pi9 f = pi9.f(this.b);
        oi9 oi9Var = this.c;
        int i2 = oi9Var == null ? -1 : oi9Var.a;
        oi9 d = f.d(obj);
        if (d != null && d.a != i2) {
            an.E3(k72Var);
            this.d.setText(qo6.M0(2131752605, null));
            this.e.a(Boolean.TRUE);
            return true;
        }
        this.f.a(obj);
        df[] dfVarArr = this.g;
        df dfVar = dfVarArr[0];
        if (dfVar != null) {
            dfVar.dismiss();
        }
        if (dfVarArr[0] == li9.f) {
            li9.f = null;
        }
        View view = this.h;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
