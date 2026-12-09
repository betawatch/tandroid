// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class qoa extends xk8 {
    public final /* synthetic */ kra a;

    public qoa(kra kraVar) {
        this.a = kraVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0116 A[SYNTHETIC] */
    @Override // xk8, dl8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final el8 M(pa7 pa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        int i2;
        int i3;
        gna gnaVar;
        pa7 message;
        ImageReceiver linkImageView;
        ImageReceiver photoImage;
        View pinnedHeader;
        kra kraVar = this.a;
        ypa ypaVar = kraVar.G1;
        cpa cpaVar = kraVar.U0;
        eqa[] eqaVarArr = kraVar.n0;
        if (pa7Var != null) {
            int i4 = 0;
            eqa eqaVar = eqaVarArr[0];
            int i5 = eqaVar.F;
            if (i5 == 0 || i5 == 1 || i5 == 3 || i5 == 5) {
                ooa ooaVar = eqaVar.h;
                int childCount = ooaVar.getChildCount();
                int i6 = -1;
                int i7 = 0;
                int i8 = -1;
                int i9 = -1;
                while (i7 < childCount) {
                    View childAt = ooaVar.getChildAt(i7);
                    int measuredHeight = eqaVarArr[i4].h.getMeasuredHeight();
                    View view = (View) kraVar.getParent();
                    if (view != null) {
                        imageReceiver = null;
                        if (kraVar.getY() + kraVar.getMeasuredHeight() > view.getMeasuredHeight()) {
                            measuredHeight -= kraVar.getBottom() - view.getMeasuredHeight();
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
                        if (childAt instanceof ora) {
                            ora oraVar = (ora) childAt;
                            linkImageView = oraVar.c;
                            pa7 messageObject = oraVar.getMessageObject();
                            if (messageObject != null) {
                                i3 = i4;
                                if (messageObject.f1() == pa7Var.f1()) {
                                    oraVar.getLocationInWindow(iArr);
                                    iArr[i3] = Math.round(linkImageView.L0) + iArr[i3];
                                    iArr[1] = Math.round(linkImageView.M0) + iArr[1];
                                    if (linkImageView != null) {
                                        el8 el8Var = new el8();
                                        el8Var.b = iArr[i3];
                                        el8Var.c = iArr[1];
                                        el8Var.d = ooaVar;
                                        eqa eqaVar2 = eqaVarArr[i3];
                                        el8Var.m = eqaVar2.y;
                                        eqaVar2.h.getLocationInWindow(iArr);
                                        el8Var.n = -iArr[1];
                                        el8Var.a = linkImageView;
                                        el8Var.o = true;
                                        el8Var.h = linkImageView.z();
                                        el8Var.e = el8Var.a.p();
                                        el8Var.d.getLocationInWindow(iArr);
                                        int i10 = i3;
                                        el8Var.j = i10;
                                        el8Var.q = kraVar.w1[i10].m;
                                        if (cpaVar != null && cpaVar.getVisibility() == 0) {
                                            el8Var.j = bm.M(36.0f) + el8Var.j;
                                        }
                                        if (PhotoViewer.P0(pa7Var) && (pinnedHeader = ooaVar.getPinnedHeader()) != null) {
                                            int height = (cpaVar == null || cpaVar.getVisibility() != 0) ? 0 : cpaVar.getHeight() - bm.M(2.5f);
                                            boolean z3 = childAt instanceof dna;
                                            if (z3) {
                                                height += bm.M(8.0f);
                                            }
                                            int i11 = height - el8Var.c;
                                            if (i11 > childAt.getHeight()) {
                                                ooaVar.scrollBy(0, -(pinnedHeader.getHeight() + i11));
                                                return el8Var;
                                            }
                                            int height2 = el8Var.c - ooaVar.getHeight();
                                            if (z3) {
                                                height2 -= bm.M(8.0f);
                                            }
                                            if (height2 >= 0) {
                                                ooaVar.scrollBy(0, childAt.getHeight() + height2);
                                            }
                                        }
                                        return el8Var;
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
                            if (childAt instanceof dna) {
                                dna dnaVar = (dna) childAt;
                                if (dnaVar.getMessage().f1() == pa7Var.f1()) {
                                    lf0 imageView = dnaVar.getImageView();
                                    photoImage = imageView.getImageReceiver();
                                    imageView.getLocationInWindow(iArr);
                                    linkImageView = photoImage;
                                }
                                linkImageView = imageReceiver;
                            } else {
                                if (childAt instanceof cz2) {
                                    cz2 cz2Var = (cz2) childAt;
                                    pa7 pa7Var2 = (pa7) cz2Var.getParentObject();
                                    if (pa7Var2 != null && pa7Var2.f1() == pa7Var.f1()) {
                                        photoImage = cz2Var.getPhotoImage();
                                        cz2Var.getLocationInWindow(iArr);
                                        linkImageView = photoImage;
                                    }
                                } else if ((childAt instanceof gna) && (message = (gnaVar = (gna) childAt).getMessage()) != null && message.f1() == pa7Var.f1()) {
                                    linkImageView = gnaVar.getLinkImageView();
                                    gnaVar.getLocationInWindow(iArr);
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
                eqa eqaVar3 = eqaVarArr[i12];
                if (eqaVar3.F != 0 || i8 < 0 || i9 < 0) {
                    return null;
                }
                int i13 = kraVar.K.f.w1[i12].m + i;
                if (i13 <= i8) {
                    eqaVar3.x.g1(i13, i12);
                    ypaVar.K();
                    return null;
                }
                if (i13 < i9 || i9 < 0) {
                    return null;
                }
                eqaVar3.x.h1(i13, i12, true);
                ypaVar.K();
                return null;
            }
        }
        return null;
    }
}
