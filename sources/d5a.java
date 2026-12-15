// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class d5a implements TextView.OnEditorActionListener {
    public final /* synthetic */ c5a a;
    public final /* synthetic */ int b;
    public final /* synthetic */ TLRPC.Reaction c;
    public final /* synthetic */ de[] d;
    public final /* synthetic */ View e;

    public d5a(c5a c5aVar, int i, TLRPC.Reaction reaction, de[] deVarArr, View view) {
        this.a = c5aVar;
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
        c5a c5aVar = this.a;
        String obj = c5aVar.getText().toString();
        if (obj.length() > 12) {
            bm.C3(c5aVar);
            return true;
        }
        ij7.s1(this.b).x4(ud9.d(this.c), obj);
        de[] deVarArr = this.d;
        de deVar = deVarArr[0];
        if (deVar != null) {
            deVar.dismiss();
        }
        if (deVarArr[0] == i5a.I) {
            i5a.I = null;
        }
        View view = this.e;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
