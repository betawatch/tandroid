// default package

import android.app.Activity;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jv0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ jv0(rv0 rv0Var, TwoStepVerificationActivity twoStepVerificationActivity, Activity activity, boolean z, long j) {
        this.a = (byte) 0;
        this.d = rv0Var;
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
                an.h3(new kv0((rv0) obj3, tL_error, (TwoStepVerificationActivity) obj2, (Activity) obj, this.c, this.b, tLObject));
                break;
            case 1:
                an.h3(new vi2((ej2) obj3, tLObject, this.b, this.c, (String) obj2, (wd) obj));
                break;
            case 2:
                jd7 jd7Var = (jd7) obj3;
                jd7Var.getClass();
                an.h3(new kv0(jd7Var, tL_error, tLObject, (TLRPC.TL_chatInviteImporter) obj2, this.c, this.b, (ld7) obj));
                break;
            case 3:
                wp7 wp7Var = (wp7) obj3;
                dv6 dv6Var = (dv6) obj2;
                sp7 sp7Var = (sp7) obj;
                TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers = null;
                if (tLObject != null) {
                    TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers2 = (TLRPC.TL_channels_sendAsPeers) tLObject;
                    if (!tL_channels_sendAsPeers2.peers.isEmpty()) {
                        an.h3(new md7(wp7Var, tL_channels_sendAsPeers2, (byte) 18));
                        tL_channels_sendAsPeers = tL_channels_sendAsPeers2;
                    }
                }
                an.h3(new mv0((Object) wp7Var, (Object) tL_channels_sendAsPeers, (Object) dv6Var, this.b, (Object) sp7Var, this.c, (byte) 4));
                break;
            case 4:
                an.h3(new mv0((nob) obj3, tL_error, this.c, this.b, (ege) obj2, (bqd) obj));
                break;
            case 5:
                an.h3(new mv0((h1e) obj3, tLObject, this.c, this.b, (HashSet) obj2, (e60) obj));
                break;
            default:
                an.h3(new kv0((z7e) obj3, (v7e) obj2, tLObject, this.c, tL_error, this.b, (HashSet) obj));
                break;
        }
    }

    public /* synthetic */ jv0(ii0 ii0Var, Object obj, boolean z, long j, Object obj2, byte b) {
        this.a = b;
        this.d = ii0Var;
        this.e = obj;
        this.c = z;
        this.b = j;
        this.f = obj2;
    }

    public /* synthetic */ jv0(ej2 ej2Var, long j, boolean z, String str, wd wdVar) {
        this.a = (byte) 1;
        this.d = ej2Var;
        this.b = j;
        this.c = z;
        this.e = str;
        this.f = wdVar;
    }

    public /* synthetic */ jv0(wp7 wp7Var, dv6 dv6Var, long j, sp7 sp7Var, boolean z) {
        this.a = (byte) 3;
        this.d = wp7Var;
        this.e = dv6Var;
        this.b = j;
        this.f = sp7Var;
        this.c = z;
    }

    public /* synthetic */ jv0(Object obj, boolean z, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = z;
        this.b = j;
        this.e = obj2;
        this.f = obj3;
    }
}
