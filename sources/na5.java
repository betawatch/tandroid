// default package

import org.json.JSONArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class na5 implements vpc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ pb5 b;
    public final /* synthetic */ TL_wallet.tonConnectSession c;
    public final /* synthetic */ String d;
    public final /* synthetic */ byte[] e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ na5(pb5 pb5Var, xg2 xg2Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, JSONArray jSONArray, TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest) {
        this.b = pb5Var;
        this.f = xg2Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.g = jSONArray;
        this.h = tL_urlAuthResultRequest;
    }

    @Override // vpc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        pb5 pb5Var = this.b;
        switch (b) {
            case 0:
                w85 w85Var = (w85) this.f;
                j95 j95Var = (j95) this.g;
                TL_wallet.tonConnectSession tonconnectsession = this.c;
                String str = this.d;
                byte[] bArr = this.e;
                kb5 kb5Var = (kb5) this.h;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                pb5Var.getClass();
                if (tL_error == null && tonconnectchallenge != null) {
                    Utilities.e.b(new uo0((Object) pb5Var, (Object) j95Var, (Object) tonconnectsession, (Object) str, (Object) bArr, (Object) kb5Var, (Object) tonconnectchallenge, (Object) w85Var, (byte) 4));
                    break;
                } else {
                    w85Var.a(pb5.z(tL_error, "registerKey"));
                    break;
                }
            default:
                xg2 xg2Var = (xg2) this.f;
                TL_wallet.tonConnectSession tonconnectsession2 = this.c;
                String str2 = this.d;
                byte[] bArr2 = this.e;
                JSONArray jSONArray = (JSONArray) this.g;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) this.h;
                j95 j95Var2 = (j95) obj;
                String str3 = (String) obj2;
                pb5Var.getClass();
                if (str3 == null && j95Var2 != null) {
                    j95 b2 = j95Var2.b();
                    Utilities.e.b(new uo0((Object) pb5Var, (Object) b2, (Object) tonconnectsession2, (Object) str2, (Object) bArr2, (Object) jSONArray, (Object) tL_urlAuthResultRequest, (Object) new xg2(b2, xg2Var, (byte) 22), (byte) 5));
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

    public /* synthetic */ na5(pb5 pb5Var, w85 w85Var, j95 j95Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, kb5 kb5Var) {
        this.b = pb5Var;
        this.f = w85Var;
        this.g = j95Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.h = kb5Var;
    }
}
