// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ib4 implements TextView.OnEditorActionListener {
    public final /* synthetic */ hb4 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ xa7 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ de[] e;
    public final /* synthetic */ View f;
    public final /* synthetic */ lb4 g;

    public ib4(lb4 lb4Var, hb4 hb4Var, int i, xa7 xa7Var, boolean z, de[] deVarArr, View view) {
        this.g = lb4Var;
        this.a = hb4Var;
        this.b = i;
        this.c = xa7Var;
        this.d = z;
        this.e = deVarArr;
        this.f = view;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        hb4 hb4Var = this.a;
        if (hb4Var.getText().toString().length() > this.b) {
            bm.C3(hb4Var);
            return true;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {hb4Var.getText()};
        lb4 lb4Var = this.g;
        tL_textWithEntities.entities = my6.d0(lb4Var.a).Y(charSequenceArr, true, true);
        CharSequence charSequence = charSequenceArr[0];
        tL_textWithEntities.text = charSequence == null ? "" : charSequence.toString();
        lb4Var.a(this.c, tL_textWithEntities, this.d);
        de[] deVarArr = this.e;
        de deVar = deVarArr[0];
        if (deVar != null) {
            deVar.dismiss();
        }
        if (deVarArr[0] == lb4.i) {
            lb4.i = null;
        }
        View view = this.f;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
