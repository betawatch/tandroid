// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class n4a implements TextView.OnEditorActionListener {
    public final /* synthetic */ m4a a;
    public final /* synthetic */ int b;
    public final /* synthetic */ TLRPC.Reaction c;
    public final /* synthetic */ ze[] d;
    public final /* synthetic */ View e;

    public n4a(m4a m4aVar, int i, TLRPC.Reaction reaction, ze[] zeVarArr, View view) {
        this.a = m4aVar;
        this.b = i;
        this.c = reaction;
        this.d = zeVarArr;
        this.e = view;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        m4a m4aVar = this.a;
        String obj = m4aVar.getText().toString();
        if (obj.length() > 12) {
            nm.E3(m4aVar);
            return true;
        }
        gj7.w1(this.b).D4(id9.e(this.c), obj);
        ze[] zeVarArr = this.d;
        ze zeVar = zeVarArr[0];
        if (zeVar != null) {
            zeVar.dismiss();
        }
        if (zeVarArr[0] == r4a.L) {
            r4a.L = null;
        }
        View view = this.e;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
