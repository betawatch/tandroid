// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class joa extends nk8 {
    public final /* synthetic */ era a;

    public joa(era eraVar) {
        this.a = eraVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0116 A[SYNTHETIC] */
    @Override // nk8, uk8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final vk8 M(ca7 ca7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        int i2;
        int i3;
        zma zmaVar;
        ca7 message;
        ImageReceiver linkImageView;
        ImageReceiver photoImage;
        View pinnedHeader;
        era eraVar = this.a;
        spa spaVar = eraVar.G1;
        voa voaVar = eraVar.U0;
        ypa[] ypaVarArr = eraVar.n0;
        if (ca7Var != null) {
            int i4 = 0;
            ypa ypaVar = ypaVarArr[0];
            int i5 = ypaVar.F;
            if (i5 == 0 || i5 == 1 || i5 == 3 || i5 == 5) {
                hoa hoaVar = ypaVar.h;
                int childCount = hoaVar.getChildCount();
                int i6 = -1;
                int i7 = 0;
                int i8 = -1;
                int i9 = -1;
                while (i7 < childCount) {
                    View childAt = hoaVar.getChildAt(i7);
                    int measuredHeight = ypaVarArr[i4].h.getMeasuredHeight();
                    View view = (View) eraVar.getParent();
                    if (view != null) {
                        imageReceiver = null;
                        if (eraVar.getY() + eraVar.getMeasuredHeight() > view.getMeasuredHeight()) {
                            measuredHeight -= eraVar.getBottom() - view.getMeasuredHeight();
                        }
                    } else {
                        imageReceiver = null;
                    }
                    if (childAt.getTop() < measuredHeight) {
                        int S = RecyclerView.S(childAt);
                        if (S < i8 || i8 == i6) {
                            i8 = S;
                        }
                        if (S > i9 || i9 == i6) {
                            i9 = S;
                        }
                        int[] iArr = new int[2];
                        if (childAt instanceof hra) {
                            hra hraVar = (hra) childAt;
                            linkImageView = hraVar.c;
                            ca7 messageObject = hraVar.getMessageObject();
                            if (messageObject != null) {
                                i3 = i4;
                                if (messageObject.f1() == ca7Var.f1()) {
                                    hraVar.getLocationInWindow(iArr);
                                    iArr[i3] = Math.round(linkImageView.L0) + iArr[i3];
                                    iArr[1] = Math.round(linkImageView.M0) + iArr[1];
                                    if (linkImageView != null) {
                                        vk8 vk8Var = new vk8();
                                        vk8Var.b = iArr[i3];
                                        vk8Var.c = iArr[1];
                                        vk8Var.d = hoaVar;
                                        ypa ypaVar2 = ypaVarArr[i3];
                                        vk8Var.m = ypaVar2.y;
                                        ypaVar2.h.getLocationInWindow(iArr);
                                        vk8Var.n = -iArr[1];
                                        vk8Var.a = linkImageView;
                                        vk8Var.o = true;
                                        vk8Var.h = linkImageView.z();
                                        vk8Var.e = vk8Var.a.p();
                                        vk8Var.d.getLocationInWindow(iArr);
                                        int i10 = i3;
                                        vk8Var.j = i10;
                                        vk8Var.q = eraVar.w1[i10].m;
                                        if (voaVar != null && voaVar.getVisibility() == 0) {
                                            vk8Var.j = am.M(36.0f) + vk8Var.j;
                                        }
                                        if (PhotoViewer.P0(ca7Var) && (pinnedHeader = hoaVar.getPinnedHeader()) != null) {
                                            int height = (voaVar == null || voaVar.getVisibility() != 0) ? 0 : voaVar.getHeight() - am.M(2.5f);
                                            boolean z3 = childAt instanceof wma;
                                            if (z3) {
                                                height += am.M(8.0f);
                                            }
                                            int i11 = height - vk8Var.c;
                                            if (i11 > childAt.getHeight()) {
                                                hoaVar.scrollBy(0, -(pinnedHeader.getHeight() + i11));
                                                return vk8Var;
                                            }
                                            int height2 = vk8Var.c - hoaVar.getHeight();
                                            if (z3) {
                                                height2 -= am.M(8.0f);
                                            }
                                            if (height2 >= 0) {
                                                hoaVar.scrollBy(0, childAt.getHeight() + height2);
                                            }
                                        }
                                        return vk8Var;
                                    }
                                    i2 = i3;
                                    i7++;
                                    i4 = i2;
                                    i6 = -1;
                                }
                                linkImageView = imageReceiver;
                                if (linkImageView != null) {
                                }
                            }
                        } else {
                            i3 = i4;
                            if (childAt instanceof wma) {
                                wma wmaVar = (wma) childAt;
                                if (wmaVar.getMessage().f1() == ca7Var.f1()) {
                                    lf0 imageView = wmaVar.getImageView();
                                    photoImage = imageView.getImageReceiver();
                                    imageView.getLocationInWindow(iArr);
                                    linkImageView = photoImage;
                                }
                                linkImageView = imageReceiver;
                            } else {
                                if (childAt instanceof zy2) {
                                    zy2 zy2Var = (zy2) childAt;
                                    ca7 ca7Var2 = (ca7) zy2Var.getParentObject();
                                    if (ca7Var2 != null && ca7Var2.f1() == ca7Var.f1()) {
                                        photoImage = zy2Var.getPhotoImage();
                                        zy2Var.getLocationInWindow(iArr);
                                        linkImageView = photoImage;
                                    }
                                } else if ((childAt instanceof zma) && (message = (zmaVar = (zma) childAt).getMessage()) != null && message.f1() == ca7Var.f1()) {
                                    linkImageView = zmaVar.getLinkImageView();
                                    zmaVar.getLocationInWindow(iArr);
                                }
                                linkImageView = imageReceiver;
                            }
                            if (linkImageView != null) {
                            }
                        }
                    }
                    i2 = i4;
                    i7++;
                    i4 = i2;
                    i6 = -1;
                }
                int i12 = i4;
                if (ypaVarArr[i12].F != 0 || i8 < 0 || i9 < 0) {
                    return null;
                }
                int L = eraVar.K.L(i);
                if (L <= i8) {
                    ypaVarArr[i12].x.g1(L, i12);
                    spaVar.K();
                    return null;
                }
                if (L < i9 || i9 < 0) {
                    return null;
                }
                ypaVarArr[i12].x.h1(L, i12, true);
                spaVar.K();
                return null;
            }
        }
        return null;
    }
}
