// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ssb extends xga {
    public final /* synthetic */ usb U2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ssb(usb usbVar, Activity activity, String str, String str2) {
        super(activity, null, str, false, str2, false, null);
        this.U2 = usbVar;
    }

    @Override // xga
    public final void M0(ej6 ej6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            int m = ej6Var.m();
            ftb ftbVar = this.U2.a;
            if (m == 1) {
                ftbVar.n0.m(((TLRPC.Dialog) ej6Var.n(0)).id, Integer.valueOf(i), 61);
            } else {
                ftbVar.n0.k(0L, 61, Integer.valueOf(i), Integer.valueOf(ej6Var.m()), null, null);
            }
        }
    }
}
