// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ug9 implements TextView.OnEditorActionListener {
    public final /* synthetic */ u62 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ah9 c;
    public final /* synthetic */ TextView d;
    public final /* synthetic */ hw0 e;
    public final /* synthetic */ yvc f;
    public final /* synthetic */ ee[] g;
    public final /* synthetic */ View h;

    public ug9(u62 u62Var, int i, ah9 ah9Var, TextView textView, hw0 hw0Var, yvc yvcVar, ee[] eeVarArr, View view) {
        this.a = u62Var;
        this.b = i;
        this.c = ah9Var;
        this.d = textView;
        this.e = hw0Var;
        this.f = yvcVar;
        this.g = eeVarArr;
        this.h = view;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        u62 u62Var = this.a;
        String obj = u62Var.getText().toString();
        if (obj.length() <= 0 || obj.length() > 32) {
            cm.C3(u62Var);
            return true;
        }
        bh9 f = bh9.f(this.b);
        ah9 ah9Var = this.c;
        int i2 = ah9Var == null ? -1 : ah9Var.a;
        ah9 d = f.d(obj);
        if (d != null && d.a != i2) {
            cm.C3(u62Var);
            this.d.setText(on6.M0(2131752637, null));
            this.e.a(Boolean.TRUE);
            return true;
        }
        this.f.a(obj);
        ee[] eeVarArr = this.g;
        ee eeVar = eeVarArr[0];
        if (eeVar != null) {
            eeVar.dismiss();
        }
        if (eeVarArr[0] == xg9.f) {
            xg9.f = null;
        }
        View view = this.h;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
