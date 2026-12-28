// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class j99 implements TextView.OnEditorActionListener {
    public final /* synthetic */ b61 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ p99 c;
    public final /* synthetic */ TextView d;
    public final /* synthetic */ bw0 e;
    public final /* synthetic */ d8f f;
    public final /* synthetic */ ze[] g;
    public final /* synthetic */ View h;

    public j99(b61 b61Var, int i, p99 p99Var, TextView textView, bw0 bw0Var, d8f d8fVar, ze[] zeVarArr, View view) {
        this.a = b61Var;
        this.b = i;
        this.c = p99Var;
        this.d = textView;
        this.e = bw0Var;
        this.f = d8fVar;
        this.g = zeVarArr;
        this.h = view;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        b61 b61Var = this.a;
        String obj = b61Var.getText().toString();
        if (obj.length() <= 0 || obj.length() > 32) {
            nm.E3(b61Var);
            return true;
        }
        q99 f = q99.f(this.b);
        p99 p99Var = this.c;
        int i2 = p99Var == null ? -1 : p99Var.a;
        p99 d = f.d(obj);
        if (d != null && d.a != i2) {
            nm.E3(b61Var);
            this.d.setText(ki6.M0(2131752605, null));
            this.e.a(Boolean.TRUE);
            return true;
        }
        this.f.a(obj);
        ze[] zeVarArr = this.g;
        ze zeVar = zeVarArr[0];
        if (zeVar != null) {
            zeVar.dismiss();
        }
        if (zeVarArr[0] == m99.f) {
            m99.f = null;
        }
        View view = this.h;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
