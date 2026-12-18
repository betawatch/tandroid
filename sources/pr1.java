// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class pr1 extends js8 {
    public final /* synthetic */ zw1 a;

    public pr1(zw1 zw1Var) {
        this.a = zw1Var;
    }

    @Override // js8, ps8
    public final void L(int i, byc bycVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            zw1 zw1Var = this.a;
            if (i < zw1Var.ob.size()) {
                zw1Var.Db((TLRPC.BotInlineResult) zw1Var.ob.get(i), z, i2, 0L);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0075 A[LOOP:0: B:10:0x0029->B:17:0x0075, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004a A[SYNTHETIC] */
    @Override // js8, ps8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final qs8 M(ug7 ug7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        gt1 gt1Var;
        ImageReceiver imageReceiver;
        if (i >= 0) {
            zw1 zw1Var = this.a;
            if (i < zw1Var.ob.size() && (gt1Var = zw1Var.a2) != null && gt1Var.getListView() != null) {
                int childCount = zw1Var.a2.getListView().getChildCount();
                Object obj = zw1Var.ob.get(i);
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = zw1Var.a2.getListView().getChildAt(i2);
                    if (childAt instanceof r03) {
                        r03 r03Var = (r03) childAt;
                        if (r03Var.getResult() == obj) {
                            imageReceiver = r03Var.getPhotoImage();
                            if (imageReceiver == null) {
                                int[] iArr = new int[2];
                                childAt.getLocationInWindow(iArr);
                                qs8 qs8Var = new qs8();
                                qs8Var.b = iArr[0];
                                qs8Var.c = iArr[1];
                                qs8Var.d = zw1Var.a2.getListView();
                                qs8Var.a = imageReceiver;
                                qs8Var.e = imageReceiver.o();
                                qs8Var.h = imageReceiver.y();
                                return qs8Var;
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
