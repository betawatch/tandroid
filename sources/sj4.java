// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class sj4 extends qj8 {
    public final /* synthetic */ gk4 a;

    public sj4(gk4 gk4Var) {
        this.a = gk4Var;
    }

    @Override // qj8, wj8
    public final CharSequence B(int i) {
        return fg6.s(((k97) this.a.f.get(i)).k.date, false);
    }

    @Override // qj8, wj8
    public final xj8 M(k97 k97Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver photoImage;
        View pinnedHeader;
        if (k97Var != null) {
            xu xuVar = this.a.b;
            int childCount = xuVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = xuVar.getChildAt(i2);
                int[] iArr = new int[2];
                if (childAt instanceof tqa) {
                    tqa tqaVar = (tqa) childAt;
                    photoImage = null;
                    int i3 = 0;
                    while (i3 < 6) {
                        k97 k97Var2 = i3 >= tqaVar.e ? null : tqaVar.b[i3];
                        if (k97Var2 == null) {
                            break;
                        }
                        if (k97Var2.f1() == k97Var.f1()) {
                            gf0 gf0Var = i3 >= tqaVar.e ? null : tqaVar.a[i3].a;
                            ImageReceiver imageReceiver = gf0Var.getImageReceiver();
                            gf0Var.getLocationInWindow(iArr);
                            photoImage = imageReceiver;
                        }
                        i3++;
                    }
                } else if (childAt instanceof hma) {
                    hma hmaVar = (hma) childAt;
                    if (hmaVar.getMessage().f1() == k97Var.f1()) {
                        gf0 imageView = hmaVar.getImageView();
                        ImageReceiver imageReceiver2 = imageView.getImageReceiver();
                        imageView.getLocationInWindow(iArr);
                        photoImage = imageReceiver2;
                    }
                    photoImage = null;
                } else {
                    if (childAt instanceof xy2) {
                        xy2 xy2Var = (xy2) childAt;
                        k97 k97Var3 = (k97) xy2Var.getParentObject();
                        if (k97Var3 != null && k97Var3.f1() == k97Var.f1()) {
                            photoImage = xy2Var.getPhotoImage();
                            xy2Var.getLocationInWindow(iArr);
                        }
                    }
                    photoImage = null;
                }
                if (photoImage != null) {
                    xj8 xj8Var = new xj8();
                    xj8Var.b = iArr[0];
                    xj8Var.c = iArr[1];
                    xj8Var.d = xuVar;
                    xuVar.getLocationInWindow(iArr);
                    xj8Var.n = -iArr[1];
                    xj8Var.a = photoImage;
                    xj8Var.o = false;
                    xj8Var.h = photoImage.z();
                    xj8Var.e = xj8Var.a.p();
                    xj8Var.d.getLocationInWindow(iArr);
                    xj8Var.j = 0;
                    if (PhotoViewer.P0(k97Var) && (pinnedHeader = xuVar.getPinnedHeader()) != null) {
                        int M = (childAt instanceof hma ? ul.M(8.0f) : 0) - xj8Var.c;
                        if (M > childAt.getHeight()) {
                            xuVar.scrollBy(0, -(pinnedHeader.getHeight() + M));
                            return xj8Var;
                        }
                        int height = xj8Var.c - xuVar.getHeight();
                        if (childAt instanceof hma) {
                            height -= ul.M(8.0f);
                        }
                        if (height >= 0) {
                            xuVar.scrollBy(0, childAt.getHeight() + height);
                        }
                    }
                    return xj8Var;
                }
            }
        }
        return null;
    }

    @Override // qj8, wj8
    public final boolean a0() {
        gk4 gk4Var = this.a;
        if (gk4Var.O) {
            return true;
        }
        gk4Var.h(gk4Var.F, gk4Var.G, gk4Var.I, gk4Var.H, gk4Var.E, gk4Var.K, gk4Var.x, false);
        return true;
    }

    @Override // qj8, wj8
    public final CharSequence d0(int i) {
        return gk4.c((k97) this.a.f.get(i), true, 0, null);
    }

    @Override // qj8, wj8
    public final int x() {
        return this.a.P;
    }
}
