// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class me7 extends ss8 {
    public final /* synthetic */ pe7 a;

    public me7(pe7 pe7Var) {
        this.a = pe7Var;
    }

    @Override // ss8, ys8
    public final void L(int i, die dieVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            pe7 pe7Var = this.a;
            if (i < pe7Var.U.size()) {
                pe7Var.y.w((TLRPC.BotInlineResult) pe7Var.U.get(i), z, i2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0065 A[LOOP:0: B:6:0x001d->B:13:0x0065, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003c A[SYNTHETIC] */
    @Override // ss8, ys8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zs8 M(hh7 hh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        if (i >= 0) {
            pe7 pe7Var = this.a;
            if (i < pe7Var.U.size()) {
                int childCount = pe7Var.getListView().getChildCount();
                Object obj = pe7Var.U.get(i);
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = pe7Var.getListView().getChildAt(i2);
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
                                zs8Var.d = pe7Var.getListView();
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
