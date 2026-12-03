// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class e69 implements TextView.OnEditorActionListener {
    public final /* synthetic */ n52 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ k69 c;
    public final /* synthetic */ TextView d;
    public final /* synthetic */ iv0 e;
    public final /* synthetic */ qic f;
    public final /* synthetic */ pd[] g;
    public final /* synthetic */ View h;

    public e69(n52 n52Var, int i, k69 k69Var, TextView textView, iv0 iv0Var, qic qicVar, pd[] pdVarArr, View view) {
        this.a = n52Var;
        this.b = i;
        this.c = k69Var;
        this.d = textView;
        this.e = iv0Var;
        this.f = qicVar;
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
        l69 f = l69.f(this.b);
        k69 k69Var = this.c;
        int i2 = k69Var == null ? -1 : k69Var.a;
        k69 d = f.d(obj);
        if (d != null && d.a != i2) {
            ol.A3(n52Var);
            this.d.setText(pf6.M0(2131752635, null));
            this.e.a(Boolean.TRUE);
            return true;
        }
        this.f.a(obj);
        pd[] pdVarArr = this.g;
        pd pdVar = pdVarArr[0];
        if (pdVar != null) {
            pdVar.dismiss();
        }
        if (pdVarArr[0] == h69.f) {
            h69.f = null;
        }
        View view = this.h;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
