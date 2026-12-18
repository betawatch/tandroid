// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class bo4 extends js8 {
    public final /* synthetic */ po4 a;

    public bo4(po4 po4Var) {
        this.a = po4Var;
    }

    @Override // js8, ps8
    public final CharSequence B(int i) {
        return on6.s(((ug7) this.a.f.get(i)).k.date, false);
    }

    @Override // js8, ps8
    public final qs8 M(ug7 ug7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver photoImage;
        View pinnedHeader;
        if (ug7Var != null) {
            ev evVar = this.a.b;
            int childCount = evVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = evVar.getChildAt(i2);
                int[] iArr = new int[2];
                if (childAt instanceof q0b) {
                    q0b q0bVar = (q0b) childAt;
                    photoImage = null;
                    int i3 = 0;
                    while (i3 < 6) {
                        ug7 ug7Var2 = i3 >= q0bVar.e ? null : q0bVar.b[i3];
                        if (ug7Var2 == null) {
                            break;
                        }
                        if (ug7Var2.f1() == ug7Var.f1()) {
                            xf0 xf0Var = i3 >= q0bVar.e ? null : q0bVar.a[i3].a;
                            ImageReceiver imageReceiver = xf0Var.getImageReceiver();
                            xf0Var.getLocationInWindow(iArr);
                            photoImage = imageReceiver;
                        }
                        i3++;
                    }
                } else if (childAt instanceof jwa) {
                    jwa jwaVar = (jwa) childAt;
                    if (jwaVar.getMessage().f1() == ug7Var.f1()) {
                        xf0 imageView = jwaVar.getImageView();
                        ImageReceiver imageReceiver2 = imageView.getImageReceiver();
                        imageView.getLocationInWindow(iArr);
                        photoImage = imageReceiver2;
                    }
                    photoImage = null;
                } else {
                    if (childAt instanceof r03) {
                        r03 r03Var = (r03) childAt;
                        ug7 ug7Var3 = (ug7) r03Var.getParentObject();
                        if (ug7Var3 != null && ug7Var3.f1() == ug7Var.f1()) {
                            photoImage = r03Var.getPhotoImage();
                            r03Var.getLocationInWindow(iArr);
                        }
                    }
                    photoImage = null;
                }
                if (photoImage != null) {
                    qs8 qs8Var = new qs8();
                    qs8Var.b = iArr[0];
                    qs8Var.c = iArr[1];
                    qs8Var.d = evVar;
                    evVar.getLocationInWindow(iArr);
                    qs8Var.n = -iArr[1];
                    qs8Var.a = photoImage;
                    qs8Var.o = false;
                    qs8Var.h = photoImage.y();
                    qs8Var.e = qs8Var.a.o();
                    qs8Var.d.getLocationInWindow(iArr);
                    qs8Var.j = 0;
                    if (PhotoViewer.P0(ug7Var) && (pinnedHeader = evVar.getPinnedHeader()) != null) {
                        int M = (childAt instanceof jwa ? cm.M(8.0f) : 0) - qs8Var.c;
                        if (M > childAt.getHeight()) {
                            evVar.scrollBy(0, -(pinnedHeader.getHeight() + M));
                            return qs8Var;
                        }
                        int height = qs8Var.c - evVar.getHeight();
                        if (childAt instanceof jwa) {
                            height -= cm.M(8.0f);
                        }
                        if (height >= 0) {
                            evVar.scrollBy(0, childAt.getHeight() + height);
                        }
                    }
                    return qs8Var;
                }
            }
        }
        return null;
    }

    @Override // js8, ps8
    public final boolean a0() {
        po4 po4Var = this.a;
        if (po4Var.R) {
            return true;
        }
        po4Var.h(po4Var.I, po4Var.J, po4Var.L, po4Var.K, po4Var.H, po4Var.N, po4Var.x, false);
        return true;
    }

    @Override // js8, ps8
    public final CharSequence d0(int i) {
        return po4.c((ug7) this.a.f.get(i), true, 0, null);
    }

    @Override // js8, ps8
    public final int x() {
        return this.a.S;
    }
}
