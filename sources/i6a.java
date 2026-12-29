// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class i6a implements TextView.OnEditorActionListener {
    public final /* synthetic */ h6a a;
    public final /* synthetic */ int b;
    public final /* synthetic */ TLRPC.Reaction c;
    public final /* synthetic */ ze[] d;
    public final /* synthetic */ View e;

    public i6a(h6a h6aVar, int i, TLRPC.Reaction reaction, ze[] zeVarArr, View view) {
        this.a = h6aVar;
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
        h6a h6aVar = this.a;
        String obj = h6aVar.getText().toString();
        if (obj.length() > 12) {
            nm.E3(h6aVar);
            return true;
        }
        mk7.w1(this.b).B4(af9.e(this.c), obj);
        ze[] zeVarArr = this.d;
        ze zeVar = zeVarArr[0];
        if (zeVar != null) {
            zeVar.dismiss();
        }
        if (zeVarArr[0] == m6a.L) {
            m6a.L = null;
        }
        View view = this.e;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
