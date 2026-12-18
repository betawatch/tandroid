// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class u22 extends js8 {
    public final /* synthetic */ p07 a;
    public final /* synthetic */ d42 b;

    public u22(d42 d42Var, p07 p07Var) {
        this.b = d42Var;
        this.a = p07Var;
    }

    @Override // js8, ps8
    public final void L(int i, byc bycVar, final boolean z, final int i2, int i3, final boolean z2) {
        d42 d42Var = this.b;
        d42Var.x4 = true;
        if (d42Var.g3 == null) {
            return;
        }
        final p07 p07Var = this.a;
        p07Var.s = bycVar;
        ek.X(d42Var.Q2, 0L, d42Var.e0() + 1, new yvc() { // from class: t22
            @Override // yvc
            public final void a(Object obj) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.W1;
                arrayList.clear();
                HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                hashMap.clear();
                arrayList.add(0);
                hashMap.put(0, p07Var);
                u22.this.b.g3.G0(7, true, z, i2, 0, 0L, false, z2, ((Long) obj).longValue());
            }
        });
    }
}
