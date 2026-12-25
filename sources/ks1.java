// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ks1 extends ws8 {
    public final /* synthetic */ wx1 a;

    public ks1(wx1 wx1Var) {
        this.a = wx1Var;
    }

    @Override // ws8, ct8
    public final void L(int i, bzc bzcVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            wx1 wx1Var = this.a;
            if (i < wx1Var.qb.size()) {
                wx1Var.Hb((TLRPC.BotInlineResult) wx1Var.qb.get(i), z, i2, 0L);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0075 A[LOOP:0: B:10:0x0029->B:17:0x0075, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004a A[SYNTHETIC] */
    @Override // ws8, ct8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final dt8 M(qh7 qh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        bu1 bu1Var;
        ImageReceiver imageReceiver;
        if (i >= 0) {
            wx1 wx1Var = this.a;
            if (i < wx1Var.qb.size() && (bu1Var = wx1Var.b2) != null && bu1Var.getListView() != null) {
                int childCount = wx1Var.b2.getListView().getChildCount();
                Object obj = wx1Var.qb.get(i);
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = wx1Var.b2.getListView().getChildAt(i2);
                    if (childAt instanceof r13) {
                        r13 r13Var = (r13) childAt;
                        if (r13Var.getResult() == obj) {
                            imageReceiver = r13Var.getPhotoImage();
                            if (imageReceiver == null) {
                                int[] iArr = new int[2];
                                childAt.getLocationInWindow(iArr);
                                dt8 dt8Var = new dt8();
                                dt8Var.b = iArr[0];
                                dt8Var.c = iArr[1];
                                dt8Var.d = wx1Var.b2.getListView();
                                dt8Var.a = imageReceiver;
                                dt8Var.e = imageReceiver.o();
                                dt8Var.h = imageReceiver.y();
                                return dt8Var;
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
