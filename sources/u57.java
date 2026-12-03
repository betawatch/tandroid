// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class u57 extends ai8 {
    public final /* synthetic */ y57 a;

    public u57(y57 y57Var) {
        this.a = y57Var;
    }

    @Override // ai8, gi8
    public final void L(int i, okc okcVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            y57 y57Var = this.a;
            if (i < y57Var.R.size()) {
                y57Var.y.y((TLRPC.BotInlineResult) y57Var.R.get(i), z, i2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0065 A[LOOP:0: B:6:0x001d->B:13:0x0065, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003c A[SYNTHETIC] */
    @Override // ai8, gi8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final hi8 M(s87 s87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        if (i >= 0) {
            y57 y57Var = this.a;
            if (i < y57Var.R.size()) {
                int childCount = y57Var.getListView().getChildCount();
                Object obj = y57Var.R.get(i);
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = y57Var.getListView().getChildAt(i2);
                    if (childAt instanceof sy2) {
                        sy2 sy2Var = (sy2) childAt;
                        if (sy2Var.getResult() == obj) {
                            imageReceiver = sy2Var.getPhotoImage();
                            if (imageReceiver == null) {
                                int[] iArr = new int[2];
                                childAt.getLocationInWindow(iArr);
                                hi8 hi8Var = new hi8();
                                hi8Var.b = iArr[0];
                                hi8Var.c = iArr[1];
                                hi8Var.d = y57Var.getListView();
                                hi8Var.a = imageReceiver;
                                hi8Var.e = imageReceiver.p();
                                hi8Var.h = imageReceiver.z();
                                return hi8Var;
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
