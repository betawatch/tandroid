// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class g5a implements TextView.OnEditorActionListener {
    public final /* synthetic */ f5a a;
    public final /* synthetic */ int b;
    public final /* synthetic */ TLRPC.Reaction c;
    public final /* synthetic */ de[] d;
    public final /* synthetic */ View e;

    public g5a(f5a f5aVar, int i, TLRPC.Reaction reaction, de[] deVarArr, View view) {
        this.a = f5aVar;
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
        f5a f5aVar = this.a;
        String obj = f5aVar.getText().toString();
        if (obj.length() > 12) {
            bm.C3(f5aVar);
            return true;
        }
        lj7.s1(this.b).x4(xd9.d(this.c), obj);
        de[] deVarArr = this.d;
        de deVar = deVarArr[0];
        if (deVar != null) {
            deVar.dismiss();
        }
        if (deVarArr[0] == l5a.I) {
            l5a.I = null;
        }
        View view = this.e;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
