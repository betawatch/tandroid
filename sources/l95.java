// default package

import org.json.JSONArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l95 implements zkc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ ma5 b;
    public final /* synthetic */ TL_wallet.tonConnectSession c;
    public final /* synthetic */ String d;
    public final /* synthetic */ byte[] e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ l95(ma5 ma5Var, pg2 pg2Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, JSONArray jSONArray, TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest) {
        this.b = ma5Var;
        this.f = pg2Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.g = jSONArray;
        this.h = tL_urlAuthResultRequest;
    }

    @Override // zkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        ma5 ma5Var = this.b;
        switch (b) {
            case 0:
                u75 u75Var = (u75) this.f;
                h85 h85Var = (h85) this.g;
                TL_wallet.tonConnectSession tonconnectsession = this.c;
                String str = this.d;
                byte[] bArr = this.e;
                ha5 ha5Var = (ha5) this.h;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ma5Var.getClass();
                if (tL_error == null && tonconnectchallenge != null) {
                    Utilities.e.b(new vo0((Object) ma5Var, (Object) h85Var, (Object) tonconnectsession, (Object) str, (Object) bArr, (Object) ha5Var, (Object) tonconnectchallenge, (Object) u75Var, (byte) 4));
                    break;
                } else {
                    u75Var.a(ma5.z(tL_error, "registerKey"));
                    break;
                }
            default:
                pg2 pg2Var = (pg2) this.f;
                TL_wallet.tonConnectSession tonconnectsession2 = this.c;
                String str2 = this.d;
                byte[] bArr2 = this.e;
                JSONArray jSONArray = (JSONArray) this.g;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) this.h;
                h85 h85Var2 = (h85) obj;
                String str3 = (String) obj2;
                ma5Var.getClass();
                if (str3 == null && h85Var2 != null) {
                    h85 b2 = h85Var2.b();
                    Utilities.e.b(new vo0((Object) ma5Var, (Object) b2, (Object) tonconnectsession2, (Object) str2, (Object) bArr2, (Object) jSONArray, (Object) tL_urlAuthResultRequest, (Object) new pg2(b2, pg2Var, (byte) 23), (byte) 5));
                    break;
                } else {
                    if (str3 == null) {
                        str3 = "Recovery phrase is unavailable";
                    }
                    pg2Var.a(null, str3);
                    break;
                }
        }
    }

    public /* synthetic */ l95(ma5 ma5Var, u75 u75Var, h85 h85Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, ha5 ha5Var) {
        this.b = ma5Var;
        this.f = u75Var;
        this.g = h85Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.h = ha5Var;
    }
}
