// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class v1a implements TextView.OnEditorActionListener {
    public final /* synthetic */ u1a a;
    public final /* synthetic */ int b;
    public final /* synthetic */ TLRPC.Reaction c;
    public final /* synthetic */ qd[] d;
    public final /* synthetic */ View e;

    public v1a(u1a u1aVar, int i, TLRPC.Reaction reaction, qd[] qdVarArr, View view) {
        this.a = u1aVar;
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
        u1a u1aVar = this.a;
        String obj = u1aVar.getText().toString();
        if (obj.length() > 12) {
            pl.B3(u1aVar);
            return true;
        }
        ah7.s1(this.b).x4(ga9.d(this.c), obj);
        qd[] qdVarArr = this.d;
        qd qdVar = qdVarArr[0];
        if (qdVar != null) {
            qdVar.dismiss();
        }
        if (qdVarArr[0] == a2a.I) {
            a2a.I = null;
        }
        View view = this.e;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
