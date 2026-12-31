// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class eq1 extends ei8 {
    public final /* synthetic */ wu1 a;

    public eq1(wu1 wu1Var) {
        this.a = wu1Var;
    }

    @Override // ei8, ki8
    public final void L(int i, bmf bmfVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            wu1 wu1Var = this.a;
            if (i < wu1Var.rb.size()) {
                wu1Var.Kb((pmb) wu1Var.rb.get(i), z, i2, 0L);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0075 A[LOOP:0: B:10:0x0029->B:17:0x0075, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004a A[SYNTHETIC] */
    @Override // ei8, ki8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final li8 M(z77 z77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        qr1 qr1Var;
        ImageReceiver imageReceiver;
        if (i >= 0) {
            wu1 wu1Var = this.a;
            if (i < wu1Var.rb.size() && (qr1Var = wu1Var.b2) != null && qr1Var.getListView() != null) {
                int childCount = wu1Var.b2.getListView().getChildCount();
                Object obj = wu1Var.rb.get(i);
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = wu1Var.b2.getListView().getChildAt(i2);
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
                                li8Var.d = wu1Var.b2.getListView();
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
