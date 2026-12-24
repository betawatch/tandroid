// default package

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_messages_getEmojiURL;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class k44 implements View.OnClickListener {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ mnd b;
    public final /* synthetic */ h6 c;

    public k44(h6 h6Var, boolean[] zArr, mnd mndVar) {
        this.c = h6Var;
        this.a = zArr;
        this.b = mndVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        n44 n44Var = (n44) this.c.b;
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        de[] deVarArr = {new de(3, null, n44Var.G.getContext())};
        TLMethod_messages_getEmojiURL tLMethod_messages_getEmojiURL = new TLMethod_messages_getEmojiURL();
        n54 n54Var = n44Var.G;
        String str = n44Var.x;
        if (str == null) {
            str = n54Var.X0[0];
        }
        tLMethod_messages_getEmojiURL.lang_code = str;
        bm.h3(new um7((Object) this, (Object) deVarArr, ConnectionsManager.getInstance(n54Var.d1).sendRequest(tLMethod_messages_getEmojiURL, new mo0((Object) this, (Object) deVarArr, (Object) this.b, (byte) 23)), (byte) 24), 1000L);
    }
}
