// default package

import android.app.Activity;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qt0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ qt0(zt0 zt0Var, TwoStepVerificationActivity twoStepVerificationActivity, Activity activity, boolean z, long j) {
        this.a = (byte) 0;
        this.d = zt0Var;
        this.e = twoStepVerificationActivity;
        this.f = activity;
        this.c = z;
        this.b = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                pl.e3(new rt0((zt0) obj3, tL_error, (TwoStepVerificationActivity) obj2, (Activity) obj, this.c, this.b, tLObject));
                break;
            case 1:
                pl.e3(new ig2((rg2) obj3, tLObject, this.b, this.c, (String) obj2, (sc) obj));
                break;
            case 2:
                t47 t47Var = (t47) obj3;
                t47Var.getClass();
                pl.e3(new rt0(t47Var, tL_error, tLObject, (TLRPC.TL_chatInviteImporter) obj2, this.c, this.b, (v47) obj));
                break;
            case 3:
                ah7 ah7Var = (ah7) obj3;
                bm6 bm6Var = (bm6) obj2;
                wg7 wg7Var = (wg7) obj;
                TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers = null;
                if (tLObject != null) {
                    TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers2 = (TLRPC.TL_channels_sendAsPeers) tLObject;
                    if (!tL_channels_sendAsPeers2.peers.isEmpty()) {
                        pl.e3(new hd7(ah7Var, tL_channels_sendAsPeers2, (byte) 3));
                        tL_channels_sendAsPeers = tL_channels_sendAsPeers2;
                    }
                }
                pl.e3(new tt0((Object) ah7Var, (Object) tL_channels_sendAsPeers, (Object) bm6Var, this.b, (Object) wg7Var, this.c, (byte) 4));
                break;
            case 4:
                pl.e3(new tt0((xbb) obj3, tL_error, this.c, this.b, (qic) obj2, (stb) obj));
                break;
            case 5:
                pl.e3(new tt0((q4c) obj3, tLObject, this.c, this.b, (HashSet) obj2, (l40) obj));
                break;
            default:
                pl.e3(new rt0((zac) obj3, (vac) obj2, tLObject, this.c, tL_error, this.b, (HashSet) obj));
                break;
        }
    }

    public /* synthetic */ qt0(pg0 pg0Var, Object obj, boolean z, long j, Object obj2, byte b) {
        this.a = b;
        this.d = pg0Var;
        this.e = obj;
        this.c = z;
        this.b = j;
        this.f = obj2;
    }

    public /* synthetic */ qt0(rg2 rg2Var, long j, boolean z, String str, sc scVar) {
        this.a = (byte) 1;
        this.d = rg2Var;
        this.b = j;
        this.c = z;
        this.e = str;
        this.f = scVar;
    }

    public /* synthetic */ qt0(ah7 ah7Var, bm6 bm6Var, long j, wg7 wg7Var, boolean z) {
        this.a = (byte) 3;
        this.d = ah7Var;
        this.e = bm6Var;
        this.b = j;
        this.f = wg7Var;
        this.c = z;
    }

    public /* synthetic */ qt0(Object obj, boolean z, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = z;
        this.b = j;
        this.e = obj2;
        this.f = obj3;
    }
}
