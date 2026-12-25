// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class te7 extends ws8 {
    public final /* synthetic */ xe7 a;

    public te7(xe7 xe7Var) {
        this.a = xe7Var;
    }

    @Override // ws8, ct8
    public final void L(int i, bzc bzcVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            xe7 xe7Var = this.a;
            if (i < xe7Var.U.size()) {
                xe7Var.y.t((TLRPC.BotInlineResult) xe7Var.U.get(i), z, i2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0065 A[LOOP:0: B:6:0x001d->B:13:0x0065, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003c A[SYNTHETIC] */
    @Override // ws8, ct8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final dt8 M(qh7 qh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        if (i >= 0) {
            xe7 xe7Var = this.a;
            if (i < xe7Var.U.size()) {
                int childCount = xe7Var.getListView().getChildCount();
                Object obj = xe7Var.U.get(i);
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = xe7Var.getListView().getChildAt(i2);
                    if (childAt instanceof r13) {
                        r13 r13Var = (r13) childAt;
                        if (r13Var.getResult() == obj) {
                            imageReceiver = r13Var.getPhotoImage();
                            if (imageReceiver == null) {
                                int[] iArr = new int[2];
                                childAt.getLocationInWindow(iArr);
                                dt8 dt8Var = new dt8();
                                dt8Var.b = iArr[0];
                                dt8Var.c = iArr[1];
                                dt8Var.d = xe7Var.getListView();
                                dt8Var.a = imageReceiver;
                                dt8Var.e = imageReceiver.o();
                                dt8Var.h = imageReceiver.y();
                                return dt8Var;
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
