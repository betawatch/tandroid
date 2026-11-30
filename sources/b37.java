// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class b37 extends ye8 {
    public final /* synthetic */ f37 a;

    public b37(f37 f37Var) {
        this.a = f37Var;
    }

    @Override // ye8, ef8
    public final void L(int i, fhc fhcVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            f37 f37Var = this.a;
            if (i < f37Var.R.size()) {
                f37Var.y.s((TLRPC.BotInlineResult) f37Var.R.get(i), z, i2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0065 A[LOOP:0: B:6:0x001d->B:13:0x0065, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003c A[SYNTHETIC] */
    @Override // ye8, ef8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ff8 M(y57 y57Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        if (i >= 0) {
            f37 f37Var = this.a;
            if (i < f37Var.R.size()) {
                int childCount = f37Var.getListView().getChildCount();
                Object obj = f37Var.R.get(i);
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = f37Var.getListView().getChildAt(i2);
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
                                ff8Var.d = f37Var.getListView();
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
