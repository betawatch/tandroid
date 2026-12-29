// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class nqa extends zm8 {
    public final /* synthetic */ nsa a;

    public nqa(nsa nsaVar) {
        this.a = nsaVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0116 A[SYNTHETIC] */
    @Override // zm8, fn8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final gn8 M(dc7 dc7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        int i2;
        int i3;
        fpa fpaVar;
        dc7 message;
        ImageReceiver linkImageView;
        ImageReceiver photoImage;
        View pinnedHeader;
        nsa nsaVar = this.a;
        fra fraVar = nsaVar.s1;
        sa1 sa1Var = nsaVar.I0;
        lra[] lraVarArr = nsaVar.b0;
        if (dc7Var != null) {
            int i4 = 0;
            lra lraVar = lraVarArr[0];
            int i5 = lraVar.y;
            if (i5 == 0 || i5 == 1 || i5 == 3 || i5 == 5) {
                kqa kqaVar = lraVar.h;
                int childCount = kqaVar.getChildCount();
                int i6 = -1;
                int i7 = 0;
                int i8 = -1;
                int i9 = -1;
                while (i7 < childCount) {
                    View childAt = kqaVar.getChildAt(i7);
                    int measuredHeight = lraVarArr[i4].h.getMeasuredHeight();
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
                        int U = RecyclerView.U(childAt);
                        if (U < i8 || i8 == i6) {
                            i8 = U;
                        }
                        if (U > i9 || i9 == i6) {
                            i9 = U;
                        }
                        int[] iArr = new int[2];
                        if (childAt instanceof qsa) {
                            qsa qsaVar = (qsa) childAt;
                            linkImageView = qsaVar.c;
                            dc7 messageObject = qsaVar.getMessageObject();
                            if (messageObject != null) {
                                i3 = i4;
                                if (messageObject.j1() == dc7Var.j1()) {
                                    qsaVar.getLocationInWindow(iArr);
                                    iArr[i3] = Math.round(linkImageView.O0) + iArr[i3];
                                    iArr[1] = Math.round(linkImageView.P0) + iArr[1];
                                    if (linkImageView != null) {
                                        gn8 gn8Var = new gn8();
                                        gn8Var.b = iArr[i3];
                                        gn8Var.c = iArr[1];
                                        gn8Var.d = kqaVar;
                                        lra lraVar2 = lraVarArr[i3];
                                        gn8Var.m = lraVar2.w;
                                        lraVar2.h.getLocationInWindow(iArr);
                                        gn8Var.n = -iArr[1];
                                        gn8Var.a = linkImageView;
                                        gn8Var.o = true;
                                        gn8Var.h = linkImageView.y();
                                        gn8Var.e = gn8Var.a.o();
                                        gn8Var.d.getLocationInWindow(iArr);
                                        int i10 = i3;
                                        gn8Var.j = i10;
                                        gn8Var.q = nsaVar.i1[i10].m;
                                        if (sa1Var != null && sa1Var.getVisibility() == 0) {
                                            gn8Var.j = nm.M(36.0f) + gn8Var.j;
                                        }
                                        if (PhotoViewer.Q0(dc7Var) && (pinnedHeader = kqaVar.getPinnedHeader()) != null) {
                                            int height = (sa1Var == null || sa1Var.getVisibility() != 0) ? 0 : sa1Var.getHeight() - nm.M(2.5f);
                                            boolean z3 = childAt instanceof cpa;
                                            if (z3) {
                                                height += nm.M(8.0f);
                                            }
                                            int i11 = height - gn8Var.c;
                                            if (i11 > childAt.getHeight()) {
                                                kqaVar.scrollBy(0, -(pinnedHeader.getHeight() + i11));
                                                return gn8Var;
                                            }
                                            int height2 = gn8Var.c - kqaVar.getHeight();
                                            if (z3) {
                                                height2 -= nm.M(8.0f);
                                            }
                                            if (height2 >= 0) {
                                                kqaVar.scrollBy(0, childAt.getHeight() + height2);
                                            }
                                        }
                                        return gn8Var;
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
                            if (childAt instanceof cpa) {
                                cpa cpaVar = (cpa) childAt;
                                if (cpaVar.getMessage().j1() == dc7Var.j1()) {
                                    cg0 imageView = cpaVar.getImageView();
                                    photoImage = imageView.getImageReceiver();
                                    imageView.getLocationInWindow(iArr);
                                    linkImageView = photoImage;
                                }
                                linkImageView = imageReceiver;
                            } else {
                                if (childAt instanceof sy2) {
                                    sy2 sy2Var = (sy2) childAt;
                                    dc7 dc7Var2 = (dc7) sy2Var.getParentObject();
                                    if (dc7Var2 != null && dc7Var2.j1() == dc7Var.j1()) {
                                        photoImage = sy2Var.getPhotoImage();
                                        sy2Var.getLocationInWindow(iArr);
                                        linkImageView = photoImage;
                                    }
                                } else if ((childAt instanceof fpa) && (message = (fpaVar = (fpa) childAt).getMessage()) != null && message.j1() == dc7Var.j1()) {
                                    linkImageView = fpaVar.getLinkImageView();
                                    fpaVar.getLocationInWindow(iArr);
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
                if (lraVarArr[i12].y != 0 || i8 < 0 || i9 < 0) {
                    return null;
                }
                int L = nsaVar.n.L(i);
                if (L <= i8) {
                    lraVarArr[i12].s.g1(L, i12);
                    fraVar.O();
                    return null;
                }
                if (L < i9 || i9 < 0) {
                    return null;
                }
                lraVarArr[i12].s.h1(L, i12, true);
                fraVar.O();
                return null;
            }
        }
        return null;
    }
}
