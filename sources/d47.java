// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class d47 extends gg8 {
    public final /* synthetic */ h47 a;

    public d47(h47 h47Var) {
        this.a = h47Var;
    }

    @Override // gg8, mg8
    public final void L(int i, nic nicVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            h47 h47Var = this.a;
            if (i < h47Var.R.size()) {
                h47Var.y.v((TLRPC.BotInlineResult) h47Var.R.get(i), z, i2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0065 A[LOOP:0: B:6:0x001d->B:13:0x0065, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003c A[SYNTHETIC] */
    @Override // gg8, mg8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ng8 M(a77 a77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        if (i >= 0) {
            h47 h47Var = this.a;
            if (i < h47Var.R.size()) {
                int childCount = h47Var.getListView().getChildCount();
                Object obj = h47Var.R.get(i);
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = h47Var.getListView().getChildAt(i2);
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
                                ng8Var.d = h47Var.getListView();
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
