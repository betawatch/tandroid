// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class fc4 implements TextView.OnEditorActionListener {
    public final /* synthetic */ ec4 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ xa7 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ze[] e;
    public final /* synthetic */ View f;
    public final /* synthetic */ ic4 g;

    public fc4(ic4 ic4Var, ec4 ec4Var, int i, xa7 xa7Var, boolean z, ze[] zeVarArr, View view) {
        this.g = ic4Var;
        this.a = ec4Var;
        this.b = i;
        this.c = xa7Var;
        this.d = z;
        this.e = zeVarArr;
        this.f = view;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        ec4 ec4Var = this.a;
        if (ec4Var.getText().toString().length() > this.b) {
            nm.E3(ec4Var);
            return true;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {ec4Var.getText()};
        ic4 ic4Var = this.g;
        tL_textWithEntities.entities = sy6.e0(ic4Var.a).Z(charSequenceArr, true, true);
        CharSequence charSequence = charSequenceArr[0];
        tL_textWithEntities.text = charSequence == null ? "" : charSequence.toString();
        ic4Var.a(this.c, tL_textWithEntities, this.d);
        ze[] zeVarArr = this.e;
        ze zeVar = zeVarArr[0];
        if (zeVar != null) {
            zeVar.dismiss();
        }
        if (zeVarArr[0] == ic4.i) {
            ic4.i = null;
        }
        View view = this.f;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
