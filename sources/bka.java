// default package

import android.os.Bundle;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class bka extends wu1 {
    public boolean je;
    public final /* synthetic */ int ke;
    public final /* synthetic */ tla le;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bka(tla tlaVar, Bundle bundle, int i) {
        super(bundle);
        this.le = tlaVar;
        this.ke = i;
        this.je = true;
    }

    @Override // wu1, org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        tla tlaVar = this.le;
        hla hlaVar = tlaVar.L;
        if (this.je) {
            if (this.o0 != null) {
                Ma("");
                this.o0.Q(hlaVar.x, false);
            }
            gs1 gs1Var = this.H1;
            if (gs1Var != null) {
                gs1Var.e(hlaVar.y, false);
            }
            cw6 mediaDataController = tlaVar.k1.getMediaDataController();
            int classGuid = getClassGuid();
            p99 p99Var = hlaVar.y;
            String str = hlaVar.x;
            ArrayList arrayList = hlaVar.n;
            ArrayList arrayList2 = hlaVar.h;
            int i = hlaVar.w;
            boolean z3 = hlaVar.s;
            mediaDataController.U0 = p99Var;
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
            mediaDataController.getNotificationCenter().k(ws7.J0, Integer.valueOf(classGuid), 0, Integer.valueOf(mediaDataController.f0()), Long.valueOf(mediaDataController.getUserConfig().e()), Integer.valueOf(mediaDataController.i1), Integer.valueOf(mediaDataController.l0()), Boolean.TRUE);
            this.je = false;
        }
        super.onTransitionAnimationStart(z, z2);
    }
}
