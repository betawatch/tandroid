// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class aka extends ei8 {
    public final /* synthetic */ tla a;

    public aka(tla tlaVar) {
        this.a = tlaVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0116 A[SYNTHETIC] */
    @Override // ei8, ki8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final li8 M(z77 z77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        int i2;
        int i3;
        tia tiaVar;
        z77 message;
        ImageReceiver linkImageView;
        ImageReceiver photoImage;
        View pinnedHeader;
        tla tlaVar = this.a;
        qka qkaVar = tlaVar.s1;
        ea1 ea1Var = tlaVar.I0;
        wka[] wkaVarArr = tlaVar.b0;
        if (z77Var != null) {
            int i4 = 0;
            wka wkaVar = wkaVarArr[0];
            int i5 = wkaVar.y;
            if (i5 == 0 || i5 == 1 || i5 == 3 || i5 == 5) {
                yja yjaVar = wkaVar.h;
                int childCount = yjaVar.getChildCount();
                int i6 = -1;
                int i7 = 0;
                int i8 = -1;
                int i9 = -1;
                while (i7 < childCount) {
                    View childAt = yjaVar.getChildAt(i7);
                    int measuredHeight = wkaVarArr[i4].h.getMeasuredHeight();
                    View view = (View) tlaVar.getParent();
                    if (view != null) {
                        imageReceiver = null;
                        if (tlaVar.getY() + tlaVar.getMeasuredHeight() > view.getMeasuredHeight()) {
                            measuredHeight -= tlaVar.getBottom() - view.getMeasuredHeight();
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
                        if (childAt instanceof wla) {
                            wla wlaVar = (wla) childAt;
                            linkImageView = wlaVar.c;
                            z77 messageObject = wlaVar.getMessageObject();
                            if (messageObject != null) {
                                i3 = i4;
                                if (messageObject.j1() == z77Var.j1()) {
                                    wlaVar.getLocationInWindow(iArr);
                                    iArr[i3] = Math.round(linkImageView.O0) + iArr[i3];
                                    iArr[1] = Math.round(linkImageView.P0) + iArr[1];
                                    if (linkImageView != null) {
                                        li8 li8Var = new li8();
                                        li8Var.b = iArr[i3];
                                        li8Var.c = iArr[1];
                                        li8Var.d = yjaVar;
                                        wka wkaVar2 = wkaVarArr[i3];
                                        li8Var.m = wkaVar2.w;
                                        wkaVar2.h.getLocationInWindow(iArr);
                                        li8Var.n = -iArr[1];
                                        li8Var.a = linkImageView;
                                        li8Var.o = true;
                                        li8Var.h = linkImageView.y();
                                        li8Var.e = li8Var.a.o();
                                        li8Var.d.getLocationInWindow(iArr);
                                        int i10 = i3;
                                        li8Var.j = i10;
                                        li8Var.q = tlaVar.i1[i10].m;
                                        if (ea1Var != null && ea1Var.getVisibility() == 0) {
                                            li8Var.j = pm.M(36.0f) + li8Var.j;
                                        }
                                        if (PhotoViewer.P0(z77Var) && (pinnedHeader = yjaVar.getPinnedHeader()) != null) {
                                            int height = (ea1Var == null || ea1Var.getVisibility() != 0) ? 0 : ea1Var.getHeight() - pm.M(2.5f);
                                            boolean z3 = childAt instanceof qia;
                                            if (z3) {
                                                height += pm.M(8.0f);
                                            }
                                            int i11 = height - li8Var.c;
                                            if (i11 > childAt.getHeight()) {
                                                yjaVar.scrollBy(0, -(pinnedHeader.getHeight() + i11));
                                                return li8Var;
                                            }
                                            int height2 = li8Var.c - yjaVar.getHeight();
                                            if (z3) {
                                                height2 -= pm.M(8.0f);
                                            }
                                            if (height2 >= 0) {
                                                yjaVar.scrollBy(0, childAt.getHeight() + height2);
                                            }
                                        }
                                        return li8Var;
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
                            if (childAt instanceof qia) {
                                qia qiaVar = (qia) childAt;
                                if (qiaVar.getMessage().j1() == z77Var.j1()) {
                                    wf0 imageView = qiaVar.getImageView();
                                    photoImage = imageView.getImageReceiver();
                                    imageView.getLocationInWindow(iArr);
                                    linkImageView = photoImage;
                                }
                                linkImageView = imageReceiver;
                            } else {
                                if (childAt instanceof dx2) {
                                    dx2 dx2Var = (dx2) childAt;
                                    z77 z77Var2 = (z77) dx2Var.getParentObject();
                                    if (z77Var2 != null && z77Var2.j1() == z77Var.j1()) {
                                        photoImage = dx2Var.getPhotoImage();
                                        dx2Var.getLocationInWindow(iArr);
                                        linkImageView = photoImage;
                                    }
                                } else if ((childAt instanceof tia) && (message = (tiaVar = (tia) childAt).getMessage()) != null && message.j1() == z77Var.j1()) {
                                    linkImageView = tiaVar.getLinkImageView();
                                    tiaVar.getLocationInWindow(iArr);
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
                if (wkaVarArr[i12].y != 0 || i8 < 0 || i9 < 0) {
                    return null;
                }
                int L = tlaVar.n.L(i);
                if (L <= i8) {
                    wkaVarArr[i12].s.g1(L, i12);
                    qkaVar.T();
                    return null;
                }
                if (L < i9 || i9 < 0) {
                    return null;
                }
                wkaVarArr[i12].s.h1(L, i12, true);
                qkaVar.T();
                return null;
            }
        }
        return null;
    }
}
