// default package

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class m44 implements View.OnClickListener {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ ckd b;
    public final /* synthetic */ h6 c;

    public m44(h6 h6Var, boolean[] zArr, ckd ckdVar) {
        this.c = h6Var;
        this.a = zArr;
        this.b = ckdVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        p44 p44Var = (p44) this.c.b;
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        de[] deVarArr = {new de(3, null, p44Var.G.getContext())};
        TLRPC.TL_messages_getEmojiURL tL_messages_getEmojiURL = new TLRPC.TL_messages_getEmojiURL();
        p54 p54Var = p44Var.G;
        String str = p44Var.x;
        if (str == null) {
            str = p54Var.X0[0];
        }
        tL_messages_getEmojiURL.lang_code = str;
        bm.g3(new ql7((Object) this, (Object) deVarArr, ConnectionsManager.getInstance(p54Var.d1).sendRequest(tL_messages_getEmojiURL, new oo0((Object) this, (Object) deVarArr, (Object) this.b, (byte) 23)), (byte) 24), 1000L);
    }
}
