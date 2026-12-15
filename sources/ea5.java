// default package

import org.json.JSONArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ea5 implements smc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ fb5 b;
    public final /* synthetic */ TL_wallet.tonConnectSession c;
    public final /* synthetic */ String d;
    public final /* synthetic */ byte[] e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ ea5(fb5 fb5Var, xg2 xg2Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, JSONArray jSONArray, TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest) {
        this.b = fb5Var;
        this.f = xg2Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.g = jSONArray;
        this.h = tL_urlAuthResultRequest;
    }

    @Override // smc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        fb5 fb5Var = this.b;
        switch (b) {
            case 0:
                m85 m85Var = (m85) this.f;
                z85 z85Var = (z85) this.g;
                TL_wallet.tonConnectSession tonconnectsession = this.c;
                String str = this.d;
                byte[] bArr = this.e;
                ab5 ab5Var = (ab5) this.h;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                fb5Var.getClass();
                if (tL_error == null && tonconnectchallenge != null) {
                    Utilities.e.b(new wo0((Object) fb5Var, (Object) z85Var, (Object) tonconnectsession, (Object) str, (Object) bArr, (Object) ab5Var, (Object) tonconnectchallenge, (Object) m85Var, (byte) 4));
                    break;
                } else {
                    m85Var.a(fb5.z(tL_error, "registerKey"));
                    break;
                }
            default:
                xg2 xg2Var = (xg2) this.f;
                TL_wallet.tonConnectSession tonconnectsession2 = this.c;
                String str2 = this.d;
                byte[] bArr2 = this.e;
                JSONArray jSONArray = (JSONArray) this.g;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) this.h;
                z85 z85Var2 = (z85) obj;
                String str3 = (String) obj2;
                fb5Var.getClass();
                if (str3 == null && z85Var2 != null) {
                    z85 b2 = z85Var2.b();
                    Utilities.e.b(new wo0((Object) fb5Var, (Object) b2, (Object) tonconnectsession2, (Object) str2, (Object) bArr2, (Object) jSONArray, (Object) tL_urlAuthResultRequest, (Object) new xg2(b2, xg2Var, (byte) 22), (byte) 5));
                    break;
                } else {
                    if (str3 == null) {
                        str3 = "Recovery phrase is unavailable";
                    }
                    xg2Var.a(null, str3);
                    break;
                }
        }
    }

    public /* synthetic */ ea5(fb5 fb5Var, m85 m85Var, z85 z85Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, ab5 ab5Var) {
        this.b = fb5Var;
        this.f = m85Var;
        this.g = z85Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.h = ab5Var;
    }
}
