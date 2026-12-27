// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class uf4 implements TextView.OnEditorActionListener {
    public final /* synthetic */ tf4 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ hh7 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ df[] e;
    public final /* synthetic */ View f;
    public final /* synthetic */ xf4 g;

    public uf4(xf4 xf4Var, tf4 tf4Var, int i, hh7 hh7Var, boolean z, df[] dfVarArr, View view) {
        this.g = xf4Var;
        this.a = tf4Var;
        this.b = i;
        this.c = hh7Var;
        this.d = z;
        this.e = dfVarArr;
        this.f = view;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        tf4 tf4Var = this.a;
        if (tf4Var.getText().toString().length() > this.b) {
            an.E3(tf4Var);
            return true;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {tf4Var.getText()};
        xf4 xf4Var = this.g;
        tL_textWithEntities.entities = c57.e0(xf4Var.a).Z(charSequenceArr, true, true);
        CharSequence charSequence = charSequenceArr[0];
        tL_textWithEntities.text = charSequence == null ? "" : charSequence.toString();
        xf4Var.a(this.c, tL_textWithEntities, this.d);
        df[] dfVarArr = this.e;
        df dfVar = dfVarArr[0];
        if (dfVar != null) {
            dfVar.dismiss();
        }
        if (dfVarArr[0] == xf4.i) {
            xf4.i = null;
        }
        View view = this.f;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
