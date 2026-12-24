// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class h97 extends kn8 {
    public final /* synthetic */ l97 a;

    public h97(l97 l97Var) {
        this.a = l97Var;
    }

    @Override // kn8, qn8
    public final void L(int i, fsc fscVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            l97 l97Var = this.a;
            if (i < l97Var.R.size()) {
                l97Var.y.k((TLRPC.BotInlineResult) l97Var.R.get(i), z, i2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0065 A[LOOP:0: B:6:0x001d->B:13:0x0065, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003c A[SYNTHETIC] */
    @Override // kn8, qn8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final rn8 M(fc7 fc7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        if (i >= 0) {
            l97 l97Var = this.a;
            if (i < l97Var.R.size()) {
                int childCount = l97Var.getListView().getChildCount();
                Object obj = l97Var.R.get(i);
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = l97Var.getListView().getChildAt(i2);
                    if (childAt instanceof jz2) {
                        jz2 jz2Var = (jz2) childAt;
                        if (jz2Var.getResult() == obj) {
                            imageReceiver = jz2Var.getPhotoImage();
                            if (imageReceiver == null) {
                                int[] iArr = new int[2];
                                childAt.getLocationInWindow(iArr);
                                rn8 rn8Var = new rn8();
                                rn8Var.b = iArr[0];
                                rn8Var.c = iArr[1];
                                rn8Var.d = l97Var.getListView();
                                rn8Var.a = imageReceiver;
                                rn8Var.e = imageReceiver.o();
                                rn8Var.h = imageReceiver.y();
                                return rn8Var;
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
