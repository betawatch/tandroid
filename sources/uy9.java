// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class uy9 implements TextView.OnEditorActionListener {
    public final /* synthetic */ ty9 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ TLRPC.Reaction c;
    public final /* synthetic */ hd[] d;
    public final /* synthetic */ View e;

    public uy9(ty9 ty9Var, int i, TLRPC.Reaction reaction, hd[] hdVarArr, View view) {
        this.a = ty9Var;
        this.b = i;
        this.c = reaction;
        this.d = hdVarArr;
        this.e = view;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        ty9 ty9Var = this.a;
        String obj = ty9Var.getText().toString();
        if (obj.length() > 12) {
            gl.A3(ty9Var);
            return true;
        }
        ce7.s1(this.b).w4(e79.d(this.c), obj);
        hd[] hdVarArr = this.d;
        hd hdVar = hdVarArr[0];
        if (hdVar != null) {
            hdVar.dismiss();
        }
        if (hdVarArr[0] == zy9.I) {
            zy9.I = null;
        }
        View view = this.e;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
