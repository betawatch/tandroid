// default package

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class p34 implements View.OnClickListener {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ rfd b;
    public final /* synthetic */ g6 c;

    public p34(g6 g6Var, boolean[] zArr, rfd rfdVar) {
        this.c = g6Var;
        this.a = zArr;
        this.b = rfdVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        s34 s34Var = (s34) this.c.b;
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        qd[] qdVarArr = {new qd(3, null, s34Var.G.getContext())};
        TLRPC.TL_messages_getEmojiURL tL_messages_getEmojiURL = new TLRPC.TL_messages_getEmojiURL();
        s44 s44Var = s34Var.G;
        String str = s34Var.x;
        if (str == null) {
            str = s44Var.X0[0];
        }
        tL_messages_getEmojiURL.lang_code = str;
        pl.f3(new fj7((Object) this, (Object) qdVarArr, ConnectionsManager.getInstance(s44Var.d1).sendRequest(tL_messages_getEmojiURL, new do0((Object) this, (Object) qdVarArr, (Object) this.b, (byte) 23)), (byte) 24), 1000L);
    }
}
