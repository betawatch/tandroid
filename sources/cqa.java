// default package

import android.os.Bundle;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class cqa extends gw1 {
    public boolean Yd;
    public final /* synthetic */ int Zd;
    public final /* synthetic */ tsa ae;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cqa(tsa tsaVar, Bundle bundle, int i) {
        super(bundle);
        this.ae = tsaVar;
        this.Zd = i;
        this.Yd = true;
    }

    @Override // gw1, org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        tsa tsaVar = this.ae;
        fsa fsaVar = tsaVar.V;
        if (this.Yd) {
            if (this.k0 != null) {
                ya("");
                this.k0.P(fsaVar.x, false);
            }
            ht1 ht1Var = this.D1;
            if (ht1Var != null) {
                ht1Var.e(fsaVar.y, false);
            }
            sy6 mediaDataController = tsaVar.y1.getMediaDataController();
            int classGuid = getClassGuid();
            ae9 ae9Var = fsaVar.y;
            String str = fsaVar.x;
            ArrayList arrayList = fsaVar.n;
            ArrayList arrayList2 = fsaVar.h;
            int i = fsaVar.w;
            boolean z3 = fsaVar.s;
            mediaDataController.R0 = ae9Var;
            mediaDataController.e1 = str;
            boolean[] zArr = mediaDataController.Y0;
            zArr[0] = z3;
            zArr[1] = true;
            ArrayList arrayList3 = mediaDataController.a1;
            arrayList3.clear();
            arrayList3.addAll(arrayList2);
            mediaDataController.b1.clear();
            mediaDataController.b1.addAll(arrayList);
            mediaDataController.n2();
            int[] iArr = mediaDataController.X0;
            iArr[0] = i;
            iArr[1] = 0;
            mediaDataController.f1 = this.Zd;
            mediaDataController.getNotificationCenter().k(uv7.J0, Integer.valueOf(classGuid), 0, Integer.valueOf(mediaDataController.e0()), Long.valueOf(mediaDataController.getUserConfig().e()), Integer.valueOf(mediaDataController.f1), Integer.valueOf(mediaDataController.k0()), Boolean.TRUE);
            this.Yd = false;
        }
        super.onTransitionAnimationStart(z, z2);
    }
}
