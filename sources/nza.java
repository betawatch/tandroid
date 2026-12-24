// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class nza extends wt8 {
    public final /* synthetic */ a2b a;

    public nza(a2b a2bVar) {
        this.a = a2bVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0116 A[SYNTHETIC] */
    @Override // wt8, cu8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final du8 M(fi7 fi7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        int i2;
        int i3;
        dya dyaVar;
        fi7 message;
        ImageReceiver linkImageView;
        ImageReceiver photoImage;
        View pinnedHeader;
        a2b a2bVar = this.a;
        q0b q0bVar = a2bVar.s1;
        vza vzaVar = a2bVar.I0;
        w0b[] w0bVarArr = a2bVar.b0;
        if (fi7Var != null) {
            int i4 = 0;
            w0b w0bVar = w0bVarArr[0];
            int i5 = w0bVar.y;
            if (i5 == 0 || i5 == 1 || i5 == 3 || i5 == 5) {
                kza kzaVar = w0bVar.h;
                int childCount = kzaVar.getChildCount();
                int i6 = -1;
                int i7 = 0;
                int i8 = -1;
                int i9 = -1;
                while (i7 < childCount) {
                    View childAt = kzaVar.getChildAt(i7);
                    int measuredHeight = w0bVarArr[i4].h.getMeasuredHeight();
                    View view = (View) a2bVar.getParent();
                    if (view != null) {
                        imageReceiver = null;
                        if (a2bVar.getY() + a2bVar.getMeasuredHeight() > view.getMeasuredHeight()) {
                            measuredHeight -= a2bVar.getBottom() - view.getMeasuredHeight();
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
                        if (childAt instanceof d2b) {
                            d2b d2bVar = (d2b) childAt;
                            linkImageView = d2bVar.c;
                            fi7 messageObject = d2bVar.getMessageObject();
                            if (messageObject != null) {
                                i3 = i4;
                                if (messageObject.i1() == fi7Var.i1()) {
                                    d2bVar.getLocationInWindow(iArr);
                                    iArr[i3] = Math.round(linkImageView.O0) + iArr[i3];
                                    iArr[1] = Math.round(linkImageView.P0) + iArr[1];
                                    if (linkImageView != null) {
                                        du8 du8Var = new du8();
                                        du8Var.b = iArr[i3];
                                        du8Var.c = iArr[1];
                                        du8Var.d = kzaVar;
                                        w0b w0bVar2 = w0bVarArr[i3];
                                        du8Var.m = w0bVar2.w;
                                        w0bVar2.h.getLocationInWindow(iArr);
                                        du8Var.n = -iArr[1];
                                        du8Var.a = linkImageView;
                                        du8Var.o = true;
                                        du8Var.h = linkImageView.y();
                                        du8Var.e = du8Var.a.o();
                                        du8Var.d.getLocationInWindow(iArr);
                                        int i10 = i3;
                                        du8Var.j = i10;
                                        du8Var.q = a2bVar.i1[i10].m;
                                        if (vzaVar != null && vzaVar.getVisibility() == 0) {
                                            du8Var.j = cn.M(36.0f) + du8Var.j;
                                        }
                                        if (PhotoViewer.Q0(fi7Var) && (pinnedHeader = kzaVar.getPinnedHeader()) != null) {
                                            int height = (vzaVar == null || vzaVar.getVisibility() != 0) ? 0 : vzaVar.getHeight() - cn.M(2.5f);
                                            boolean z3 = childAt instanceof aya;
                                            if (z3) {
                                                height += cn.M(8.0f);
                                            }
                                            int i11 = height - du8Var.c;
                                            if (i11 > childAt.getHeight()) {
                                                kzaVar.scrollBy(0, -(pinnedHeader.getHeight() + i11));
                                                return du8Var;
                                            }
                                            int height2 = du8Var.c - kzaVar.getHeight();
                                            if (z3) {
                                                height2 -= cn.M(8.0f);
                                            }
                                            if (height2 >= 0) {
                                                kzaVar.scrollBy(0, childAt.getHeight() + height2);
                                            }
                                        }
                                        return du8Var;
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
                            if (childAt instanceof aya) {
                                aya ayaVar = (aya) childAt;
                                if (ayaVar.getMessage().i1() == fi7Var.i1()) {
                                    yg0 imageView = ayaVar.getImageView();
                                    photoImage = imageView.getImageReceiver();
                                    imageView.getLocationInWindow(iArr);
                                    linkImageView = photoImage;
                                }
                                linkImageView = imageReceiver;
                            } else {
                                if (childAt instanceof t13) {
                                    t13 t13Var = (t13) childAt;
                                    fi7 fi7Var2 = (fi7) t13Var.getParentObject();
                                    if (fi7Var2 != null && fi7Var2.i1() == fi7Var.i1()) {
                                        photoImage = t13Var.getPhotoImage();
                                        t13Var.getLocationInWindow(iArr);
                                        linkImageView = photoImage;
                                    }
                                } else if ((childAt instanceof dya) && (message = (dyaVar = (dya) childAt).getMessage()) != null && message.i1() == fi7Var.i1()) {
                                    linkImageView = dyaVar.getLinkImageView();
                                    dyaVar.getLocationInWindow(iArr);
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
                if (w0bVarArr[i12].y != 0 || i8 < 0 || i9 < 0) {
                    return null;
                }
                int L = a2bVar.n.L(i);
                if (L <= i8) {
                    w0bVarArr[i12].s.g1(L, i12);
                    q0bVar.N();
                    return null;
                }
                if (L < i9 || i9 < 0) {
                    return null;
                }
                w0bVarArr[i12].s.h1(L, i12, true);
                q0bVar.N();
                return null;
            }
        }
        return null;
    }
}
