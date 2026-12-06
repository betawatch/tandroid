// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class sq1 extends qj8 {
    public final /* synthetic */ gw1 a;

    public sq1(gw1 gw1Var) {
        this.a = gw1Var;
    }

    @Override // qj8, wj8
    public final void L(int i, lmc lmcVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            gw1 gw1Var = this.a;
            if (i < gw1Var.hb.size()) {
                gw1Var.zb((TLRPC.BotInlineResult) gw1Var.hb.get(i), z, i2, 0L);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0075 A[LOOP:0: B:10:0x0029->B:17:0x0075, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004a A[SYNTHETIC] */
    @Override // qj8, wj8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final xj8 M(k97 k97Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ls1 ls1Var;
        ImageReceiver imageReceiver;
        if (i >= 0) {
            gw1 gw1Var = this.a;
            if (i < gw1Var.hb.size() && (ls1Var = gw1Var.X1) != null && ls1Var.getListView() != null) {
                int childCount = gw1Var.X1.getListView().getChildCount();
                Object obj = gw1Var.hb.get(i);
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = gw1Var.X1.getListView().getChildAt(i2);
                    if (childAt instanceof xy2) {
                        xy2 xy2Var = (xy2) childAt;
                        if (xy2Var.getResult() == obj) {
                            imageReceiver = xy2Var.getPhotoImage();
                            if (imageReceiver == null) {
                                int[] iArr = new int[2];
                                childAt.getLocationInWindow(iArr);
                                xj8 xj8Var = new xj8();
                                xj8Var.b = iArr[0];
                                xj8Var.c = iArr[1];
                                xj8Var.d = gw1Var.X1.getListView();
                                xj8Var.a = imageReceiver;
                                xj8Var.e = imageReceiver.p();
                                xj8Var.h = imageReceiver.z();
                                return xj8Var;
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
