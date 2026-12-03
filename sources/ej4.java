// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ej4 extends ai8 {
    public final /* synthetic */ tj4 a;

    public ej4(tj4 tj4Var) {
        this.a = tj4Var;
    }

    @Override // ai8, gi8
    public final CharSequence B(int i) {
        return of6.s(((s87) this.a.f.get(i)).k.date, false);
    }

    @Override // ai8, gi8
    public final hi8 M(s87 s87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver photoImage;
        View pinnedHeader;
        if (s87Var != null) {
            ru ruVar = this.a.b;
            int childCount = ruVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = ruVar.getChildAt(i2);
                int[] iArr = new int[2];
                if (childAt instanceof yoa) {
                    yoa yoaVar = (yoa) childAt;
                    photoImage = null;
                    int i3 = 0;
                    while (i3 < 6) {
                        s87 s87Var2 = i3 >= yoaVar.e ? null : yoaVar.b[i3];
                        if (s87Var2 == null) {
                            break;
                        }
                        if (s87Var2.e1() == s87Var.e1()) {
                            af0 af0Var = i3 >= yoaVar.e ? null : yoaVar.a[i3].a;
                            ImageReceiver imageReceiver = af0Var.getImageReceiver();
                            af0Var.getLocationInWindow(iArr);
                            photoImage = imageReceiver;
                        }
                        i3++;
                    }
                } else if (childAt instanceof nka) {
                    nka nkaVar = (nka) childAt;
                    if (nkaVar.getMessage().e1() == s87Var.e1()) {
                        af0 imageView = nkaVar.getImageView();
                        ImageReceiver imageReceiver2 = imageView.getImageReceiver();
                        imageView.getLocationInWindow(iArr);
                        photoImage = imageReceiver2;
                    }
                    photoImage = null;
                } else {
                    if (childAt instanceof sy2) {
                        sy2 sy2Var = (sy2) childAt;
                        s87 s87Var3 = (s87) sy2Var.getParentObject();
                        if (s87Var3 != null && s87Var3.e1() == s87Var.e1()) {
                            photoImage = sy2Var.getPhotoImage();
                            sy2Var.getLocationInWindow(iArr);
                        }
                    }
                    photoImage = null;
                }
                if (photoImage != null) {
                    hi8 hi8Var = new hi8();
                    hi8Var.b = iArr[0];
                    hi8Var.c = iArr[1];
                    hi8Var.d = ruVar;
                    ruVar.getLocationInWindow(iArr);
                    hi8Var.n = -iArr[1];
                    hi8Var.a = photoImage;
                    hi8Var.o = false;
                    hi8Var.h = photoImage.z();
                    hi8Var.e = hi8Var.a.p();
                    hi8Var.d.getLocationInWindow(iArr);
                    hi8Var.j = 0;
                    if (PhotoViewer.P0(s87Var) && (pinnedHeader = ruVar.getPinnedHeader()) != null) {
                        int M = (childAt instanceof nka ? ol.M(8.0f) : 0) - hi8Var.c;
                        if (M > childAt.getHeight()) {
                            ruVar.scrollBy(0, -(pinnedHeader.getHeight() + M));
                            return hi8Var;
                        }
                        int height = hi8Var.c - ruVar.getHeight();
                        if (childAt instanceof nka) {
                            height -= ol.M(8.0f);
                        }
                        if (height >= 0) {
                            ruVar.scrollBy(0, childAt.getHeight() + height);
                        }
                    }
                    return hi8Var;
                }
            }
        }
        return null;
    }

    @Override // ai8, gi8
    public final boolean a0() {
        tj4 tj4Var = this.a;
        if (tj4Var.O) {
            return true;
        }
        tj4Var.h(tj4Var.F, tj4Var.G, tj4Var.I, tj4Var.H, tj4Var.E, tj4Var.K, tj4Var.x, false);
        return true;
    }

    @Override // ai8, gi8
    public final CharSequence d0(int i) {
        return tj4.c((s87) this.a.f.get(i), true, 0, null);
    }

    @Override // ai8, gi8
    public final int x() {
        return this.a.P;
    }
}
