// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class fj4 extends bi8 {
    public final /* synthetic */ uj4 a;

    public fj4(uj4 uj4Var) {
        this.a = uj4Var;
    }

    @Override // bi8, hi8
    public final CharSequence B(int i) {
        return pf6.s(((t87) this.a.f.get(i)).k.date, false);
    }

    @Override // bi8, hi8
    public final ii8 M(t87 t87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver photoImage;
        View pinnedHeader;
        if (t87Var != null) {
            ru ruVar = this.a.b;
            int childCount = ruVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = ruVar.getChildAt(i2);
                int[] iArr = new int[2];
                if (childAt instanceof zoa) {
                    zoa zoaVar = (zoa) childAt;
                    photoImage = null;
                    int i3 = 0;
                    while (i3 < 6) {
                        t87 t87Var2 = i3 >= zoaVar.e ? null : zoaVar.b[i3];
                        if (t87Var2 == null) {
                            break;
                        }
                        if (t87Var2.e1() == t87Var.e1()) {
                            af0 af0Var = i3 >= zoaVar.e ? null : zoaVar.a[i3].a;
                            ImageReceiver imageReceiver = af0Var.getImageReceiver();
                            af0Var.getLocationInWindow(iArr);
                            photoImage = imageReceiver;
                        }
                        i3++;
                    }
                } else if (childAt instanceof oka) {
                    oka okaVar = (oka) childAt;
                    if (okaVar.getMessage().e1() == t87Var.e1()) {
                        af0 imageView = okaVar.getImageView();
                        ImageReceiver imageReceiver2 = imageView.getImageReceiver();
                        imageView.getLocationInWindow(iArr);
                        photoImage = imageReceiver2;
                    }
                    photoImage = null;
                } else {
                    if (childAt instanceof sy2) {
                        sy2 sy2Var = (sy2) childAt;
                        t87 t87Var3 = (t87) sy2Var.getParentObject();
                        if (t87Var3 != null && t87Var3.e1() == t87Var.e1()) {
                            photoImage = sy2Var.getPhotoImage();
                            sy2Var.getLocationInWindow(iArr);
                        }
                    }
                    photoImage = null;
                }
                if (photoImage != null) {
                    ii8 ii8Var = new ii8();
                    ii8Var.b = iArr[0];
                    ii8Var.c = iArr[1];
                    ii8Var.d = ruVar;
                    ruVar.getLocationInWindow(iArr);
                    ii8Var.n = -iArr[1];
                    ii8Var.a = photoImage;
                    ii8Var.o = false;
                    ii8Var.h = photoImage.z();
                    ii8Var.e = ii8Var.a.p();
                    ii8Var.d.getLocationInWindow(iArr);
                    ii8Var.j = 0;
                    if (PhotoViewer.P0(t87Var) && (pinnedHeader = ruVar.getPinnedHeader()) != null) {
                        int M = (childAt instanceof oka ? ol.M(8.0f) : 0) - ii8Var.c;
                        if (M > childAt.getHeight()) {
                            ruVar.scrollBy(0, -(pinnedHeader.getHeight() + M));
                            return ii8Var;
                        }
                        int height = ii8Var.c - ruVar.getHeight();
                        if (childAt instanceof oka) {
                            height -= ol.M(8.0f);
                        }
                        if (height >= 0) {
                            ruVar.scrollBy(0, childAt.getHeight() + height);
                        }
                    }
                    return ii8Var;
                }
            }
        }
        return null;
    }

    @Override // bi8, hi8
    public final boolean a0() {
        uj4 uj4Var = this.a;
        if (uj4Var.O) {
            return true;
        }
        uj4Var.h(uj4Var.F, uj4Var.G, uj4Var.I, uj4Var.H, uj4Var.E, uj4Var.K, uj4Var.x, false);
        return true;
    }

    @Override // bi8, hi8
    public final CharSequence d0(int i) {
        return uj4.c((t87) this.a.f.get(i), true, 0, null);
    }

    @Override // bi8, hi8
    public final int x() {
        return this.a.P;
    }
}
