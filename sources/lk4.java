// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class lk4 extends sl8 {
    public final /* synthetic */ zk4 a;

    public lk4(zk4 zk4Var) {
        this.a = zk4Var;
    }

    @Override // sl8, yl8
    public final CharSequence B(int i) {
        return ii6.s(((bb7) this.a.f.get(i)).k.date, false);
    }

    @Override // sl8, yl8
    public final zl8 M(bb7 bb7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver photoImage;
        View pinnedHeader;
        if (bb7Var != null) {
            cv cvVar = this.a.b;
            int childCount = cvVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = cvVar.getChildAt(i2);
                int[] iArr = new int[2];
                if (childAt instanceof vsa) {
                    vsa vsaVar = (vsa) childAt;
                    photoImage = null;
                    int i3 = 0;
                    while (i3 < 6) {
                        bb7 bb7Var2 = i3 >= vsaVar.e ? null : vsaVar.b[i3];
                        if (bb7Var2 == null) {
                            break;
                        }
                        if (bb7Var2.f1() == bb7Var.f1()) {
                            mf0 mf0Var = i3 >= vsaVar.e ? null : vsaVar.a[i3].a;
                            ImageReceiver imageReceiver = mf0Var.getImageReceiver();
                            mf0Var.getLocationInWindow(iArr);
                            photoImage = imageReceiver;
                        }
                        i3++;
                    }
                } else if (childAt instanceof joa) {
                    joa joaVar = (joa) childAt;
                    if (joaVar.getMessage().f1() == bb7Var.f1()) {
                        mf0 imageView = joaVar.getImageView();
                        ImageReceiver imageReceiver2 = imageView.getImageReceiver();
                        imageView.getLocationInWindow(iArr);
                        photoImage = imageReceiver2;
                    }
                    photoImage = null;
                } else {
                    if (childAt instanceof mz2) {
                        mz2 mz2Var = (mz2) childAt;
                        bb7 bb7Var3 = (bb7) mz2Var.getParentObject();
                        if (bb7Var3 != null && bb7Var3.f1() == bb7Var.f1()) {
                            photoImage = mz2Var.getPhotoImage();
                            mz2Var.getLocationInWindow(iArr);
                        }
                    }
                    photoImage = null;
                }
                if (photoImage != null) {
                    zl8 zl8Var = new zl8();
                    zl8Var.b = iArr[0];
                    zl8Var.c = iArr[1];
                    zl8Var.d = cvVar;
                    cvVar.getLocationInWindow(iArr);
                    zl8Var.n = -iArr[1];
                    zl8Var.a = photoImage;
                    zl8Var.o = false;
                    zl8Var.h = photoImage.z();
                    zl8Var.e = zl8Var.a.p();
                    zl8Var.d.getLocationInWindow(iArr);
                    zl8Var.j = 0;
                    if (PhotoViewer.P0(bb7Var) && (pinnedHeader = cvVar.getPinnedHeader()) != null) {
                        int M = (childAt instanceof joa ? bm.M(8.0f) : 0) - zl8Var.c;
                        if (M > childAt.getHeight()) {
                            cvVar.scrollBy(0, -(pinnedHeader.getHeight() + M));
                            return zl8Var;
                        }
                        int height = zl8Var.c - cvVar.getHeight();
                        if (childAt instanceof joa) {
                            height -= bm.M(8.0f);
                        }
                        if (height >= 0) {
                            cvVar.scrollBy(0, childAt.getHeight() + height);
                        }
                    }
                    return zl8Var;
                }
            }
        }
        return null;
    }

    @Override // sl8, yl8
    public final boolean a0() {
        zk4 zk4Var = this.a;
        if (zk4Var.O) {
            return true;
        }
        zk4Var.h(zk4Var.F, zk4Var.G, zk4Var.I, zk4Var.H, zk4Var.E, zk4Var.K, zk4Var.x, false);
        return true;
    }

    @Override // sl8, yl8
    public final CharSequence d0(int i) {
        return zk4.c((bb7) this.a.f.get(i), true, 0, null);
    }

    @Override // sl8, yl8
    public final int x() {
        return this.a.P;
    }
}
