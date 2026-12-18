// default package

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class f74 implements View.OnClickListener {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ sud b;
    public final /* synthetic */ h6 c;

    public f74(h6 h6Var, boolean[] zArr, sud sudVar) {
        this.c = h6Var;
        this.a = zArr;
        this.b = sudVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        i74 i74Var = (i74) this.c.b;
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        ee[] eeVarArr = {new ee(3, null, i74Var.J.getContext())};
        TLRPC.TL_messages_getEmojiURL tL_messages_getEmojiURL = new TLRPC.TL_messages_getEmojiURL();
        i84 i84Var = i74Var.J;
        String str = i74Var.x;
        if (str == null) {
            str = i84Var.a1[0];
        }
        tL_messages_getEmojiURL.lang_code = str;
        cm.g3(new ir7((Object) this, (Object) eeVarArr, ConnectionsManager.getInstance(i84Var.g1).sendRequest(tL_messages_getEmojiURL, new ep0((Object) this, (Object) eeVarArr, (Object) this.b, (byte) 23)), (byte) 24), 1000L);
    }
}
