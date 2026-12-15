// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class sq1 extends ul8 {
    public final /* synthetic */ gw1 a;

    public sq1(gw1 gw1Var) {
        this.a = gw1Var;
    }

    @Override // ul8, am8
    public final void L(int i, bpc bpcVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            gw1 gw1Var = this.a;
            if (i < gw1Var.kb.size()) {
                gw1Var.wb((TLRPC.BotInlineResult) gw1Var.kb.get(i), z, i2, 0L);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0075 A[LOOP:0: B:10:0x0029->B:17:0x0075, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004a A[SYNTHETIC] */
    @Override // ul8, am8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final bm8 M(db7 db7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        os1 os1Var;
        ImageReceiver imageReceiver;
        if (i >= 0) {
            gw1 gw1Var = this.a;
            if (i < gw1Var.kb.size() && (os1Var = gw1Var.X1) != null && os1Var.getListView() != null) {
                int childCount = gw1Var.X1.getListView().getChildCount();
                Object obj = gw1Var.kb.get(i);
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = gw1Var.X1.getListView().getChildAt(i2);
                    if (childAt instanceof mz2) {
                        mz2 mz2Var = (mz2) childAt;
                        if (mz2Var.getResult() == obj) {
                            imageReceiver = mz2Var.getPhotoImage();
                            if (imageReceiver == null) {
                                int[] iArr = new int[2];
                                childAt.getLocationInWindow(iArr);
                                bm8 bm8Var = new bm8();
                                bm8Var.b = iArr[0];
                                bm8Var.c = iArr[1];
                                bm8Var.d = gw1Var.X1.getListView();
                                bm8Var.a = imageReceiver;
                                bm8Var.e = imageReceiver.p();
                                bm8Var.h = imageReceiver.z();
                                return bm8Var;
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
