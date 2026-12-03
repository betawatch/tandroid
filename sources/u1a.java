// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class u1a implements TextView.OnEditorActionListener {
    public final /* synthetic */ t1a a;
    public final /* synthetic */ int b;
    public final /* synthetic */ TLRPC.Reaction c;
    public final /* synthetic */ pd[] d;
    public final /* synthetic */ View e;

    public u1a(t1a t1aVar, int i, TLRPC.Reaction reaction, pd[] pdVarArr, View view) {
        this.a = t1aVar;
        this.b = i;
        this.c = reaction;
        this.d = pdVarArr;
        this.e = view;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        t1a t1aVar = this.a;
        String obj = t1aVar.getText().toString();
        if (obj.length() > 12) {
            ol.A3(t1aVar);
            return true;
        }
        yg7.s1(this.b).v4(ea9.d(this.c), obj);
        pd[] pdVarArr = this.d;
        pd pdVar = pdVarArr[0];
        if (pdVar != null) {
            pdVar.dismiss();
        }
        if (pdVarArr[0] == z1a.I) {
            z1a.I = null;
        }
        View view = this.e;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
