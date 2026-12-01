// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class tp7 extends kh8 {
    public final /* synthetic */ int a;
    public final /* synthetic */ a87 b;
    public final /* synthetic */ gq7 c;

    public tp7(gq7 gq7Var, int i, a87 a87Var) {
        this.c = gq7Var;
        this.a = i;
        this.b = a87Var;
    }

    @Override // kh8, qh8
    public final rh8 M(a87 a87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (a87Var != null) {
            gq7 gq7Var = this.c;
            dq7[] dq7VarArr = gq7Var.b;
            int length = dq7VarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                cq7 cq7Var = dq7VarArr[i2].f;
                if (cq7Var != null && cq7Var.H) {
                    for (int i3 = 0; i3 < cq7Var.getChildCount(); i3++) {
                        View childAt = cq7Var.getChildAt(i3);
                        if (childAt instanceof nb4) {
                            nb4 nb4Var = (nb4) childAt;
                            ArrayList<a87> media = nb4Var.getMedia();
                            int i4 = 0;
                            while (i4 < media.size()) {
                                a87 a87Var2 = media.get(i4);
                                if (a87Var2.e1() == a87Var.e1() && a87.B0(a87Var2.k) == a87.B0(a87Var.k)) {
                                    ArrayList arrayList = nb4Var.F;
                                    ne0 ne0Var = (i4 < 0 || i4 >= arrayList.size()) ? null : (ne0) arrayList.get(i4);
                                    if (ne0Var != null && ne0Var.isAttachedToWindow() && ne0Var.getAlpha() > 0.0f) {
                                        int[] iArr = new int[2];
                                        ne0Var.getLocationInWindow(iArr);
                                        rh8 rh8Var = new rh8();
                                        rh8Var.b = iArr[0];
                                        rh8Var.c = iArr[1];
                                        rh8Var.d = cq7Var;
                                        cq7Var.getLocationInWindow(iArr);
                                        rh8Var.n = -iArr[1];
                                        ImageReceiver imageReceiver = ne0Var.getImageReceiver();
                                        rh8Var.a = imageReceiver;
                                        rh8Var.e = imageReceiver.p();
                                        rh8Var.h = rh8Var.a.z();
                                        rh8Var.f = a87.B0(a87Var.k);
                                        rh8Var.j = gq7Var.s0();
                                        return rh8Var;
                                    }
                                } else {
                                    i4++;
                                }
                            }
                        }
                    }
                }
                i2++;
            }
        }
        return null;
    }

    @Override // kh8, qh8
    public final void Y(ov1 ov1Var) {
        this.c.R0(ov1Var, this.a, this.b);
    }
}
