// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class lb4 implements TextView.OnEditorActionListener {
    public final /* synthetic */ kb4 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ db7 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ de[] e;
    public final /* synthetic */ View f;
    public final /* synthetic */ ob4 g;

    public lb4(ob4 ob4Var, kb4 kb4Var, int i, db7 db7Var, boolean z, de[] deVarArr, View view) {
        this.g = ob4Var;
        this.a = kb4Var;
        this.b = i;
        this.c = db7Var;
        this.d = z;
        this.e = deVarArr;
        this.f = view;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        kb4 kb4Var = this.a;
        if (kb4Var.getText().toString().length() > this.b) {
            bm.C3(kb4Var);
            return true;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {kb4Var.getText()};
        ob4 ob4Var = this.g;
        tL_textWithEntities.entities = sy6.d0(ob4Var.a).Y(charSequenceArr, true, true);
        CharSequence charSequence = charSequenceArr[0];
        tL_textWithEntities.text = charSequence == null ? "" : charSequence.toString();
        ob4Var.a(this.c, tL_textWithEntities, this.d);
        de[] deVarArr = this.e;
        de deVar = deVarArr[0];
        if (deVar != null) {
            deVar.dismiss();
        }
        if (deVarArr[0] == ob4.i) {
            ob4.i = null;
        }
        View view = this.f;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
