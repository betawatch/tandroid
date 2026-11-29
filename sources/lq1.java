// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class lq1 extends if8 {
    public final /* synthetic */ zv1 a;

    public lq1(zv1 zv1Var) {
        this.a = zv1Var;
    }

    @Override // if8, of8
    public final void L(int i, qhc qhcVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            zv1 zv1Var = this.a;
            if (i < zv1Var.gb.size()) {
                zv1Var.zb((TLRPC.BotInlineResult) zv1Var.gb.get(i), z, i2, 0L);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0075 A[LOOP:0: B:10:0x0029->B:17:0x0075, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004a A[SYNTHETIC] */
    @Override // if8, of8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final pf8 M(s67 s67Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        fs1 fs1Var;
        ImageReceiver imageReceiver;
        if (i >= 0) {
            zv1 zv1Var = this.a;
            if (i < zv1Var.gb.size() && (fs1Var = zv1Var.X1) != null && fs1Var.getListView() != null) {
                int childCount = zv1Var.X1.getListView().getChildCount();
                Object obj = zv1Var.gb.get(i);
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = zv1Var.X1.getListView().getChildAt(i2);
                    if (childAt instanceof by2) {
                        by2 by2Var = (by2) childAt;
                        if (by2Var.getResult() == obj) {
                            imageReceiver = by2Var.getPhotoImage();
                            if (imageReceiver == null) {
                                int[] iArr = new int[2];
                                childAt.getLocationInWindow(iArr);
                                pf8 pf8Var = new pf8();
                                pf8Var.b = iArr[0];
                                pf8Var.c = iArr[1];
                                pf8Var.d = zv1Var.X1.getListView();
                                pf8Var.a = imageReceiver;
                                pf8Var.e = imageReceiver.p();
                                pf8Var.h = imageReceiver.z();
                                return pf8Var;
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
