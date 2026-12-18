// default package

import android.app.Activity;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ou0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ou0(xu0 xu0Var, TwoStepVerificationActivity twoStepVerificationActivity, Activity activity, boolean z, long j) {
        this.a = (byte) 0;
        this.d = xu0Var;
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
                cm.f3(new pu0((xu0) obj3, tL_error, (TwoStepVerificationActivity) obj2, (Activity) obj, this.c, this.b, tLObject));
                break;
            case 1:
                cm.f3(new bi2((ki2) obj3, tLObject, this.b, this.c, (String) obj2, (vc) obj));
                break;
            case 2:
                sc7 sc7Var = (sc7) obj3;
                sc7Var.getClass();
                cm.f3(new pu0(sc7Var, tL_error, tLObject, (TLRPC.TL_chatInviteImporter) obj2, this.c, this.b, (uc7) obj));
                break;
            case 3:
                ep7 ep7Var = (ep7) obj3;
                cu6 cu6Var = (cu6) obj2;
                ap7 ap7Var = (ap7) obj;
                TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers = null;
                if (tLObject != null) {
                    TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers2 = (TLRPC.TL_channels_sendAsPeers) tLObject;
                    if (!tL_channels_sendAsPeers2.peers.isEmpty()) {
                        cm.f3(new kg7(ep7Var, tL_channels_sendAsPeers2, (byte) 15));
                        tL_channels_sendAsPeers = tL_channels_sendAsPeers2;
                    }
                }
                cm.f3(new ru0((Object) ep7Var, (Object) tL_channels_sendAsPeers, (Object) cu6Var, this.b, (Object) ap7Var, this.c, (byte) 4));
                break;
            case 4:
                cm.f3(new ru0((vnb) obj3, tL_error, this.c, this.b, (yvc) obj2, (f6c) obj));
                break;
            case 5:
                cm.f3(new ru0((khc) obj3, tLObject, this.c, this.b, (HashSet) obj2, (g50) obj));
                break;
            default:
                cm.f3(new pu0((boc) obj3, (xnc) obj2, tLObject, this.c, tL_error, this.b, (HashSet) obj));
                break;
        }
    }

    public /* synthetic */ ou0(kh0 kh0Var, Object obj, boolean z, long j, Object obj2, byte b) {
        this.a = b;
        this.d = kh0Var;
        this.e = obj;
        this.c = z;
        this.b = j;
        this.f = obj2;
    }

    public /* synthetic */ ou0(ki2 ki2Var, long j, boolean z, String str, vc vcVar) {
        this.a = (byte) 1;
        this.d = ki2Var;
        this.b = j;
        this.c = z;
        this.e = str;
        this.f = vcVar;
    }

    public /* synthetic */ ou0(ep7 ep7Var, cu6 cu6Var, long j, ap7 ap7Var, boolean z) {
        this.a = (byte) 3;
        this.d = ep7Var;
        this.e = cu6Var;
        this.b = j;
        this.f = ap7Var;
        this.c = z;
    }

    public /* synthetic */ ou0(Object obj, boolean z, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = z;
        this.b = j;
        this.e = obj2;
        this.f = obj3;
    }
}
