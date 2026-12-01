// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class lla extends kh8 {
    public final /* synthetic */ eoa a;

    public lla(eoa eoaVar) {
        this.a = eoaVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0116 A[SYNTHETIC] */
    @Override // kh8, qh8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final rh8 M(a87 a87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        int i2;
        int i3;
        aka akaVar;
        a87 message;
        ImageReceiver linkImageView;
        ImageReceiver photoImage;
        View pinnedHeader;
        eoa eoaVar = this.a;
        tma tmaVar = eoaVar.G1;
        xla xlaVar = eoaVar.U0;
        zma[] zmaVarArr = eoaVar.n0;
        if (a87Var != null) {
            int i4 = 0;
            zma zmaVar = zmaVarArr[0];
            int i5 = zmaVar.F;
            if (i5 == 0 || i5 == 1 || i5 == 3 || i5 == 5) {
                jla jlaVar = zmaVar.h;
                int childCount = jlaVar.getChildCount();
                int i6 = -1;
                int i7 = 0;
                int i8 = -1;
                int i9 = -1;
                while (i7 < childCount) {
                    View childAt = jlaVar.getChildAt(i7);
                    int measuredHeight = zmaVarArr[i4].h.getMeasuredHeight();
                    View view = (View) eoaVar.getParent();
                    if (view != null) {
                        imageReceiver = null;
                        if (eoaVar.getY() + eoaVar.getMeasuredHeight() > view.getMeasuredHeight()) {
                            measuredHeight -= eoaVar.getBottom() - view.getMeasuredHeight();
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
                        if (childAt instanceof ioa) {
                            ioa ioaVar = (ioa) childAt;
                            linkImageView = ioaVar.c;
                            a87 messageObject = ioaVar.getMessageObject();
                            if (messageObject != null) {
                                i3 = i4;
                                if (messageObject.e1() == a87Var.e1()) {
                                    ioaVar.getLocationInWindow(iArr);
                                    iArr[i3] = Math.round(linkImageView.L0) + iArr[i3];
                                    iArr[1] = Math.round(linkImageView.M0) + iArr[1];
                                    if (linkImageView != null) {
                                        rh8 rh8Var = new rh8();
                                        rh8Var.b = iArr[i3];
                                        rh8Var.c = iArr[1];
                                        rh8Var.d = jlaVar;
                                        zma zmaVar2 = zmaVarArr[i3];
                                        rh8Var.m = zmaVar2.y;
                                        zmaVar2.h.getLocationInWindow(iArr);
                                        rh8Var.n = -iArr[1];
                                        rh8Var.a = linkImageView;
                                        rh8Var.o = true;
                                        rh8Var.h = linkImageView.z();
                                        rh8Var.e = rh8Var.a.p();
                                        rh8Var.d.getLocationInWindow(iArr);
                                        int i10 = i3;
                                        rh8Var.j = i10;
                                        rh8Var.q = eoaVar.w1[i10].m;
                                        if (xlaVar != null && xlaVar.getVisibility() == 0) {
                                            rh8Var.j = gl.M(36.0f) + rh8Var.j;
                                        }
                                        if (PhotoViewer.P0(a87Var) && (pinnedHeader = jlaVar.getPinnedHeader()) != null) {
                                            int height = (xlaVar == null || xlaVar.getVisibility() != 0) ? 0 : xlaVar.getHeight() - gl.M(2.5f);
                                            boolean z3 = childAt instanceof xja;
                                            if (z3) {
                                                height += gl.M(8.0f);
                                            }
                                            int i11 = height - rh8Var.c;
                                            if (i11 > childAt.getHeight()) {
                                                jlaVar.scrollBy(0, -(pinnedHeader.getHeight() + i11));
                                                return rh8Var;
                                            }
                                            int height2 = rh8Var.c - jlaVar.getHeight();
                                            if (z3) {
                                                height2 -= gl.M(8.0f);
                                            }
                                            if (height2 >= 0) {
                                                jlaVar.scrollBy(0, childAt.getHeight() + height2);
                                            }
                                        }
                                        return rh8Var;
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
                            if (childAt instanceof xja) {
                                xja xjaVar = (xja) childAt;
                                if (xjaVar.getMessage().e1() == a87Var.e1()) {
                                    ne0 imageView = xjaVar.getImageView();
                                    photoImage = imageView.getImageReceiver();
                                    imageView.getLocationInWindow(iArr);
                                    linkImageView = photoImage;
                                }
                                linkImageView = imageReceiver;
                            } else {
                                if (childAt instanceof zx2) {
                                    zx2 zx2Var = (zx2) childAt;
                                    a87 a87Var2 = (a87) zx2Var.getParentObject();
                                    if (a87Var2 != null && a87Var2.e1() == a87Var.e1()) {
                                        photoImage = zx2Var.getPhotoImage();
                                        zx2Var.getLocationInWindow(iArr);
                                        linkImageView = photoImage;
                                    }
                                } else if ((childAt instanceof aka) && (message = (akaVar = (aka) childAt).getMessage()) != null && message.e1() == a87Var.e1()) {
                                    linkImageView = akaVar.getLinkImageView();
                                    akaVar.getLocationInWindow(iArr);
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
                if (zmaVarArr[i12].F != 0 || i8 < 0 || i9 < 0) {
                    return null;
                }
                int L = eoaVar.K.L(i);
                if (L <= i8) {
                    zmaVarArr[i12].x.g1(L, i12);
                    tmaVar.I();
                    return null;
                }
                if (L < i9 || i9 < 0) {
                    return null;
                }
                zmaVarArr[i12].x.h1(L, i12, true);
                tmaVar.I();
                return null;
            }
        }
        return null;
    }
}
