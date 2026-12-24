// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class oi9 implements TextView.OnEditorActionListener {
    public final /* synthetic */ r72 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ui9 c;
    public final /* synthetic */ TextView d;
    public final /* synthetic */ gx0 e;
    public final /* synthetic */ kyc f;
    public final /* synthetic */ ef[] g;
    public final /* synthetic */ View h;

    public oi9(r72 r72Var, int i, ui9 ui9Var, TextView textView, gx0 gx0Var, kyc kycVar, ef[] efVarArr, View view) {
        this.a = r72Var;
        this.b = i;
        this.c = ui9Var;
        this.d = textView;
        this.e = gx0Var;
        this.f = kycVar;
        this.g = efVarArr;
        this.h = view;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        r72 r72Var = this.a;
        String obj = r72Var.getText().toString();
        if (obj.length() <= 0 || obj.length() > 32) {
            cn.D3(r72Var);
            return true;
        }
        vi9 f = vi9.f(this.b);
        ui9 ui9Var = this.c;
        int i2 = ui9Var == null ? -1 : ui9Var.a;
        ui9 d = f.d(obj);
        if (d != null && d.a != i2) {
            cn.D3(r72Var);
            this.d.setText(xo6.M0(2131752605, null));
            this.e.a(Boolean.TRUE);
            return true;
        }
        this.f.a(obj);
        ef[] efVarArr = this.g;
        ef efVar = efVarArr[0];
        if (efVar != null) {
            efVar.dismiss();
        }
        if (efVarArr[0] == ri9.f) {
            ri9.f = null;
        }
        View view = this.h;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
