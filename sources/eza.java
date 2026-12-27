// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class eza extends st8 {
    public final /* synthetic */ s1b a;

    public eza(s1b s1bVar) {
        this.a = s1bVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0116 A[SYNTHETIC] */
    @Override // st8, yt8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zt8 M(vh7 vh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        int i2;
        int i3;
        uxa uxaVar;
        vh7 message;
        ImageReceiver linkImageView;
        ImageReceiver photoImage;
        View pinnedHeader;
        s1b s1bVar = this.a;
        i0b i0bVar = s1bVar.s1;
        mza mzaVar = s1bVar.I0;
        o0b[] o0bVarArr = s1bVar.b0;
        if (vh7Var != null) {
            int i4 = 0;
            o0b o0bVar = o0bVarArr[0];
            int i5 = o0bVar.y;
            if (i5 == 0 || i5 == 1 || i5 == 3 || i5 == 5) {
                bza bzaVar = o0bVar.h;
                int childCount = bzaVar.getChildCount();
                int i6 = -1;
                int i7 = 0;
                int i8 = -1;
                int i9 = -1;
                while (i7 < childCount) {
                    View childAt = bzaVar.getChildAt(i7);
                    int measuredHeight = o0bVarArr[i4].h.getMeasuredHeight();
                    View view = (View) s1bVar.getParent();
                    if (view != null) {
                        imageReceiver = null;
                        if (s1bVar.getY() + s1bVar.getMeasuredHeight() > view.getMeasuredHeight()) {
                            measuredHeight -= s1bVar.getBottom() - view.getMeasuredHeight();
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
                        if (childAt instanceof v1b) {
                            v1b v1bVar = (v1b) childAt;
                            linkImageView = v1bVar.c;
                            vh7 messageObject = v1bVar.getMessageObject();
                            if (messageObject != null) {
                                i3 = i4;
                                if (messageObject.i1() == vh7Var.i1()) {
                                    v1bVar.getLocationInWindow(iArr);
                                    iArr[i3] = Math.round(linkImageView.O0) + iArr[i3];
                                    iArr[1] = Math.round(linkImageView.P0) + iArr[1];
                                    if (linkImageView != null) {
                                        zt8 zt8Var = new zt8();
                                        zt8Var.b = iArr[i3];
                                        zt8Var.c = iArr[1];
                                        zt8Var.d = bzaVar;
                                        o0b o0bVar2 = o0bVarArr[i3];
                                        zt8Var.m = o0bVar2.w;
                                        o0bVar2.h.getLocationInWindow(iArr);
                                        zt8Var.n = -iArr[1];
                                        zt8Var.a = linkImageView;
                                        zt8Var.o = true;
                                        zt8Var.h = linkImageView.y();
                                        zt8Var.e = zt8Var.a.o();
                                        zt8Var.d.getLocationInWindow(iArr);
                                        int i10 = i3;
                                        zt8Var.j = i10;
                                        zt8Var.q = s1bVar.i1[i10].m;
                                        if (mzaVar != null && mzaVar.getVisibility() == 0) {
                                            zt8Var.j = an.M(36.0f) + zt8Var.j;
                                        }
                                        if (PhotoViewer.Q0(vh7Var) && (pinnedHeader = bzaVar.getPinnedHeader()) != null) {
                                            int height = (mzaVar == null || mzaVar.getVisibility() != 0) ? 0 : mzaVar.getHeight() - an.M(2.5f);
                                            boolean z3 = childAt instanceof rxa;
                                            if (z3) {
                                                height += an.M(8.0f);
                                            }
                                            int i11 = height - zt8Var.c;
                                            if (i11 > childAt.getHeight()) {
                                                bzaVar.scrollBy(0, -(pinnedHeader.getHeight() + i11));
                                                return zt8Var;
                                            }
                                            int height2 = zt8Var.c - bzaVar.getHeight();
                                            if (z3) {
                                                height2 -= an.M(8.0f);
                                            }
                                            if (height2 >= 0) {
                                                bzaVar.scrollBy(0, childAt.getHeight() + height2);
                                            }
                                        }
                                        return zt8Var;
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
                            if (childAt instanceof rxa) {
                                rxa rxaVar = (rxa) childAt;
                                if (rxaVar.getMessage().i1() == vh7Var.i1()) {
                                    vg0 imageView = rxaVar.getImageView();
                                    photoImage = imageView.getImageReceiver();
                                    imageView.getLocationInWindow(iArr);
                                    linkImageView = photoImage;
                                }
                                linkImageView = imageReceiver;
                            } else {
                                if (childAt instanceof l13) {
                                    l13 l13Var = (l13) childAt;
                                    vh7 vh7Var2 = (vh7) l13Var.getParentObject();
                                    if (vh7Var2 != null && vh7Var2.i1() == vh7Var.i1()) {
                                        photoImage = l13Var.getPhotoImage();
                                        l13Var.getLocationInWindow(iArr);
                                        linkImageView = photoImage;
                                    }
                                } else if ((childAt instanceof uxa) && (message = (uxaVar = (uxa) childAt).getMessage()) != null && message.i1() == vh7Var.i1()) {
                                    linkImageView = uxaVar.getLinkImageView();
                                    uxaVar.getLocationInWindow(iArr);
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
                if (o0bVarArr[i12].y != 0 || i8 < 0 || i9 < 0) {
                    return null;
                }
                int L = s1bVar.n.L(i);
                if (L <= i8) {
                    o0bVarArr[i12].s.g1(L, i12);
                    i0bVar.M();
                    return null;
                }
                if (L < i9 || i9 < 0) {
                    return null;
                }
                o0bVarArr[i12].s.h1(L, i12, true);
                i0bVar.M();
                return null;
            }
        }
        return null;
    }
}
