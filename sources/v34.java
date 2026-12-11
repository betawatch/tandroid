// default package

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class v34 implements View.OnClickListener {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ xhd b;
    public final /* synthetic */ h6 c;

    public v34(h6 h6Var, boolean[] zArr, xhd xhdVar) {
        this.c = h6Var;
        this.a = zArr;
        this.b = xhdVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        y34 y34Var = (y34) this.c.b;
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        ce[] ceVarArr = {new ce(3, null, y34Var.G.getContext())};
        TLRPC.TL_messages_getEmojiURL tL_messages_getEmojiURL = new TLRPC.TL_messages_getEmojiURL();
        y44 y44Var = y34Var.G;
        String str = y34Var.x;
        if (str == null) {
            str = y44Var.X0[0];
        }
        tL_messages_getEmojiURL.lang_code = str;
        am.g3(new pk7((Object) this, (Object) ceVarArr, ConnectionsManager.getInstance(y44Var.d1).sendRequest(tL_messages_getEmojiURL, new oo0((Object) this, (Object) ceVarArr, (Object) this.b, (byte) 23)), (byte) 24), 1000L);
    }
}
