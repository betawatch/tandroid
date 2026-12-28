// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class hl4 extends hl8 {
    public final /* synthetic */ ul4 a;

    public hl4(ul4 ul4Var) {
        this.a = ul4Var;
    }

    @Override // hl8, nl8
    public final CharSequence B(int i) {
        return ki6.s(((xa7) this.a.f.get(i)).k.date, false);
    }

    @Override // hl8, nl8
    public final ol8 M(xa7 xa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver photoImage;
        View pinnedHeader;
        if (xa7Var != null) {
            ov ovVar = this.a.b;
            int childCount = ovVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = ovVar.getChildAt(i2);
                int[] iArr = new int[2];
                if (childAt instanceof yqa) {
                    yqa yqaVar = (yqa) childAt;
                    photoImage = null;
                    int i3 = 0;
                    while (i3 < 6) {
                        xa7 xa7Var2 = i3 >= yqaVar.e ? null : yqaVar.b[i3];
                        if (xa7Var2 == null) {
                            break;
                        }
                        if (xa7Var2.j1() == xa7Var.j1()) {
                            cg0 cg0Var = i3 >= yqaVar.e ? null : yqaVar.a[i3].a;
                            ImageReceiver imageReceiver = cg0Var.getImageReceiver();
                            cg0Var.getLocationInWindow(iArr);
                            photoImage = imageReceiver;
                        }
                        i3++;
                    }
                } else if (childAt instanceof hna) {
                    hna hnaVar = (hna) childAt;
                    if (hnaVar.getMessage().j1() == xa7Var.j1()) {
                        cg0 imageView = hnaVar.getImageView();
                        ImageReceiver imageReceiver2 = imageView.getImageReceiver();
                        imageView.getLocationInWindow(iArr);
                        photoImage = imageReceiver2;
                    }
                    photoImage = null;
                } else {
                    if (childAt instanceof qy2) {
                        qy2 qy2Var = (qy2) childAt;
                        xa7 xa7Var3 = (xa7) qy2Var.getParentObject();
                        if (xa7Var3 != null && xa7Var3.j1() == xa7Var.j1()) {
                            photoImage = qy2Var.getPhotoImage();
                            qy2Var.getLocationInWindow(iArr);
                        }
                    }
                    photoImage = null;
                }
                if (photoImage != null) {
                    ol8 ol8Var = new ol8();
                    ol8Var.b = iArr[0];
                    ol8Var.c = iArr[1];
                    ol8Var.d = ovVar;
                    ovVar.getLocationInWindow(iArr);
                    ol8Var.n = -iArr[1];
                    ol8Var.a = photoImage;
                    ol8Var.o = false;
                    ol8Var.h = photoImage.y();
                    ol8Var.e = ol8Var.a.o();
                    ol8Var.d.getLocationInWindow(iArr);
                    ol8Var.j = 0;
                    if (PhotoViewer.Q0(xa7Var) && (pinnedHeader = ovVar.getPinnedHeader()) != null) {
                        int M = (childAt instanceof hna ? nm.M(8.0f) : 0) - ol8Var.c;
                        if (M > childAt.getHeight()) {
                            ovVar.scrollBy(0, -(pinnedHeader.getHeight() + M));
                            return ol8Var;
                        }
                        int height = ol8Var.c - ovVar.getHeight();
                        if (childAt instanceof hna) {
                            height -= nm.M(8.0f);
                        }
                        if (height >= 0) {
                            ovVar.scrollBy(0, childAt.getHeight() + height);
                        }
                    }
                    return ol8Var;
                }
            }
        }
        return null;
    }

    @Override // hl8, nl8
    public final boolean a0() {
        ul4 ul4Var = this.a;
        if (ul4Var.R) {
            return true;
        }
        ul4Var.h(ul4Var.I, ul4Var.J, ul4Var.L, ul4Var.K, ul4Var.H, ul4Var.N, ul4Var.x, false);
        return true;
    }

    @Override // hl8, nl8
    public final CharSequence d0(int i) {
        return ul4.c((xa7) this.a.f.get(i), true, 0, null);
    }

    @Override // hl8, nl8
    public final int x() {
        return this.a.S;
    }
}
