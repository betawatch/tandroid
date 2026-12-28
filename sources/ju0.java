// default package

import android.app.Activity;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class ju0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ju0(ru0 ru0Var, TwoStepVerificationActivity twoStepVerificationActivity, Activity activity, boolean z, long j) {
        this.a = (byte) 0;
        this.d = ru0Var;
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
                nm.h3(new ku0((ru0) obj3, tL_error, (TwoStepVerificationActivity) obj2, (Activity) obj, this.c, this.b, tLObject));
                break;
            case 1:
                nm.h3(new kg2((sg2) obj3, tLObject, this.b, this.c, (String) obj2, (sd) obj));
                break;
            case 2:
                a77 a77Var = (a77) obj3;
                a77Var.getClass();
                nm.h3(new ku0(a77Var, tL_error, tLObject, (ewb) obj2, this.c, this.b, (c77) obj));
                break;
            case 3:
                gj7 gj7Var = (gj7) obj3;
                xo6 xo6Var = (xo6) obj2;
                cj7 cj7Var = (cj7) obj;
                o6d o6dVar = null;
                if (tLObject != null) {
                    o6d o6dVar2 = (o6d) tLObject;
                    if (!o6dVar2.peers.isEmpty()) {
                        nm.h3(new d77(gj7Var, o6dVar2, (byte) 19));
                        o6dVar = o6dVar2;
                    }
                }
                nm.h3(new mu0((Object) gj7Var, (Object) o6dVar, (Object) xo6Var, this.b, (Object) cj7Var, this.c, (byte) 4));
                break;
            case 4:
                nm.h3(new mu0((deb) obj3, tL_error, this.c, this.b, (d8f) obj2, (wie) obj));
                break;
            case 5:
                nm.h3(new mu0((tte) obj3, tLObject, this.c, this.b, (HashSet) obj2, (p50) obj));
                break;
            default:
                nm.h3(new ku0((i0f) obj3, (e0f) obj2, tLObject, this.c, tL_error, this.b, (HashSet) obj));
                break;
        }
    }

    public /* synthetic */ ju0(ph0 ph0Var, Object obj, boolean z, long j, Object obj2, byte b) {
        this.a = b;
        this.d = ph0Var;
        this.e = obj;
        this.c = z;
        this.b = j;
        this.f = obj2;
    }

    public /* synthetic */ ju0(sg2 sg2Var, long j, boolean z, String str, sd sdVar) {
        this.a = (byte) 1;
        this.d = sg2Var;
        this.b = j;
        this.c = z;
        this.e = str;
        this.f = sdVar;
    }

    public /* synthetic */ ju0(gj7 gj7Var, xo6 xo6Var, long j, cj7 cj7Var, boolean z) {
        this.a = (byte) 3;
        this.d = gj7Var;
        this.e = xo6Var;
        this.b = j;
        this.f = cj7Var;
        this.c = z;
    }

    public /* synthetic */ ju0(Object obj, boolean z, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = z;
        this.b = j;
        this.e = obj2;
        this.f = obj3;
    }
}
