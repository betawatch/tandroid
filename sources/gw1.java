// default package

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gw1 extends ss8 {
    public final ArrayList a;
    public final int[] b = new int[2];
    public final /* synthetic */ qx1 c;

    public gw1(qx1 qx1Var, ArrayList arrayList) {
        this.c = qx1Var;
        this.a = arrayList;
    }

    @Override // ss8, ys8
    public final zs8 M(hh7 hh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        char c;
        char c2;
        ImageReceiver imageReceiver;
        vf2 vf2Var;
        hh7 messageObject;
        n1a n1aVar;
        TL_iv.PageBlock pageBlock;
        ImageReceiver imageReceiver2;
        gw1 gw1Var = this;
        qx1 qx1Var = gw1Var.c;
        if (qx1Var.E0 == null || i < 0) {
            return null;
        }
        ArrayList arrayList = gw1Var.a;
        if (i >= arrayList.size()) {
            return null;
        }
        TL_iv.PageBlock pageBlock2 = (TL_iv.PageBlock) arrayList.get(i);
        int childCount = qx1Var.E0.getChildCount();
        int i2 = 0;
        while (i2 < childCount) {
            View childAt = qx1Var.E0.getChildAt(i2);
            boolean z3 = childAt instanceof vf2;
            int[] iArr = gw1Var.b;
            if (!z3 || (messageObject = (vf2Var = (vf2) childAt).getMessageObject()) == null || (n1aVar = messageObject.z2) == null) {
                c = 0;
                c2 = 1;
                imageReceiver = null;
            } else {
                int[] iArr2 = new int[2];
                ArrayList arrayList2 = n1aVar.g;
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList2.size()) {
                        c = 0;
                        c2 = 1;
                        imageReceiver = null;
                        break;
                    }
                    j0a j0aVar = (j0a) arrayList2.get(i3);
                    if (j0aVar instanceof w0a) {
                        w0a w0aVar = (w0a) j0aVar;
                        pageBlock = w0aVar.w0;
                        imageReceiver2 = w0aVar.d0;
                    } else if (j0aVar instanceof i1a) {
                        i1a i1aVar = (i1a) j0aVar;
                        TL_iv.pageBlockVideo pageblockvideo = i1aVar.w0;
                        imageReceiver2 = i1aVar.d0;
                        pageBlock = pageblockvideo;
                    } else if (j0aVar instanceof o0a) {
                        ArrayList arrayList3 = ((o0a) j0aVar).d0;
                        int size = arrayList3.size();
                        c = 0;
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj = arrayList3.get(i4);
                            i4++;
                            c2 = 1;
                            d0a d0aVar = (d0a) obj;
                            if (d0aVar.b == pageBlock2) {
                                Rect rect = j0aVar.b;
                                iArr2[0] = rect.left;
                                iArr2[1] = j0aVar.Z + rect.top;
                                imageReceiver = d0aVar.c;
                                break;
                            }
                        }
                        i3++;
                    } else {
                        c = 0;
                        c2 = 1;
                        if (j0aVar instanceof a1a) {
                            a1a a1aVar = (a1a) j0aVar;
                            ArrayList arrayList4 = a1aVar.d0;
                            int i5 = a1aVar.g0;
                            if (i5 >= 0 && i5 < arrayList4.size() && ((d0a) arrayList4.get(i5)).b == pageBlock2) {
                                Rect rect2 = j0aVar.b;
                                iArr2[0] = rect2.left;
                                iArr2[1] = j0aVar.Z + rect2.top;
                                imageReceiver = ((d0a) arrayList4.get(i5)).c;
                                break;
                            }
                            i3++;
                        } else {
                            pageBlock = null;
                            imageReceiver2 = null;
                            if (pageBlock == pageBlock2 && imageReceiver2 != null) {
                                Rect rect3 = j0aVar.b;
                                iArr2[c] = rect3.left;
                                iArr2[c2] = j0aVar.Z + rect3.top;
                                imageReceiver = imageReceiver2;
                                break;
                            }
                            i3++;
                        }
                    }
                    c = 0;
                    c2 = 1;
                    if (pageBlock == pageBlock2) {
                        Rect rect32 = j0aVar.b;
                        iArr2[c] = rect32.left;
                        iArr2[c2] = j0aVar.Z + rect32.top;
                        imageReceiver = imageReceiver2;
                        break;
                    }
                    continue;
                    i3++;
                }
                if (imageReceiver != null) {
                    childAt.getLocationInWindow(iArr);
                    iArr[c] = vf2Var.getTextX() + iArr2[c] + iArr[c];
                    iArr[c2] = vf2Var.getTextY() + iArr2[c2] + iArr[c2];
                }
            }
            if (imageReceiver != null) {
                zs8 zs8Var = new zs8();
                zs8Var.b = iArr[c];
                zs8Var.c = iArr[c2];
                zs8Var.d = qx1Var.E0;
                zs8Var.a = imageReceiver;
                zs8Var.e = imageReceiver.o();
                zs8Var.h = imageReceiver.y();
                zs8Var.j = (int) ((qx1Var.Y9 - qx1Var.aa) - an.M(4.0f));
                zs8Var.i = (int) (qx1Var.C7(v3e.c) + qx1Var.w.d() + an.M(9.0f) + qx1Var.kb + qx1Var.Jd);
                return zs8Var;
            }
            i2++;
            gw1Var = this;
        }
        return null;
    }
}
