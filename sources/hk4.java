// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class hk4 extends kn8 {
    public final /* synthetic */ vk4 a;

    public hk4(vk4 vk4Var) {
        this.a = vk4Var;
    }

    @Override // kn8, qn8
    public final CharSequence B(int i) {
        return wi6.s(((fc7) this.a.f.get(i)).k.date, false);
    }

    @Override // kn8, qn8
    public final rn8 M(fc7 fc7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver photoImage;
        View pinnedHeader;
        if (fc7Var != null) {
            cv cvVar = this.a.b;
            int childCount = cvVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = cvVar.getChildAt(i2);
                int[] iArr = new int[2];
                if (childAt instanceof oua) {
                    oua ouaVar = (oua) childAt;
                    photoImage = null;
                    int i3 = 0;
                    while (i3 < 6) {
                        fc7 fc7Var2 = i3 >= ouaVar.e ? null : ouaVar.b[i3];
                        if (fc7Var2 == null) {
                            break;
                        }
                        if (fc7Var2.i1() == fc7Var.i1()) {
                            mf0 mf0Var = i3 >= ouaVar.e ? null : ouaVar.a[i3].a;
                            ImageReceiver imageReceiver = mf0Var.getImageReceiver();
                            mf0Var.getLocationInWindow(iArr);
                            photoImage = imageReceiver;
                        }
                        i3++;
                    }
                } else if (childAt instanceof jqa) {
                    jqa jqaVar = (jqa) childAt;
                    if (jqaVar.getMessage().i1() == fc7Var.i1()) {
                        mf0 imageView = jqaVar.getImageView();
                        ImageReceiver imageReceiver2 = imageView.getImageReceiver();
                        imageView.getLocationInWindow(iArr);
                        photoImage = imageReceiver2;
                    }
                    photoImage = null;
                } else {
                    if (childAt instanceof jz2) {
                        jz2 jz2Var = (jz2) childAt;
                        fc7 fc7Var3 = (fc7) jz2Var.getParentObject();
                        if (fc7Var3 != null && fc7Var3.i1() == fc7Var.i1()) {
                            photoImage = jz2Var.getPhotoImage();
                            jz2Var.getLocationInWindow(iArr);
                        }
                    }
                    photoImage = null;
                }
                if (photoImage != null) {
                    rn8 rn8Var = new rn8();
                    rn8Var.b = iArr[0];
                    rn8Var.c = iArr[1];
                    rn8Var.d = cvVar;
                    cvVar.getLocationInWindow(iArr);
                    rn8Var.n = -iArr[1];
                    rn8Var.a = photoImage;
                    rn8Var.o = false;
                    rn8Var.h = photoImage.y();
                    rn8Var.e = rn8Var.a.o();
                    rn8Var.d.getLocationInWindow(iArr);
                    rn8Var.j = 0;
                    if (PhotoViewer.Q0(fc7Var) && (pinnedHeader = cvVar.getPinnedHeader()) != null) {
                        int M = (childAt instanceof jqa ? bm.M(8.0f) : 0) - rn8Var.c;
                        if (M > childAt.getHeight()) {
                            cvVar.scrollBy(0, -(pinnedHeader.getHeight() + M));
                            return rn8Var;
                        }
                        int height = rn8Var.c - cvVar.getHeight();
                        if (childAt instanceof jqa) {
                            height -= bm.M(8.0f);
                        }
                        if (height >= 0) {
                            cvVar.scrollBy(0, childAt.getHeight() + height);
                        }
                    }
                    return rn8Var;
                }
            }
        }
        return null;
    }

    @Override // kn8, qn8
    public final boolean a0() {
        vk4 vk4Var = this.a;
        if (vk4Var.O) {
            return true;
        }
        vk4Var.h(vk4Var.F, vk4Var.G, vk4Var.I, vk4Var.H, vk4Var.E, vk4Var.K, vk4Var.x, false);
        return true;
    }

    @Override // kn8, qn8
    public final CharSequence d0(int i) {
        return vk4.c((fc7) this.a.f.get(i), true, 0, null);
    }

    @Override // kn8, qn8
    public final int x() {
        return this.a.P;
    }
}
