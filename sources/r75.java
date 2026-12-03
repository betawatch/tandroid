// default package

import org.json.JSONArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class r75 implements jic {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ s85 b;
    public final /* synthetic */ TL_wallet.tonConnectSession c;
    public final /* synthetic */ String d;
    public final /* synthetic */ byte[] e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ r75(s85 s85Var, gg2 gg2Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, JSONArray jSONArray, TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest) {
        this.b = s85Var;
        this.f = gg2Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.g = jSONArray;
        this.h = tL_urlAuthResultRequest;
    }

    @Override // jic
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        s85 s85Var = this.b;
        switch (b) {
            case 0:
                u65 u65Var = (u65) this.f;
                m65 m65Var = (m65) this.g;
                TL_wallet.tonConnectSession tonconnectsession = this.c;
                String str = this.d;
                byte[] bArr = this.e;
                n85 n85Var = (n85) this.h;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                s85Var.getClass();
                if (tL_error == null && tonconnectchallenge != null) {
                    Utilities.e.c(new ko0((Object) s85Var, (Object) m65Var, (Object) tonconnectsession, (Object) str, (Object) bArr, (Object) n85Var, (Object) tonconnectchallenge, (Object) u65Var, (byte) 4));
                    break;
                } else {
                    u65Var.a(s85.z(tL_error, "registerKey"));
                    break;
                }
            default:
                gg2 gg2Var = (gg2) this.f;
                TL_wallet.tonConnectSession tonconnectsession2 = this.c;
                String str2 = this.d;
                byte[] bArr2 = this.e;
                JSONArray jSONArray = (JSONArray) this.g;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) this.h;
                m65 m65Var2 = (m65) obj;
                String str3 = (String) obj2;
                s85Var.getClass();
                if (str3 == null && m65Var2 != null) {
                    m65 b2 = m65Var2.b();
                    Utilities.e.c(new ko0((Object) s85Var, (Object) b2, (Object) tonconnectsession2, (Object) str2, (Object) bArr2, (Object) jSONArray, (Object) tL_urlAuthResultRequest, (Object) new gg2(b2, gg2Var, (byte) 23), (byte) 5));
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

    public /* synthetic */ r75(s85 s85Var, u65 u65Var, m65 m65Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, n85 n85Var) {
        this.b = s85Var;
        this.f = u65Var;
        this.g = m65Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.h = n85Var;
    }
}
