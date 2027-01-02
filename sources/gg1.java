// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class gg1 extends kf8 {
    public final /* synthetic */ pg1 a;

    public gg1(pg1 pg1Var) {
        this.a = pg1Var;
    }

    @Override // kf8, qf8
    public final rf8 M(n57 n57Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        pl1 pl1Var;
        n57 messageObject;
        nb2 nb2Var;
        n57 messageObject2;
        pg1 pg1Var = this.a;
        int childCount = pg1Var.w.getChildCount();
        int i2 = 0;
        while (true) {
            ImageReceiver imageReceiver = null;
            if (i2 >= childCount) {
                return null;
            }
            View childAt = pg1Var.w.getChildAt(i2);
            if (childAt instanceof nb2) {
                if (n57Var != null && (messageObject2 = (nb2Var = (nb2) childAt).getMessageObject()) != null && messageObject2.j1() == n57Var.j1()) {
                    imageReceiver = nb2Var.getPhotoImage();
                }
            } else if ((childAt instanceof pl1) && (messageObject = (pl1Var = (pl1) childAt).getMessageObject()) != null) {
                if (n57Var != null) {
                    if (messageObject.j1() == n57Var.j1()) {
                        imageReceiver = pl1Var.getPhotoImage();
                    }
                } else if (fileLocation != null && messageObject.p0 != null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= messageObject.p0.size()) {
                            break;
                        }
                        TLRPC.FileLocation fileLocation2 = ((qnc) messageObject.p0.get(i3)).location;
                        if (fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.local_id == fileLocation.local_id) {
                            imageReceiver = pl1Var.getPhotoImage();
                            break;
                        }
                        i3++;
                    }
                }
            }
            if (imageReceiver != null) {
                int[] iArr = new int[2];
                childAt.getLocationInWindow(iArr);
                rf8 rf8Var = new rf8();
                rf8Var.b = iArr[0];
                rf8Var.c = iArr[1];
                rf8Var.d = pg1Var.w;
                rf8Var.a = imageReceiver;
                rf8Var.e = imageReceiver.o();
                rf8Var.h = imageReceiver.y();
                rf8Var.l = true;
                return rf8Var;
            }
            i2++;
        }
    }
}
