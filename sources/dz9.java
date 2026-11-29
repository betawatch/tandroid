// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class dz9 implements TextView.OnEditorActionListener {
    public final /* synthetic */ cz9 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ TLRPC.Reaction c;
    public final /* synthetic */ ie[] d;
    public final /* synthetic */ View e;

    public dz9(cz9 cz9Var, int i, TLRPC.Reaction reaction, ie[] ieVarArr, View view) {
        this.a = cz9Var;
        this.b = i;
        this.c = reaction;
        this.d = ieVarArr;
        this.e = view;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        cz9 cz9Var = this.a;
        String obj = cz9Var.getText().toString();
        if (obj.length() > 12) {
            hm.z3(cz9Var);
            return true;
        }
        ye7.t1(this.b).x4(l79.d(this.c), obj);
        ie[] ieVarArr = this.d;
        ie ieVar = ieVarArr[0];
        if (ieVar != null) {
            ieVar.dismiss();
        }
        if (ieVarArr[0] == iz9.I) {
            iz9.I = null;
        }
        View view = this.e;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
