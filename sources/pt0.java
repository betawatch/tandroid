// default package

import android.app.Activity;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pt0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ pt0(yt0 yt0Var, TwoStepVerificationActivity twoStepVerificationActivity, Activity activity, boolean z, long j) {
        this.a = (byte) 0;
        this.d = yt0Var;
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
                ol.d3(new qt0((yt0) obj3, tL_error, (TwoStepVerificationActivity) obj2, (Activity) obj, this.c, this.b, tLObject));
                break;
            case 1:
                ol.d3(new hg2((qg2) obj3, tLObject, this.b, this.c, (String) obj2, (rc) obj));
                break;
            case 2:
                s47 s47Var = (s47) obj3;
                s47Var.getClass();
                ol.d3(new qt0(s47Var, tL_error, tLObject, (TLRPC.TL_chatInviteImporter) obj2, this.c, this.b, (u47) obj));
                break;
            case 3:
                zg7 zg7Var = (zg7) obj3;
                am6 am6Var = (am6) obj2;
                vg7 vg7Var = (vg7) obj;
                TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers = null;
                if (tLObject != null) {
                    TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers2 = (TLRPC.TL_channels_sendAsPeers) tLObject;
                    if (!tL_channels_sendAsPeers2.peers.isEmpty()) {
                        ol.d3(new wc7(zg7Var, tL_channels_sendAsPeers2, (byte) 3));
                        tL_channels_sendAsPeers = tL_channels_sendAsPeers2;
                    }
                }
                ol.d3(new st0((Object) zg7Var, (Object) tL_channels_sendAsPeers, (Object) am6Var, this.b, (Object) vg7Var, this.c, (byte) 4));
                break;
            case 4:
                ol.d3(new st0((xbb) obj3, tL_error, this.c, this.b, (qic) obj2, (stb) obj));
                break;
            case 5:
                ol.d3(new st0((q4c) obj3, tLObject, this.c, this.b, (HashSet) obj2, (k40) obj));
                break;
            default:
                ol.d3(new qt0((zac) obj3, (vac) obj2, tLObject, this.c, tL_error, this.b, (HashSet) obj));
                break;
        }
    }

    public /* synthetic */ pt0(og0 og0Var, Object obj, boolean z, long j, Object obj2, byte b) {
        this.a = b;
        this.d = og0Var;
        this.e = obj;
        this.c = z;
        this.b = j;
        this.f = obj2;
    }

    public /* synthetic */ pt0(qg2 qg2Var, long j, boolean z, String str, rc rcVar) {
        this.a = (byte) 1;
        this.d = qg2Var;
        this.b = j;
        this.c = z;
        this.e = str;
        this.f = rcVar;
    }

    public /* synthetic */ pt0(zg7 zg7Var, am6 am6Var, long j, vg7 vg7Var, boolean z) {
        this.a = (byte) 3;
        this.d = zg7Var;
        this.e = am6Var;
        this.b = j;
        this.f = vg7Var;
        this.c = z;
    }

    public /* synthetic */ pt0(Object obj, boolean z, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = z;
        this.b = j;
        this.e = obj2;
        this.f = obj3;
    }
}
