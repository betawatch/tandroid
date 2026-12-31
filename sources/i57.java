// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class i57 extends ei8 {
    public final /* synthetic */ l57 a;

    public i57(l57 l57Var) {
        this.a = l57Var;
    }

    @Override // ei8, ki8
    public final void L(int i, bmf bmfVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            l57 l57Var = this.a;
            if (i < l57Var.U.size()) {
                l57Var.y.S((pmb) l57Var.U.get(i), z, i2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0065 A[LOOP:0: B:6:0x001d->B:13:0x0065, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003c A[SYNTHETIC] */
    @Override // ei8, ki8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final li8 M(z77 z77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        if (i >= 0) {
            l57 l57Var = this.a;
            if (i < l57Var.U.size()) {
                int childCount = l57Var.getListView().getChildCount();
                Object obj = l57Var.U.get(i);
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = l57Var.getListView().getChildAt(i2);
                    if (childAt instanceof dx2) {
                        dx2 dx2Var = (dx2) childAt;
                        if (dx2Var.getResult() == obj) {
                            imageReceiver = dx2Var.getPhotoImage();
                            if (imageReceiver == null) {
                                int[] iArr = new int[2];
                                childAt.getLocationInWindow(iArr);
                                li8 li8Var = new li8();
                                li8Var.b = iArr[0];
                                li8Var.c = iArr[1];
                                li8Var.d = l57Var.getListView();
                                li8Var.a = imageReceiver;
                                li8Var.e = imageReceiver.o();
                                li8Var.h = imageReceiver.y();
                                return li8Var;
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
