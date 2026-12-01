// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class li4 extends kh8 {
    public final /* synthetic */ aj4 a;

    public li4(aj4 aj4Var) {
        this.a = aj4Var;
    }

    @Override // kh8, qh8
    public final CharSequence B(int i) {
        return ve6.s(((a87) this.a.f.get(i)).k.date, false);
    }

    @Override // kh8, qh8
    public final rh8 M(a87 a87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver photoImage;
        View pinnedHeader;
        if (a87Var != null) {
            eu euVar = this.a.b;
            int childCount = euVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = euVar.getChildAt(i2);
                int[] iArr = new int[2];
                if (childAt instanceof joa) {
                    joa joaVar = (joa) childAt;
                    photoImage = null;
                    int i3 = 0;
                    while (i3 < 6) {
                        a87 a87Var2 = i3 >= joaVar.e ? null : joaVar.b[i3];
                        if (a87Var2 == null) {
                            break;
                        }
                        if (a87Var2.e1() == a87Var.e1()) {
                            ne0 ne0Var = i3 >= joaVar.e ? null : joaVar.a[i3].a;
                            ImageReceiver imageReceiver = ne0Var.getImageReceiver();
                            ne0Var.getLocationInWindow(iArr);
                            photoImage = imageReceiver;
                        }
                        i3++;
                    }
                } else if (childAt instanceof xja) {
                    xja xjaVar = (xja) childAt;
                    if (xjaVar.getMessage().e1() == a87Var.e1()) {
                        ne0 imageView = xjaVar.getImageView();
                        ImageReceiver imageReceiver2 = imageView.getImageReceiver();
                        imageView.getLocationInWindow(iArr);
                        photoImage = imageReceiver2;
                    }
                    photoImage = null;
                } else {
                    if (childAt instanceof zx2) {
                        zx2 zx2Var = (zx2) childAt;
                        a87 a87Var3 = (a87) zx2Var.getParentObject();
                        if (a87Var3 != null && a87Var3.e1() == a87Var.e1()) {
                            photoImage = zx2Var.getPhotoImage();
                            zx2Var.getLocationInWindow(iArr);
                        }
                    }
                    photoImage = null;
                }
                if (photoImage != null) {
                    rh8 rh8Var = new rh8();
                    rh8Var.b = iArr[0];
                    rh8Var.c = iArr[1];
                    rh8Var.d = euVar;
                    euVar.getLocationInWindow(iArr);
                    rh8Var.n = -iArr[1];
                    rh8Var.a = photoImage;
                    rh8Var.o = false;
                    rh8Var.h = photoImage.z();
                    rh8Var.e = rh8Var.a.p();
                    rh8Var.d.getLocationInWindow(iArr);
                    rh8Var.j = 0;
                    if (PhotoViewer.P0(a87Var) && (pinnedHeader = euVar.getPinnedHeader()) != null) {
                        int M = (childAt instanceof xja ? gl.M(8.0f) : 0) - rh8Var.c;
                        if (M > childAt.getHeight()) {
                            euVar.scrollBy(0, -(pinnedHeader.getHeight() + M));
                            return rh8Var;
                        }
                        int height = rh8Var.c - euVar.getHeight();
                        if (childAt instanceof xja) {
                            height -= gl.M(8.0f);
                        }
                        if (height >= 0) {
                            euVar.scrollBy(0, childAt.getHeight() + height);
                        }
                    }
                    return rh8Var;
                }
            }
        }
        return null;
    }

    @Override // kh8, qh8
    public final boolean a0() {
        aj4 aj4Var = this.a;
        if (aj4Var.O) {
            return true;
        }
        aj4Var.h(aj4Var.F, aj4Var.G, aj4Var.I, aj4Var.H, aj4Var.E, aj4Var.K, aj4Var.x, false);
        return true;
    }

    @Override // kh8, qh8
    public final CharSequence d0(int i) {
        return aj4.c((a87) this.a.f.get(i), true, 0, null);
    }

    @Override // kh8, qh8
    public final int x() {
        return this.a.P;
    }
}
