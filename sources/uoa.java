// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class uoa extends hl8 {
    public final /* synthetic */ uqa a;

    public uoa(uqa uqaVar) {
        this.a = uqaVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0116 A[SYNTHETIC] */
    @Override // hl8, nl8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ol8 M(xa7 xa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        int i2;
        int i3;
        kna knaVar;
        xa7 message;
        ImageReceiver linkImageView;
        ImageReceiver photoImage;
        View pinnedHeader;
        uqa uqaVar = this.a;
        mpa mpaVar = uqaVar.s1;
        ra1 ra1Var = uqaVar.I0;
        spa[] spaVarArr = uqaVar.b0;
        if (xa7Var != null) {
            int i4 = 0;
            spa spaVar = spaVarArr[0];
            int i5 = spaVar.y;
            if (i5 == 0 || i5 == 1 || i5 == 3 || i5 == 5) {
                roa roaVar = spaVar.h;
                int childCount = roaVar.getChildCount();
                int i6 = -1;
                int i7 = 0;
                int i8 = -1;
                int i9 = -1;
                while (i7 < childCount) {
                    View childAt = roaVar.getChildAt(i7);
                    int measuredHeight = spaVarArr[i4].h.getMeasuredHeight();
                    View view = (View) uqaVar.getParent();
                    if (view != null) {
                        imageReceiver = null;
                        if (uqaVar.getY() + uqaVar.getMeasuredHeight() > view.getMeasuredHeight()) {
                            measuredHeight -= uqaVar.getBottom() - view.getMeasuredHeight();
                        }
                    } else {
                        imageReceiver = null;
                    }
                    if (childAt.getTop() < measuredHeight) {
                        int U = RecyclerView.U(childAt);
                        if (U < i8 || i8 == i6) {
                            i8 = U;
                        }
                        if (U > i9 || i9 == i6) {
                            i9 = U;
                        }
                        int[] iArr = new int[2];
                        if (childAt instanceof xqa) {
                            xqa xqaVar = (xqa) childAt;
                            linkImageView = xqaVar.c;
                            xa7 messageObject = xqaVar.getMessageObject();
                            if (messageObject != null) {
                                i3 = i4;
                                if (messageObject.j1() == xa7Var.j1()) {
                                    xqaVar.getLocationInWindow(iArr);
                                    iArr[i3] = Math.round(linkImageView.O0) + iArr[i3];
                                    iArr[1] = Math.round(linkImageView.P0) + iArr[1];
                                    if (linkImageView != null) {
                                        ol8 ol8Var = new ol8();
                                        ol8Var.b = iArr[i3];
                                        ol8Var.c = iArr[1];
                                        ol8Var.d = roaVar;
                                        spa spaVar2 = spaVarArr[i3];
                                        ol8Var.m = spaVar2.w;
                                        spaVar2.h.getLocationInWindow(iArr);
                                        ol8Var.n = -iArr[1];
                                        ol8Var.a = linkImageView;
                                        ol8Var.o = true;
                                        ol8Var.h = linkImageView.y();
                                        ol8Var.e = ol8Var.a.o();
                                        ol8Var.d.getLocationInWindow(iArr);
                                        int i10 = i3;
                                        ol8Var.j = i10;
                                        ol8Var.q = uqaVar.i1[i10].m;
                                        if (ra1Var != null && ra1Var.getVisibility() == 0) {
                                            ol8Var.j = nm.M(36.0f) + ol8Var.j;
                                        }
                                        if (PhotoViewer.Q0(xa7Var) && (pinnedHeader = roaVar.getPinnedHeader()) != null) {
                                            int height = (ra1Var == null || ra1Var.getVisibility() != 0) ? 0 : ra1Var.getHeight() - nm.M(2.5f);
                                            boolean z3 = childAt instanceof hna;
                                            if (z3) {
                                                height += nm.M(8.0f);
                                            }
                                            int i11 = height - ol8Var.c;
                                            if (i11 > childAt.getHeight()) {
                                                roaVar.scrollBy(0, -(pinnedHeader.getHeight() + i11));
                                                return ol8Var;
                                            }
                                            int height2 = ol8Var.c - roaVar.getHeight();
                                            if (z3) {
                                                height2 -= nm.M(8.0f);
                                            }
                                            if (height2 >= 0) {
                                                roaVar.scrollBy(0, childAt.getHeight() + height2);
                                            }
                                        }
                                        return ol8Var;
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
                            if (childAt instanceof hna) {
                                hna hnaVar = (hna) childAt;
                                if (hnaVar.getMessage().j1() == xa7Var.j1()) {
                                    cg0 imageView = hnaVar.getImageView();
                                    photoImage = imageView.getImageReceiver();
                                    imageView.getLocationInWindow(iArr);
                                    linkImageView = photoImage;
                                }
                                linkImageView = imageReceiver;
                            } else {
                                if (childAt instanceof qy2) {
                                    qy2 qy2Var = (qy2) childAt;
                                    xa7 xa7Var2 = (xa7) qy2Var.getParentObject();
                                    if (xa7Var2 != null && xa7Var2.j1() == xa7Var.j1()) {
                                        photoImage = qy2Var.getPhotoImage();
                                        qy2Var.getLocationInWindow(iArr);
                                        linkImageView = photoImage;
                                    }
                                } else if ((childAt instanceof kna) && (message = (knaVar = (kna) childAt).getMessage()) != null && message.j1() == xa7Var.j1()) {
                                    linkImageView = knaVar.getLinkImageView();
                                    knaVar.getLocationInWindow(iArr);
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
                if (spaVarArr[i12].y != 0 || i8 < 0 || i9 < 0) {
                    return null;
                }
                int L = uqaVar.n.L(i);
                if (L <= i8) {
                    spaVarArr[i12].s.g1(L, i12);
                    mpaVar.O();
                    return null;
                }
                if (L < i9 || i9 < 0) {
                    return null;
                }
                spaVarArr[i12].s.h1(L, i12, true);
                mpaVar.O();
                return null;
            }
        }
        return null;
    }
}
