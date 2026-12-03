// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class e69 implements TextView.OnEditorActionListener {
    public final /* synthetic */ o52 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ k69 c;
    public final /* synthetic */ TextView d;
    public final /* synthetic */ jv0 e;
    public final /* synthetic */ qic f;
    public final /* synthetic */ qd[] g;
    public final /* synthetic */ View h;

    public e69(o52 o52Var, int i, k69 k69Var, TextView textView, jv0 jv0Var, qic qicVar, qd[] qdVarArr, View view) {
        this.a = o52Var;
        this.b = i;
        this.c = k69Var;
        this.d = textView;
        this.e = jv0Var;
        this.f = qicVar;
        this.g = qdVarArr;
        this.h = view;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        o52 o52Var = this.a;
        String obj = o52Var.getText().toString();
        if (obj.length() <= 0 || obj.length() > 32) {
            pl.B3(o52Var);
            return true;
        }
        l69 f = l69.f(this.b);
        k69 k69Var = this.c;
        int i2 = k69Var == null ? -1 : k69Var.a;
        k69 d = f.d(obj);
        if (d != null && d.a != i2) {
            pl.B3(o52Var);
            this.d.setText(qf6.M0(2131752635, null));
            this.e.a(Boolean.TRUE);
            return true;
        }
        this.f.a(obj);
        qd[] qdVarArr = this.g;
        qd qdVar = qdVarArr[0];
        if (qdVar != null) {
            qdVar.dismiss();
        }
        if (qdVarArr[0] == h69.f) {
            h69.f = null;
        }
        View view = this.h;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
