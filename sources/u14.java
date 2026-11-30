// default package

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class u14 implements View.OnClickListener {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ wbd b;
    public final /* synthetic */ g6 c;

    public u14(g6 g6Var, boolean[] zArr, wbd wbdVar) {
        this.c = g6Var;
        this.a = zArr;
        this.b = wbdVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        x14 x14Var = (x14) this.c.b;
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        hd[] hdVarArr = {new hd(3, null, x14Var.G.getContext())};
        TLRPC.TL_messages_getEmojiURL tL_messages_getEmojiURL = new TLRPC.TL_messages_getEmojiURL();
        x24 x24Var = x14Var.G;
        String str = x14Var.x;
        if (str == null) {
            str = x24Var.X0[0];
        }
        tL_messages_getEmojiURL.lang_code = str;
        gl.e3(new ig7((Object) this, (Object) hdVarArr, ConnectionsManager.getInstance(x24Var.d1).sendRequest(tL_messages_getEmojiURL, new fn0((Object) this, (Object) hdVarArr, (Object) this.b, (byte) 23)), (byte) 24), 1000L);
    }
}
