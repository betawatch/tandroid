// default package

import org.json.JSONArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class eg5 implements dyc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ fh5 b;
    public final /* synthetic */ TL_wallet.tonConnectSession c;
    public final /* synthetic */ String d;
    public final /* synthetic */ byte[] e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ eg5(fh5 fh5Var, ej2 ej2Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, JSONArray jSONArray, TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest) {
        this.b = fh5Var;
        this.f = ej2Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.g = jSONArray;
        this.h = tL_urlAuthResultRequest;
    }

    @Override // dyc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        fh5 fh5Var = this.b;
        switch (b) {
            case 0:
                je5 je5Var = (je5) this.f;
                ye5 ye5Var = (ye5) this.g;
                TL_wallet.tonConnectSession tonconnectsession = this.c;
                String str = this.d;
                byte[] bArr = this.e;
                ah5 ah5Var = (ah5) this.h;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                fh5Var.getClass();
                if (tL_error == null && tonconnectchallenge != null) {
                    Utilities.e.b(new mq0((Object) fh5Var, (Object) ye5Var, (Object) tonconnectsession, (Object) str, (Object) bArr, (Object) ah5Var, (Object) tonconnectchallenge, (Object) je5Var, (byte) 4));
                    break;
                } else {
                    je5Var.a(fh5.z(tL_error, "registerKey"));
                    break;
                }
            default:
                ej2 ej2Var = (ej2) this.f;
                TL_wallet.tonConnectSession tonconnectsession2 = this.c;
                String str2 = this.d;
                byte[] bArr2 = this.e;
                JSONArray jSONArray = (JSONArray) this.g;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) this.h;
                ye5 ye5Var2 = (ye5) obj;
                String str3 = (String) obj2;
                fh5Var.getClass();
                if (str3 == null && ye5Var2 != null) {
                    ye5 b2 = ye5Var2.b();
                    Utilities.e.b(new mq0((Object) fh5Var, (Object) b2, (Object) tonconnectsession2, (Object) str2, (Object) bArr2, (Object) jSONArray, (Object) tL_urlAuthResultRequest, (Object) new ej2(b2, ej2Var, (byte) 24), (byte) 5));
                    break;
                } else {
                    if (str3 == null) {
                        str3 = "Recovery phrase is unavailable";
                    }
                    ej2Var.a(null, str3);
                    break;
                }
        }
    }

    public /* synthetic */ eg5(fh5 fh5Var, je5 je5Var, ye5 ye5Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, ah5 ah5Var) {
        this.b = fh5Var;
        this.f = je5Var;
        this.g = ye5Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.h = ah5Var;
    }
}
