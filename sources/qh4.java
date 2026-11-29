// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class qh4 extends if8 {
    public final /* synthetic */ fi4 a;

    public qh4(fi4 fi4Var) {
        this.a = fi4Var;
    }

    @Override // if8, of8
    public final CharSequence B(int i) {
        return nd6.s(((s67) this.a.f.get(i)).k.date, false);
    }

    @Override // if8, of8
    public final pf8 M(s67 s67Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver photoImage;
        View pinnedHeader;
        if (s67Var != null) {
            fv fvVar = this.a.b;
            int childCount = fvVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = fvVar.getChildAt(i2);
                int[] iArr = new int[2];
                if (childAt instanceof ema) {
                    ema emaVar = (ema) childAt;
                    photoImage = null;
                    int i3 = 0;
                    while (i3 < 6) {
                        s67 s67Var2 = i3 >= emaVar.e ? null : emaVar.b[i3];
                        if (s67Var2 == null) {
                            break;
                        }
                        if (s67Var2.e1() == s67Var.e1()) {
                            df0 df0Var = i3 >= emaVar.e ? null : emaVar.a[i3].a;
                            ImageReceiver imageReceiver = df0Var.getImageReceiver();
                            df0Var.getLocationInWindow(iArr);
                            photoImage = imageReceiver;
                        }
                        i3++;
                    }
                } else if (childAt instanceof tha) {
                    tha thaVar = (tha) childAt;
                    if (thaVar.getMessage().e1() == s67Var.e1()) {
                        df0 imageView = thaVar.getImageView();
                        ImageReceiver imageReceiver2 = imageView.getImageReceiver();
                        imageView.getLocationInWindow(iArr);
                        photoImage = imageReceiver2;
                    }
                    photoImage = null;
                } else {
                    if (childAt instanceof by2) {
                        by2 by2Var = (by2) childAt;
                        s67 s67Var3 = (s67) by2Var.getParentObject();
                        if (s67Var3 != null && s67Var3.e1() == s67Var.e1()) {
                            photoImage = by2Var.getPhotoImage();
                            by2Var.getLocationInWindow(iArr);
                        }
                    }
                    photoImage = null;
                }
                if (photoImage != null) {
                    pf8 pf8Var = new pf8();
                    pf8Var.b = iArr[0];
                    pf8Var.c = iArr[1];
                    pf8Var.d = fvVar;
                    fvVar.getLocationInWindow(iArr);
                    pf8Var.n = -iArr[1];
                    pf8Var.a = photoImage;
                    pf8Var.o = false;
                    pf8Var.h = photoImage.z();
                    pf8Var.e = pf8Var.a.p();
                    pf8Var.d.getLocationInWindow(iArr);
                    pf8Var.j = 0;
                    if (PhotoViewer.P0(s67Var) && (pinnedHeader = fvVar.getPinnedHeader()) != null) {
                        int L = (childAt instanceof tha ? hm.L(8.0f) : 0) - pf8Var.c;
                        if (L > childAt.getHeight()) {
                            fvVar.scrollBy(0, -(pinnedHeader.getHeight() + L));
                            return pf8Var;
                        }
                        int height = pf8Var.c - fvVar.getHeight();
                        if (childAt instanceof tha) {
                            height -= hm.L(8.0f);
                        }
                        if (height >= 0) {
                            fvVar.scrollBy(0, childAt.getHeight() + height);
                        }
                    }
                    return pf8Var;
                }
            }
        }
        return null;
    }

    @Override // if8, of8
    public final boolean a0() {
        fi4 fi4Var = this.a;
        if (fi4Var.O) {
            return true;
        }
        fi4Var.h(fi4Var.F, fi4Var.G, fi4Var.I, fi4Var.H, fi4Var.E, fi4Var.K, fi4Var.x, false);
        return true;
    }

    @Override // if8, of8
    public final CharSequence d0(int i) {
        return fi4.c((s67) this.a.f.get(i), true, 0, null);
    }

    @Override // if8, of8
    public final int x() {
        return this.a.P;
    }
}
