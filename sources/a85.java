// default package

import org.json.JSONArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a85 implements yjc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ b95 b;
    public final /* synthetic */ TL_wallet.tonConnectSession c;
    public final /* synthetic */ String d;
    public final /* synthetic */ byte[] e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ a85(b95 b95Var, gg2 gg2Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, JSONArray jSONArray, TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest) {
        this.b = b95Var;
        this.f = gg2Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.g = jSONArray;
        this.h = tL_urlAuthResultRequest;
    }

    @Override // yjc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        b95 b95Var = this.b;
        switch (b) {
            case 0:
                d75 d75Var = (d75) this.f;
                v65 v65Var = (v65) this.g;
                TL_wallet.tonConnectSession tonconnectsession = this.c;
                String str = this.d;
                byte[] bArr = this.e;
                w85 w85Var = (w85) this.h;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                b95Var.getClass();
                if (tL_error == null && tonconnectchallenge != null) {
                    Utilities.e.b(new lo0((Object) b95Var, (Object) v65Var, (Object) tonconnectsession, (Object) str, (Object) bArr, (Object) w85Var, (Object) tonconnectchallenge, (Object) d75Var, (byte) 4));
                    break;
                } else {
                    d75Var.a(b95.z(tL_error, "registerKey"));
                    break;
                }
            default:
                gg2 gg2Var = (gg2) this.f;
                TL_wallet.tonConnectSession tonconnectsession2 = this.c;
                String str2 = this.d;
                byte[] bArr2 = this.e;
                JSONArray jSONArray = (JSONArray) this.g;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) this.h;
                v65 v65Var2 = (v65) obj;
                String str3 = (String) obj2;
                b95Var.getClass();
                if (str3 == null && v65Var2 != null) {
                    v65 b2 = v65Var2.b();
                    Utilities.e.b(new lo0((Object) b95Var, (Object) b2, (Object) tonconnectsession2, (Object) str2, (Object) bArr2, (Object) jSONArray, (Object) tL_urlAuthResultRequest, (Object) new gg2(b2, gg2Var, (byte) 23), (byte) 5));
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

    public /* synthetic */ a85(b95 b95Var, d75 d75Var, v65 v65Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, w85 w85Var) {
        this.b = b95Var;
        this.f = d75Var;
        this.g = v65Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.h = w85Var;
    }
}
