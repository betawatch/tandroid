// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class if7 extends wt8 {
    public final /* synthetic */ mf7 a;

    public if7(mf7 mf7Var) {
        this.a = mf7Var;
    }

    @Override // wt8, cu8
    public final void L(int i, n0d n0dVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            mf7 mf7Var = this.a;
            if (i < mf7Var.U.size()) {
                mf7Var.y.t((TLRPC.BotInlineResult) mf7Var.U.get(i), z, i2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0065 A[LOOP:0: B:6:0x001d->B:13:0x0065, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003c A[SYNTHETIC] */
    @Override // wt8, cu8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final du8 M(fi7 fi7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        if (i >= 0) {
            mf7 mf7Var = this.a;
            if (i < mf7Var.U.size()) {
                int childCount = mf7Var.getListView().getChildCount();
                Object obj = mf7Var.U.get(i);
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = mf7Var.getListView().getChildAt(i2);
                    if (childAt instanceof t13) {
                        t13 t13Var = (t13) childAt;
                        if (t13Var.getResult() == obj) {
                            imageReceiver = t13Var.getPhotoImage();
                            if (imageReceiver == null) {
                                int[] iArr = new int[2];
                                childAt.getLocationInWindow(iArr);
                                du8 du8Var = new du8();
                                du8Var.b = iArr[0];
                                du8Var.c = iArr[1];
                                du8Var.d = mf7Var.getListView();
                                du8Var.a = imageReceiver;
                                du8Var.e = imageReceiver.o();
                                du8Var.h = imageReceiver.y();
                                return du8Var;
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
