// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class gs1 extends st8 {
    public final /* synthetic */ rx1 a;

    public gs1(rx1 rx1Var) {
        this.a = rx1Var;
    }

    @Override // st8, yt8
    public final void L(int i, sje sjeVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            rx1 rx1Var = this.a;
            if (i < rx1Var.rb.size()) {
                rx1Var.Kb((TLRPC.BotInlineResult) rx1Var.rb.get(i), z, i2, 0L);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0075 A[LOOP:0: B:10:0x0029->B:17:0x0075, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004a A[SYNTHETIC] */
    @Override // st8, yt8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zt8 M(vh7 vh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        wt1 wt1Var;
        ImageReceiver imageReceiver;
        if (i >= 0) {
            rx1 rx1Var = this.a;
            if (i < rx1Var.rb.size() && (wt1Var = rx1Var.b2) != null && wt1Var.getListView() != null) {
                int childCount = rx1Var.b2.getListView().getChildCount();
                Object obj = rx1Var.rb.get(i);
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = rx1Var.b2.getListView().getChildAt(i2);
                    if (childAt instanceof l13) {
                        l13 l13Var = (l13) childAt;
                        if (l13Var.getResult() == obj) {
                            imageReceiver = l13Var.getPhotoImage();
                            if (imageReceiver == null) {
                                int[] iArr = new int[2];
                                childAt.getLocationInWindow(iArr);
                                zt8 zt8Var = new zt8();
                                zt8Var.b = iArr[0];
                                zt8Var.c = iArr[1];
                                zt8Var.d = rx1Var.b2.getListView();
                                zt8Var.a = imageReceiver;
                                zt8Var.e = imageReceiver.o();
                                zt8Var.h = imageReceiver.y();
                                return zt8Var;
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
