// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class na4 implements TextView.OnEditorActionListener {
    public final /* synthetic */ ma4 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ e97 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ qd[] e;
    public final /* synthetic */ View f;
    public final /* synthetic */ qa4 g;

    public na4(qa4 qa4Var, ma4 ma4Var, int i, e97 e97Var, boolean z, qd[] qdVarArr, View view) {
        this.g = qa4Var;
        this.a = ma4Var;
        this.b = i;
        this.c = e97Var;
        this.d = z;
        this.e = qdVarArr;
        this.f = view;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        ma4 ma4Var = this.a;
        if (ma4Var.getText().toString().length() > this.b) {
            pl.B3(ma4Var);
            return true;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {ma4Var.getText()};
        qa4 qa4Var = this.g;
        tL_textWithEntities.entities = sw6.d0(qa4Var.a).Y(charSequenceArr, true, true);
        CharSequence charSequence = charSequenceArr[0];
        tL_textWithEntities.text = charSequence == null ? "" : charSequence.toString();
        qa4Var.a(this.c, tL_textWithEntities, this.d);
        qd[] qdVarArr = this.e;
        qd qdVar = qdVarArr[0];
        if (qdVar != null) {
            qdVar.dismiss();
        }
        if (qdVarArr[0] == qa4.i) {
            qa4.i = null;
        }
        View view = this.f;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
