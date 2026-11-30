// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class fka extends gg8 {
    public final /* synthetic */ yma a;

    public fka(yma ymaVar) {
        this.a = ymaVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0116 A[SYNTHETIC] */
    @Override // gg8, mg8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ng8 M(a77 a77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        int i2;
        int i3;
        via viaVar;
        a77 message;
        ImageReceiver linkImageView;
        ImageReceiver photoImage;
        View pinnedHeader;
        yma ymaVar = this.a;
        nla nlaVar = ymaVar.G1;
        rka rkaVar = ymaVar.U0;
        tla[] tlaVarArr = ymaVar.n0;
        if (a77Var != null) {
            int i4 = 0;
            tla tlaVar = tlaVarArr[0];
            int i5 = tlaVar.F;
            if (i5 == 0 || i5 == 1 || i5 == 3 || i5 == 5) {
                dka dkaVar = tlaVar.h;
                int childCount = dkaVar.getChildCount();
                int i6 = -1;
                int i7 = 0;
                int i8 = -1;
                int i9 = -1;
                while (i7 < childCount) {
                    View childAt = dkaVar.getChildAt(i7);
                    int measuredHeight = tlaVarArr[i4].h.getMeasuredHeight();
                    View view = (View) ymaVar.getParent();
                    if (view != null) {
                        imageReceiver = null;
                        if (ymaVar.getY() + ymaVar.getMeasuredHeight() > view.getMeasuredHeight()) {
                            measuredHeight -= ymaVar.getBottom() - view.getMeasuredHeight();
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
                        if (childAt instanceof cna) {
                            cna cnaVar = (cna) childAt;
                            linkImageView = cnaVar.c;
                            a77 messageObject = cnaVar.getMessageObject();
                            if (messageObject != null) {
                                i3 = i4;
                                if (messageObject.e1() == a77Var.e1()) {
                                    cnaVar.getLocationInWindow(iArr);
                                    iArr[i3] = Math.round(linkImageView.L0) + iArr[i3];
                                    iArr[1] = Math.round(linkImageView.M0) + iArr[1];
                                    if (linkImageView != null) {
                                        ng8 ng8Var = new ng8();
                                        ng8Var.b = iArr[i3];
                                        ng8Var.c = iArr[1];
                                        ng8Var.d = dkaVar;
                                        tla tlaVar2 = tlaVarArr[i3];
                                        ng8Var.m = tlaVar2.y;
                                        tlaVar2.h.getLocationInWindow(iArr);
                                        ng8Var.n = -iArr[1];
                                        ng8Var.a = linkImageView;
                                        ng8Var.o = true;
                                        ng8Var.h = linkImageView.z();
                                        ng8Var.e = ng8Var.a.p();
                                        ng8Var.d.getLocationInWindow(iArr);
                                        int i10 = i3;
                                        ng8Var.j = i10;
                                        ng8Var.q = ymaVar.w1[i10].m;
                                        if (rkaVar != null && rkaVar.getVisibility() == 0) {
                                            ng8Var.j = hl.M(36.0f) + ng8Var.j;
                                        }
                                        if (PhotoViewer.P0(a77Var) && (pinnedHeader = dkaVar.getPinnedHeader()) != null) {
                                            int height = (rkaVar == null || rkaVar.getVisibility() != 0) ? 0 : rkaVar.getHeight() - hl.M(2.5f);
                                            boolean z3 = childAt instanceof sia;
                                            if (z3) {
                                                height += hl.M(8.0f);
                                            }
                                            int i11 = height - ng8Var.c;
                                            if (i11 > childAt.getHeight()) {
                                                dkaVar.scrollBy(0, -(pinnedHeader.getHeight() + i11));
                                                return ng8Var;
                                            }
                                            int height2 = ng8Var.c - dkaVar.getHeight();
                                            if (z3) {
                                                height2 -= hl.M(8.0f);
                                            }
                                            if (height2 >= 0) {
                                                dkaVar.scrollBy(0, childAt.getHeight() + height2);
                                            }
                                        }
                                        return ng8Var;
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
                            if (childAt instanceof sia) {
                                sia siaVar = (sia) childAt;
                                if (siaVar.getMessage().e1() == a77Var.e1()) {
                                    de0 imageView = siaVar.getImageView();
                                    photoImage = imageView.getImageReceiver();
                                    imageView.getLocationInWindow(iArr);
                                    linkImageView = photoImage;
                                }
                                linkImageView = imageReceiver;
                            } else {
                                if (childAt instanceof gx2) {
                                    gx2 gx2Var = (gx2) childAt;
                                    a77 a77Var2 = (a77) gx2Var.getParentObject();
                                    if (a77Var2 != null && a77Var2.e1() == a77Var.e1()) {
                                        photoImage = gx2Var.getPhotoImage();
                                        gx2Var.getLocationInWindow(iArr);
                                        linkImageView = photoImage;
                                    }
                                } else if ((childAt instanceof via) && (message = (viaVar = (via) childAt).getMessage()) != null && message.e1() == a77Var.e1()) {
                                    linkImageView = viaVar.getLinkImageView();
                                    viaVar.getLocationInWindow(iArr);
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
                if (tlaVarArr[i12].F != 0 || i8 < 0 || i9 < 0) {
                    return null;
                }
                int L = ymaVar.K.L(i);
                if (L <= i8) {
                    tlaVarArr[i12].x.g1(L, i12);
                    nlaVar.H();
                    return null;
                }
                if (L < i9 || i9 < 0) {
                    return null;
                }
                tlaVarArr[i12].x.h1(L, i12, true);
                nlaVar.H();
                return null;
            }
        }
        return null;
    }
}
