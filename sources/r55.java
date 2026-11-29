// default package

import org.json.JSONArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class r55 implements kfc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ s65 b;
    public final /* synthetic */ TL_wallet.tonConnectSession c;
    public final /* synthetic */ String d;
    public final /* synthetic */ byte[] e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ r55(s65 s65Var, wf2 wf2Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, JSONArray jSONArray, TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest) {
        this.b = s65Var;
        this.f = wf2Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.g = jSONArray;
        this.h = tL_urlAuthResultRequest;
    }

    @Override // kfc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        s65 s65Var = this.b;
        switch (b) {
            case 0:
                i45 i45Var = (i45) this.f;
                v45 v45Var = (v45) this.g;
                TL_wallet.tonConnectSession tonconnectsession = this.c;
                String str = this.d;
                byte[] bArr = this.e;
                n65 n65Var = (n65) this.h;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                s65Var.getClass();
                if (tL_error == null && tonconnectchallenge != null) {
                    Utilities.e.c(new no0((Object) s65Var, (Object) v45Var, (Object) tonconnectsession, (Object) str, (Object) bArr, (Object) n65Var, (Object) tonconnectchallenge, (Object) i45Var, (byte) 4));
                    break;
                } else {
                    i45Var.a(s65.z(tL_error, "registerKey"));
                    break;
                }
            default:
                wf2 wf2Var = (wf2) this.f;
                TL_wallet.tonConnectSession tonconnectsession2 = this.c;
                String str2 = this.d;
                byte[] bArr2 = this.e;
                JSONArray jSONArray = (JSONArray) this.g;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) this.h;
                v45 v45Var2 = (v45) obj;
                String str3 = (String) obj2;
                s65Var.getClass();
                if (str3 == null && v45Var2 != null) {
                    v45 b2 = v45Var2.b();
                    Utilities.e.c(new no0((Object) s65Var, (Object) b2, (Object) tonconnectsession2, (Object) str2, (Object) bArr2, (Object) jSONArray, (Object) tL_urlAuthResultRequest, (Object) new wf2(b2, wf2Var, (byte) 25), (byte) 5));
                    break;
                } else {
                    if (str3 == null) {
                        str3 = "Recovery phrase is unavailable";
                    }
                    wf2Var.a(null, str3);
                    break;
                }
        }
    }

    public /* synthetic */ r55(s65 s65Var, i45 i45Var, v45 v45Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, n65 n65Var) {
        this.b = s65Var;
        this.f = i45Var;
        this.g = v45Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.h = n65Var;
    }
}
