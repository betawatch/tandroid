// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ag4 implements TextView.OnEditorActionListener {
    public final /* synthetic */ zf4 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ qh7 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ef[] e;
    public final /* synthetic */ View f;
    public final /* synthetic */ dg4 g;

    public ag4(dg4 dg4Var, zf4 zf4Var, int i, qh7 qh7Var, boolean z, ef[] efVarArr, View view) {
        this.g = dg4Var;
        this.a = zf4Var;
        this.b = i;
        this.c = qh7Var;
        this.d = z;
        this.e = efVarArr;
        this.f = view;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        zf4 zf4Var = this.a;
        if (zf4Var.getText().toString().length() > this.b) {
            cn.D3(zf4Var);
            return true;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {zf4Var.getText()};
        dg4 dg4Var = this.g;
        tL_textWithEntities.entities = i57.e0(dg4Var.a).Z(charSequenceArr, true, true);
        CharSequence charSequence = charSequenceArr[0];
        tL_textWithEntities.text = charSequence == null ? "" : charSequence.toString();
        dg4Var.a(this.c, tL_textWithEntities, this.d);
        ef[] efVarArr = this.e;
        ef efVar = efVarArr[0];
        if (efVar != null) {
            efVar.dismiss();
        }
        if (efVarArr[0] == dg4.i) {
            dg4.i = null;
        }
        View view = this.f;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
