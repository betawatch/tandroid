// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class p08 extends wt8 {
    public ImageReceiver a;
    public final /* synthetic */ int b;
    public final /* synthetic */ fi7 c;
    public final /* synthetic */ c18 d;

    public p08(c18 c18Var, int i, fi7 fi7Var) {
        this.d = c18Var;
        this.b = i;
        this.c = fi7Var;
    }

    @Override // wt8, cu8
    public final void C() {
        ImageReceiver imageReceiver = this.a;
        if (imageReceiver != null) {
            imageReceiver.u0(true, true);
        }
        this.a = null;
    }

    @Override // wt8, cu8
    public final du8 M(fi7 fi7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (fi7Var != null) {
            c18 c18Var = this.d;
            y08[] y08VarArr = c18Var.b;
            int length = y08VarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                x08 x08Var = y08VarArr[i2].h;
                if (x08Var != null && x08Var.K) {
                    for (int i3 = 0; i3 < x08Var.getChildCount(); i3++) {
                        View childAt = x08Var.getChildAt(i3);
                        if (childAt instanceof xh4) {
                            xh4 xh4Var = (xh4) childAt;
                            ArrayList<fi7> media = xh4Var.getMedia();
                            int i4 = 0;
                            while (i4 < media.size()) {
                                fi7 fi7Var2 = media.get(i4);
                                if (fi7Var2.i1() == fi7Var.i1() && fi7.E0(fi7Var2.k) == fi7.E0(fi7Var.k)) {
                                    ArrayList arrayList = xh4Var.Q;
                                    yg0 yg0Var = (i4 < 0 || i4 >= arrayList.size()) ? null : (yg0) arrayList.get(i4);
                                    if (yg0Var != null && yg0Var.isAttachedToWindow() && yg0Var.getAlpha() > 0.0f) {
                                        int[] iArr = new int[2];
                                        yg0Var.getLocationInWindow(iArr);
                                        du8 du8Var = new du8();
                                        du8Var.b = iArr[0];
                                        du8Var.c = iArr[1];
                                        du8Var.d = x08Var;
                                        x08Var.getLocationInWindow(iArr);
                                        du8Var.n = -iArr[1];
                                        ImageReceiver imageReceiver = yg0Var.getImageReceiver();
                                        du8Var.a = imageReceiver;
                                        du8Var.e = imageReceiver.o();
                                        du8Var.h = du8Var.a.y();
                                        du8Var.f = fi7.E0(fi7Var.k);
                                        du8Var.j = c18Var.R0();
                                        this.a = du8Var.a;
                                        return du8Var;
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

    @Override // wt8, cu8
    public final void Y(yx1 yx1Var) {
        this.d.K1(yx1Var, this.b, this.c);
    }
}
