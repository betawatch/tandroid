// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class j12 extends ye8 {
    public final /* synthetic */ rp6 a;
    public final /* synthetic */ s12 b;

    public j12(s12 s12Var, rp6 rp6Var) {
        this.b = s12Var;
        this.a = rp6Var;
    }

    @Override // ye8, ef8
    public final void L(int i, fhc fhcVar, final boolean z, final int i2, int i3, final boolean z2) {
        s12 s12Var = this.b;
        s12Var.s4 = true;
        if (s12Var.W3 == null) {
            return;
        }
        final rp6 rp6Var = this.a;
        rp6Var.s = fhcVar;
        ij.X(s12Var.G3, 0L, s12Var.S0() + 1, new gfc() { // from class: i12
            @Override // gfc
            public final void a(Object obj) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.w1;
                arrayList.clear();
                HashMap hashMap = ChatAttachAlertPhotoLayout.v1;
                hashMap.clear();
                arrayList.add(0);
                hashMap.put(0, rp6Var);
                j12.this.b.W3.z0(7, true, z, i2, 0, 0L, false, z2, ((Long) obj).longValue());
            }
        });
    }
}
