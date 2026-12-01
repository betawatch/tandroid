// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class f1a implements TextView.OnEditorActionListener {
    public final /* synthetic */ e1a a;
    public final /* synthetic */ int b;
    public final /* synthetic */ TLRPC.Reaction c;
    public final /* synthetic */ hd[] d;
    public final /* synthetic */ View e;

    public f1a(e1a e1aVar, int i, TLRPC.Reaction reaction, hd[] hdVarArr, View view) {
        this.a = e1aVar;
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
        e1a e1aVar = this.a;
        String obj = e1aVar.getText().toString();
        if (obj.length() > 12) {
            gl.A3(e1aVar);
            return true;
        }
        fg7.s1(this.b).w4(o99.d(this.c), obj);
        hd[] hdVarArr = this.d;
        hd hdVar = hdVarArr[0];
        if (hdVar != null) {
            hdVar.dismiss();
        }
        if (hdVarArr[0] == k1a.I) {
            k1a.I = null;
        }
        View view = this.e;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
