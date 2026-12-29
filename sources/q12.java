// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class q12 extends zm8 {
    public final /* synthetic */ bw6 a;
    public final /* synthetic */ w22 b;

    public q12(w22 w22Var, bw6 bw6Var) {
        this.b = w22Var;
        this.a = bw6Var;
    }

    @Override // zm8, fn8
    public final void L(int i, ydf ydfVar, final boolean z, final int i2, int i3, final boolean z2) {
        w22 w22Var = this.b;
        w22Var.x4 = true;
        if (w22Var.g3 == null) {
            return;
        }
        final bw6 bw6Var = this.a;
        bw6Var.s = ydfVar;
        qk.X(w22Var.Q2, 0L, w22Var.f0() + 1, new ubf() { // from class: p12
            @Override // ubf
            public final void a(Object obj) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.W1;
                arrayList.clear();
                HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                hashMap.clear();
                arrayList.add(0);
                hashMap.put(0, bw6Var);
                q12.this.b.g3.r1(7, true, z, i2, 0, 0L, false, z2, ((Long) obj).longValue());
            }
        });
    }
}
