// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class k32 extends st8 {
    public final /* synthetic */ t17 a;
    public final /* synthetic */ t42 b;

    public k32(t42 t42Var, t17 t17Var) {
        this.b = t42Var;
        this.a = t17Var;
    }

    @Override // st8, yt8
    public final void L(int i, sje sjeVar, final boolean z, final int i2, int i3, final boolean z2) {
        t42 t42Var = this.b;
        t42Var.x4 = true;
        if (t42Var.g3 == null) {
            return;
        }
        final t17 t17Var = this.a;
        t17Var.s = sjeVar;
        dl.X(t42Var.Q2, 0L, t42Var.f0() + 1, new qhe() { // from class: j32
            @Override // qhe
            public final void a(Object obj) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.W1;
                arrayList.clear();
                HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                hashMap.clear();
                arrayList.add(0);
                hashMap.put(0, t17Var);
                k32.this.b.g3.J0(7, true, z, i2, 0, 0L, false, z2, ((Long) obj).longValue());
            }
        });
    }
}
