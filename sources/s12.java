// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class s12 extends ul8 {
    public final /* synthetic */ wu6 a;
    public final /* synthetic */ b32 b;

    public s12(b32 b32Var, wu6 wu6Var) {
        this.b = b32Var;
        this.a = wu6Var;
    }

    @Override // ul8, am8
    public final void L(int i, bpc bpcVar, final boolean z, final int i2, int i3, final boolean z2) {
        b32 b32Var = this.b;
        b32Var.u4 = true;
        if (b32Var.d3 == null) {
            return;
        }
        final wu6 wu6Var = this.a;
        wu6Var.s = bpcVar;
        dk.X(b32Var.N2, 0L, b32Var.f0() + 1, new cnc() { // from class: r12
            @Override // cnc
            public final void a(Object obj) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.Z1;
                arrayList.clear();
                HashMap hashMap = ChatAttachAlertPhotoLayout.Y1;
                hashMap.clear();
                arrayList.add(0);
                hashMap.put(0, wu6Var);
                s12.this.b.d3.C1(7, true, z, i2, 0, 0L, false, z2, ((Long) obj).longValue());
            }
        });
    }
}
