// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class s12 extends qj8 {
    public final /* synthetic */ ct6 a;
    public final /* synthetic */ b32 b;

    public s12(b32 b32Var, ct6 ct6Var) {
        this.b = b32Var;
        this.a = ct6Var;
    }

    @Override // qj8, wj8
    public final void L(int i, lmc lmcVar, final boolean z, final int i2, int i3, final boolean z2) {
        b32 b32Var = this.b;
        b32Var.u4 = true;
        if (b32Var.d3 == null) {
            return;
        }
        final ct6 ct6Var = this.a;
        ct6Var.s = lmcVar;
        xj.X(b32Var.N2, 0L, b32Var.f0() + 1, new mkc() { // from class: r12
            @Override // mkc
            public final void a(Object obj) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.M1;
                arrayList.clear();
                HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                hashMap.clear();
                arrayList.add(0);
                hashMap.put(0, ct6Var);
                s12.this.b.d3.C0(7, true, z, i2, 0, 0L, false, z2, ((Long) obj).longValue());
            }
        });
    }
}
