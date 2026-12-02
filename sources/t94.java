// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class t94 implements TextView.OnEditorActionListener {
    public final /* synthetic */ s94 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ z77 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ hd[] e;
    public final /* synthetic */ View f;
    public final /* synthetic */ w94 g;

    public t94(w94 w94Var, s94 s94Var, int i, z77 z77Var, boolean z, hd[] hdVarArr, View view) {
        this.g = w94Var;
        this.a = s94Var;
        this.b = i;
        this.c = z77Var;
        this.d = z;
        this.e = hdVarArr;
        this.f = view;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        s94 s94Var = this.a;
        if (s94Var.getText().toString().length() > this.b) {
            gl.A3(s94Var);
            return true;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {s94Var.getText()};
        w94 w94Var = this.g;
        tL_textWithEntities.entities = nv6.d0(w94Var.a).Y(charSequenceArr, true, true);
        CharSequence charSequence = charSequenceArr[0];
        tL_textWithEntities.text = charSequence == null ? "" : charSequence.toString();
        w94Var.a(this.c, tL_textWithEntities, this.d);
        hd[] hdVarArr = this.e;
        hd hdVar = hdVarArr[0];
        if (hdVar != null) {
            hdVar.dismiss();
        }
        if (hdVarArr[0] == w94.i) {
            w94.i = null;
        }
        View view = this.f;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
