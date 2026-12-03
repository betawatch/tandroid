// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ama extends bi8 {
    public final /* synthetic */ uoa a;

    public ama(uoa uoaVar) {
        this.a = uoaVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0116 A[SYNTHETIC] */
    @Override // bi8, hi8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ii8 M(t87 t87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        int i2;
        int i3;
        rka rkaVar;
        t87 message;
        ImageReceiver linkImageView;
        ImageReceiver photoImage;
        View pinnedHeader;
        uoa uoaVar = this.a;
        ina inaVar = uoaVar.G1;
        mma mmaVar = uoaVar.U0;
        ona[] onaVarArr = uoaVar.n0;
        if (t87Var != null) {
            int i4 = 0;
            ona onaVar = onaVarArr[0];
            int i5 = onaVar.F;
            if (i5 == 0 || i5 == 1 || i5 == 3 || i5 == 5) {
                yla ylaVar = onaVar.h;
                int childCount = ylaVar.getChildCount();
                int i6 = -1;
                int i7 = 0;
                int i8 = -1;
                int i9 = -1;
                while (i7 < childCount) {
                    View childAt = ylaVar.getChildAt(i7);
                    int measuredHeight = onaVarArr[i4].h.getMeasuredHeight();
                    View view = (View) uoaVar.getParent();
                    if (view != null) {
                        imageReceiver = null;
                        if (uoaVar.getY() + uoaVar.getMeasuredHeight() > view.getMeasuredHeight()) {
                            measuredHeight -= uoaVar.getBottom() - view.getMeasuredHeight();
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
                        if (childAt instanceof yoa) {
                            yoa yoaVar = (yoa) childAt;
                            linkImageView = yoaVar.c;
                            t87 messageObject = yoaVar.getMessageObject();
                            if (messageObject != null) {
                                i3 = i4;
                                if (messageObject.e1() == t87Var.e1()) {
                                    yoaVar.getLocationInWindow(iArr);
                                    iArr[i3] = Math.round(linkImageView.L0) + iArr[i3];
                                    iArr[1] = Math.round(linkImageView.M0) + iArr[1];
                                    if (linkImageView != null) {
                                        ii8 ii8Var = new ii8();
                                        ii8Var.b = iArr[i3];
                                        ii8Var.c = iArr[1];
                                        ii8Var.d = ylaVar;
                                        ona onaVar2 = onaVarArr[i3];
                                        ii8Var.m = onaVar2.y;
                                        onaVar2.h.getLocationInWindow(iArr);
                                        ii8Var.n = -iArr[1];
                                        ii8Var.a = linkImageView;
                                        ii8Var.o = true;
                                        ii8Var.h = linkImageView.z();
                                        ii8Var.e = ii8Var.a.p();
                                        ii8Var.d.getLocationInWindow(iArr);
                                        int i10 = i3;
                                        ii8Var.j = i10;
                                        ii8Var.q = uoaVar.w1[i10].m;
                                        if (mmaVar != null && mmaVar.getVisibility() == 0) {
                                            ii8Var.j = ol.M(36.0f) + ii8Var.j;
                                        }
                                        if (PhotoViewer.P0(t87Var) && (pinnedHeader = ylaVar.getPinnedHeader()) != null) {
                                            int height = (mmaVar == null || mmaVar.getVisibility() != 0) ? 0 : mmaVar.getHeight() - ol.M(2.5f);
                                            boolean z3 = childAt instanceof oka;
                                            if (z3) {
                                                height += ol.M(8.0f);
                                            }
                                            int i11 = height - ii8Var.c;
                                            if (i11 > childAt.getHeight()) {
                                                ylaVar.scrollBy(0, -(pinnedHeader.getHeight() + i11));
                                                return ii8Var;
                                            }
                                            int height2 = ii8Var.c - ylaVar.getHeight();
                                            if (z3) {
                                                height2 -= ol.M(8.0f);
                                            }
                                            if (height2 >= 0) {
                                                ylaVar.scrollBy(0, childAt.getHeight() + height2);
                                            }
                                        }
                                        return ii8Var;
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
                            if (childAt instanceof oka) {
                                oka okaVar = (oka) childAt;
                                if (okaVar.getMessage().e1() == t87Var.e1()) {
                                    af0 imageView = okaVar.getImageView();
                                    photoImage = imageView.getImageReceiver();
                                    imageView.getLocationInWindow(iArr);
                                    linkImageView = photoImage;
                                }
                                linkImageView = imageReceiver;
                            } else {
                                if (childAt instanceof sy2) {
                                    sy2 sy2Var = (sy2) childAt;
                                    t87 t87Var2 = (t87) sy2Var.getParentObject();
                                    if (t87Var2 != null && t87Var2.e1() == t87Var.e1()) {
                                        photoImage = sy2Var.getPhotoImage();
                                        sy2Var.getLocationInWindow(iArr);
                                        linkImageView = photoImage;
                                    }
                                } else if ((childAt instanceof rka) && (message = (rkaVar = (rka) childAt).getMessage()) != null && message.e1() == t87Var.e1()) {
                                    linkImageView = rkaVar.getLinkImageView();
                                    rkaVar.getLocationInWindow(iArr);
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
                if (onaVarArr[i12].F != 0 || i8 < 0 || i9 < 0) {
                    return null;
                }
                int L = uoaVar.K.L(i);
                if (L <= i8) {
                    onaVarArr[i12].x.g1(L, i12);
                    inaVar.K();
                    return null;
                }
                if (L < i9 || i9 < 0) {
                    return null;
                }
                onaVarArr[i12].x.h1(L, i12, true);
                inaVar.K();
                return null;
            }
        }
        return null;
    }
}
