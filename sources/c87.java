// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class c87 extends rl8 {
    public final /* synthetic */ g87 a;

    public c87(g87 g87Var) {
        this.a = g87Var;
    }

    @Override // rl8, xl8
    public final void L(int i, xoc xocVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            g87 g87Var = this.a;
            if (i < g87Var.R.size()) {
                g87Var.y.f((TLRPC.BotInlineResult) g87Var.R.get(i), z, i2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0065 A[LOOP:0: B:6:0x001d->B:13:0x0065, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003c A[SYNTHETIC] */
    @Override // rl8, xl8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final yl8 M(ab7 ab7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        if (i >= 0) {
            g87 g87Var = this.a;
            if (i < g87Var.R.size()) {
                int childCount = g87Var.getListView().getChildCount();
                Object obj = g87Var.R.get(i);
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = g87Var.getListView().getChildAt(i2);
                    if (childAt instanceof mz2) {
                        mz2 mz2Var = (mz2) childAt;
                        if (mz2Var.getResult() == obj) {
                            imageReceiver = mz2Var.getPhotoImage();
                            if (imageReceiver == null) {
                                int[] iArr = new int[2];
                                childAt.getLocationInWindow(iArr);
                                yl8 yl8Var = new yl8();
                                yl8Var.b = iArr[0];
                                yl8Var.c = iArr[1];
                                yl8Var.d = g87Var.getListView();
                                yl8Var.a = imageReceiver;
                                yl8Var.e = imageReceiver.p();
                                yl8Var.h = imageReceiver.z();
                                return yl8Var;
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
