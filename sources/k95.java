// default package

import org.json.JSONArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class k95 implements qkc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ la5 b;
    public final /* synthetic */ TL_wallet.tonConnectSession c;
    public final /* synthetic */ String d;
    public final /* synthetic */ byte[] e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ k95(la5 la5Var, og2 og2Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, JSONArray jSONArray, TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest) {
        this.b = la5Var;
        this.f = og2Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.g = jSONArray;
        this.h = tL_urlAuthResultRequest;
    }

    @Override // qkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        la5 la5Var = this.b;
        switch (b) {
            case 0:
                t75 t75Var = (t75) this.f;
                g85 g85Var = (g85) this.g;
                TL_wallet.tonConnectSession tonconnectsession = this.c;
                String str = this.d;
                byte[] bArr = this.e;
                ga5 ga5Var = (ga5) this.h;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                la5Var.getClass();
                if (tL_error == null && tonconnectchallenge != null) {
                    Utilities.e.b(new wo0((Object) la5Var, (Object) g85Var, (Object) tonconnectsession, (Object) str, (Object) bArr, (Object) ga5Var, (Object) tonconnectchallenge, (Object) t75Var, (byte) 4));
                    break;
                } else {
                    t75Var.a(la5.z(tL_error, "registerKey"));
                    break;
                }
            default:
                og2 og2Var = (og2) this.f;
                TL_wallet.tonConnectSession tonconnectsession2 = this.c;
                String str2 = this.d;
                byte[] bArr2 = this.e;
                JSONArray jSONArray = (JSONArray) this.g;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) this.h;
                g85 g85Var2 = (g85) obj;
                String str3 = (String) obj2;
                la5Var.getClass();
                if (str3 == null && g85Var2 != null) {
                    g85 b2 = g85Var2.b();
                    Utilities.e.b(new wo0((Object) la5Var, (Object) b2, (Object) tonconnectsession2, (Object) str2, (Object) bArr2, (Object) jSONArray, (Object) tL_urlAuthResultRequest, (Object) new og2(b2, og2Var, (byte) 23), (byte) 5));
                    break;
                } else {
                    if (str3 == null) {
                        str3 = "Recovery phrase is unavailable";
                    }
                    og2Var.a(null, str3);
                    break;
                }
        }
    }

    public /* synthetic */ k95(la5 la5Var, t75 t75Var, g85 g85Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, ga5 ga5Var) {
        this.b = la5Var;
        this.f = t75Var;
        this.g = g85Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.h = ga5Var;
    }
}
