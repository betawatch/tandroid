// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class mq1 extends ij8 {
    public final /* synthetic */ bw1 a;

    public mq1(bw1 bw1Var) {
        this.a = bw1Var;
    }

    @Override // ij8, oj8
    public final void L(int i, emc emcVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            bw1 bw1Var = this.a;
            if (i < bw1Var.hb.size()) {
                bw1Var.zb((TLRPC.BotInlineResult) bw1Var.hb.get(i), z, i2, 0L);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0075 A[LOOP:0: B:10:0x0029->B:17:0x0075, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004a A[SYNTHETIC] */
    @Override // ij8, oj8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final pj8 M(e97 e97Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        fs1 fs1Var;
        ImageReceiver imageReceiver;
        if (i >= 0) {
            bw1 bw1Var = this.a;
            if (i < bw1Var.hb.size() && (fs1Var = bw1Var.X1) != null && fs1Var.getListView() != null) {
                int childCount = bw1Var.X1.getListView().getChildCount();
                Object obj = bw1Var.hb.get(i);
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = bw1Var.X1.getListView().getChildAt(i2);
                    if (childAt instanceof sy2) {
                        sy2 sy2Var = (sy2) childAt;
                        if (sy2Var.getResult() == obj) {
                            imageReceiver = sy2Var.getPhotoImage();
                            if (imageReceiver == null) {
                                int[] iArr = new int[2];
                                childAt.getLocationInWindow(iArr);
                                pj8 pj8Var = new pj8();
                                pj8Var.b = iArr[0];
                                pj8Var.c = iArr[1];
                                pj8Var.d = bw1Var.X1.getListView();
                                pj8Var.a = imageReceiver;
                                pj8Var.e = imageReceiver.p();
                                pj8Var.h = imageReceiver.z();
                                return pj8Var;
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
