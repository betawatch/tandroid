// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class oa4 implements TextView.OnEditorActionListener {
    public final /* synthetic */ na4 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ t87 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ pd[] e;
    public final /* synthetic */ View f;
    public final /* synthetic */ ra4 g;

    public oa4(ra4 ra4Var, na4 na4Var, int i, t87 t87Var, boolean z, pd[] pdVarArr, View view) {
        this.g = ra4Var;
        this.a = na4Var;
        this.b = i;
        this.c = t87Var;
        this.d = z;
        this.e = pdVarArr;
        this.f = view;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        na4 na4Var = this.a;
        if (na4Var.getText().toString().length() > this.b) {
            ol.A3(na4Var);
            return true;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {na4Var.getText()};
        ra4 ra4Var = this.g;
        tL_textWithEntities.entities = hw6.d0(ra4Var.a).Y(charSequenceArr, true, true);
        CharSequence charSequence = charSequenceArr[0];
        tL_textWithEntities.text = charSequence == null ? "" : charSequence.toString();
        ra4Var.a(this.c, tL_textWithEntities, this.d);
        pd[] pdVarArr = this.e;
        pd pdVar = pdVarArr[0];
        if (pdVar != null) {
            pdVar.dismiss();
        }
        if (pdVarArr[0] == ra4.i) {
            ra4.i = null;
        }
        View view = this.f;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
