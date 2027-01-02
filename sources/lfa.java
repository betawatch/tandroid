// default package

import android.os.Bundle;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class lfa extends ku1 {
    public boolean je;
    public final /* synthetic */ int ke;
    public final /* synthetic */ yga le;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lfa(yga ygaVar, Bundle bundle, int i) {
        super(bundle);
        this.le = ygaVar;
        this.ke = i;
        this.je = true;
    }

    @Override // ku1, org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        yga ygaVar = this.le;
        nga ngaVar = ygaVar.L;
        if (this.je) {
            if (this.o0 != null) {
                Ma("");
                this.o0.Q(ngaVar.x, false);
            }
            yr1 yr1Var = this.H1;
            if (yr1Var != null) {
                yr1Var.e(ngaVar.y, false);
            }
            ut6 mediaDataController = ygaVar.k1.getMediaDataController();
            int classGuid = getClassGuid();
            a69 a69Var = ngaVar.y;
            String str = ngaVar.x;
            ArrayList arrayList = ngaVar.n;
            ArrayList arrayList2 = ngaVar.h;
            int i = ngaVar.w;
            boolean z3 = ngaVar.s;
            mediaDataController.U0 = a69Var;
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
            mediaDataController.getNotificationCenter().k(jq7.J0, Integer.valueOf(classGuid), 0, Integer.valueOf(mediaDataController.f0()), Long.valueOf(mediaDataController.getUserConfig().e()), Integer.valueOf(mediaDataController.i1), Integer.valueOf(mediaDataController.l0()), Boolean.TRUE);
            this.je = false;
        }
        super.onTransitionAnimationStart(z, z2);
    }
}
