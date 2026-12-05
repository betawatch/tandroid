// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class n79 implements TextView.OnEditorActionListener {
    public final /* synthetic */ n52 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ t79 c;
    public final /* synthetic */ TextView d;
    public final /* synthetic */ jv0 e;
    public final /* synthetic */ fkc f;
    public final /* synthetic */ qd[] g;
    public final /* synthetic */ View h;

    public n79(n52 n52Var, int i, t79 t79Var, TextView textView, jv0 jv0Var, fkc fkcVar, qd[] qdVarArr, View view) {
        this.a = n52Var;
        this.b = i;
        this.c = t79Var;
        this.d = textView;
        this.e = jv0Var;
        this.f = fkcVar;
        this.g = qdVarArr;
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
            pl.B3(n52Var);
            return true;
        }
        u79 f = u79.f(this.b);
        t79 t79Var = this.c;
        int i2 = t79Var == null ? -1 : t79Var.a;
        t79 d = f.d(obj);
        if (d != null && d.a != i2) {
            pl.B3(n52Var);
            this.d.setText(ag6.M0(2131752635, null));
            this.e.a(Boolean.TRUE);
            return true;
        }
        this.f.a(obj);
        qd[] qdVarArr = this.g;
        qd qdVar = qdVarArr[0];
        if (qdVar != null) {
            qdVar.dismiss();
        }
        if (qdVarArr[0] == q79.f) {
            q79.f = null;
        }
        View view = this.h;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
