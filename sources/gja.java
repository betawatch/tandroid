// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class gja extends if8 {
    public final /* synthetic */ zla a;

    public gja(zla zlaVar) {
        this.a = zlaVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0116 A[SYNTHETIC] */
    @Override // if8, of8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final pf8 M(s67 s67Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        int i2;
        int i3;
        wha whaVar;
        s67 message;
        ImageReceiver linkImageView;
        ImageReceiver photoImage;
        View pinnedHeader;
        zla zlaVar = this.a;
        oka okaVar = zlaVar.G1;
        sja sjaVar = zlaVar.U0;
        uka[] ukaVarArr = zlaVar.n0;
        if (s67Var != null) {
            int i4 = 0;
            uka ukaVar = ukaVarArr[0];
            int i5 = ukaVar.F;
            if (i5 == 0 || i5 == 1 || i5 == 3 || i5 == 5) {
                eja ejaVar = ukaVar.h;
                int childCount = ejaVar.getChildCount();
                int i6 = -1;
                int i7 = 0;
                int i8 = -1;
                int i9 = -1;
                while (i7 < childCount) {
                    View childAt = ejaVar.getChildAt(i7);
                    int measuredHeight = ukaVarArr[i4].h.getMeasuredHeight();
                    View view = (View) zlaVar.getParent();
                    if (view != null) {
                        imageReceiver = null;
                        if (zlaVar.getY() + zlaVar.getMeasuredHeight() > view.getMeasuredHeight()) {
                            measuredHeight -= zlaVar.getBottom() - view.getMeasuredHeight();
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
                        if (childAt instanceof dma) {
                            dma dmaVar = (dma) childAt;
                            linkImageView = dmaVar.c;
                            s67 messageObject = dmaVar.getMessageObject();
                            if (messageObject != null) {
                                i3 = i4;
                                if (messageObject.e1() == s67Var.e1()) {
                                    dmaVar.getLocationInWindow(iArr);
                                    iArr[i3] = Math.round(linkImageView.L0) + iArr[i3];
                                    iArr[1] = Math.round(linkImageView.M0) + iArr[1];
                                    if (linkImageView != null) {
                                        pf8 pf8Var = new pf8();
                                        pf8Var.b = iArr[i3];
                                        pf8Var.c = iArr[1];
                                        pf8Var.d = ejaVar;
                                        uka ukaVar2 = ukaVarArr[i3];
                                        pf8Var.m = ukaVar2.y;
                                        ukaVar2.h.getLocationInWindow(iArr);
                                        pf8Var.n = -iArr[1];
                                        pf8Var.a = linkImageView;
                                        pf8Var.o = true;
                                        pf8Var.h = linkImageView.z();
                                        pf8Var.e = pf8Var.a.p();
                                        pf8Var.d.getLocationInWindow(iArr);
                                        int i10 = i3;
                                        pf8Var.j = i10;
                                        pf8Var.q = zlaVar.w1[i10].m;
                                        if (sjaVar != null && sjaVar.getVisibility() == 0) {
                                            pf8Var.j = hm.L(36.0f) + pf8Var.j;
                                        }
                                        if (PhotoViewer.P0(s67Var) && (pinnedHeader = ejaVar.getPinnedHeader()) != null) {
                                            int height = (sjaVar == null || sjaVar.getVisibility() != 0) ? 0 : sjaVar.getHeight() - hm.L(2.5f);
                                            boolean z3 = childAt instanceof tha;
                                            if (z3) {
                                                height += hm.L(8.0f);
                                            }
                                            int i11 = height - pf8Var.c;
                                            if (i11 > childAt.getHeight()) {
                                                ejaVar.scrollBy(0, -(pinnedHeader.getHeight() + i11));
                                                return pf8Var;
                                            }
                                            int height2 = pf8Var.c - ejaVar.getHeight();
                                            if (z3) {
                                                height2 -= hm.L(8.0f);
                                            }
                                            if (height2 >= 0) {
                                                ejaVar.scrollBy(0, childAt.getHeight() + height2);
                                            }
                                        }
                                        return pf8Var;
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
                            if (childAt instanceof tha) {
                                tha thaVar = (tha) childAt;
                                if (thaVar.getMessage().e1() == s67Var.e1()) {
                                    df0 imageView = thaVar.getImageView();
                                    photoImage = imageView.getImageReceiver();
                                    imageView.getLocationInWindow(iArr);
                                    linkImageView = photoImage;
                                }
                                linkImageView = imageReceiver;
                            } else {
                                if (childAt instanceof by2) {
                                    by2 by2Var = (by2) childAt;
                                    s67 s67Var2 = (s67) by2Var.getParentObject();
                                    if (s67Var2 != null && s67Var2.e1() == s67Var.e1()) {
                                        photoImage = by2Var.getPhotoImage();
                                        by2Var.getLocationInWindow(iArr);
                                        linkImageView = photoImage;
                                    }
                                } else if ((childAt instanceof wha) && (message = (whaVar = (wha) childAt).getMessage()) != null && message.e1() == s67Var.e1()) {
                                    linkImageView = whaVar.getLinkImageView();
                                    whaVar.getLocationInWindow(iArr);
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
                if (ukaVarArr[i12].F != 0 || i8 < 0 || i9 < 0) {
                    return null;
                }
                int L = zlaVar.K.L(i);
                if (L <= i8) {
                    ukaVarArr[i12].x.g1(L, i12);
                    okaVar.I();
                    return null;
                }
                if (L < i9 || i9 < 0) {
                    return null;
                }
                ukaVarArr[i12].x.h1(L, i12, true);
                okaVar.I();
                return null;
            }
        }
        return null;
    }
}
