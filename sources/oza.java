// default package

import android.os.Bundle;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class oza extends yx1 {
    public boolean ie;
    public final /* synthetic */ int je;
    public final /* synthetic */ a2b ke;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oza(a2b a2bVar, Bundle bundle, int i) {
        super(bundle);
        this.ke = a2bVar;
        this.je = i;
        this.ie = true;
    }

    @Override // yx1, org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        a2b a2bVar = this.ke;
        m1b m1bVar = a2bVar.L;
        if (this.ie) {
            if (this.o0 != null) {
                Ia("");
                this.o0.P(m1bVar.x, false);
            }
            wu1 wu1Var = this.H1;
            if (wu1Var != null) {
                wu1Var.e(m1bVar.y, false);
            }
            x57 mediaDataController = a2bVar.k1.getMediaDataController();
            int classGuid = getClassGuid();
            pm9 pm9Var = m1bVar.y;
            String str = m1bVar.x;
            ArrayList arrayList = m1bVar.n;
            ArrayList arrayList2 = m1bVar.h;
            int i = m1bVar.w;
            boolean z3 = m1bVar.s;
            mediaDataController.U0 = pm9Var;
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
            mediaDataController.i1 = this.je;
            mediaDataController.getNotificationCenter().k(j38.J0, Integer.valueOf(classGuid), 0, Integer.valueOf(mediaDataController.f0()), Long.valueOf(mediaDataController.getUserConfig().e()), Integer.valueOf(mediaDataController.i1), Integer.valueOf(mediaDataController.l0()), Boolean.TRUE);
            this.ie = false;
        }
        super.onTransitionAnimationStart(z, z2);
    }
}
