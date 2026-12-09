// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class h4a implements TextView.OnEditorActionListener {
    public final /* synthetic */ g4a a;
    public final /* synthetic */ int b;
    public final /* synthetic */ TLRPC.Reaction c;
    public final /* synthetic */ de[] d;
    public final /* synthetic */ View e;

    public h4a(g4a g4aVar, int i, TLRPC.Reaction reaction, de[] deVarArr, View view) {
        this.a = g4aVar;
        this.b = i;
        this.c = reaction;
        this.d = deVarArr;
        this.e = view;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        g4a g4aVar = this.a;
        String obj = g4aVar.getText().toString();
        if (obj.length() > 12) {
            bm.C3(g4aVar);
            return true;
        }
        xi7.s1(this.b).x4(bd9.d(this.c), obj);
        de[] deVarArr = this.d;
        de deVar = deVarArr[0];
        if (deVar != null) {
            deVar.dismiss();
        }
        if (deVarArr[0] == m4a.I) {
            m4a.I = null;
        }
        View view = this.e;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
