// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class nya extends ws8 {
    public final /* synthetic */ a1b a;

    public nya(a1b a1bVar) {
        this.a = a1bVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0116 A[SYNTHETIC] */
    @Override // ws8, ct8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final dt8 M(qh7 qh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        int i2;
        int i3;
        cxa cxaVar;
        qh7 message;
        ImageReceiver linkImageView;
        ImageReceiver photoImage;
        View pinnedHeader;
        a1b a1bVar = this.a;
        qza qzaVar = a1bVar.s1;
        vya vyaVar = a1bVar.I0;
        wza[] wzaVarArr = a1bVar.b0;
        if (qh7Var != null) {
            int i4 = 0;
            wza wzaVar = wzaVarArr[0];
            int i5 = wzaVar.y;
            if (i5 == 0 || i5 == 1 || i5 == 3 || i5 == 5) {
                kya kyaVar = wzaVar.h;
                int childCount = kyaVar.getChildCount();
                int i6 = -1;
                int i7 = 0;
                int i8 = -1;
                int i9 = -1;
                while (i7 < childCount) {
                    View childAt = kyaVar.getChildAt(i7);
                    int measuredHeight = wzaVarArr[i4].h.getMeasuredHeight();
                    View view = (View) a1bVar.getParent();
                    if (view != null) {
                        imageReceiver = null;
                        if (a1bVar.getY() + a1bVar.getMeasuredHeight() > view.getMeasuredHeight()) {
                            measuredHeight -= a1bVar.getBottom() - view.getMeasuredHeight();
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
                        if (childAt instanceof d1b) {
                            d1b d1bVar = (d1b) childAt;
                            linkImageView = d1bVar.c;
                            qh7 messageObject = d1bVar.getMessageObject();
                            if (messageObject != null) {
                                i3 = i4;
                                if (messageObject.i1() == qh7Var.i1()) {
                                    d1bVar.getLocationInWindow(iArr);
                                    iArr[i3] = Math.round(linkImageView.O0) + iArr[i3];
                                    iArr[1] = Math.round(linkImageView.P0) + iArr[1];
                                    if (linkImageView != null) {
                                        dt8 dt8Var = new dt8();
                                        dt8Var.b = iArr[i3];
                                        dt8Var.c = iArr[1];
                                        dt8Var.d = kyaVar;
                                        wza wzaVar2 = wzaVarArr[i3];
                                        dt8Var.m = wzaVar2.w;
                                        wzaVar2.h.getLocationInWindow(iArr);
                                        dt8Var.n = -iArr[1];
                                        dt8Var.a = linkImageView;
                                        dt8Var.o = true;
                                        dt8Var.h = linkImageView.y();
                                        dt8Var.e = dt8Var.a.o();
                                        dt8Var.d.getLocationInWindow(iArr);
                                        int i10 = i3;
                                        dt8Var.j = i10;
                                        dt8Var.q = a1bVar.i1[i10].m;
                                        if (vyaVar != null && vyaVar.getVisibility() == 0) {
                                            dt8Var.j = cn.M(36.0f) + dt8Var.j;
                                        }
                                        if (PhotoViewer.Q0(qh7Var) && (pinnedHeader = kyaVar.getPinnedHeader()) != null) {
                                            int height = (vyaVar == null || vyaVar.getVisibility() != 0) ? 0 : vyaVar.getHeight() - cn.M(2.5f);
                                            boolean z3 = childAt instanceof zwa;
                                            if (z3) {
                                                height += cn.M(8.0f);
                                            }
                                            int i11 = height - dt8Var.c;
                                            if (i11 > childAt.getHeight()) {
                                                kyaVar.scrollBy(0, -(pinnedHeader.getHeight() + i11));
                                                return dt8Var;
                                            }
                                            int height2 = dt8Var.c - kyaVar.getHeight();
                                            if (z3) {
                                                height2 -= cn.M(8.0f);
                                            }
                                            if (height2 >= 0) {
                                                kyaVar.scrollBy(0, childAt.getHeight() + height2);
                                            }
                                        }
                                        return dt8Var;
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
                            if (childAt instanceof zwa) {
                                zwa zwaVar = (zwa) childAt;
                                if (zwaVar.getMessage().i1() == qh7Var.i1()) {
                                    yg0 imageView = zwaVar.getImageView();
                                    photoImage = imageView.getImageReceiver();
                                    imageView.getLocationInWindow(iArr);
                                    linkImageView = photoImage;
                                }
                                linkImageView = imageReceiver;
                            } else {
                                if (childAt instanceof r13) {
                                    r13 r13Var = (r13) childAt;
                                    qh7 qh7Var2 = (qh7) r13Var.getParentObject();
                                    if (qh7Var2 != null && qh7Var2.i1() == qh7Var.i1()) {
                                        photoImage = r13Var.getPhotoImage();
                                        r13Var.getLocationInWindow(iArr);
                                        linkImageView = photoImage;
                                    }
                                } else if ((childAt instanceof cxa) && (message = (cxaVar = (cxa) childAt).getMessage()) != null && message.i1() == qh7Var.i1()) {
                                    linkImageView = cxaVar.getLinkImageView();
                                    cxaVar.getLocationInWindow(iArr);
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
                if (wzaVarArr[i12].y != 0 || i8 < 0 || i9 < 0) {
                    return null;
                }
                int L = a1bVar.n.L(i);
                if (L <= i8) {
                    wzaVarArr[i12].s.g1(L, i12);
                    qzaVar.N();
                    return null;
                }
                if (L < i9 || i9 < 0) {
                    return null;
                }
                wzaVarArr[i12].s.h1(L, i12, true);
                qzaVar.N();
                return null;
            }
        }
        return null;
    }
}
