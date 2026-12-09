// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class b99 implements TextView.OnEditorActionListener {
    public final /* synthetic */ w52 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ h99 c;
    public final /* synthetic */ TextView d;
    public final /* synthetic */ tv0 e;
    public final /* synthetic */ glc f;
    public final /* synthetic */ de[] g;
    public final /* synthetic */ View h;

    public b99(w52 w52Var, int i, h99 h99Var, TextView textView, tv0 tv0Var, glc glcVar, de[] deVarArr, View view) {
        this.a = w52Var;
        this.b = i;
        this.c = h99Var;
        this.d = textView;
        this.e = tv0Var;
        this.f = glcVar;
        this.g = deVarArr;
        this.h = view;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        w52 w52Var = this.a;
        String obj = w52Var.getText().toString();
        if (obj.length() <= 0 || obj.length() > 32) {
            bm.C3(w52Var);
            return true;
        }
        i99 f = i99.f(this.b);
        h99 h99Var = this.c;
        int i2 = h99Var == null ? -1 : h99Var.a;
        h99 d = f.d(obj);
        if (d != null && d.a != i2) {
            bm.C3(w52Var);
            this.d.setText(kh6.M0(2131752636, null));
            this.e.a(Boolean.TRUE);
            return true;
        }
        this.f.a(obj);
        de[] deVarArr = this.g;
        de deVar = deVarArr[0];
        if (deVar != null) {
            deVar.dismiss();
        }
        if (deVarArr[0] == e99.f) {
            e99.f = null;
        }
        View view = this.h;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
