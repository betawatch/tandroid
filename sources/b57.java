// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class b57 extends lh8 {
    public final /* synthetic */ f57 a;

    public b57(f57 f57Var) {
        this.a = f57Var;
    }

    @Override // lh8, rh8
    public final void L(int i, vjc vjcVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            f57 f57Var = this.a;
            if (i < f57Var.R.size()) {
                f57Var.y.z((TLRPC.BotInlineResult) f57Var.R.get(i), z, i2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0065 A[LOOP:0: B:6:0x001d->B:13:0x0065, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003c A[SYNTHETIC] */
    @Override // lh8, rh8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final sh8 M(z77 z77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        if (i >= 0) {
            f57 f57Var = this.a;
            if (i < f57Var.R.size()) {
                int childCount = f57Var.getListView().getChildCount();
                Object obj = f57Var.R.get(i);
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = f57Var.getListView().getChildAt(i2);
                    if (childAt instanceof zx2) {
                        zx2 zx2Var = (zx2) childAt;
                        if (zx2Var.getResult() == obj) {
                            imageReceiver = zx2Var.getPhotoImage();
                            if (imageReceiver == null) {
                                int[] iArr = new int[2];
                                childAt.getLocationInWindow(iArr);
                                sh8 sh8Var = new sh8();
                                sh8Var.b = iArr[0];
                                sh8Var.c = iArr[1];
                                sh8Var.d = f57Var.getListView();
                                sh8Var.a = imageReceiver;
                                sh8Var.e = imageReceiver.p();
                                sh8Var.h = imageReceiver.z();
                                return sh8Var;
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
