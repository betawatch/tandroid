// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class cg4 implements TextView.OnEditorActionListener {
    public final /* synthetic */ bg4 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ fi7 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ef[] e;
    public final /* synthetic */ View f;
    public final /* synthetic */ fg4 g;

    public cg4(fg4 fg4Var, bg4 bg4Var, int i, fi7 fi7Var, boolean z, ef[] efVarArr, View view) {
        this.g = fg4Var;
        this.a = bg4Var;
        this.b = i;
        this.c = fi7Var;
        this.d = z;
        this.e = efVarArr;
        this.f = view;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        bg4 bg4Var = this.a;
        if (bg4Var.getText().toString().length() > this.b) {
            cn.D3(bg4Var);
            return true;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {bg4Var.getText()};
        fg4 fg4Var = this.g;
        tL_textWithEntities.entities = x57.e0(fg4Var.a).Z(charSequenceArr, true, true);
        CharSequence charSequence = charSequenceArr[0];
        tL_textWithEntities.text = charSequence == null ? "" : charSequence.toString();
        fg4Var.a(this.c, tL_textWithEntities, this.d);
        ef[] efVarArr = this.e;
        ef efVar = efVarArr[0];
        if (efVar != null) {
            efVar.dismiss();
        }
        if (efVarArr[0] == fg4.i) {
            fg4.i = null;
        }
        View view = this.f;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
