// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class m67 extends qj8 {
    public final /* synthetic */ q67 a;

    public m67(q67 q67Var) {
        this.a = q67Var;
    }

    @Override // qj8, wj8
    public final void L(int i, lmc lmcVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            q67 q67Var = this.a;
            if (i < q67Var.R.size()) {
                q67Var.y.G((TLRPC.BotInlineResult) q67Var.R.get(i), z, i2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0065 A[LOOP:0: B:6:0x001d->B:13:0x0065, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003c A[SYNTHETIC] */
    @Override // qj8, wj8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final xj8 M(k97 k97Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        if (i >= 0) {
            q67 q67Var = this.a;
            if (i < q67Var.R.size()) {
                int childCount = q67Var.getListView().getChildCount();
                Object obj = q67Var.R.get(i);
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = q67Var.getListView().getChildAt(i2);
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
                                xj8Var.d = q67Var.getListView();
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
