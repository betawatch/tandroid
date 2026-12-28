// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class c87 extends hl8 {
    public final /* synthetic */ f87 a;

    public c87(f87 f87Var) {
        this.a = f87Var;
    }

    @Override // hl8, nl8
    public final void L(int i, daf dafVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            f87 f87Var = this.a;
            if (i < f87Var.U.size()) {
                f87Var.y.r0((frb) f87Var.U.get(i), z, i2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0065 A[LOOP:0: B:6:0x001d->B:13:0x0065, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003c A[SYNTHETIC] */
    @Override // hl8, nl8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ol8 M(xa7 xa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        if (i >= 0) {
            f87 f87Var = this.a;
            if (i < f87Var.U.size()) {
                int childCount = f87Var.getListView().getChildCount();
                Object obj = f87Var.U.get(i);
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = f87Var.getListView().getChildAt(i2);
                    if (childAt instanceof qy2) {
                        qy2 qy2Var = (qy2) childAt;
                        if (qy2Var.getResult() == obj) {
                            imageReceiver = qy2Var.getPhotoImage();
                            if (imageReceiver == null) {
                                int[] iArr = new int[2];
                                childAt.getLocationInWindow(iArr);
                                ol8 ol8Var = new ol8();
                                ol8Var.b = iArr[0];
                                ol8Var.c = iArr[1];
                                ol8Var.d = f87Var.getListView();
                                ol8Var.a = imageReceiver;
                                ol8Var.e = imageReceiver.o();
                                ol8Var.h = imageReceiver.y();
                                return ol8Var;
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
