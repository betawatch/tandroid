// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class a12 extends kh8 {
    public final /* synthetic */ sr6 a;
    public final /* synthetic */ j22 b;

    public a12(j22 j22Var, sr6 sr6Var) {
        this.b = j22Var;
        this.a = sr6Var;
    }

    @Override // kh8, qh8
    public final void L(int i, sjc sjcVar, final boolean z, final int i2, int i3, final boolean z2) {
        j22 j22Var = this.b;
        j22Var.u4 = true;
        if (j22Var.d3 == null) {
            return;
        }
        final sr6 sr6Var = this.a;
        sr6Var.s = sjcVar;
        ij.X(j22Var.N2, 0L, j22Var.f0() + 1, new shc() { // from class: z02
            @Override // shc
            public final void a(Object obj) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.M1;
                arrayList.clear();
                HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                hashMap.clear();
                arrayList.add(0);
                hashMap.put(0, sr6Var);
                a12.this.b.d3.z0(7, true, z, i2, 0, 0L, false, z2, ((Long) obj).longValue());
            }
        });
    }
}
