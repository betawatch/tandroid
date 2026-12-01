// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class c57 extends kh8 {
    public final /* synthetic */ g57 a;

    public c57(g57 g57Var) {
        this.a = g57Var;
    }

    @Override // kh8, qh8
    public final void L(int i, sjc sjcVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            g57 g57Var = this.a;
            if (i < g57Var.R.size()) {
                g57Var.y.z((TLRPC.BotInlineResult) g57Var.R.get(i), z, i2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0065 A[LOOP:0: B:6:0x001d->B:13:0x0065, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003c A[SYNTHETIC] */
    @Override // kh8, qh8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final rh8 M(a87 a87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        if (i >= 0) {
            g57 g57Var = this.a;
            if (i < g57Var.R.size()) {
                int childCount = g57Var.getListView().getChildCount();
                Object obj = g57Var.R.get(i);
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = g57Var.getListView().getChildAt(i2);
                    if (childAt instanceof zx2) {
                        zx2 zx2Var = (zx2) childAt;
                        if (zx2Var.getResult() == obj) {
                            imageReceiver = zx2Var.getPhotoImage();
                            if (imageReceiver == null) {
                                int[] iArr = new int[2];
                                childAt.getLocationInWindow(iArr);
                                rh8 rh8Var = new rh8();
                                rh8Var.b = iArr[0];
                                rh8Var.c = iArr[1];
                                rh8Var.d = g57Var.getListView();
                                rh8Var.a = imageReceiver;
                                rh8Var.e = imageReceiver.p();
                                rh8Var.h = imageReceiver.z();
                                return rh8Var;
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
