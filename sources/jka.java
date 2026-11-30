// default package

import android.os.Bundle;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class jka extends cv1 {
    public boolean Nd;
    public final /* synthetic */ int Od;
    public final /* synthetic */ yma Pd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jka(yma ymaVar, Bundle bundle, int i) {
        super(bundle);
        this.Pd = ymaVar;
        this.Od = i;
        this.Nd = true;
    }

    @Override // cv1, org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        yma ymaVar = this.Pd;
        kma kmaVar = ymaVar.V;
        if (this.Nd) {
            if (this.k0 != null) {
                Aa("");
                this.k0.P(kmaVar.x, false);
            }
            bs1 bs1Var = this.D1;
            if (bs1Var != null) {
                bs1Var.e(kmaVar.y, false);
            }
            qu6 mediaDataController = ymaVar.y1.getMediaDataController();
            int classGuid = getClassGuid();
            k89 k89Var = kmaVar.y;
            String str = kmaVar.x;
            ArrayList arrayList = kmaVar.n;
            ArrayList arrayList2 = kmaVar.h;
            int i = kmaVar.w;
            boolean z3 = kmaVar.s;
            mediaDataController.R0 = k89Var;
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
            mediaDataController.f1 = this.Od;
            mediaDataController.getNotificationCenter().k(lq7.H0, Integer.valueOf(classGuid), 0, Integer.valueOf(mediaDataController.e0()), Long.valueOf(mediaDataController.getUserConfig().e()), Integer.valueOf(mediaDataController.f1), Integer.valueOf(mediaDataController.k0()), Boolean.TRUE);
            this.Nd = false;
        }
        super.onTransitionAnimationStart(z, z2);
    }
}
