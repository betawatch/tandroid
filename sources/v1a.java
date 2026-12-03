// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class v1a implements TextView.OnEditorActionListener {
    public final /* synthetic */ u1a a;
    public final /* synthetic */ int b;
    public final /* synthetic */ TLRPC.Reaction c;
    public final /* synthetic */ pd[] d;
    public final /* synthetic */ View e;

    public v1a(u1a u1aVar, int i, TLRPC.Reaction reaction, pd[] pdVarArr, View view) {
        this.a = u1aVar;
        this.b = i;
        this.c = reaction;
        this.d = pdVarArr;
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
            ol.A3(u1aVar);
            return true;
        }
        zg7.s1(this.b).v4(fa9.d(this.c), obj);
        pd[] pdVarArr = this.d;
        pd pdVar = pdVarArr[0];
        if (pdVar != null) {
            pdVar.dismiss();
        }
        if (pdVarArr[0] == a2a.I) {
            a2a.I = null;
        }
        View view = this.e;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
