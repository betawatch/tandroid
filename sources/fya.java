// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class fya extends ss8 {
    public final /* synthetic */ t0b a;

    public fya(t0b t0bVar) {
        this.a = t0bVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0116 A[SYNTHETIC] */
    @Override // ss8, ys8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zs8 M(hh7 hh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        int i2;
        int i3;
        uwa uwaVar;
        hh7 message;
        ImageReceiver linkImageView;
        ImageReceiver photoImage;
        View pinnedHeader;
        t0b t0bVar = this.a;
        jza jzaVar = t0bVar.s1;
        nya nyaVar = t0bVar.I0;
        pza[] pzaVarArr = t0bVar.b0;
        if (hh7Var != null) {
            int i4 = 0;
            pza pzaVar = pzaVarArr[0];
            int i5 = pzaVar.y;
            if (i5 == 0 || i5 == 1 || i5 == 3 || i5 == 5) {
                cya cyaVar = pzaVar.h;
                int childCount = cyaVar.getChildCount();
                int i6 = -1;
                int i7 = 0;
                int i8 = -1;
                int i9 = -1;
                while (i7 < childCount) {
                    View childAt = cyaVar.getChildAt(i7);
                    int measuredHeight = pzaVarArr[i4].h.getMeasuredHeight();
                    View view = (View) t0bVar.getParent();
                    if (view != null) {
                        imageReceiver = null;
                        if (t0bVar.getY() + t0bVar.getMeasuredHeight() > view.getMeasuredHeight()) {
                            measuredHeight -= t0bVar.getBottom() - view.getMeasuredHeight();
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
                        if (childAt instanceof w0b) {
                            w0b w0bVar = (w0b) childAt;
                            linkImageView = w0bVar.c;
                            hh7 messageObject = w0bVar.getMessageObject();
                            if (messageObject != null) {
                                i3 = i4;
                                if (messageObject.i1() == hh7Var.i1()) {
                                    w0bVar.getLocationInWindow(iArr);
                                    iArr[i3] = Math.round(linkImageView.O0) + iArr[i3];
                                    iArr[1] = Math.round(linkImageView.P0) + iArr[1];
                                    if (linkImageView != null) {
                                        zs8 zs8Var = new zs8();
                                        zs8Var.b = iArr[i3];
                                        zs8Var.c = iArr[1];
                                        zs8Var.d = cyaVar;
                                        pza pzaVar2 = pzaVarArr[i3];
                                        zs8Var.m = pzaVar2.w;
                                        pzaVar2.h.getLocationInWindow(iArr);
                                        zs8Var.n = -iArr[1];
                                        zs8Var.a = linkImageView;
                                        zs8Var.o = true;
                                        zs8Var.h = linkImageView.y();
                                        zs8Var.e = zs8Var.a.o();
                                        zs8Var.d.getLocationInWindow(iArr);
                                        int i10 = i3;
                                        zs8Var.j = i10;
                                        zs8Var.q = t0bVar.i1[i10].m;
                                        if (nyaVar != null && nyaVar.getVisibility() == 0) {
                                            zs8Var.j = an.M(36.0f) + zs8Var.j;
                                        }
                                        if (PhotoViewer.Q0(hh7Var) && (pinnedHeader = cyaVar.getPinnedHeader()) != null) {
                                            int height = (nyaVar == null || nyaVar.getVisibility() != 0) ? 0 : nyaVar.getHeight() - an.M(2.5f);
                                            boolean z3 = childAt instanceof rwa;
                                            if (z3) {
                                                height += an.M(8.0f);
                                            }
                                            int i11 = height - zs8Var.c;
                                            if (i11 > childAt.getHeight()) {
                                                cyaVar.scrollBy(0, -(pinnedHeader.getHeight() + i11));
                                                return zs8Var;
                                            }
                                            int height2 = zs8Var.c - cyaVar.getHeight();
                                            if (z3) {
                                                height2 -= an.M(8.0f);
                                            }
                                            if (height2 >= 0) {
                                                cyaVar.scrollBy(0, childAt.getHeight() + height2);
                                            }
                                        }
                                        return zs8Var;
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
                            if (childAt instanceof rwa) {
                                rwa rwaVar = (rwa) childAt;
                                if (rwaVar.getMessage().i1() == hh7Var.i1()) {
                                    vg0 imageView = rwaVar.getImageView();
                                    photoImage = imageView.getImageReceiver();
                                    imageView.getLocationInWindow(iArr);
                                    linkImageView = photoImage;
                                }
                                linkImageView = imageReceiver;
                            } else {
                                if (childAt instanceof k13) {
                                    k13 k13Var = (k13) childAt;
                                    hh7 hh7Var2 = (hh7) k13Var.getParentObject();
                                    if (hh7Var2 != null && hh7Var2.i1() == hh7Var.i1()) {
                                        photoImage = k13Var.getPhotoImage();
                                        k13Var.getLocationInWindow(iArr);
                                        linkImageView = photoImage;
                                    }
                                } else if ((childAt instanceof uwa) && (message = (uwaVar = (uwa) childAt).getMessage()) != null && message.i1() == hh7Var.i1()) {
                                    linkImageView = uwaVar.getLinkImageView();
                                    uwaVar.getLocationInWindow(iArr);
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
                if (pzaVarArr[i12].y != 0 || i8 < 0 || i9 < 0) {
                    return null;
                }
                int L = t0bVar.n.L(i);
                if (L <= i8) {
                    pzaVarArr[i12].s.g1(L, i12);
                    jzaVar.M();
                    return null;
                }
                if (L < i9 || i9 < 0) {
                    return null;
                }
                pzaVarArr[i12].s.h1(L, i12, true);
                jzaVar.M();
                return null;
            }
        }
        return null;
    }
}
