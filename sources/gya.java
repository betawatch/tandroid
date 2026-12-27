// default package

import android.os.Bundle;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gya extends qx1 {
    public boolean je;
    public final /* synthetic */ int ke;
    public final /* synthetic */ t0b le;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gya(t0b t0bVar, Bundle bundle, int i) {
        super(bundle);
        this.le = t0bVar;
        this.ke = i;
        this.je = true;
    }

    @Override // qx1, org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        t0b t0bVar = this.le;
        f0b f0bVar = t0bVar.L;
        if (this.je) {
            if (this.o0 != null) {
                Ma("");
                this.o0.P(f0bVar.x, false);
            }
            ou1 ou1Var = this.H1;
            if (ou1Var != null) {
                ou1Var.e(f0bVar.y, false);
            }
            c57 mediaDataController = t0bVar.k1.getMediaDataController();
            int classGuid = getClassGuid();
            kl9 kl9Var = f0bVar.y;
            String str = f0bVar.x;
            ArrayList arrayList = f0bVar.n;
            ArrayList arrayList2 = f0bVar.h;
            int i = f0bVar.w;
            boolean z3 = f0bVar.s;
            mediaDataController.U0 = kl9Var;
            mediaDataController.h1 = str;
            boolean[] zArr = mediaDataController.b1;
            zArr[0] = z3;
            zArr[1] = true;
            ArrayList arrayList3 = mediaDataController.d1;
            arrayList3.clear();
            arrayList3.addAll(arrayList2);
            mediaDataController.e1.clear();
            mediaDataController.e1.addAll(arrayList);
            mediaDataController.o2();
            int[] iArr = mediaDataController.a1;
            iArr[0] = i;
            iArr[1] = 0;
            mediaDataController.i1 = this.ke;
            mediaDataController.getNotificationCenter().k(q28.J0, Integer.valueOf(classGuid), 0, Integer.valueOf(mediaDataController.f0()), Long.valueOf(mediaDataController.getUserConfig().e()), Integer.valueOf(mediaDataController.i1), Integer.valueOf(mediaDataController.l0()), Boolean.TRUE);
            this.je = false;
        }
        super.onTransitionAnimationStart(z, z2);
    }
}
