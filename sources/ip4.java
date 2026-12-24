// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ip4 extends wt8 {
    public final /* synthetic */ xp4 a;

    public ip4(xp4 xp4Var) {
        this.a = xp4Var;
    }

    @Override // wt8, cu8
    public final CharSequence B(int i) {
        return xo6.s(((fi7) this.a.f.get(i)).k.date, false);
    }

    @Override // wt8, cu8
    public final du8 M(fi7 fi7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver photoImage;
        View pinnedHeader;
        if (fi7Var != null) {
            ew ewVar = this.a.b;
            int childCount = ewVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = ewVar.getChildAt(i2);
                int[] iArr = new int[2];
                if (childAt instanceof e2b) {
                    e2b e2bVar = (e2b) childAt;
                    photoImage = null;
                    int i3 = 0;
                    while (i3 < 6) {
                        fi7 fi7Var2 = i3 >= e2bVar.e ? null : e2bVar.b[i3];
                        if (fi7Var2 == null) {
                            break;
                        }
                        if (fi7Var2.i1() == fi7Var.i1()) {
                            yg0 yg0Var = i3 >= e2bVar.e ? null : e2bVar.a[i3].a;
                            ImageReceiver imageReceiver = yg0Var.getImageReceiver();
                            yg0Var.getLocationInWindow(iArr);
                            photoImage = imageReceiver;
                        }
                        i3++;
                    }
                } else if (childAt instanceof aya) {
                    aya ayaVar = (aya) childAt;
                    if (ayaVar.getMessage().i1() == fi7Var.i1()) {
                        yg0 imageView = ayaVar.getImageView();
                        ImageReceiver imageReceiver2 = imageView.getImageReceiver();
                        imageView.getLocationInWindow(iArr);
                        photoImage = imageReceiver2;
                    }
                    photoImage = null;
                } else {
                    if (childAt instanceof t13) {
                        t13 t13Var = (t13) childAt;
                        fi7 fi7Var3 = (fi7) t13Var.getParentObject();
                        if (fi7Var3 != null && fi7Var3.i1() == fi7Var.i1()) {
                            photoImage = t13Var.getPhotoImage();
                            t13Var.getLocationInWindow(iArr);
                        }
                    }
                    photoImage = null;
                }
                if (photoImage != null) {
                    du8 du8Var = new du8();
                    du8Var.b = iArr[0];
                    du8Var.c = iArr[1];
                    du8Var.d = ewVar;
                    ewVar.getLocationInWindow(iArr);
                    du8Var.n = -iArr[1];
                    du8Var.a = photoImage;
                    du8Var.o = false;
                    du8Var.h = photoImage.y();
                    du8Var.e = du8Var.a.o();
                    du8Var.d.getLocationInWindow(iArr);
                    du8Var.j = 0;
                    if (PhotoViewer.Q0(fi7Var) && (pinnedHeader = ewVar.getPinnedHeader()) != null) {
                        int M = (childAt instanceof aya ? cn.M(8.0f) : 0) - du8Var.c;
                        if (M > childAt.getHeight()) {
                            ewVar.scrollBy(0, -(pinnedHeader.getHeight() + M));
                            return du8Var;
                        }
                        int height = du8Var.c - ewVar.getHeight();
                        if (childAt instanceof aya) {
                            height -= cn.M(8.0f);
                        }
                        if (height >= 0) {
                            ewVar.scrollBy(0, childAt.getHeight() + height);
                        }
                    }
                    return du8Var;
                }
            }
        }
        return null;
    }

    @Override // wt8, cu8
    public final boolean a0() {
        xp4 xp4Var = this.a;
        if (xp4Var.R) {
            return true;
        }
        xp4Var.h(xp4Var.I, xp4Var.J, xp4Var.L, xp4Var.K, xp4Var.H, xp4Var.N, xp4Var.x, false);
        return true;
    }

    @Override // wt8, cu8
    public final CharSequence d0(int i) {
        return xp4.c((fi7) this.a.f.get(i), true, 0, null);
    }

    @Override // wt8, cu8
    public final int x() {
        return this.a.S;
    }
}
