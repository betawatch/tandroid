// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ft7 extends hl8 {
    public ImageReceiver a;
    public final /* synthetic */ int b;
    public final /* synthetic */ xa7 c;
    public final /* synthetic */ st7 d;

    public ft7(st7 st7Var, int i, xa7 xa7Var) {
        this.d = st7Var;
        this.b = i;
        this.c = xa7Var;
    }

    @Override // hl8, nl8
    public final void C() {
        ImageReceiver imageReceiver = this.a;
        if (imageReceiver != null) {
            imageReceiver.t0(true, true);
        }
        this.a = null;
    }

    @Override // hl8, nl8
    public final ol8 M(xa7 xa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (xa7Var != null) {
            st7 st7Var = this.d;
            ot7[] ot7VarArr = st7Var.b;
            int length = ot7VarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                nt7 nt7Var = ot7VarArr[i2].h;
                if (nt7Var != null && nt7Var.K) {
                    for (int i3 = 0; i3 < nt7Var.getChildCount(); i3++) {
                        View childAt = nt7Var.getChildAt(i3);
                        if (childAt instanceof xd4) {
                            xd4 xd4Var = (xd4) childAt;
                            ArrayList<xa7> media = xd4Var.getMedia();
                            int i4 = 0;
                            while (i4 < media.size()) {
                                xa7 xa7Var2 = media.get(i4);
                                if (xa7Var2.j1() == xa7Var.j1() && xa7.E0(xa7Var2.k) == xa7.E0(xa7Var.k)) {
                                    ArrayList arrayList = xd4Var.Q;
                                    cg0 cg0Var = (i4 < 0 || i4 >= arrayList.size()) ? null : (cg0) arrayList.get(i4);
                                    if (cg0Var != null && cg0Var.isAttachedToWindow() && cg0Var.getAlpha() > 0.0f) {
                                        int[] iArr = new int[2];
                                        cg0Var.getLocationInWindow(iArr);
                                        ol8 ol8Var = new ol8();
                                        ol8Var.b = iArr[0];
                                        ol8Var.c = iArr[1];
                                        ol8Var.d = nt7Var;
                                        nt7Var.getLocationInWindow(iArr);
                                        ol8Var.n = -iArr[1];
                                        ImageReceiver imageReceiver = cg0Var.getImageReceiver();
                                        ol8Var.a = imageReceiver;
                                        ol8Var.e = imageReceiver.o();
                                        ol8Var.h = ol8Var.a.y();
                                        ol8Var.f = xa7.E0(xa7Var.k);
                                        ol8Var.j = st7Var.R0();
                                        this.a = ol8Var.a;
                                        return ol8Var;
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

    @Override // hl8, nl8
    public final void Y(yv1 yv1Var) {
        this.d.K1(yv1Var, this.b, this.c);
    }
}
