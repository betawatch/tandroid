// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ii1 extends ss8 {
    public final /* synthetic */ ti1 a;

    public ii1(ti1 ti1Var) {
        this.a = ti1Var;
    }

    @Override // ss8, ys8
    public final zs8 M(hh7 hh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        yn1 yn1Var;
        hh7 messageObject;
        vf2 vf2Var;
        hh7 messageObject2;
        ti1 ti1Var = this.a;
        int childCount = ti1Var.w.getChildCount();
        int i2 = 0;
        while (true) {
            ImageReceiver imageReceiver = null;
            if (i2 >= childCount) {
                return null;
            }
            View childAt = ti1Var.w.getChildAt(i2);
            if (childAt instanceof vf2) {
                if (hh7Var != null && (messageObject2 = (vf2Var = (vf2) childAt).getMessageObject()) != null && messageObject2.i1() == hh7Var.i1()) {
                    imageReceiver = vf2Var.getPhotoImage();
                }
            } else if ((childAt instanceof yn1) && (messageObject = (yn1Var = (yn1) childAt).getMessageObject()) != null) {
                if (hh7Var != null) {
                    if (messageObject.i1() == hh7Var.i1()) {
                        imageReceiver = yn1Var.getPhotoImage();
                    }
                } else if (fileLocation != null && messageObject.p0 != null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= messageObject.p0.size()) {
                            break;
                        }
                        TLRPC.FileLocation fileLocation2 = ((TLRPC.PhotoSize) messageObject.p0.get(i3)).location;
                        if (fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.local_id == fileLocation.local_id) {
                            imageReceiver = yn1Var.getPhotoImage();
                            break;
                        }
                        i3++;
                    }
                }
            }
            if (imageReceiver != null) {
                int[] iArr = new int[2];
                childAt.getLocationInWindow(iArr);
                zs8 zs8Var = new zs8();
                zs8Var.b = iArr[0];
                zs8Var.c = iArr[1];
                zs8Var.d = ti1Var.w;
                zs8Var.a = imageReceiver;
                zs8Var.e = imageReceiver.o();
                zs8Var.h = imageReceiver.y();
                zs8Var.l = true;
                return zs8Var;
            }
            i2++;
        }
    }
}
