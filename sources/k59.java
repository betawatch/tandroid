// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class k59 implements TextView.OnEditorActionListener {
    public final /* synthetic */ a52 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ q59 c;
    public final /* synthetic */ TextView d;
    public final /* synthetic */ wu0 e;
    public final /* synthetic */ shc f;
    public final /* synthetic */ hd[] g;
    public final /* synthetic */ View h;

    public k59(a52 a52Var, int i, q59 q59Var, TextView textView, wu0 wu0Var, shc shcVar, hd[] hdVarArr, View view) {
        this.a = a52Var;
        this.b = i;
        this.c = q59Var;
        this.d = textView;
        this.e = wu0Var;
        this.f = shcVar;
        this.g = hdVarArr;
        this.h = view;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        a52 a52Var = this.a;
        String obj = a52Var.getText().toString();
        if (obj.length() <= 0 || obj.length() > 32) {
            gl.A3(a52Var);
            return true;
        }
        r59 f = r59.f(this.b);
        q59 q59Var = this.c;
        int i2 = q59Var == null ? -1 : q59Var.a;
        q59 d = f.d(obj);
        if (d != null && d.a != i2) {
            gl.A3(a52Var);
            this.d.setText(ve6.M0(2131752635, null));
            this.e.a(Boolean.TRUE);
            return true;
        }
        this.f.a(obj);
        hd[] hdVarArr = this.g;
        hd hdVar = hdVarArr[0];
        if (hdVar != null) {
            hdVar.dismiss();
        }
        if (hdVarArr[0] == n59.f) {
            n59.f = null;
        }
        View view = this.h;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
