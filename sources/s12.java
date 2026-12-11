// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class s12 extends nk8 {
    public final /* synthetic */ vt6 a;
    public final /* synthetic */ b32 b;

    public s12(b32 b32Var, vt6 vt6Var) {
        this.b = b32Var;
        this.a = vt6Var;
    }

    @Override // nk8, uk8
    public final void L(int i, wmc wmcVar, final boolean z, final int i2, int i3, final boolean z2) {
        b32 b32Var = this.b;
        b32Var.u4 = true;
        if (b32Var.d3 == null) {
            return;
        }
        final vt6 vt6Var = this.a;
        vt6Var.s = wmcVar;
        ck.X(b32Var.N2, 0L, b32Var.f0() + 1, new xkc() { // from class: r12
            @Override // xkc
            public final void a(Object obj) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.M1;
                arrayList.clear();
                HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                hashMap.clear();
                arrayList.add(0);
                hashMap.put(0, vt6Var);
                s12.this.b.d3.D0(7, true, z, i2, 0, 0L, false, z2, ((Long) obj).longValue());
            }
        });
    }
}
