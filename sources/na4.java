// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class na4 implements TextView.OnEditorActionListener {
    public final /* synthetic */ ma4 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ s87 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ pd[] e;
    public final /* synthetic */ View f;
    public final /* synthetic */ qa4 g;

    public na4(qa4 qa4Var, ma4 ma4Var, int i, s87 s87Var, boolean z, pd[] pdVarArr, View view) {
        this.g = qa4Var;
        this.a = ma4Var;
        this.b = i;
        this.c = s87Var;
        this.d = z;
        this.e = pdVarArr;
        this.f = view;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        ma4 ma4Var = this.a;
        if (ma4Var.getText().toString().length() > this.b) {
            ol.A3(ma4Var);
            return true;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {ma4Var.getText()};
        qa4 qa4Var = this.g;
        tL_textWithEntities.entities = gw6.d0(qa4Var.a).Y(charSequenceArr, true, true);
        CharSequence charSequence = charSequenceArr[0];
        tL_textWithEntities.text = charSequence == null ? "" : charSequence.toString();
        qa4Var.a(this.c, tL_textWithEntities, this.d);
        pd[] pdVarArr = this.e;
        pd pdVar = pdVarArr[0];
        if (pdVar != null) {
            pdVar.dismiss();
        }
        if (pdVarArr[0] == qa4.i) {
            qa4.i = null;
        }
        View view = this.f;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
