// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class a12 extends lh8 {
    public final /* synthetic */ rr6 a;
    public final /* synthetic */ j22 b;

    public a12(j22 j22Var, rr6 rr6Var) {
        this.b = j22Var;
        this.a = rr6Var;
    }

    @Override // lh8, rh8
    public final void L(int i, vjc vjcVar, final boolean z, final int i2, int i3, final boolean z2) {
        j22 j22Var = this.b;
        j22Var.u4 = true;
        if (j22Var.d3 == null) {
            return;
        }
        final rr6 rr6Var = this.a;
        rr6Var.s = vjcVar;
        ij.X(j22Var.N2, 0L, j22Var.f0() + 1, new vhc() { // from class: z02
            @Override // vhc
            public final void a(Object obj) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.M1;
                arrayList.clear();
                HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                hashMap.clear();
                arrayList.add(0);
                hashMap.put(0, rr6Var);
                a12.this.b.d3.z0(7, true, z, i2, 0, 0L, false, z2, ((Long) obj).longValue());
            }
        });
    }
}
