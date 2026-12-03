// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class fj4 extends bi8 {
    public final /* synthetic */ uj4 a;

    public fj4(uj4 uj4Var) {
        this.a = uj4Var;
    }

    @Override // bi8, hi8
    public final CharSequence B(int i) {
        return qf6.s(((u87) this.a.f.get(i)).k.date, false);
    }

    @Override // bi8, hi8
    public final ii8 M(u87 u87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver photoImage;
        View pinnedHeader;
        if (u87Var != null) {
            su suVar = this.a.b;
            int childCount = suVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = suVar.getChildAt(i2);
                int[] iArr = new int[2];
                if (childAt instanceof zoa) {
                    zoa zoaVar = (zoa) childAt;
                    photoImage = null;
                    int i3 = 0;
                    while (i3 < 6) {
                        u87 u87Var2 = i3 >= zoaVar.e ? null : zoaVar.b[i3];
                        if (u87Var2 == null) {
                            break;
                        }
                        if (u87Var2.f1() == u87Var.f1()) {
                            bf0 bf0Var = i3 >= zoaVar.e ? null : zoaVar.a[i3].a;
                            ImageReceiver imageReceiver = bf0Var.getImageReceiver();
                            bf0Var.getLocationInWindow(iArr);
                            photoImage = imageReceiver;
                        }
                        i3++;
                    }
                } else if (childAt instanceof oka) {
                    oka okaVar = (oka) childAt;
                    if (okaVar.getMessage().f1() == u87Var.f1()) {
                        bf0 imageView = okaVar.getImageView();
                        ImageReceiver imageReceiver2 = imageView.getImageReceiver();
                        imageView.getLocationInWindow(iArr);
                        photoImage = imageReceiver2;
                    }
                    photoImage = null;
                } else {
                    if (childAt instanceof ty2) {
                        ty2 ty2Var = (ty2) childAt;
                        u87 u87Var3 = (u87) ty2Var.getParentObject();
                        if (u87Var3 != null && u87Var3.f1() == u87Var.f1()) {
                            photoImage = ty2Var.getPhotoImage();
                            ty2Var.getLocationInWindow(iArr);
                        }
                    }
                    photoImage = null;
                }
                if (photoImage != null) {
                    ii8 ii8Var = new ii8();
                    ii8Var.b = iArr[0];
                    ii8Var.c = iArr[1];
                    ii8Var.d = suVar;
                    suVar.getLocationInWindow(iArr);
                    ii8Var.n = -iArr[1];
                    ii8Var.a = photoImage;
                    ii8Var.o = false;
                    ii8Var.h = photoImage.z();
                    ii8Var.e = ii8Var.a.p();
                    ii8Var.d.getLocationInWindow(iArr);
                    ii8Var.j = 0;
                    if (PhotoViewer.P0(u87Var) && (pinnedHeader = suVar.getPinnedHeader()) != null) {
                        int M = (childAt instanceof oka ? pl.M(8.0f) : 0) - ii8Var.c;
                        if (M > childAt.getHeight()) {
                            suVar.scrollBy(0, -(pinnedHeader.getHeight() + M));
                            return ii8Var;
                        }
                        int height = ii8Var.c - suVar.getHeight();
                        if (childAt instanceof oka) {
                            height -= pl.M(8.0f);
                        }
                        if (height >= 0) {
                            suVar.scrollBy(0, childAt.getHeight() + height);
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
        return uj4.c((u87) this.a.f.get(i), true, 0, null);
    }

    @Override // bi8, hi8
    public final int x() {
        return this.a.P;
    }
}
