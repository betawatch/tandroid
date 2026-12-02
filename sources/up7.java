// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class up7 extends lh8 {
    public final /* synthetic */ int a;
    public final /* synthetic */ z77 b;
    public final /* synthetic */ hq7 c;

    public up7(hq7 hq7Var, int i, z77 z77Var) {
        this.c = hq7Var;
        this.a = i;
        this.b = z77Var;
    }

    @Override // lh8, rh8
    public final sh8 M(z77 z77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (z77Var != null) {
            hq7 hq7Var = this.c;
            eq7[] eq7VarArr = hq7Var.b;
            int length = eq7VarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                dq7 dq7Var = eq7VarArr[i2].g;
                if (dq7Var != null && dq7Var.H) {
                    for (int i3 = 0; i3 < dq7Var.getChildCount(); i3++) {
                        View childAt = dq7Var.getChildAt(i3);
                        if (childAt instanceof mb4) {
                            mb4 mb4Var = (mb4) childAt;
                            ArrayList<z77> media = mb4Var.getMedia();
                            int i4 = 0;
                            while (i4 < media.size()) {
                                z77 z77Var2 = media.get(i4);
                                if (z77Var2.e1() == z77Var.e1() && z77.B0(z77Var2.k) == z77.B0(z77Var.k)) {
                                    ArrayList arrayList = mb4Var.G;
                                    ne0 ne0Var = (i4 < 0 || i4 >= arrayList.size()) ? null : (ne0) arrayList.get(i4);
                                    if (ne0Var != null && ne0Var.isAttachedToWindow() && ne0Var.getAlpha() > 0.0f) {
                                        int[] iArr = new int[2];
                                        ne0Var.getLocationInWindow(iArr);
                                        sh8 sh8Var = new sh8();
                                        sh8Var.b = iArr[0];
                                        sh8Var.c = iArr[1];
                                        sh8Var.d = dq7Var;
                                        dq7Var.getLocationInWindow(iArr);
                                        sh8Var.n = -iArr[1];
                                        ImageReceiver imageReceiver = ne0Var.getImageReceiver();
                                        sh8Var.a = imageReceiver;
                                        sh8Var.e = imageReceiver.p();
                                        sh8Var.h = sh8Var.a.z();
                                        sh8Var.f = z77.B0(z77Var.k);
                                        sh8Var.j = hq7Var.x0();
                                        return sh8Var;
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

    @Override // lh8, rh8
    public final void Y(ov1 ov1Var) {
        this.c.b1(ov1Var, this.a, this.b);
    }
}
