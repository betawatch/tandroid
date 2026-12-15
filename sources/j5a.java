// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class j5a implements TextView.OnEditorActionListener {
    public final /* synthetic */ i5a a;
    public final /* synthetic */ int b;
    public final /* synthetic */ TLRPC.Reaction c;
    public final /* synthetic */ de[] d;
    public final /* synthetic */ View e;

    public j5a(i5a i5aVar, int i, TLRPC.Reaction reaction, de[] deVarArr, View view) {
        this.a = i5aVar;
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
        i5a i5aVar = this.a;
        String obj = i5aVar.getText().toString();
        if (obj.length() > 12) {
            bm.C3(i5aVar);
            return true;
        }
        oj7.s1(this.b).x4(ae9.d(this.c), obj);
        de[] deVarArr = this.d;
        de deVar = deVarArr[0];
        if (deVar != null) {
            deVar.dismiss();
        }
        if (deVarArr[0] == o5a.I) {
            o5a.I = null;
        }
        View view = this.e;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
