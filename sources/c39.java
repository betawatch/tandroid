// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class c39 implements TextView.OnEditorActionListener {
    public final /* synthetic */ k42 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ i39 c;
    public final /* synthetic */ TextView d;
    public final /* synthetic */ ku0 e;
    public final /* synthetic */ gfc f;
    public final /* synthetic */ hd[] g;
    public final /* synthetic */ View h;

    public c39(k42 k42Var, int i, i39 i39Var, TextView textView, ku0 ku0Var, gfc gfcVar, hd[] hdVarArr, View view) {
        this.a = k42Var;
        this.b = i;
        this.c = i39Var;
        this.d = textView;
        this.e = ku0Var;
        this.f = gfcVar;
        this.g = hdVarArr;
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
            gl.A3(k42Var);
            return true;
        }
        j39 f = j39.f(this.b);
        i39 i39Var = this.c;
        int i2 = i39Var == null ? -1 : i39Var.a;
        i39 d = f.d(obj);
        if (d != null && d.a != i2) {
            gl.A3(k42Var);
            this.d.setText(sc6.M0(2131752635, null));
            this.e.a(Boolean.TRUE);
            return true;
        }
        this.f.a(obj);
        hd[] hdVarArr = this.g;
        hd hdVar = hdVarArr[0];
        if (hdVar != null) {
            hdVar.dismiss();
        }
        if (hdVarArr[0] == f39.f) {
            f39.f = null;
        }
        View view = this.h;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
