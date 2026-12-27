// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class af7 extends st8 {
    public final /* synthetic */ df7 a;

    public af7(df7 df7Var) {
        this.a = df7Var;
    }

    @Override // st8, yt8
    public final void L(int i, sje sjeVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            df7 df7Var = this.a;
            if (i < df7Var.U.size()) {
                df7Var.y.w((TLRPC.BotInlineResult) df7Var.U.get(i), z, i2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0065 A[LOOP:0: B:6:0x001d->B:13:0x0065, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003c A[SYNTHETIC] */
    @Override // st8, yt8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zt8 M(vh7 vh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        if (i >= 0) {
            df7 df7Var = this.a;
            if (i < df7Var.U.size()) {
                int childCount = df7Var.getListView().getChildCount();
                Object obj = df7Var.U.get(i);
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = df7Var.getListView().getChildAt(i2);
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
                                zt8Var.d = df7Var.getListView();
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
