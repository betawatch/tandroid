// default package

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class o34 implements View.OnClickListener {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ sfd b;
    public final /* synthetic */ g6 c;

    public o34(g6 g6Var, boolean[] zArr, sfd sfdVar) {
        this.c = g6Var;
        this.a = zArr;
        this.b = sfdVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        r34 r34Var = (r34) this.c.b;
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        pd[] pdVarArr = {new pd(3, null, r34Var.G.getContext())};
        TLRPC.TL_messages_getEmojiURL tL_messages_getEmojiURL = new TLRPC.TL_messages_getEmojiURL();
        r44 r44Var = r34Var.G;
        String str = r34Var.x;
        if (str == null) {
            str = r44Var.X0[0];
        }
        tL_messages_getEmojiURL.lang_code = str;
        ol.e3(new fj7((Object) this, (Object) pdVarArr, ConnectionsManager.getInstance(r44Var.d1).sendRequest(tL_messages_getEmojiURL, new co0((Object) this, (Object) pdVarArr, (Object) this.b, (byte) 23)), (byte) 24), 1000L);
    }
}
