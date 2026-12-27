// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ida implements TextView.OnEditorActionListener {
    public final /* synthetic */ hda a;
    public final /* synthetic */ int b;
    public final /* synthetic */ TLRPC.Reaction c;
    public final /* synthetic */ df[] d;
    public final /* synthetic */ View e;

    public ida(hda hdaVar, int i, TLRPC.Reaction reaction, df[] dfVarArr, View view) {
        this.a = hdaVar;
        this.b = i;
        this.c = reaction;
        this.d = dfVarArr;
        this.e = view;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        hda hdaVar = this.a;
        String obj = hdaVar.getText().toString();
        if (obj.length() > 12) {
            an.E3(hdaVar);
            return true;
        }
        wp7.w1(this.b).D4(kl9.d(this.c), obj);
        df[] dfVarArr = this.d;
        df dfVar = dfVarArr[0];
        if (dfVar != null) {
            dfVar.dismiss();
        }
        if (dfVarArr[0] == nda.L) {
            nda.L = null;
        }
        View view = this.e;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
