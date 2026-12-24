// default package

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_messages_getEmojiURL;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class m84 implements View.OnClickListener {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ fxd b;
    public final /* synthetic */ h6 c;

    public m84(h6 h6Var, boolean[] zArr, fxd fxdVar) {
        this.c = h6Var;
        this.a = zArr;
        this.b = fxdVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        p84 p84Var = (p84) this.c.b;
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        ef[] efVarArr = {new ef(3, null, p84Var.J.getContext())};
        TLMethod_messages_getEmojiURL tLMethod_messages_getEmojiURL = new TLMethod_messages_getEmojiURL();
        p94 p94Var = p84Var.J;
        String str = p84Var.x;
        if (str == null) {
            str = p94Var.a1[0];
        }
        tLMethod_messages_getEmojiURL.lang_code = str;
        cn.h3(new us7((Object) this, (Object) efVarArr, ConnectionsManager.getInstance(p94Var.g1).sendRequest(tLMethod_messages_getEmojiURL, new eq0((Object) this, (Object) efVarArr, (Object) this.b, (byte) 23)), (byte) 24), 1000L);
    }
}
