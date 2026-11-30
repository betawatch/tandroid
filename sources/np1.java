// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class np1 extends ye8 {
    public final /* synthetic */ cv1 a;

    public np1(cv1 cv1Var) {
        this.a = cv1Var;
    }

    @Override // ye8, ef8
    public final void L(int i, fhc fhcVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            cv1 cv1Var = this.a;
            if (i < cv1Var.gb.size()) {
                cv1Var.yb((TLRPC.BotInlineResult) cv1Var.gb.get(i), z, i2, 0L);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0075 A[LOOP:0: B:10:0x0029->B:17:0x0075, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004a A[SYNTHETIC] */
    @Override // ye8, ef8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ff8 M(y57 y57Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        hr1 hr1Var;
        ImageReceiver imageReceiver;
        if (i >= 0) {
            cv1 cv1Var = this.a;
            if (i < cv1Var.gb.size() && (hr1Var = cv1Var.X1) != null && hr1Var.getListView() != null) {
                int childCount = cv1Var.X1.getListView().getChildCount();
                Object obj = cv1Var.gb.get(i);
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = cv1Var.X1.getListView().getChildAt(i2);
                    if (childAt instanceof ex2) {
                        ex2 ex2Var = (ex2) childAt;
                        if (ex2Var.getResult() == obj) {
                            imageReceiver = ex2Var.getPhotoImage();
                            if (imageReceiver == null) {
                                int[] iArr = new int[2];
                                childAt.getLocationInWindow(iArr);
                                ff8 ff8Var = new ff8();
                                ff8Var.b = iArr[0];
                                ff8Var.c = iArr[1];
                                ff8Var.d = cv1Var.X1.getListView();
                                ff8Var.a = imageReceiver;
                                ff8Var.e = imageReceiver.p();
                                ff8Var.h = imageReceiver.z();
                                return ff8Var;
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
