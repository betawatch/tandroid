// default package

import org.json.JSONArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s75 implements jic {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ t85 b;
    public final /* synthetic */ TL_wallet.tonConnectSession c;
    public final /* synthetic */ String d;
    public final /* synthetic */ byte[] e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ s75(t85 t85Var, hg2 hg2Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, JSONArray jSONArray, TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest) {
        this.b = t85Var;
        this.f = hg2Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.g = jSONArray;
        this.h = tL_urlAuthResultRequest;
    }

    @Override // jic
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        t85 t85Var = this.b;
        switch (b) {
            case 0:
                v65 v65Var = (v65) this.f;
                n65 n65Var = (n65) this.g;
                TL_wallet.tonConnectSession tonconnectsession = this.c;
                String str = this.d;
                byte[] bArr = this.e;
                o85 o85Var = (o85) this.h;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                t85Var.getClass();
                if (tL_error == null && tonconnectchallenge != null) {
                    Utilities.e.b(new lo0((Object) t85Var, (Object) n65Var, (Object) tonconnectsession, (Object) str, (Object) bArr, (Object) o85Var, (Object) tonconnectchallenge, (Object) v65Var, (byte) 4));
                    break;
                } else {
                    v65Var.a(t85.z(tL_error, "registerKey"));
                    break;
                }
            default:
                hg2 hg2Var = (hg2) this.f;
                TL_wallet.tonConnectSession tonconnectsession2 = this.c;
                String str2 = this.d;
                byte[] bArr2 = this.e;
                JSONArray jSONArray = (JSONArray) this.g;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) this.h;
                n65 n65Var2 = (n65) obj;
                String str3 = (String) obj2;
                t85Var.getClass();
                if (str3 == null && n65Var2 != null) {
                    n65 b2 = n65Var2.b();
                    Utilities.e.b(new lo0((Object) t85Var, (Object) b2, (Object) tonconnectsession2, (Object) str2, (Object) bArr2, (Object) jSONArray, (Object) tL_urlAuthResultRequest, (Object) new hg2(b2, hg2Var, (byte) 23), (byte) 5));
                    break;
                } else {
                    if (str3 == null) {
                        str3 = "Recovery phrase is unavailable";
                    }
                    hg2Var.a(null, str3);
                    break;
                }
        }
    }

    public /* synthetic */ s75(t85 t85Var, v65 v65Var, n65 n65Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, o85 o85Var) {
        this.b = t85Var;
        this.f = v65Var;
        this.g = n65Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.h = o85Var;
    }
}
