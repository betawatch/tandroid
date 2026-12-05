// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class jna extends ij8 {
    public final /* synthetic */ bqa a;

    public jna(bqa bqaVar) {
        this.a = bqaVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0116 A[SYNTHETIC] */
    @Override // ij8, oj8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final pj8 M(e97 e97Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        int i2;
        int i3;
        yla ylaVar;
        e97 message;
        ImageReceiver linkImageView;
        ImageReceiver photoImage;
        View pinnedHeader;
        bqa bqaVar = this.a;
        roa roaVar = bqaVar.G1;
        vna vnaVar = bqaVar.U0;
        xoa[] xoaVarArr = bqaVar.n0;
        if (e97Var != null) {
            int i4 = 0;
            xoa xoaVar = xoaVarArr[0];
            int i5 = xoaVar.F;
            if (i5 == 0 || i5 == 1 || i5 == 3 || i5 == 5) {
                hna hnaVar = xoaVar.h;
                int childCount = hnaVar.getChildCount();
                int i6 = -1;
                int i7 = 0;
                int i8 = -1;
                int i9 = -1;
                while (i7 < childCount) {
                    View childAt = hnaVar.getChildAt(i7);
                    int measuredHeight = xoaVarArr[i4].h.getMeasuredHeight();
                    View view = (View) bqaVar.getParent();
                    if (view != null) {
                        imageReceiver = null;
                        if (bqaVar.getY() + bqaVar.getMeasuredHeight() > view.getMeasuredHeight()) {
                            measuredHeight -= bqaVar.getBottom() - view.getMeasuredHeight();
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
                        if (childAt instanceof fqa) {
                            fqa fqaVar = (fqa) childAt;
                            linkImageView = fqaVar.c;
                            e97 messageObject = fqaVar.getMessageObject();
                            if (messageObject != null) {
                                i3 = i4;
                                if (messageObject.f1() == e97Var.f1()) {
                                    fqaVar.getLocationInWindow(iArr);
                                    iArr[i3] = Math.round(linkImageView.L0) + iArr[i3];
                                    iArr[1] = Math.round(linkImageView.M0) + iArr[1];
                                    if (linkImageView != null) {
                                        pj8 pj8Var = new pj8();
                                        pj8Var.b = iArr[i3];
                                        pj8Var.c = iArr[1];
                                        pj8Var.d = hnaVar;
                                        xoa xoaVar2 = xoaVarArr[i3];
                                        pj8Var.m = xoaVar2.y;
                                        xoaVar2.h.getLocationInWindow(iArr);
                                        pj8Var.n = -iArr[1];
                                        pj8Var.a = linkImageView;
                                        pj8Var.o = true;
                                        pj8Var.h = linkImageView.z();
                                        pj8Var.e = pj8Var.a.p();
                                        pj8Var.d.getLocationInWindow(iArr);
                                        int i10 = i3;
                                        pj8Var.j = i10;
                                        pj8Var.q = bqaVar.w1[i10].m;
                                        if (vnaVar != null && vnaVar.getVisibility() == 0) {
                                            pj8Var.j = pl.M(36.0f) + pj8Var.j;
                                        }
                                        if (PhotoViewer.P0(e97Var) && (pinnedHeader = hnaVar.getPinnedHeader()) != null) {
                                            int height = (vnaVar == null || vnaVar.getVisibility() != 0) ? 0 : vnaVar.getHeight() - pl.M(2.5f);
                                            boolean z3 = childAt instanceof vla;
                                            if (z3) {
                                                height += pl.M(8.0f);
                                            }
                                            int i11 = height - pj8Var.c;
                                            if (i11 > childAt.getHeight()) {
                                                hnaVar.scrollBy(0, -(pinnedHeader.getHeight() + i11));
                                                return pj8Var;
                                            }
                                            int height2 = pj8Var.c - hnaVar.getHeight();
                                            if (z3) {
                                                height2 -= pl.M(8.0f);
                                            }
                                            if (height2 >= 0) {
                                                hnaVar.scrollBy(0, childAt.getHeight() + height2);
                                            }
                                        }
                                        return pj8Var;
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
                            if (childAt instanceof vla) {
                                vla vlaVar = (vla) childAt;
                                if (vlaVar.getMessage().f1() == e97Var.f1()) {
                                    bf0 imageView = vlaVar.getImageView();
                                    photoImage = imageView.getImageReceiver();
                                    imageView.getLocationInWindow(iArr);
                                    linkImageView = photoImage;
                                }
                                linkImageView = imageReceiver;
                            } else {
                                if (childAt instanceof sy2) {
                                    sy2 sy2Var = (sy2) childAt;
                                    e97 e97Var2 = (e97) sy2Var.getParentObject();
                                    if (e97Var2 != null && e97Var2.f1() == e97Var.f1()) {
                                        photoImage = sy2Var.getPhotoImage();
                                        sy2Var.getLocationInWindow(iArr);
                                        linkImageView = photoImage;
                                    }
                                } else if ((childAt instanceof yla) && (message = (ylaVar = (yla) childAt).getMessage()) != null && message.f1() == e97Var.f1()) {
                                    linkImageView = ylaVar.getLinkImageView();
                                    ylaVar.getLocationInWindow(iArr);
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
                if (xoaVarArr[i12].F != 0 || i8 < 0 || i9 < 0) {
                    return null;
                }
                int L = bqaVar.K.L(i);
                if (L <= i8) {
                    xoaVarArr[i12].x.g1(L, i12);
                    roaVar.K();
                    return null;
                }
                if (L < i9 || i9 < 0) {
                    return null;
                }
                xoaVarArr[i12].x.h1(L, i12, true);
                roaVar.K();
                return null;
            }
        }
        return null;
    }
}
