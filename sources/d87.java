// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class d87 extends sl8 {
    public final /* synthetic */ h87 a;

    public d87(h87 h87Var) {
        this.a = h87Var;
    }

    @Override // sl8, yl8
    public final void L(int i, zoc zocVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            h87 h87Var = this.a;
            if (i < h87Var.R.size()) {
                h87Var.y.f((TLRPC.BotInlineResult) h87Var.R.get(i), z, i2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0065 A[LOOP:0: B:6:0x001d->B:13:0x0065, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003c A[SYNTHETIC] */
    @Override // sl8, yl8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zl8 M(bb7 bb7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        if (i >= 0) {
            h87 h87Var = this.a;
            if (i < h87Var.R.size()) {
                int childCount = h87Var.getListView().getChildCount();
                Object obj = h87Var.R.get(i);
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = h87Var.getListView().getChildAt(i2);
                    if (childAt instanceof mz2) {
                        mz2 mz2Var = (mz2) childAt;
                        if (mz2Var.getResult() == obj) {
                            imageReceiver = mz2Var.getPhotoImage();
                            if (imageReceiver == null) {
                                int[] iArr = new int[2];
                                childAt.getLocationInWindow(iArr);
                                zl8 zl8Var = new zl8();
                                zl8Var.b = iArr[0];
                                zl8Var.c = iArr[1];
                                zl8Var.d = h87Var.getListView();
                                zl8Var.a = imageReceiver;
                                zl8Var.e = imageReceiver.p();
                                zl8Var.h = imageReceiver.z();
                                return zl8Var;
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
