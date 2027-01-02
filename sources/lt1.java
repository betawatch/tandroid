// default package

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class lt1 extends kf8 {
    public final ArrayList a;
    public final int[] b = new int[2];
    public final /* synthetic */ ku1 c;

    public lt1(ku1 ku1Var, ArrayList arrayList) {
        this.c = ku1Var;
        this.a = arrayList;
    }

    @Override // kf8, qf8
    public final rf8 M(n57 n57Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        char c;
        char c2;
        ImageReceiver imageReceiver;
        nb2 nb2Var;
        n57 messageObject;
        al9 al9Var;
        oic oicVar;
        ImageReceiver imageReceiver2;
        lt1 lt1Var = this;
        ku1 ku1Var = lt1Var.c;
        if (ku1Var.E0 == null || i < 0) {
            return null;
        }
        ArrayList arrayList = lt1Var.a;
        if (i >= arrayList.size()) {
            return null;
        }
        oic oicVar2 = (oic) arrayList.get(i);
        int childCount = ku1Var.E0.getChildCount();
        int i2 = 0;
        while (i2 < childCount) {
            View childAt = ku1Var.E0.getChildAt(i2);
            boolean z3 = childAt instanceof nb2;
            int[] iArr = lt1Var.b;
            if (!z3 || (messageObject = (nb2Var = (nb2) childAt).getMessageObject()) == null || (al9Var = messageObject.z2) == null) {
                c = 0;
                c2 = 1;
                imageReceiver = null;
            } else {
                int[] iArr2 = new int[2];
                ArrayList arrayList2 = al9Var.g;
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList2.size()) {
                        c = 0;
                        c2 = 1;
                        imageReceiver = null;
                        break;
                    }
                    wj9 wj9Var = (wj9) arrayList2.get(i3);
                    if (wj9Var instanceof jk9) {
                        jk9 jk9Var = (jk9) wj9Var;
                        oicVar = jk9Var.w0;
                        imageReceiver2 = jk9Var.d0;
                    } else if (wj9Var instanceof vk9) {
                        vk9 vk9Var = (vk9) wj9Var;
                        okc okcVar = vk9Var.w0;
                        imageReceiver2 = vk9Var.d0;
                        oicVar = okcVar;
                    } else if (wj9Var instanceof bk9) {
                        ArrayList arrayList3 = ((bk9) wj9Var).d0;
                        int size = arrayList3.size();
                        c = 0;
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj = arrayList3.get(i4);
                            i4++;
                            c2 = 1;
                            qj9 qj9Var = (qj9) obj;
                            if (qj9Var.b == oicVar2) {
                                Rect rect = wj9Var.b;
                                iArr2[0] = rect.left;
                                iArr2[1] = wj9Var.Z + rect.top;
                                imageReceiver = qj9Var.c;
                                break;
                            }
                        }
                        i3++;
                    } else {
                        c = 0;
                        c2 = 1;
                        if (wj9Var instanceof nk9) {
                            nk9 nk9Var = (nk9) wj9Var;
                            ArrayList arrayList4 = nk9Var.d0;
                            int i5 = nk9Var.g0;
                            if (i5 >= 0 && i5 < arrayList4.size() && ((qj9) arrayList4.get(i5)).b == oicVar2) {
                                Rect rect2 = wj9Var.b;
                                iArr2[0] = rect2.left;
                                iArr2[1] = wj9Var.Z + rect2.top;
                                imageReceiver = ((qj9) arrayList4.get(i5)).c;
                                break;
                            }
                            i3++;
                        } else {
                            oicVar = null;
                            imageReceiver2 = null;
                            if (oicVar == oicVar2 && imageReceiver2 != null) {
                                Rect rect3 = wj9Var.b;
                                iArr2[c] = rect3.left;
                                iArr2[c2] = wj9Var.Z + rect3.top;
                                imageReceiver = imageReceiver2;
                                break;
                            }
                            i3++;
                        }
                    }
                    c = 0;
                    c2 = 1;
                    if (oicVar == oicVar2) {
                        Rect rect32 = wj9Var.b;
                        iArr2[c] = rect32.left;
                        iArr2[c2] = wj9Var.Z + rect32.top;
                        imageReceiver = imageReceiver2;
                        break;
                    }
                    continue;
                    i3++;
                }
                if (imageReceiver != null) {
                    childAt.getLocationInWindow(iArr);
                    iArr[c] = nb2Var.getTextX() + iArr2[c] + iArr[c];
                    iArr[c2] = nb2Var.getTextY() + iArr2[c2] + iArr[c2];
                }
            }
            if (imageReceiver != null) {
                rf8 rf8Var = new rf8();
                rf8Var.b = iArr[c];
                rf8Var.c = iArr[c2];
                rf8Var.d = ku1Var.E0;
                rf8Var.a = imageReceiver;
                rf8Var.e = imageReceiver.o();
                rf8Var.h = imageReceiver.y();
                rf8Var.j = (int) ((ku1Var.Y9 - ku1Var.aa) - pm.M(4.0f));
                rf8Var.i = (int) (ku1Var.C7(y7f.c) + ku1Var.w.d() + pm.M(9.0f) + ku1Var.kb + ku1Var.Jd);
                return rf8Var;
            }
            i2++;
            lt1Var = this;
        }
        return null;
    }
}
