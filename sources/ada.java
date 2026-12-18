// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ada implements TextView.OnEditorActionListener {
    public final /* synthetic */ zca a;
    public final /* synthetic */ int b;
    public final /* synthetic */ TLRPC.Reaction c;
    public final /* synthetic */ ee[] d;
    public final /* synthetic */ View e;

    public ada(zca zcaVar, int i, TLRPC.Reaction reaction, ee[] eeVarArr, View view) {
        this.a = zcaVar;
        this.b = i;
        this.c = reaction;
        this.d = eeVarArr;
        this.e = view;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        zca zcaVar = this.a;
        String obj = zcaVar.getText().toString();
        if (obj.length() > 12) {
            cm.C3(zcaVar);
            return true;
        }
        ep7.s1(this.b).x4(vk9.d(this.c), obj);
        ee[] eeVarArr = this.d;
        ee eeVar = eeVarArr[0];
        if (eeVar != null) {
            eeVar.dismiss();
        }
        if (eeVarArr[0] == fda.L) {
            fda.L = null;
        }
        View view = this.e;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
