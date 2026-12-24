// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class f7a implements TextView.OnEditorActionListener {
    public final /* synthetic */ e7a a;
    public final /* synthetic */ int b;
    public final /* synthetic */ TLRPC.Reaction c;
    public final /* synthetic */ de[] d;
    public final /* synthetic */ View e;

    public f7a(e7a e7aVar, int i, TLRPC.Reaction reaction, de[] deVarArr, View view) {
        this.a = e7aVar;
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
        e7a e7aVar = this.a;
        String obj = e7aVar.getText().toString();
        if (obj.length() > 12) {
            bm.D3(e7aVar);
            return true;
        }
        pk7.u1(this.b).z4(vf9.d(this.c), obj);
        de[] deVarArr = this.d;
        de deVar = deVarArr[0];
        if (deVar != null) {
            deVar.dismiss();
        }
        if (deVarArr[0] == k7a.I) {
            k7a.I = null;
        }
        View view = this.e;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
