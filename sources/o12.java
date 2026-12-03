// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class o12 extends bi8 {
    public final /* synthetic */ ms6 a;
    public final /* synthetic */ x22 b;

    public o12(x22 x22Var, ms6 ms6Var) {
        this.b = x22Var;
        this.a = ms6Var;
    }

    @Override // bi8, hi8
    public final void L(int i, pkc pkcVar, final boolean z, final int i2, int i3, final boolean z2) {
        x22 x22Var = this.b;
        x22Var.u4 = true;
        if (x22Var.d3 == null) {
            return;
        }
        final ms6 ms6Var = this.a;
        ms6Var.s = pkcVar;
        rj.X(x22Var.N2, 0L, x22Var.f0() + 1, new qic() { // from class: n12
            @Override // qic
            public final void a(Object obj) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.M1;
                arrayList.clear();
                HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                hashMap.clear();
                arrayList.add(0);
                hashMap.put(0, ms6Var);
                o12.this.b.d3.t0(7, true, z, i2, 0, 0L, false, z2, ((Long) obj).longValue());
            }
        });
    }
}
