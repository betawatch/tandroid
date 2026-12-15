// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ik4 extends ol8 {
    public final /* synthetic */ wk4 a;

    public ik4(wk4 wk4Var) {
        this.a = wk4Var;
    }

    @Override // ol8, ul8
    public final CharSequence B(int i) {
        return fi6.s(((xa7) this.a.f.get(i)).k.date, false);
    }

    @Override // ol8, ul8
    public final vl8 M(xa7 xa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver photoImage;
        View pinnedHeader;
        if (xa7Var != null) {
            cv cvVar = this.a.b;
            int childCount = cvVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = cvVar.getChildAt(i2);
                int[] iArr = new int[2];
                if (childAt instanceof rsa) {
                    rsa rsaVar = (rsa) childAt;
                    photoImage = null;
                    int i3 = 0;
                    while (i3 < 6) {
                        xa7 xa7Var2 = i3 >= rsaVar.e ? null : rsaVar.b[i3];
                        if (xa7Var2 == null) {
                            break;
                        }
                        if (xa7Var2.f1() == xa7Var.f1()) {
                            mf0 mf0Var = i3 >= rsaVar.e ? null : rsaVar.a[i3].a;
                            ImageReceiver imageReceiver = mf0Var.getImageReceiver();
                            mf0Var.getLocationInWindow(iArr);
                            photoImage = imageReceiver;
                        }
                        i3++;
                    }
                } else if (childAt instanceof foa) {
                    foa foaVar = (foa) childAt;
                    if (foaVar.getMessage().f1() == xa7Var.f1()) {
                        mf0 imageView = foaVar.getImageView();
                        ImageReceiver imageReceiver2 = imageView.getImageReceiver();
                        imageView.getLocationInWindow(iArr);
                        photoImage = imageReceiver2;
                    }
                    photoImage = null;
                } else {
                    if (childAt instanceof mz2) {
                        mz2 mz2Var = (mz2) childAt;
                        xa7 xa7Var3 = (xa7) mz2Var.getParentObject();
                        if (xa7Var3 != null && xa7Var3.f1() == xa7Var.f1()) {
                            photoImage = mz2Var.getPhotoImage();
                            mz2Var.getLocationInWindow(iArr);
                        }
                    }
                    photoImage = null;
                }
                if (photoImage != null) {
                    vl8 vl8Var = new vl8();
                    vl8Var.b = iArr[0];
                    vl8Var.c = iArr[1];
                    vl8Var.d = cvVar;
                    cvVar.getLocationInWindow(iArr);
                    vl8Var.n = -iArr[1];
                    vl8Var.a = photoImage;
                    vl8Var.o = false;
                    vl8Var.h = photoImage.z();
                    vl8Var.e = vl8Var.a.p();
                    vl8Var.d.getLocationInWindow(iArr);
                    vl8Var.j = 0;
                    if (PhotoViewer.P0(xa7Var) && (pinnedHeader = cvVar.getPinnedHeader()) != null) {
                        int M = (childAt instanceof foa ? bm.M(8.0f) : 0) - vl8Var.c;
                        if (M > childAt.getHeight()) {
                            cvVar.scrollBy(0, -(pinnedHeader.getHeight() + M));
                            return vl8Var;
                        }
                        int height = vl8Var.c - cvVar.getHeight();
                        if (childAt instanceof foa) {
                            height -= bm.M(8.0f);
                        }
                        if (height >= 0) {
                            cvVar.scrollBy(0, childAt.getHeight() + height);
                        }
                    }
                    return vl8Var;
                }
            }
        }
        return null;
    }

    @Override // ol8, ul8
    public final boolean a0() {
        wk4 wk4Var = this.a;
        if (wk4Var.O) {
            return true;
        }
        wk4Var.h(wk4Var.F, wk4Var.G, wk4Var.I, wk4Var.H, wk4Var.E, wk4Var.K, wk4Var.x, false);
        return true;
    }

    @Override // ol8, ul8
    public final CharSequence d0(int i) {
        return wk4.c((xa7) this.a.f.get(i), true, 0, null);
    }

    @Override // ol8, ul8
    public final int x() {
        return this.a.P;
    }
}
