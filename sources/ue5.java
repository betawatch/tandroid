// default package

import org.json.JSONArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ue5 implements rvc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ wf5 b;
    public final /* synthetic */ TL_wallet.tonConnectSession c;
    public final /* synthetic */ String d;
    public final /* synthetic */ byte[] e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ ue5(wf5 wf5Var, ai2 ai2Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, JSONArray jSONArray, TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest) {
        this.b = wf5Var;
        this.f = ai2Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.g = jSONArray;
        this.h = tL_urlAuthResultRequest;
    }

    @Override // rvc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        wf5 wf5Var = this.b;
        switch (b) {
            case 0:
                cd5 cd5Var = (cd5) this.f;
                pd5 pd5Var = (pd5) this.g;
                TL_wallet.tonConnectSession tonconnectsession = this.c;
                String str = this.d;
                byte[] bArr = this.e;
                rf5 rf5Var = (rf5) this.h;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                wf5Var.getClass();
                if (tL_error == null && tonconnectchallenge != null) {
                    Utilities.e.b(new mp0((Object) wf5Var, (Object) pd5Var, (Object) tonconnectsession, (Object) str, (Object) bArr, (Object) rf5Var, (Object) tonconnectchallenge, (Object) cd5Var, (byte) 4));
                    break;
                } else {
                    cd5Var.a(wf5.z(tL_error, "registerKey"));
                    break;
                }
            default:
                ai2 ai2Var = (ai2) this.f;
                TL_wallet.tonConnectSession tonconnectsession2 = this.c;
                String str2 = this.d;
                byte[] bArr2 = this.e;
                JSONArray jSONArray = (JSONArray) this.g;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) this.h;
                pd5 pd5Var2 = (pd5) obj;
                String str3 = (String) obj2;
                wf5Var.getClass();
                if (str3 == null && pd5Var2 != null) {
                    pd5 b2 = pd5Var2.b();
                    Utilities.e.b(new mp0((Object) wf5Var, (Object) b2, (Object) tonconnectsession2, (Object) str2, (Object) bArr2, (Object) jSONArray, (Object) tL_urlAuthResultRequest, (Object) new ai2(b2, ai2Var, (byte) 22), (byte) 5));
                    break;
                } else {
                    if (str3 == null) {
                        str3 = "Recovery phrase is unavailable";
                    }
                    ai2Var.a(null, str3);
                    break;
                }
        }
    }

    public /* synthetic */ ue5(wf5 wf5Var, cd5 cd5Var, pd5 pd5Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, rf5 rf5Var) {
        this.b = wf5Var;
        this.f = cd5Var;
        this.g = pd5Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.h = rf5Var;
    }
}
