// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class uq1 extends nk8 {
    public final /* synthetic */ hw1 a;

    public uq1(hw1 hw1Var) {
        this.a = hw1Var;
    }

    @Override // nk8, uk8
    public final void L(int i, wmc wmcVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            hw1 hw1Var = this.a;
            if (i < hw1Var.lb.size()) {
                hw1Var.Ab((TLRPC.BotInlineResult) hw1Var.lb.get(i), z, i2, 0L);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0075 A[LOOP:0: B:10:0x0029->B:17:0x0075, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004a A[SYNTHETIC] */
    @Override // nk8, uk8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final vk8 M(ca7 ca7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        os1 os1Var;
        ImageReceiver imageReceiver;
        if (i >= 0) {
            hw1 hw1Var = this.a;
            if (i < hw1Var.lb.size() && (os1Var = hw1Var.X1) != null && os1Var.getListView() != null) {
                int childCount = hw1Var.X1.getListView().getChildCount();
                Object obj = hw1Var.lb.get(i);
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = hw1Var.X1.getListView().getChildAt(i2);
                    if (childAt instanceof zy2) {
                        zy2 zy2Var = (zy2) childAt;
                        if (zy2Var.getResult() == obj) {
                            imageReceiver = zy2Var.getPhotoImage();
                            if (imageReceiver == null) {
                                int[] iArr = new int[2];
                                childAt.getLocationInWindow(iArr);
                                vk8 vk8Var = new vk8();
                                vk8Var.b = iArr[0];
                                vk8Var.c = iArr[1];
                                vk8Var.d = hw1Var.X1.getListView();
                                vk8Var.a = imageReceiver;
                                vk8Var.e = imageReceiver.p();
                                vk8Var.h = imageReceiver.z();
                                return vk8Var;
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
