// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class b0a implements TextView.OnEditorActionListener {
    public final /* synthetic */ a0a a;
    public final /* synthetic */ int b;
    public final /* synthetic */ TLRPC.Reaction c;
    public final /* synthetic */ id[] d;
    public final /* synthetic */ View e;

    public b0a(a0a a0aVar, int i, TLRPC.Reaction reaction, id[] idVarArr, View view) {
        this.a = a0aVar;
        this.b = i;
        this.c = reaction;
        this.d = idVarArr;
        this.e = view;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        a0a a0aVar = this.a;
        String obj = a0aVar.getText().toString();
        if (obj.length() > 12) {
            hl.A3(a0aVar);
            return true;
        }
        ef7.s1(this.b).w4(k89.d(this.c), obj);
        id[] idVarArr = this.d;
        id idVar = idVarArr[0];
        if (idVar != null) {
            idVar.dismiss();
        }
        if (idVarArr[0] == g0a.I) {
            g0a.I = null;
        }
        View view = this.e;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
