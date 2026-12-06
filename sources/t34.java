// default package

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class t34 implements View.OnClickListener {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ in6 b;
    public final /* synthetic */ h6 c;

    public t34(h6 h6Var, boolean[] zArr, in6 in6Var) {
        this.c = h6Var;
        this.a = zArr;
        this.b = in6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        w34 w34Var = (w34) this.c.b;
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        wd[] wdVarArr = {new wd(3, null, w34Var.G.getContext())};
        TLRPC.TL_messages_getEmojiURL tL_messages_getEmojiURL = new TLRPC.TL_messages_getEmojiURL();
        w44 w44Var = w34Var.G;
        String str = w34Var.x;
        if (str == null) {
            str = w44Var.X0[0];
        }
        tL_messages_getEmojiURL.lang_code = str;
        ul.f3(new wj7((Object) this, (Object) wdVarArr, ConnectionsManager.getInstance(w44Var.d1).sendRequest(tL_messages_getEmojiURL, new io0((Object) this, (Object) wdVarArr, (Object) this.b, (byte) 23)), (byte) 24), 1000L);
    }
}
