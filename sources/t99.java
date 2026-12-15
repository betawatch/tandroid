// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class t99 implements TextView.OnEditorActionListener {
    public final /* synthetic */ s52 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ z99 c;
    public final /* synthetic */ TextView d;
    public final /* synthetic */ tv0 e;
    public final /* synthetic */ qmc f;
    public final /* synthetic */ de[] g;
    public final /* synthetic */ View h;

    public t99(s52 s52Var, int i, z99 z99Var, TextView textView, tv0 tv0Var, qmc qmcVar, de[] deVarArr, View view) {
        this.a = s52Var;
        this.b = i;
        this.c = z99Var;
        this.d = textView;
        this.e = tv0Var;
        this.f = qmcVar;
        this.g = deVarArr;
        this.h = view;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        s52 s52Var = this.a;
        String obj = s52Var.getText().toString();
        if (obj.length() <= 0 || obj.length() > 32) {
            bm.C3(s52Var);
            return true;
        }
        aa9 f = aa9.f(this.b);
        z99 z99Var = this.c;
        int i2 = z99Var == null ? -1 : z99Var.a;
        z99 d = f.d(obj);
        if (d != null && d.a != i2) {
            bm.C3(s52Var);
            this.d.setText(fi6.M0(2131752637, null));
            this.e.a(Boolean.TRUE);
            return true;
        }
        this.f.a(obj);
        de[] deVarArr = this.g;
        de deVar = deVarArr[0];
        if (deVar != null) {
            deVar.dismiss();
        }
        if (deVarArr[0] == w99.f) {
            w99.f = null;
        }
        View view = this.h;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
