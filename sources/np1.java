// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class np1 extends gg8 {
    public final /* synthetic */ cv1 a;

    public np1(cv1 cv1Var) {
        this.a = cv1Var;
    }

    @Override // gg8, mg8
    public final void L(int i, nic nicVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            cv1 cv1Var = this.a;
            if (i < cv1Var.hb.size()) {
                cv1Var.yb((TLRPC.BotInlineResult) cv1Var.hb.get(i), z, i2, 0L);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0075 A[LOOP:0: B:10:0x0029->B:17:0x0075, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004a A[SYNTHETIC] */
    @Override // gg8, mg8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ng8 M(a77 a77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        hr1 hr1Var;
        ImageReceiver imageReceiver;
        if (i >= 0) {
            cv1 cv1Var = this.a;
            if (i < cv1Var.hb.size() && (hr1Var = cv1Var.X1) != null && hr1Var.getListView() != null) {
                int childCount = cv1Var.X1.getListView().getChildCount();
                Object obj = cv1Var.hb.get(i);
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = cv1Var.X1.getListView().getChildAt(i2);
                    if (childAt instanceof gx2) {
                        gx2 gx2Var = (gx2) childAt;
                        if (gx2Var.getResult() == obj) {
                            imageReceiver = gx2Var.getPhotoImage();
                            if (imageReceiver == null) {
                                int[] iArr = new int[2];
                                childAt.getLocationInWindow(iArr);
                                ng8 ng8Var = new ng8();
                                ng8Var.b = iArr[0];
                                ng8Var.c = iArr[1];
                                ng8Var.d = cv1Var.X1.getListView();
                                ng8Var.a = imageReceiver;
                                ng8Var.e = imageReceiver.p();
                                ng8Var.h = imageReceiver.z();
                                return ng8Var;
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
