// default package

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_messages_getEmojiURL;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class k84 implements View.OnClickListener {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ wvd b;
    public final /* synthetic */ h6 c;

    public k84(h6 h6Var, boolean[] zArr, wvd wvdVar) {
        this.c = h6Var;
        this.a = zArr;
        this.b = wvdVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        n84 n84Var = (n84) this.c.b;
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        ef[] efVarArr = {new ef(3, null, n84Var.J.getContext())};
        TLMethod_messages_getEmojiURL tLMethod_messages_getEmojiURL = new TLMethod_messages_getEmojiURL();
        n94 n94Var = n84Var.J;
        String str = n84Var.x;
        if (str == null) {
            str = n94Var.a1[0];
        }
        tLMethod_messages_getEmojiURL.lang_code = str;
        cn.h3(new gs7((Object) this, (Object) efVarArr, ConnectionsManager.getInstance(n94Var.g1).sendRequest(tLMethod_messages_getEmojiURL, new dq0((Object) this, (Object) efVarArr, (Object) this.b, (byte) 23)), (byte) 24), 1000L);
    }
}
