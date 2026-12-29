// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class i97 extends zm8 {
    public final /* synthetic */ l97 a;

    public i97(l97 l97Var) {
        this.a = l97Var;
    }

    @Override // zm8, fn8
    public final void L(int i, ydf ydfVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            l97 l97Var = this.a;
            if (i < l97Var.U.size()) {
                l97Var.y.t0((ntb) l97Var.U.get(i), z, i2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0065 A[LOOP:0: B:6:0x001d->B:13:0x0065, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003c A[SYNTHETIC] */
    @Override // zm8, fn8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final gn8 M(dc7 dc7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        if (i >= 0) {
            l97 l97Var = this.a;
            if (i < l97Var.U.size()) {
                int childCount = l97Var.getListView().getChildCount();
                Object obj = l97Var.U.get(i);
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = l97Var.getListView().getChildAt(i2);
                    if (childAt instanceof sy2) {
                        sy2 sy2Var = (sy2) childAt;
                        if (sy2Var.getResult() == obj) {
                            imageReceiver = sy2Var.getPhotoImage();
                            if (imageReceiver == null) {
                                int[] iArr = new int[2];
                                childAt.getLocationInWindow(iArr);
                                gn8 gn8Var = new gn8();
                                gn8Var.b = iArr[0];
                                gn8Var.c = iArr[1];
                                gn8Var.d = l97Var.getListView();
                                gn8Var.a = imageReceiver;
                                gn8Var.e = imageReceiver.o();
                                gn8Var.h = imageReceiver.y();
                                return gn8Var;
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
