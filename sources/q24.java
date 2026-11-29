// default package

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class q24 implements View.OnClickListener {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ jcd b;
    public final /* synthetic */ g6 c;

    public q24(g6 g6Var, boolean[] zArr, jcd jcdVar) {
        this.c = g6Var;
        this.a = zArr;
        this.b = jcdVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        t24 t24Var = (t24) this.c.b;
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        ie[] ieVarArr = {new ie(3, null, t24Var.G.getContext())};
        TLRPC.TL_messages_getEmojiURL tL_messages_getEmojiURL = new TLRPC.TL_messages_getEmojiURL();
        t34 t34Var = t24Var.G;
        String str = t24Var.x;
        if (str == null) {
            str = t34Var.X0[0];
        }
        tL_messages_getEmojiURL.lang_code = str;
        hm.d3(new eh7((Object) this, (Object) ieVarArr, ConnectionsManager.getInstance(t34Var.d1).sendRequest(tL_messages_getEmojiURL, new fo0((Object) this, (Object) ieVarArr, (Object) this.b, (byte) 23)), (byte) 24), 1000L);
    }
}
