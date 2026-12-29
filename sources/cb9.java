// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class cb9 implements TextView.OnEditorActionListener {
    public final /* synthetic */ c61 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ib9 c;
    public final /* synthetic */ TextView d;
    public final /* synthetic */ bw0 e;
    public final /* synthetic */ ubf f;
    public final /* synthetic */ ze[] g;
    public final /* synthetic */ View h;

    public cb9(c61 c61Var, int i, ib9 ib9Var, TextView textView, bw0 bw0Var, ubf ubfVar, ze[] zeVarArr, View view) {
        this.a = c61Var;
        this.b = i;
        this.c = ib9Var;
        this.d = textView;
        this.e = bw0Var;
        this.f = ubfVar;
        this.g = zeVarArr;
        this.h = view;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        c61 c61Var = this.a;
        String obj = c61Var.getText().toString();
        if (obj.length() <= 0 || obj.length() > 32) {
            nm.E3(c61Var);
            return true;
        }
        jb9 f = jb9.f(this.b);
        ib9 ib9Var = this.c;
        int i2 = ib9Var == null ? -1 : ib9Var.a;
        ib9 d = f.d(obj);
        if (d != null && d.a != i2) {
            nm.E3(c61Var);
            this.d.setText(fj6.M0(2131752605, null));
            this.e.a(Boolean.TRUE);
            return true;
        }
        this.f.a(obj);
        ze[] zeVarArr = this.g;
        ze zeVar = zeVarArr[0];
        if (zeVar != null) {
            zeVar.dismiss();
        }
        if (zeVarArr[0] == fb9.f) {
            fb9.f = null;
        }
        View view = this.h;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
