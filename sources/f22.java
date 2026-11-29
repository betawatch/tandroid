// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class f22 extends if8 {
    public final /* synthetic */ lq6 a;
    public final /* synthetic */ o22 b;

    public f22(o22 o22Var, lq6 lq6Var) {
        this.b = o22Var;
        this.a = lq6Var;
    }

    @Override // if8, of8
    public final void L(int i, qhc qhcVar, final boolean z, final int i2, int i3, final boolean z2) {
        o22 o22Var = this.b;
        o22Var.s4 = true;
        if (o22Var.W3 == null) {
            return;
        }
        final lq6 lq6Var = this.a;
        lq6Var.s = qhcVar;
        jk.X(o22Var.G3, 0L, o22Var.S0() + 1, new rfc() { // from class: e22
            @Override // rfc
            public final void a(Object obj) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.A1;
                arrayList.clear();
                HashMap hashMap = ChatAttachAlertPhotoLayout.z1;
                hashMap.clear();
                arrayList.add(0);
                hashMap.put(0, lq6Var);
                f22.this.b.W3.H0(7, true, z, i2, 0, 0L, false, z2, ((Long) obj).longValue());
            }
        });
    }
}
