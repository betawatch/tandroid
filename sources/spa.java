// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class spa extends ol8 {
    public final /* synthetic */ nsa a;

    public spa(nsa nsaVar) {
        this.a = nsaVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0116 A[SYNTHETIC] */
    @Override // ol8, ul8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final vl8 M(xa7 xa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        int i2;
        int i3;
        ioa ioaVar;
        xa7 message;
        ImageReceiver linkImageView;
        ImageReceiver photoImage;
        View pinnedHeader;
        nsa nsaVar = this.a;
        ara araVar = nsaVar.G1;
        eqa eqaVar = nsaVar.U0;
        gra[] graVarArr = nsaVar.n0;
        if (xa7Var != null) {
            int i4 = 0;
            gra graVar = graVarArr[0];
            int i5 = graVar.F;
            if (i5 == 0 || i5 == 1 || i5 == 3 || i5 == 5) {
                qpa qpaVar = graVar.h;
                int childCount = qpaVar.getChildCount();
                int i6 = -1;
                int i7 = 0;
                int i8 = -1;
                int i9 = -1;
                while (i7 < childCount) {
                    View childAt = qpaVar.getChildAt(i7);
                    int measuredHeight = graVarArr[i4].h.getMeasuredHeight();
                    View view = (View) nsaVar.getParent();
                    if (view != null) {
                        imageReceiver = null;
                        if (nsaVar.getY() + nsaVar.getMeasuredHeight() > view.getMeasuredHeight()) {
                            measuredHeight -= nsaVar.getBottom() - view.getMeasuredHeight();
                        }
                    } else {
                        imageReceiver = null;
                    }
                    if (childAt.getTop() < measuredHeight) {
                        int T = RecyclerView.T(childAt);
                        if (T < i8 || i8 == i6) {
                            i8 = T;
                        }
                        if (T > i9 || i9 == i6) {
                            i9 = T;
                        }
                        int[] iArr = new int[2];
                        if (childAt instanceof qsa) {
                            qsa qsaVar = (qsa) childAt;
                            linkImageView = qsaVar.c;
                            xa7 messageObject = qsaVar.getMessageObject();
                            if (messageObject != null) {
                                i3 = i4;
                                if (messageObject.f1() == xa7Var.f1()) {
                                    qsaVar.getLocationInWindow(iArr);
                                    iArr[i3] = Math.round(linkImageView.L0) + iArr[i3];
                                    iArr[1] = Math.round(linkImageView.M0) + iArr[1];
                                    if (linkImageView != null) {
                                        vl8 vl8Var = new vl8();
                                        vl8Var.b = iArr[i3];
                                        vl8Var.c = iArr[1];
                                        vl8Var.d = qpaVar;
                                        gra graVar2 = graVarArr[i3];
                                        vl8Var.m = graVar2.y;
                                        graVar2.h.getLocationInWindow(iArr);
                                        vl8Var.n = -iArr[1];
                                        vl8Var.a = linkImageView;
                                        vl8Var.o = true;
                                        vl8Var.h = linkImageView.z();
                                        vl8Var.e = vl8Var.a.p();
                                        vl8Var.d.getLocationInWindow(iArr);
                                        int i10 = i3;
                                        vl8Var.j = i10;
                                        vl8Var.q = nsaVar.w1[i10].m;
                                        if (eqaVar != null && eqaVar.getVisibility() == 0) {
                                            vl8Var.j = bm.M(36.0f) + vl8Var.j;
                                        }
                                        if (PhotoViewer.P0(xa7Var) && (pinnedHeader = qpaVar.getPinnedHeader()) != null) {
                                            int height = (eqaVar == null || eqaVar.getVisibility() != 0) ? 0 : eqaVar.getHeight() - bm.M(2.5f);
                                            boolean z3 = childAt instanceof foa;
                                            if (z3) {
                                                height += bm.M(8.0f);
                                            }
                                            int i11 = height - vl8Var.c;
                                            if (i11 > childAt.getHeight()) {
                                                qpaVar.scrollBy(0, -(pinnedHeader.getHeight() + i11));
                                                return vl8Var;
                                            }
                                            int height2 = vl8Var.c - qpaVar.getHeight();
                                            if (z3) {
                                                height2 -= bm.M(8.0f);
                                            }
                                            if (height2 >= 0) {
                                                qpaVar.scrollBy(0, childAt.getHeight() + height2);
                                            }
                                        }
                                        return vl8Var;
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
                            if (childAt instanceof foa) {
                                foa foaVar = (foa) childAt;
                                if (foaVar.getMessage().f1() == xa7Var.f1()) {
                                    mf0 imageView = foaVar.getImageView();
                                    photoImage = imageView.getImageReceiver();
                                    imageView.getLocationInWindow(iArr);
                                    linkImageView = photoImage;
                                }
                                linkImageView = imageReceiver;
                            } else {
                                if (childAt instanceof mz2) {
                                    mz2 mz2Var = (mz2) childAt;
                                    xa7 xa7Var2 = (xa7) mz2Var.getParentObject();
                                    if (xa7Var2 != null && xa7Var2.f1() == xa7Var.f1()) {
                                        photoImage = mz2Var.getPhotoImage();
                                        mz2Var.getLocationInWindow(iArr);
                                        linkImageView = photoImage;
                                    }
                                } else if ((childAt instanceof ioa) && (message = (ioaVar = (ioa) childAt).getMessage()) != null && message.f1() == xa7Var.f1()) {
                                    linkImageView = ioaVar.getLinkImageView();
                                    ioaVar.getLocationInWindow(iArr);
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
                if (graVarArr[i12].F != 0 || i8 < 0 || i9 < 0) {
                    return null;
                }
                int L = nsaVar.K.L(i);
                if (L <= i8) {
                    graVarArr[i12].x.g1(L, i12);
                    araVar.K();
                    return null;
                }
                if (L < i9 || i9 < 0) {
                    return null;
                }
                graVarArr[i12].x.h1(L, i12, true);
                araVar.K();
                return null;
            }
        }
        return null;
    }
}
