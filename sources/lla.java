// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class lla extends lh8 {
    public final /* synthetic */ foa a;

    public lla(foa foaVar) {
        this.a = foaVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0116 A[SYNTHETIC] */
    @Override // lh8, rh8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final sh8 M(z77 z77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        int i2;
        int i3;
        bka bkaVar;
        z77 message;
        ImageReceiver linkImageView;
        ImageReceiver photoImage;
        View pinnedHeader;
        foa foaVar = this.a;
        tma tmaVar = foaVar.G1;
        xla xlaVar = foaVar.U0;
        zma[] zmaVarArr = foaVar.n0;
        if (z77Var != null) {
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
                    View view = (View) foaVar.getParent();
                    if (view != null) {
                        imageReceiver = null;
                        if (foaVar.getY() + foaVar.getMeasuredHeight() > view.getMeasuredHeight()) {
                            measuredHeight -= foaVar.getBottom() - view.getMeasuredHeight();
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
                        if (childAt instanceof joa) {
                            joa joaVar = (joa) childAt;
                            linkImageView = joaVar.c;
                            z77 messageObject = joaVar.getMessageObject();
                            if (messageObject != null) {
                                i3 = i4;
                                if (messageObject.e1() == z77Var.e1()) {
                                    joaVar.getLocationInWindow(iArr);
                                    iArr[i3] = Math.round(linkImageView.L0) + iArr[i3];
                                    iArr[1] = Math.round(linkImageView.M0) + iArr[1];
                                    if (linkImageView != null) {
                                        sh8 sh8Var = new sh8();
                                        sh8Var.b = iArr[i3];
                                        sh8Var.c = iArr[1];
                                        sh8Var.d = jlaVar;
                                        zma zmaVar2 = zmaVarArr[i3];
                                        sh8Var.m = zmaVar2.y;
                                        zmaVar2.h.getLocationInWindow(iArr);
                                        sh8Var.n = -iArr[1];
                                        sh8Var.a = linkImageView;
                                        sh8Var.o = true;
                                        sh8Var.h = linkImageView.z();
                                        sh8Var.e = sh8Var.a.p();
                                        sh8Var.d.getLocationInWindow(iArr);
                                        int i10 = i3;
                                        sh8Var.j = i10;
                                        sh8Var.q = foaVar.w1[i10].m;
                                        if (xlaVar != null && xlaVar.getVisibility() == 0) {
                                            sh8Var.j = gl.M(36.0f) + sh8Var.j;
                                        }
                                        if (PhotoViewer.P0(z77Var) && (pinnedHeader = jlaVar.getPinnedHeader()) != null) {
                                            int height = (xlaVar == null || xlaVar.getVisibility() != 0) ? 0 : xlaVar.getHeight() - gl.M(2.5f);
                                            boolean z3 = childAt instanceof yja;
                                            if (z3) {
                                                height += gl.M(8.0f);
                                            }
                                            int i11 = height - sh8Var.c;
                                            if (i11 > childAt.getHeight()) {
                                                jlaVar.scrollBy(0, -(pinnedHeader.getHeight() + i11));
                                                return sh8Var;
                                            }
                                            int height2 = sh8Var.c - jlaVar.getHeight();
                                            if (z3) {
                                                height2 -= gl.M(8.0f);
                                            }
                                            if (height2 >= 0) {
                                                jlaVar.scrollBy(0, childAt.getHeight() + height2);
                                            }
                                        }
                                        return sh8Var;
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
                            if (childAt instanceof yja) {
                                yja yjaVar = (yja) childAt;
                                if (yjaVar.getMessage().e1() == z77Var.e1()) {
                                    ne0 imageView = yjaVar.getImageView();
                                    photoImage = imageView.getImageReceiver();
                                    imageView.getLocationInWindow(iArr);
                                    linkImageView = photoImage;
                                }
                                linkImageView = imageReceiver;
                            } else {
                                if (childAt instanceof zx2) {
                                    zx2 zx2Var = (zx2) childAt;
                                    z77 z77Var2 = (z77) zx2Var.getParentObject();
                                    if (z77Var2 != null && z77Var2.e1() == z77Var.e1()) {
                                        photoImage = zx2Var.getPhotoImage();
                                        zx2Var.getLocationInWindow(iArr);
                                        linkImageView = photoImage;
                                    }
                                } else if ((childAt instanceof bka) && (message = (bkaVar = (bka) childAt).getMessage()) != null && message.e1() == z77Var.e1()) {
                                    linkImageView = bkaVar.getLinkImageView();
                                    bkaVar.getLocationInWindow(iArr);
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
                int L = foaVar.K.L(i);
                if (L <= i8) {
                    zmaVarArr[i12].x.g1(L, i12);
                    tmaVar.J();
                    return null;
                }
                if (L < i9 || i9 < 0) {
                    return null;
                }
                zmaVarArr[i12].x.h1(L, i12, true);
                tmaVar.J();
                return null;
            }
        }
        return null;
    }
}
