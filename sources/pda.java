// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class pda implements TextView.OnEditorActionListener {
    public final /* synthetic */ oda a;
    public final /* synthetic */ int b;
    public final /* synthetic */ TLRPC.Reaction c;
    public final /* synthetic */ ef[] d;
    public final /* synthetic */ View e;

    public pda(oda odaVar, int i, TLRPC.Reaction reaction, ef[] efVarArr, View view) {
        this.a = odaVar;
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
        oda odaVar = this.a;
        String obj = odaVar.getText().toString();
        if (obj.length() > 12) {
            cn.D3(odaVar);
            return true;
        }
        cq7.w1(this.b).C4(pl9.d(this.c), obj);
        ef[] efVarArr = this.d;
        ef efVar = efVarArr[0];
        if (efVar != null) {
            efVar.dismiss();
        }
        if (efVarArr[0] == uda.L) {
            uda.L = null;
        }
        View view = this.e;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
