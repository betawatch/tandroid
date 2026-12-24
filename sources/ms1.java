// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ms1 extends wt8 {
    public final /* synthetic */ yx1 a;

    public ms1(yx1 yx1Var) {
        this.a = yx1Var;
    }

    @Override // wt8, cu8
    public final void L(int i, n0d n0dVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            yx1 yx1Var = this.a;
            if (i < yx1Var.qb.size()) {
                yx1Var.Gb((TLRPC.BotInlineResult) yx1Var.qb.get(i), z, i2, 0L);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0075 A[LOOP:0: B:10:0x0029->B:17:0x0075, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004a A[SYNTHETIC] */
    @Override // wt8, cu8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final du8 M(fi7 fi7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        du1 du1Var;
        ImageReceiver imageReceiver;
        if (i >= 0) {
            yx1 yx1Var = this.a;
            if (i < yx1Var.qb.size() && (du1Var = yx1Var.b2) != null && du1Var.getListView() != null) {
                int childCount = yx1Var.b2.getListView().getChildCount();
                Object obj = yx1Var.qb.get(i);
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = yx1Var.b2.getListView().getChildAt(i2);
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
                                du8Var.d = yx1Var.b2.getListView();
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
