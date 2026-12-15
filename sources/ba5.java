// default package

import org.json.JSONArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ba5 implements jmc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ cb5 b;
    public final /* synthetic */ TL_wallet.tonConnectSession c;
    public final /* synthetic */ String d;
    public final /* synthetic */ byte[] e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ ba5(cb5 cb5Var, xg2 xg2Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, JSONArray jSONArray, TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest) {
        this.b = cb5Var;
        this.f = xg2Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.g = jSONArray;
        this.h = tL_urlAuthResultRequest;
    }

    @Override // jmc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        cb5 cb5Var = this.b;
        switch (b) {
            case 0:
                j85 j85Var = (j85) this.f;
                w85 w85Var = (w85) this.g;
                TL_wallet.tonConnectSession tonconnectsession = this.c;
                String str = this.d;
                byte[] bArr = this.e;
                xa5 xa5Var = (xa5) this.h;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                cb5Var.getClass();
                if (tL_error == null && tonconnectchallenge != null) {
                    Utilities.e.b(new wo0((Object) cb5Var, (Object) w85Var, (Object) tonconnectsession, (Object) str, (Object) bArr, (Object) xa5Var, (Object) tonconnectchallenge, (Object) j85Var, (byte) 4));
                    break;
                } else {
                    j85Var.a(cb5.z(tL_error, "registerKey"));
                    break;
                }
            default:
                xg2 xg2Var = (xg2) this.f;
                TL_wallet.tonConnectSession tonconnectsession2 = this.c;
                String str2 = this.d;
                byte[] bArr2 = this.e;
                JSONArray jSONArray = (JSONArray) this.g;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) this.h;
                w85 w85Var2 = (w85) obj;
                String str3 = (String) obj2;
                cb5Var.getClass();
                if (str3 == null && w85Var2 != null) {
                    w85 b2 = w85Var2.b();
                    Utilities.e.b(new wo0((Object) cb5Var, (Object) b2, (Object) tonconnectsession2, (Object) str2, (Object) bArr2, (Object) jSONArray, (Object) tL_urlAuthResultRequest, (Object) new xg2(b2, xg2Var, (byte) 22), (byte) 5));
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

    public /* synthetic */ ba5(cb5 cb5Var, j85 j85Var, w85 w85Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, xa5 xa5Var) {
        this.b = cb5Var;
        this.f = j85Var;
        this.g = w85Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.h = xa5Var;
    }
}
