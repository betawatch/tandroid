// default package

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class t24 implements View.OnClickListener {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ sed b;
    public final /* synthetic */ g6 c;

    public t24(g6 g6Var, boolean[] zArr, sed sedVar) {
        this.c = g6Var;
        this.a = zArr;
        this.b = sedVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        w24 w24Var = (w24) this.c.b;
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        hd[] hdVarArr = {new hd(3, null, w24Var.G.getContext())};
        TLRPC.TL_messages_getEmojiURL tL_messages_getEmojiURL = new TLRPC.TL_messages_getEmojiURL();
        w34 w34Var = w24Var.G;
        String str = w24Var.x;
        if (str == null) {
            str = w34Var.X0[0];
        }
        tL_messages_getEmojiURL.lang_code = str;
        gl.e3(new li7((Object) this, (Object) hdVarArr, ConnectionsManager.getInstance(w34Var.d1).sendRequest(tL_messages_getEmojiURL, new qn0((Object) this, (Object) hdVarArr, (Object) this.b, (byte) 23)), (byte) 24), 1000L);
    }
}
