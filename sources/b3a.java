// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class b3a implements TextView.OnEditorActionListener {
    public final /* synthetic */ a3a a;
    public final /* synthetic */ int b;
    public final /* synthetic */ TLRPC.Reaction c;
    public final /* synthetic */ qd[] d;
    public final /* synthetic */ View e;

    public b3a(a3a a3aVar, int i, TLRPC.Reaction reaction, qd[] qdVarArr, View view) {
        this.a = a3aVar;
        this.b = i;
        this.c = reaction;
        this.d = qdVarArr;
        this.e = view;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        a3a a3aVar = this.a;
        String obj = a3aVar.getText().toString();
        if (obj.length() > 12) {
            pl.B3(a3aVar);
            return true;
        }
        kh7.s1(this.b).x4(nb9.d(this.c), obj);
        qd[] qdVarArr = this.d;
        qd qdVar = qdVarArr[0];
        if (qdVar != null) {
            qdVar.dismiss();
        }
        if (qdVarArr[0] == g3a.I) {
            g3a.I = null;
        }
        View view = this.e;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
