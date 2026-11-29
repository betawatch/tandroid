// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class v37 extends if8 {
    public final /* synthetic */ z37 a;

    public v37(z37 z37Var) {
        this.a = z37Var;
    }

    @Override // if8, of8
    public final void L(int i, qhc qhcVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            z37 z37Var = this.a;
            if (i < z37Var.R.size()) {
                z37Var.y.v((TLRPC.BotInlineResult) z37Var.R.get(i), z, i2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0065 A[LOOP:0: B:6:0x001d->B:13:0x0065, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003c A[SYNTHETIC] */
    @Override // if8, of8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final pf8 M(s67 s67Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        if (i >= 0) {
            z37 z37Var = this.a;
            if (i < z37Var.R.size()) {
                int childCount = z37Var.getListView().getChildCount();
                Object obj = z37Var.R.get(i);
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = z37Var.getListView().getChildAt(i2);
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
                                pf8Var.d = z37Var.getListView();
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
