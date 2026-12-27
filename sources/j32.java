// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class j32 extends ss8 {
    public final /* synthetic */ f17 a;
    public final /* synthetic */ s42 b;

    public j32(s42 s42Var, f17 f17Var) {
        this.b = s42Var;
        this.a = f17Var;
    }

    @Override // ss8, ys8
    public final void L(int i, die dieVar, final boolean z, final int i2, int i3, final boolean z2) {
        s42 s42Var = this.b;
        s42Var.x4 = true;
        if (s42Var.g3 == null) {
            return;
        }
        final f17 f17Var = this.a;
        f17Var.s = dieVar;
        dl.X(s42Var.Q2, 0L, s42Var.f0() + 1, new ege() { // from class: i32
            @Override // ege
            public final void a(Object obj) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.W1;
                arrayList.clear();
                HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                hashMap.clear();
                arrayList.add(0);
                hashMap.put(0, f17Var);
                j32.this.b.g3.I0(7, true, z, i2, 0, 0L, false, z2, ((Long) obj).longValue());
            }
        });
    }
}
