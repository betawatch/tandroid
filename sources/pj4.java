// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class pj4 extends ij8 {
    public final /* synthetic */ ek4 a;

    public pj4(ek4 ek4Var) {
        this.a = ek4Var;
    }

    @Override // ij8, oj8
    public final CharSequence B(int i) {
        return ag6.s(((e97) this.a.f.get(i)).k.date, false);
    }

    @Override // ij8, oj8
    public final pj8 M(e97 e97Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver photoImage;
        View pinnedHeader;
        if (e97Var != null) {
            su suVar = this.a.b;
            int childCount = suVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = suVar.getChildAt(i2);
                int[] iArr = new int[2];
                if (childAt instanceof gqa) {
                    gqa gqaVar = (gqa) childAt;
                    photoImage = null;
                    int i3 = 0;
                    while (i3 < 6) {
                        e97 e97Var2 = i3 >= gqaVar.e ? null : gqaVar.b[i3];
                        if (e97Var2 == null) {
                            break;
                        }
                        if (e97Var2.f1() == e97Var.f1()) {
                            bf0 bf0Var = i3 >= gqaVar.e ? null : gqaVar.a[i3].a;
                            ImageReceiver imageReceiver = bf0Var.getImageReceiver();
                            bf0Var.getLocationInWindow(iArr);
                            photoImage = imageReceiver;
                        }
                        i3++;
                    }
                } else if (childAt instanceof vla) {
                    vla vlaVar = (vla) childAt;
                    if (vlaVar.getMessage().f1() == e97Var.f1()) {
                        bf0 imageView = vlaVar.getImageView();
                        ImageReceiver imageReceiver2 = imageView.getImageReceiver();
                        imageView.getLocationInWindow(iArr);
                        photoImage = imageReceiver2;
                    }
                    photoImage = null;
                } else {
                    if (childAt instanceof sy2) {
                        sy2 sy2Var = (sy2) childAt;
                        e97 e97Var3 = (e97) sy2Var.getParentObject();
                        if (e97Var3 != null && e97Var3.f1() == e97Var.f1()) {
                            photoImage = sy2Var.getPhotoImage();
                            sy2Var.getLocationInWindow(iArr);
                        }
                    }
                    photoImage = null;
                }
                if (photoImage != null) {
                    pj8 pj8Var = new pj8();
                    pj8Var.b = iArr[0];
                    pj8Var.c = iArr[1];
                    pj8Var.d = suVar;
                    suVar.getLocationInWindow(iArr);
                    pj8Var.n = -iArr[1];
                    pj8Var.a = photoImage;
                    pj8Var.o = false;
                    pj8Var.h = photoImage.z();
                    pj8Var.e = pj8Var.a.p();
                    pj8Var.d.getLocationInWindow(iArr);
                    pj8Var.j = 0;
                    if (PhotoViewer.P0(e97Var) && (pinnedHeader = suVar.getPinnedHeader()) != null) {
                        int M = (childAt instanceof vla ? pl.M(8.0f) : 0) - pj8Var.c;
                        if (M > childAt.getHeight()) {
                            suVar.scrollBy(0, -(pinnedHeader.getHeight() + M));
                            return pj8Var;
                        }
                        int height = pj8Var.c - suVar.getHeight();
                        if (childAt instanceof vla) {
                            height -= pl.M(8.0f);
                        }
                        if (height >= 0) {
                            suVar.scrollBy(0, childAt.getHeight() + height);
                        }
                    }
                    return pj8Var;
                }
            }
        }
        return null;
    }

    @Override // ij8, oj8
    public final boolean a0() {
        ek4 ek4Var = this.a;
        if (ek4Var.O) {
            return true;
        }
        ek4Var.h(ek4Var.F, ek4Var.G, ek4Var.I, ek4Var.H, ek4Var.E, ek4Var.K, ek4Var.x, false);
        return true;
    }

    @Override // ij8, oj8
    public final CharSequence d0(int i) {
        return ek4.c((e97) this.a.f.get(i), true, 0, null);
    }

    @Override // ij8, oj8
    public final int x() {
        return this.a.P;
    }
}
