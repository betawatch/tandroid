// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class s12 extends sl8 {
    public final /* synthetic */ uu6 a;
    public final /* synthetic */ b32 b;

    public s12(b32 b32Var, uu6 uu6Var) {
        this.b = b32Var;
        this.a = uu6Var;
    }

    @Override // sl8, yl8
    public final void L(int i, zoc zocVar, final boolean z, final int i2, int i3, final boolean z2) {
        b32 b32Var = this.b;
        b32Var.u4 = true;
        if (b32Var.d3 == null) {
            return;
        }
        final uu6 uu6Var = this.a;
        uu6Var.s = zocVar;
        dk.X(b32Var.N2, 0L, b32Var.f0() + 1, new zmc() { // from class: r12
            @Override // zmc
            public final void a(Object obj) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.Z1;
                arrayList.clear();
                HashMap hashMap = ChatAttachAlertPhotoLayout.Y1;
                hashMap.clear();
                arrayList.add(0);
                hashMap.put(0, uu6Var);
                s12.this.b.d3.C1(7, true, z, i2, 0, 0L, false, z2, ((Long) obj).longValue());
            }
        });
    }
}
