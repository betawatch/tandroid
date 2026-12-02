// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class ki4 extends lh8 {
    public final /* synthetic */ zi4 a;

    public ki4(zi4 zi4Var) {
        this.a = zi4Var;
    }

    @Override // lh8, rh8
    public final CharSequence B(int i) {
        return ue6.s(((z77) this.a.f.get(i)).k.date, false);
    }

    @Override // lh8, rh8
    public final sh8 M(z77 z77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver photoImage;
        View pinnedHeader;
        if (z77Var != null) {
            eu euVar = this.a.b;
            int childCount = euVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = euVar.getChildAt(i2);
                int[] iArr = new int[2];
                if (childAt instanceof koa) {
                    koa koaVar = (koa) childAt;
                    photoImage = null;
                    int i3 = 0;
                    while (i3 < 6) {
                        z77 z77Var2 = i3 >= koaVar.e ? null : koaVar.b[i3];
                        if (z77Var2 == null) {
                            break;
                        }
                        if (z77Var2.e1() == z77Var.e1()) {
                            ne0 ne0Var = i3 >= koaVar.e ? null : koaVar.a[i3].a;
                            ImageReceiver imageReceiver = ne0Var.getImageReceiver();
                            ne0Var.getLocationInWindow(iArr);
                            photoImage = imageReceiver;
                        }
                        i3++;
                    }
                } else if (childAt instanceof yja) {
                    yja yjaVar = (yja) childAt;
                    if (yjaVar.getMessage().e1() == z77Var.e1()) {
                        ne0 imageView = yjaVar.getImageView();
                        ImageReceiver imageReceiver2 = imageView.getImageReceiver();
                        imageView.getLocationInWindow(iArr);
                        photoImage = imageReceiver2;
                    }
                    photoImage = null;
                } else {
                    if (childAt instanceof zx2) {
                        zx2 zx2Var = (zx2) childAt;
                        z77 z77Var3 = (z77) zx2Var.getParentObject();
                        if (z77Var3 != null && z77Var3.e1() == z77Var.e1()) {
                            photoImage = zx2Var.getPhotoImage();
                            zx2Var.getLocationInWindow(iArr);
                        }
                    }
                    photoImage = null;
                }
                if (photoImage != null) {
                    sh8 sh8Var = new sh8();
                    sh8Var.b = iArr[0];
                    sh8Var.c = iArr[1];
                    sh8Var.d = euVar;
                    euVar.getLocationInWindow(iArr);
                    sh8Var.n = -iArr[1];
                    sh8Var.a = photoImage;
                    sh8Var.o = false;
                    sh8Var.h = photoImage.z();
                    sh8Var.e = sh8Var.a.p();
                    sh8Var.d.getLocationInWindow(iArr);
                    sh8Var.j = 0;
                    if (PhotoViewer.P0(z77Var) && (pinnedHeader = euVar.getPinnedHeader()) != null) {
                        int M = (childAt instanceof yja ? gl.M(8.0f) : 0) - sh8Var.c;
                        if (M > childAt.getHeight()) {
                            euVar.scrollBy(0, -(pinnedHeader.getHeight() + M));
                            return sh8Var;
                        }
                        int height = sh8Var.c - euVar.getHeight();
                        if (childAt instanceof yja) {
                            height -= gl.M(8.0f);
                        }
                        if (height >= 0) {
                            euVar.scrollBy(0, childAt.getHeight() + height);
                        }
                    }
                    return sh8Var;
                }
            }
        }
        return null;
    }

    @Override // lh8, rh8
    public final boolean a0() {
        zi4 zi4Var = this.a;
        if (zi4Var.O) {
            return true;
        }
        zi4Var.h(zi4Var.F, zi4Var.G, zi4Var.I, zi4Var.H, zi4Var.E, zi4Var.K, zi4Var.x, false);
        return true;
    }

    @Override // lh8, rh8
    public final CharSequence d0(int i) {
        return zi4.c((z77) this.a.f.get(i), true, 0, null);
    }

    @Override // lh8, rh8
    public final int x() {
        return this.a.P;
    }
}
