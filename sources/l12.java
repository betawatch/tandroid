// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class l12 extends kn8 {
    public final /* synthetic */ xv6 a;
    public final /* synthetic */ u22 b;

    public l12(u22 u22Var, xv6 xv6Var) {
        this.b = u22Var;
        this.a = xv6Var;
    }

    @Override // kn8, qn8
    public final void L(int i, fsc fscVar, final boolean z, final int i2, int i3, final boolean z2) {
        u22 u22Var = this.b;
        u22Var.u4 = true;
        if (u22Var.d3 == null) {
            return;
        }
        final xv6 xv6Var = this.a;
        xv6Var.s = fscVar;
        dk.X(u22Var.N2, 0L, u22Var.e0() + 1, new cqc() { // from class: k12
            @Override // cqc
            public final void a(Object obj) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.T1;
                arrayList.clear();
                HashMap hashMap = ChatAttachAlertPhotoLayout.S1;
                hashMap.clear();
                arrayList.add(0);
                hashMap.put(0, xv6Var);
                l12.this.b.d3.E0(7, true, z, i2, 0, 0L, false, z2, ((Long) obj).longValue());
            }
        });
    }
}
