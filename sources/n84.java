// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class n84 implements TextView.OnEditorActionListener {
    public final /* synthetic */ m84 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ n57 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ bf[] e;
    public final /* synthetic */ View f;
    public final /* synthetic */ q84 g;

    public n84(q84 q84Var, m84 m84Var, int i, n57 n57Var, boolean z, bf[] bfVarArr, View view) {
        this.g = q84Var;
        this.a = m84Var;
        this.b = i;
        this.c = n57Var;
        this.d = z;
        this.e = bfVarArr;
        this.f = view;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        m84 m84Var = this.a;
        if (m84Var.getText().toString().length() > this.b) {
            pm.E3(m84Var);
            return true;
        }
        h1d h1dVar = new h1d();
        CharSequence[] charSequenceArr = {m84Var.getText()};
        q84 q84Var = this.g;
        h1dVar.entities = ut6.e0(q84Var.a).Z(charSequenceArr, true, true);
        CharSequence charSequence = charSequenceArr[0];
        h1dVar.text = charSequence == null ? "" : charSequence.toString();
        q84Var.a(this.c, h1dVar, this.d);
        bf[] bfVarArr = this.e;
        bf bfVar = bfVarArr[0];
        if (bfVar != null) {
            bfVar.dismiss();
        }
        if (bfVarArr[0] == q84.i) {
            q84.i = null;
        }
        View view = this.f;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
