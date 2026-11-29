// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class fo7 extends if8 {
    public final /* synthetic */ int a;
    public final /* synthetic */ s67 b;
    public final /* synthetic */ qo7 c;

    public fo7(int i, s67 s67Var, qo7 qo7Var) {
        this.c = qo7Var;
        this.a = i;
        this.b = s67Var;
    }

    @Override // if8, of8
    public final pf8 M(s67 s67Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (s67Var != null) {
            qo7 qo7Var = this.c;
            oo7[] oo7VarArr = qo7Var.b;
            int length = oo7VarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                no7 no7Var = oo7VarArr[i2].f;
                if (no7Var != null && no7Var.H) {
                    for (int i3 = 0; i3 < no7Var.getChildCount(); i3++) {
                        View childAt = no7Var.getChildAt(i3);
                        if (childAt instanceof ya4) {
                            ya4 ya4Var = (ya4) childAt;
                            ArrayList<s67> media = ya4Var.getMedia();
                            int i4 = 0;
                            while (i4 < media.size()) {
                                s67 s67Var2 = media.get(i4);
                                if (s67Var2.e1() == s67Var.e1() && s67.B0(s67Var2.k) == s67.B0(s67Var.k)) {
                                    ArrayList arrayList = ya4Var.F;
                                    df0 df0Var = (i4 < 0 || i4 >= arrayList.size()) ? null : (df0) arrayList.get(i4);
                                    if (df0Var != null && df0Var.isAttachedToWindow() && df0Var.getAlpha() > 0.0f) {
                                        int[] iArr = new int[2];
                                        df0Var.getLocationInWindow(iArr);
                                        pf8 pf8Var = new pf8();
                                        pf8Var.b = iArr[0];
                                        pf8Var.c = iArr[1];
                                        pf8Var.d = no7Var;
                                        no7Var.getLocationInWindow(iArr);
                                        pf8Var.n = -iArr[1];
                                        ImageReceiver imageReceiver = df0Var.getImageReceiver();
                                        pf8Var.a = imageReceiver;
                                        pf8Var.e = imageReceiver.p();
                                        pf8Var.h = pf8Var.a.z();
                                        pf8Var.f = s67.B0(s67Var.k);
                                        pf8Var.j = qo7Var.p0();
                                        return pf8Var;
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

    @Override // if8, of8
    public final void Y(zv1 zv1Var) {
        this.c.B0(zv1Var, this.a, this.b);
    }
}
