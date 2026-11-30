// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class i49 implements TextView.OnEditorActionListener {
    public final /* synthetic */ k42 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ o49 c;
    public final /* synthetic */ TextView d;
    public final /* synthetic */ ku0 e;
    public final /* synthetic */ ngc f;
    public final /* synthetic */ id[] g;
    public final /* synthetic */ View h;

    public i49(k42 k42Var, int i, o49 o49Var, TextView textView, ku0 ku0Var, ngc ngcVar, id[] idVarArr, View view) {
        this.a = k42Var;
        this.b = i;
        this.c = o49Var;
        this.d = textView;
        this.e = ku0Var;
        this.f = ngcVar;
        this.g = idVarArr;
        this.h = view;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        k42 k42Var = this.a;
        String obj = k42Var.getText().toString();
        if (obj.length() <= 0 || obj.length() > 32) {
            hl.A3(k42Var);
            return true;
        }
        p49 f = p49.f(this.b);
        o49 o49Var = this.c;
        int i2 = o49Var == null ? -1 : o49Var.a;
        o49 d = f.d(obj);
        if (d != null && d.a != i2) {
            hl.A3(k42Var);
            this.d.setText(xd6.M0(2131752635, null));
            this.e.a(Boolean.TRUE);
            return true;
        }
        this.f.a(obj);
        id[] idVarArr = this.g;
        id idVar = idVarArr[0];
        if (idVar != null) {
            idVar.dismiss();
        }
        if (idVarArr[0] == l49.f) {
            l49.f = null;
        }
        View view = this.h;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
