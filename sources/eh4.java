// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class eh4 extends kf8 {
    public final /* synthetic */ oh4 a;

    public eh4(oh4 oh4Var) {
        this.a = oh4Var;
    }

    @Override // kf8, qf8
    public final CharSequence B(int i) {
        return md6.s(((n57) this.a.f.get(i)).k.date, false);
    }

    @Override // kf8, qf8
    public final rf8 M(n57 n57Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver photoImage;
        View pinnedHeader;
        if (n57Var != null) {
            pv pvVar = this.a.b;
            int childCount = pvVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = pvVar.getChildAt(i2);
                int[] iArr = new int[2];
                if (childAt instanceof cha) {
                    cha chaVar = (cha) childAt;
                    photoImage = null;
                    int i3 = 0;
                    while (i3 < 6) {
                        n57 n57Var2 = i3 >= chaVar.e ? null : chaVar.b[i3];
                        if (n57Var2 == null) {
                            break;
                        }
                        if (n57Var2.j1() == n57Var.j1()) {
                            vf0 vf0Var = i3 >= chaVar.e ? null : chaVar.a[i3].a;
                            ImageReceiver imageReceiver = vf0Var.getImageReceiver();
                            vf0Var.getLocationInWindow(iArr);
                            photoImage = imageReceiver;
                        }
                        i3++;
                    }
                } else if (childAt instanceof aea) {
                    aea aeaVar = (aea) childAt;
                    if (aeaVar.getMessage().j1() == n57Var.j1()) {
                        vf0 imageView = aeaVar.getImageView();
                        ImageReceiver imageReceiver2 = imageView.getImageReceiver();
                        imageView.getLocationInWindow(iArr);
                        photoImage = imageReceiver2;
                    }
                    photoImage = null;
                } else {
                    if (childAt instanceof ew2) {
                        ew2 ew2Var = (ew2) childAt;
                        n57 n57Var3 = (n57) ew2Var.getParentObject();
                        if (n57Var3 != null && n57Var3.j1() == n57Var.j1()) {
                            photoImage = ew2Var.getPhotoImage();
                            ew2Var.getLocationInWindow(iArr);
                        }
                    }
                    photoImage = null;
                }
                if (photoImage != null) {
                    rf8 rf8Var = new rf8();
                    rf8Var.b = iArr[0];
                    rf8Var.c = iArr[1];
                    rf8Var.d = pvVar;
                    pvVar.getLocationInWindow(iArr);
                    rf8Var.n = -iArr[1];
                    rf8Var.a = photoImage;
                    rf8Var.o = false;
                    rf8Var.h = photoImage.y();
                    rf8Var.e = rf8Var.a.o();
                    rf8Var.d.getLocationInWindow(iArr);
                    rf8Var.j = 0;
                    if (PhotoViewer.Q0(n57Var) && (pinnedHeader = pvVar.getPinnedHeader()) != null) {
                        int M = (childAt instanceof aea ? pm.M(8.0f) : 0) - rf8Var.c;
                        if (M > childAt.getHeight()) {
                            pvVar.scrollBy(0, -(pinnedHeader.getHeight() + M));
                            return rf8Var;
                        }
                        int height = rf8Var.c - pvVar.getHeight();
                        if (childAt instanceof aea) {
                            height -= pm.M(8.0f);
                        }
                        if (height >= 0) {
                            pvVar.scrollBy(0, childAt.getHeight() + height);
                        }
                    }
                    return rf8Var;
                }
            }
        }
        return null;
    }

    @Override // kf8, qf8
    public final boolean a0() {
        oh4 oh4Var = this.a;
        if (oh4Var.R) {
            return true;
        }
        oh4Var.h(oh4Var.I, oh4Var.J, oh4Var.L, oh4Var.K, oh4Var.H, oh4Var.N, oh4Var.x, false);
        return true;
    }

    @Override // kf8, qf8
    public final CharSequence d0(int i) {
        return oh4.c((n57) this.a.f.get(i), true, 0, null);
    }

    @Override // kf8, qf8
    public final int x() {
        return this.a.S;
    }
}
