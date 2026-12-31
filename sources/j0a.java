// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class j0a implements TextView.OnEditorActionListener {
    public final /* synthetic */ q51 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ qqc c;
    public final /* synthetic */ bf[] d;
    public final /* synthetic */ View e;

    public j0a(q51 q51Var, int i, qqc qqcVar, bf[] bfVarArr, View view) {
        this.a = q51Var;
        this.b = i;
        this.c = qqcVar;
        this.d = bfVarArr;
        this.e = view;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        q51 q51Var = this.a;
        String obj = q51Var.getText().toString();
        if (obj.length() > 12) {
            pm.E3(q51Var);
            return true;
        }
        gg7.w1(this.b).B4(p99.e(this.c), obj);
        bf[] bfVarArr = this.d;
        bf bfVar = bfVarArr[0];
        if (bfVar != null) {
            bfVar.dismiss();
        }
        if (bfVarArr[0] == n0a.L) {
            n0a.L = null;
        }
        View view = this.e;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
