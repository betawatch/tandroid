// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ra4 implements TextView.OnEditorActionListener {
    public final /* synthetic */ qa4 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ k97 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ wd[] e;
    public final /* synthetic */ View f;
    public final /* synthetic */ ua4 g;

    public ra4(ua4 ua4Var, qa4 qa4Var, int i, k97 k97Var, boolean z, wd[] wdVarArr, View view) {
        this.g = ua4Var;
        this.a = qa4Var;
        this.b = i;
        this.c = k97Var;
        this.d = z;
        this.e = wdVarArr;
        this.f = view;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        qa4 qa4Var = this.a;
        if (qa4Var.getText().toString().length() > this.b) {
            ul.B3(qa4Var);
            return true;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {qa4Var.getText()};
        ua4 ua4Var = this.g;
        tL_textWithEntities.entities = yw6.d0(ua4Var.a).Y(charSequenceArr, true, true);
        CharSequence charSequence = charSequenceArr[0];
        tL_textWithEntities.text = charSequence == null ? "" : charSequence.toString();
        ua4Var.a(this.c, tL_textWithEntities, this.d);
        wd[] wdVarArr = this.e;
        wd wdVar = wdVarArr[0];
        if (wdVar != null) {
            wdVar.dismiss();
        }
        if (wdVarArr[0] == ua4.i) {
            ua4.i = null;
        }
        View view = this.f;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
