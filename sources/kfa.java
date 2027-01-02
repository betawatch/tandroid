// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class kfa extends kf8 {
    public final /* synthetic */ yga a;

    public kfa(yga ygaVar) {
        this.a = ygaVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0116 A[SYNTHETIC] */
    @Override // kf8, qf8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final rf8 M(n57 n57Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        int i2;
        int i3;
        dea deaVar;
        n57 message;
        ImageReceiver linkImageView;
        ImageReceiver photoImage;
        View pinnedHeader;
        yga ygaVar = this.a;
        zfa zfaVar = ygaVar.s1;
        y91 y91Var = ygaVar.I0;
        ega[] egaVarArr = ygaVar.b0;
        if (n57Var != null) {
            int i4 = 0;
            ega egaVar = egaVarArr[0];
            int i5 = egaVar.y;
            if (i5 == 0 || i5 == 1 || i5 == 3 || i5 == 5) {
                ifa ifaVar = egaVar.h;
                int childCount = ifaVar.getChildCount();
                int i6 = -1;
                int i7 = 0;
                int i8 = -1;
                int i9 = -1;
                while (i7 < childCount) {
                    View childAt = ifaVar.getChildAt(i7);
                    int measuredHeight = egaVarArr[i4].h.getMeasuredHeight();
                    View view = (View) ygaVar.getParent();
                    if (view != null) {
                        imageReceiver = null;
                        if (ygaVar.getY() + ygaVar.getMeasuredHeight() > view.getMeasuredHeight()) {
                            measuredHeight -= ygaVar.getBottom() - view.getMeasuredHeight();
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
                        if (childAt instanceof bha) {
                            bha bhaVar = (bha) childAt;
                            linkImageView = bhaVar.c;
                            n57 messageObject = bhaVar.getMessageObject();
                            if (messageObject != null) {
                                i3 = i4;
                                if (messageObject.j1() == n57Var.j1()) {
                                    bhaVar.getLocationInWindow(iArr);
                                    iArr[i3] = Math.round(linkImageView.O0) + iArr[i3];
                                    iArr[1] = Math.round(linkImageView.P0) + iArr[1];
                                    if (linkImageView != null) {
                                        rf8 rf8Var = new rf8();
                                        rf8Var.b = iArr[i3];
                                        rf8Var.c = iArr[1];
                                        rf8Var.d = ifaVar;
                                        ega egaVar2 = egaVarArr[i3];
                                        rf8Var.m = egaVar2.w;
                                        egaVar2.h.getLocationInWindow(iArr);
                                        rf8Var.n = -iArr[1];
                                        rf8Var.a = linkImageView;
                                        rf8Var.o = true;
                                        rf8Var.h = linkImageView.y();
                                        rf8Var.e = rf8Var.a.o();
                                        rf8Var.d.getLocationInWindow(iArr);
                                        int i10 = i3;
                                        rf8Var.j = i10;
                                        rf8Var.q = ygaVar.i1[i10].m;
                                        if (y91Var != null && y91Var.getVisibility() == 0) {
                                            rf8Var.j = pm.M(36.0f) + rf8Var.j;
                                        }
                                        if (PhotoViewer.Q0(n57Var) && (pinnedHeader = ifaVar.getPinnedHeader()) != null) {
                                            int height = (y91Var == null || y91Var.getVisibility() != 0) ? 0 : y91Var.getHeight() - pm.M(2.5f);
                                            boolean z3 = childAt instanceof aea;
                                            if (z3) {
                                                height += pm.M(8.0f);
                                            }
                                            int i11 = height - rf8Var.c;
                                            if (i11 > childAt.getHeight()) {
                                                ifaVar.scrollBy(0, -(pinnedHeader.getHeight() + i11));
                                                return rf8Var;
                                            }
                                            int height2 = rf8Var.c - ifaVar.getHeight();
                                            if (z3) {
                                                height2 -= pm.M(8.0f);
                                            }
                                            if (height2 >= 0) {
                                                ifaVar.scrollBy(0, childAt.getHeight() + height2);
                                            }
                                        }
                                        return rf8Var;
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
                            if (childAt instanceof aea) {
                                aea aeaVar = (aea) childAt;
                                if (aeaVar.getMessage().j1() == n57Var.j1()) {
                                    vf0 imageView = aeaVar.getImageView();
                                    photoImage = imageView.getImageReceiver();
                                    imageView.getLocationInWindow(iArr);
                                    linkImageView = photoImage;
                                }
                                linkImageView = imageReceiver;
                            } else {
                                if (childAt instanceof ew2) {
                                    ew2 ew2Var = (ew2) childAt;
                                    n57 n57Var2 = (n57) ew2Var.getParentObject();
                                    if (n57Var2 != null && n57Var2.j1() == n57Var.j1()) {
                                        photoImage = ew2Var.getPhotoImage();
                                        ew2Var.getLocationInWindow(iArr);
                                        linkImageView = photoImage;
                                    }
                                } else if ((childAt instanceof dea) && (message = (deaVar = (dea) childAt).getMessage()) != null && message.j1() == n57Var.j1()) {
                                    linkImageView = deaVar.getLinkImageView();
                                    deaVar.getLocationInWindow(iArr);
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
                if (egaVarArr[i12].y != 0 || i8 < 0 || i9 < 0) {
                    return null;
                }
                int L = ygaVar.n.L(i);
                if (L <= i8) {
                    egaVarArr[i12].s.g1(L, i12);
                    zfaVar.Q();
                    return null;
                }
                if (L < i9 || i9 < 0) {
                    return null;
                }
                egaVarArr[i12].s.h1(L, i12, true);
                zfaVar.Q();
                return null;
            }
        }
        return null;
    }
}
