// default package

import org.json.JSONArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q75 implements iic {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ r85 b;
    public final /* synthetic */ TL_wallet.tonConnectSession c;
    public final /* synthetic */ String d;
    public final /* synthetic */ byte[] e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ q75(r85 r85Var, gg2 gg2Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, JSONArray jSONArray, TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest) {
        this.b = r85Var;
        this.f = gg2Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.g = jSONArray;
        this.h = tL_urlAuthResultRequest;
    }

    @Override // iic
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        r85 r85Var = this.b;
        switch (b) {
            case 0:
                t65 t65Var = (t65) this.f;
                l65 l65Var = (l65) this.g;
                TL_wallet.tonConnectSession tonconnectsession = this.c;
                String str = this.d;
                byte[] bArr = this.e;
                m85 m85Var = (m85) this.h;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                r85Var.getClass();
                if (tL_error == null && tonconnectchallenge != null) {
                    Utilities.e.c(new ko0((Object) r85Var, (Object) l65Var, (Object) tonconnectsession, (Object) str, (Object) bArr, (Object) m85Var, (Object) tonconnectchallenge, (Object) t65Var, (byte) 4));
                    break;
                } else {
                    t65Var.a(r85.z(tL_error, "registerKey"));
                    break;
                }
            default:
                gg2 gg2Var = (gg2) this.f;
                TL_wallet.tonConnectSession tonconnectsession2 = this.c;
                String str2 = this.d;
                byte[] bArr2 = this.e;
                JSONArray jSONArray = (JSONArray) this.g;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) this.h;
                l65 l65Var2 = (l65) obj;
                String str3 = (String) obj2;
                r85Var.getClass();
                if (str3 == null && l65Var2 != null) {
                    l65 b2 = l65Var2.b();
                    Utilities.e.c(new ko0((Object) r85Var, (Object) b2, (Object) tonconnectsession2, (Object) str2, (Object) bArr2, (Object) jSONArray, (Object) tL_urlAuthResultRequest, (Object) new gg2(b2, gg2Var, (byte) 23), (byte) 5));
                    break;
                } else {
                    if (str3 == null) {
                        str3 = "Recovery phrase is unavailable";
                    }
                    gg2Var.a(null, str3);
                    break;
                }
        }
    }

    public /* synthetic */ q75(r85 r85Var, t65 t65Var, l65 l65Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, m85 m85Var) {
        this.b = r85Var;
        this.f = t65Var;
        this.g = l65Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.h = m85Var;
    }
}
