// default package

import android.app.Activity;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class st0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ st0(au0 au0Var, TwoStepVerificationActivity twoStepVerificationActivity, Activity activity, boolean z, long j) {
        this.a = (byte) 0;
        this.d = au0Var;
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
                hm.c3(new tt0((au0) obj3, tL_error, (TwoStepVerificationActivity) obj2, (Activity) obj, this.c, this.b, tLObject));
                break;
            case 1:
                hm.c3(new xf2((gg2) obj3, tLObject, this.b, this.c, (String) obj2, (kd) obj));
                break;
            case 2:
                s27 s27Var = (s27) obj3;
                s27Var.getClass();
                hm.c3(new tt0(s27Var, tL_error, tLObject, (TLRPC.TL_chatInviteImporter) obj2, this.c, this.b, (u27) obj));
                break;
            case 3:
                ye7 ye7Var = (ye7) obj3;
                zj6 zj6Var = (zj6) obj2;
                ue7 ue7Var = (ue7) obj;
                TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers = null;
                if (tLObject != null) {
                    TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers2 = (TLRPC.TL_channels_sendAsPeers) tLObject;
                    if (!tL_channels_sendAsPeers2.peers.isEmpty()) {
                        hm.c3(new sa7(ye7Var, tL_channels_sendAsPeers2, (byte) 4));
                        tL_channels_sendAsPeers = tL_channels_sendAsPeers2;
                    }
                }
                hm.c3(new vt0((Object) ye7Var, (Object) tL_channels_sendAsPeers, (Object) zj6Var, this.b, (Object) ue7Var, this.c, (byte) 4));
                break;
            case 4:
                hm.c3(new vt0((z8b) obj3, tL_error, this.c, this.b, (rfc) obj2, (wqb) obj));
                break;
            case 5:
                hm.c3(new vt0((s1c) obj3, tLObject, this.c, this.b, (HashSet) obj2, (n40) obj));
                break;
            default:
                hm.c3(new tt0((b8c) obj3, (x7c) obj2, tLObject, this.c, tL_error, this.b, (HashSet) obj));
                break;
        }
    }

    public /* synthetic */ st0(rg0 rg0Var, Object obj, boolean z, long j, Object obj2, byte b) {
        this.a = b;
        this.d = rg0Var;
        this.e = obj;
        this.c = z;
        this.b = j;
        this.f = obj2;
    }

    public /* synthetic */ st0(gg2 gg2Var, long j, boolean z, String str, kd kdVar) {
        this.a = (byte) 1;
        this.d = gg2Var;
        this.b = j;
        this.c = z;
        this.e = str;
        this.f = kdVar;
    }

    public /* synthetic */ st0(ye7 ye7Var, zj6 zj6Var, long j, ue7 ue7Var, boolean z) {
        this.a = (byte) 3;
        this.d = ye7Var;
        this.e = zj6Var;
        this.b = j;
        this.f = ue7Var;
        this.c = z;
    }

    public /* synthetic */ st0(Object obj, boolean z, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = z;
        this.b = j;
        this.e = obj2;
        this.f = obj3;
    }
}
