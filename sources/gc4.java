// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class gc4 implements TextView.OnEditorActionListener {
    public final /* synthetic */ fc4 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ dc7 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ze[] e;
    public final /* synthetic */ View f;
    public final /* synthetic */ jc4 g;

    public gc4(jc4 jc4Var, fc4 fc4Var, int i, dc7 dc7Var, boolean z, ze[] zeVarArr, View view) {
        this.g = jc4Var;
        this.a = fc4Var;
        this.b = i;
        this.c = dc7Var;
        this.d = z;
        this.e = zeVarArr;
        this.f = view;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        fc4 fc4Var = this.a;
        if (fc4Var.getText().toString().length() > this.b) {
            nm.E3(fc4Var);
            return true;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {fc4Var.getText()};
        jc4 jc4Var = this.g;
        tL_textWithEntities.entities = zz6.e0(jc4Var.a).Z(charSequenceArr, true, true);
        CharSequence charSequence = charSequenceArr[0];
        tL_textWithEntities.text = charSequence == null ? "" : charSequence.toString();
        jc4Var.a(this.c, tL_textWithEntities, this.d);
        ze[] zeVarArr = this.e;
        ze zeVar = zeVarArr[0];
        if (zeVar != null) {
            zeVar.dismiss();
        }
        if (zeVarArr[0] == jc4.i) {
            jc4.i = null;
        }
        View view = this.f;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
