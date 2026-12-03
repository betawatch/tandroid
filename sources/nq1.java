// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class nq1 extends bi8 {
    public final /* synthetic */ cw1 a;

    public nq1(cw1 cw1Var) {
        this.a = cw1Var;
    }

    @Override // bi8, hi8
    public final void L(int i, pkc pkcVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            cw1 cw1Var = this.a;
            if (i < cw1Var.hb.size()) {
                cw1Var.zb((TLRPC.BotInlineResult) cw1Var.hb.get(i), z, i2, 0L);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0075 A[LOOP:0: B:10:0x0029->B:17:0x0075, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004a A[SYNTHETIC] */
    @Override // bi8, hi8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ii8 M(u87 u87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        gs1 gs1Var;
        ImageReceiver imageReceiver;
        if (i >= 0) {
            cw1 cw1Var = this.a;
            if (i < cw1Var.hb.size() && (gs1Var = cw1Var.X1) != null && gs1Var.getListView() != null) {
                int childCount = cw1Var.X1.getListView().getChildCount();
                Object obj = cw1Var.hb.get(i);
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = cw1Var.X1.getListView().getChildAt(i2);
                    if (childAt instanceof ty2) {
                        ty2 ty2Var = (ty2) childAt;
                        if (ty2Var.getResult() == obj) {
                            imageReceiver = ty2Var.getPhotoImage();
                            if (imageReceiver == null) {
                                int[] iArr = new int[2];
                                childAt.getLocationInWindow(iArr);
                                ii8 ii8Var = new ii8();
                                ii8Var.b = iArr[0];
                                ii8Var.c = iArr[1];
                                ii8Var.d = cw1Var.X1.getListView();
                                ii8Var.a = imageReceiver;
                                ii8Var.e = imageReceiver.p();
                                ii8Var.h = imageReceiver.z();
                                return ii8Var;
                            }
                        }
                    }
                    imageReceiver = null;
                    if (imageReceiver == null) {
                    }
                }
            }
        }
        return null;
    }
}
