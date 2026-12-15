// default package

import org.json.JSONArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class da5 implements qmc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ eb5 b;
    public final /* synthetic */ TL_wallet.tonConnectSession c;
    public final /* synthetic */ String d;
    public final /* synthetic */ byte[] e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ da5(eb5 eb5Var, xg2 xg2Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, JSONArray jSONArray, TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest) {
        this.b = eb5Var;
        this.f = xg2Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.g = jSONArray;
        this.h = tL_urlAuthResultRequest;
    }

    @Override // qmc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        eb5 eb5Var = this.b;
        switch (b) {
            case 0:
                l85 l85Var = (l85) this.f;
                y85 y85Var = (y85) this.g;
                TL_wallet.tonConnectSession tonconnectsession = this.c;
                String str = this.d;
                byte[] bArr = this.e;
                za5 za5Var = (za5) this.h;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                eb5Var.getClass();
                if (tL_error == null && tonconnectchallenge != null) {
                    Utilities.e.b(new wo0((Object) eb5Var, (Object) y85Var, (Object) tonconnectsession, (Object) str, (Object) bArr, (Object) za5Var, (Object) tonconnectchallenge, (Object) l85Var, (byte) 4));
                    break;
                } else {
                    l85Var.a(eb5.z(tL_error, "registerKey"));
                    break;
                }
            default:
                xg2 xg2Var = (xg2) this.f;
                TL_wallet.tonConnectSession tonconnectsession2 = this.c;
                String str2 = this.d;
                byte[] bArr2 = this.e;
                JSONArray jSONArray = (JSONArray) this.g;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) this.h;
                y85 y85Var2 = (y85) obj;
                String str3 = (String) obj2;
                eb5Var.getClass();
                if (str3 == null && y85Var2 != null) {
                    y85 b2 = y85Var2.b();
                    Utilities.e.b(new wo0((Object) eb5Var, (Object) b2, (Object) tonconnectsession2, (Object) str2, (Object) bArr2, (Object) jSONArray, (Object) tL_urlAuthResultRequest, (Object) new xg2(b2, xg2Var, (byte) 22), (byte) 5));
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

    public /* synthetic */ da5(eb5 eb5Var, l85 l85Var, y85 y85Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, za5 za5Var) {
        this.b = eb5Var;
        this.f = l85Var;
        this.g = y85Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.h = za5Var;
    }
}
