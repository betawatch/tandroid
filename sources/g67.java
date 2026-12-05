// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class g67 extends ij8 {
    public final /* synthetic */ k67 a;

    public g67(k67 k67Var) {
        this.a = k67Var;
    }

    @Override // ij8, oj8
    public final void L(int i, emc emcVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            k67 k67Var = this.a;
            if (i < k67Var.R.size()) {
                k67Var.y.w((TLRPC.BotInlineResult) k67Var.R.get(i), z, i2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0065 A[LOOP:0: B:6:0x001d->B:13:0x0065, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003c A[SYNTHETIC] */
    @Override // ij8, oj8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final pj8 M(e97 e97Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        if (i >= 0) {
            k67 k67Var = this.a;
            if (i < k67Var.R.size()) {
                int childCount = k67Var.getListView().getChildCount();
                Object obj = k67Var.R.get(i);
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = k67Var.getListView().getChildAt(i2);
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
                                pj8Var.d = k67Var.getListView();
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
