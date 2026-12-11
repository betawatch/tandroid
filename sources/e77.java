// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class e77 extends nk8 {
    public final /* synthetic */ i77 a;

    public e77(i77 i77Var) {
        this.a = i77Var;
    }

    @Override // nk8, uk8
    public final void L(int i, wmc wmcVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            i77 i77Var = this.a;
            if (i < i77Var.R.size()) {
                i77Var.y.E((TLRPC.BotInlineResult) i77Var.R.get(i), z, i2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0065 A[LOOP:0: B:6:0x001d->B:13:0x0065, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003c A[SYNTHETIC] */
    @Override // nk8, uk8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final vk8 M(ca7 ca7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        if (i >= 0) {
            i77 i77Var = this.a;
            if (i < i77Var.R.size()) {
                int childCount = i77Var.getListView().getChildCount();
                Object obj = i77Var.R.get(i);
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = i77Var.getListView().getChildAt(i2);
                    if (childAt instanceof zy2) {
                        zy2 zy2Var = (zy2) childAt;
                        if (zy2Var.getResult() == obj) {
                            imageReceiver = zy2Var.getPhotoImage();
                            if (imageReceiver == null) {
                                int[] iArr = new int[2];
                                childAt.getLocationInWindow(iArr);
                                vk8 vk8Var = new vk8();
                                vk8Var.b = iArr[0];
                                vk8Var.c = iArr[1];
                                vk8Var.d = i77Var.getListView();
                                vk8Var.a = imageReceiver;
                                vk8Var.e = imageReceiver.p();
                                vk8Var.h = imageReceiver.z();
                                return vk8Var;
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
