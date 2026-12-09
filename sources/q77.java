// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class q77 extends xk8 {
    public final /* synthetic */ u77 a;

    public q77(u77 u77Var) {
        this.a = u77Var;
    }

    @Override // xk8, dl8
    public final void L(int i, gnc gncVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            u77 u77Var = this.a;
            if (i < u77Var.R.size()) {
                u77Var.y.G((TLRPC.BotInlineResult) u77Var.R.get(i), z, i2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0065 A[LOOP:0: B:6:0x001d->B:13:0x0065, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003c A[SYNTHETIC] */
    @Override // xk8, dl8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final el8 M(pa7 pa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        if (i >= 0) {
            u77 u77Var = this.a;
            if (i < u77Var.R.size()) {
                int childCount = u77Var.getListView().getChildCount();
                Object obj = u77Var.R.get(i);
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = u77Var.getListView().getChildAt(i2);
                    if (childAt instanceof cz2) {
                        cz2 cz2Var = (cz2) childAt;
                        if (cz2Var.getResult() == obj) {
                            imageReceiver = cz2Var.getPhotoImage();
                            if (imageReceiver == null) {
                                int[] iArr = new int[2];
                                childAt.getLocationInWindow(iArr);
                                el8 el8Var = new el8();
                                el8Var.b = iArr[0];
                                el8Var.c = iArr[1];
                                el8Var.d = u77Var.getListView();
                                el8Var.a = imageReceiver;
                                el8Var.e = imageReceiver.p();
                                el8Var.h = imageReceiver.z();
                                return el8Var;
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
