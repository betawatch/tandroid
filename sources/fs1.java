// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class fs1 extends ss8 {
    public final /* synthetic */ qx1 a;

    public fs1(qx1 qx1Var) {
        this.a = qx1Var;
    }

    @Override // ss8, ys8
    public final void L(int i, die dieVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            qx1 qx1Var = this.a;
            if (i < qx1Var.rb.size()) {
                qx1Var.Kb((TLRPC.BotInlineResult) qx1Var.rb.get(i), z, i2, 0L);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0075 A[LOOP:0: B:10:0x0029->B:17:0x0075, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004a A[SYNTHETIC] */
    @Override // ss8, ys8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zs8 M(hh7 hh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        vt1 vt1Var;
        ImageReceiver imageReceiver;
        if (i >= 0) {
            qx1 qx1Var = this.a;
            if (i < qx1Var.rb.size() && (vt1Var = qx1Var.b2) != null && vt1Var.getListView() != null) {
                int childCount = qx1Var.b2.getListView().getChildCount();
                Object obj = qx1Var.rb.get(i);
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = qx1Var.b2.getListView().getChildAt(i2);
                    if (childAt instanceof k13) {
                        k13 k13Var = (k13) childAt;
                        if (k13Var.getResult() == obj) {
                            imageReceiver = k13Var.getPhotoImage();
                            if (imageReceiver == null) {
                                int[] iArr = new int[2];
                                childAt.getLocationInWindow(iArr);
                                zs8 zs8Var = new zs8();
                                zs8Var.b = iArr[0];
                                zs8Var.c = iArr[1];
                                zs8Var.d = qx1Var.b2.getListView();
                                zs8Var.a = imageReceiver;
                                zs8Var.e = imageReceiver.o();
                                zs8Var.h = imageReceiver.y();
                                return zs8Var;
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
