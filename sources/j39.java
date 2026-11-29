// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class j39 implements TextView.OnEditorActionListener {
    public final /* synthetic */ g52 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ p39 c;
    public final /* synthetic */ TextView d;
    public final /* synthetic */ kv0 e;
    public final /* synthetic */ rfc f;
    public final /* synthetic */ ie[] g;
    public final /* synthetic */ View h;

    public j39(g52 g52Var, int i, p39 p39Var, TextView textView, kv0 kv0Var, rfc rfcVar, ie[] ieVarArr, View view) {
        this.a = g52Var;
        this.b = i;
        this.c = p39Var;
        this.d = textView;
        this.e = kv0Var;
        this.f = rfcVar;
        this.g = ieVarArr;
        this.h = view;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        g52 g52Var = this.a;
        String obj = g52Var.getText().toString();
        if (obj.length() <= 0 || obj.length() > 32) {
            hm.z3(g52Var);
            return true;
        }
        q39 f = q39.f(this.b);
        p39 p39Var = this.c;
        int i2 = p39Var == null ? -1 : p39Var.a;
        p39 d = f.d(obj);
        if (d != null && d.a != i2) {
            hm.z3(g52Var);
            this.d.setText(nd6.M0(2131752611, null));
            this.e.a(Boolean.TRUE);
            return true;
        }
        this.f.a(obj);
        ie[] ieVarArr = this.g;
        ie ieVar = ieVarArr[0];
        if (ieVar != null) {
            ieVar.dismiss();
        }
        if (ieVarArr[0] == m39.f) {
            m39.f = null;
        }
        View view = this.h;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
