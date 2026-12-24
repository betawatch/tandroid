// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class pea implements TextView.OnEditorActionListener {
    public final /* synthetic */ oea a;
    public final /* synthetic */ int b;
    public final /* synthetic */ TLRPC.Reaction c;
    public final /* synthetic */ ef[] d;
    public final /* synthetic */ View e;

    public pea(oea oeaVar, int i, TLRPC.Reaction reaction, ef[] efVarArr, View view) {
        this.a = oeaVar;
        this.b = i;
        this.c = reaction;
        this.d = efVarArr;
        this.e = view;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        oea oeaVar = this.a;
        String obj = oeaVar.getText().toString();
        if (obj.length() > 12) {
            cn.D3(oeaVar);
            return true;
        }
        pq7.v1(this.b).B4(pm9.d(this.c), obj);
        ef[] efVarArr = this.d;
        ef efVar = efVarArr[0];
        if (efVar != null) {
            efVar.dismiss();
        }
        if (efVarArr[0] == uea.L) {
            uea.L = null;
        }
        View view = this.e;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
