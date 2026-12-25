// default package

import org.json.JSONArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class ag5 implements vwc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ bh5 b;
    public final /* synthetic */ TL_wallet.tonConnectSession c;
    public final /* synthetic */ String d;
    public final /* synthetic */ byte[] e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ ag5(bh5 bh5Var, cj2 cj2Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, JSONArray jSONArray, TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest) {
        this.b = bh5Var;
        this.f = cj2Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.g = jSONArray;
        this.h = tL_urlAuthResultRequest;
    }

    @Override // vwc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        bh5 bh5Var = this.b;
        switch (b) {
            case 0:
                fe5 fe5Var = (fe5) this.f;
                ue5 ue5Var = (ue5) this.g;
                TL_wallet.tonConnectSession tonconnectsession = this.c;
                String str = this.d;
                byte[] bArr = this.e;
                wg5 wg5Var = (wg5) this.h;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                bh5Var.getClass();
                if (tL_error == null && tonconnectchallenge != null) {
                    Utilities.e.b(new lq0((Object) bh5Var, (Object) ue5Var, (Object) tonconnectsession, (Object) str, (Object) bArr, (Object) wg5Var, (Object) tonconnectchallenge, (Object) fe5Var, (byte) 4));
                    break;
                } else {
                    fe5Var.a(bh5.z(tL_error, "registerKey"));
                    break;
                }
            default:
                cj2 cj2Var = (cj2) this.f;
                TL_wallet.tonConnectSession tonconnectsession2 = this.c;
                String str2 = this.d;
                byte[] bArr2 = this.e;
                JSONArray jSONArray = (JSONArray) this.g;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) this.h;
                ue5 ue5Var2 = (ue5) obj;
                String str3 = (String) obj2;
                bh5Var.getClass();
                if (str3 == null && ue5Var2 != null) {
                    ue5 b2 = ue5Var2.b();
                    Utilities.e.b(new lq0((Object) bh5Var, (Object) b2, (Object) tonconnectsession2, (Object) str2, (Object) bArr2, (Object) jSONArray, (Object) tL_urlAuthResultRequest, (Object) new cj2(b2, cj2Var, (byte) 24), (byte) 5));
                    break;
                } else {
                    if (str3 == null) {
                        str3 = "Recovery phrase is unavailable";
                    }
                    cj2Var.a(null, str3);
                    break;
                }
        }
    }

    public /* synthetic */ ag5(bh5 bh5Var, fe5 fe5Var, ue5 ue5Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, wg5 wg5Var) {
        this.b = bh5Var;
        this.f = fe5Var;
        this.g = ue5Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.h = wg5Var;
    }
}
