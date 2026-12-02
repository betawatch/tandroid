// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class n12 extends bi8 {
    public final /* synthetic */ ls6 a;
    public final /* synthetic */ w22 b;

    public n12(w22 w22Var, ls6 ls6Var) {
        this.b = w22Var;
        this.a = ls6Var;
    }

    @Override // bi8, hi8
    public final void L(int i, pkc pkcVar, final boolean z, final int i2, int i3, final boolean z2) {
        w22 w22Var = this.b;
        w22Var.u4 = true;
        if (w22Var.d3 == null) {
            return;
        }
        final ls6 ls6Var = this.a;
        ls6Var.s = pkcVar;
        qj.X(w22Var.N2, 0L, w22Var.f0() + 1, new qic() { // from class: m12
            @Override // qic
            public final void a(Object obj) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.M1;
                arrayList.clear();
                HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                hashMap.clear();
                arrayList.add(0);
                hashMap.put(0, ls6Var);
                n12.this.b.d3.t0(7, true, z, i2, 0, 0L, false, z2, ((Long) obj).longValue());
            }
        });
    }
}
