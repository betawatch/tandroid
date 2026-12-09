// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class h19 implements uqc {
    public final /* synthetic */ p19 a;

    public h19(p19 p19Var) {
        this.a = p19Var;
    }

    @Override // uqc
    public final void a(int i) {
        p19 p19Var = this.a;
        int i2 = p19Var.p1;
        boolean z = i >= i2;
        if (i != i2) {
            p19Var.p1 = i;
        }
        gi7 gi7Var = p19Var.T0;
        if (gi7Var != null) {
            o19 o19Var = p19Var.E0;
            gi7Var.b(i - (o19Var != null ? o19Var.j() : 0), z);
        }
    }

    @Override // uqc
    public final void b(float f, int i, int i2) {
        ws5 ws5Var;
        p19 p19Var = this.a;
        p19Var.B(f, i);
        if (i2 == 0) {
            int k = p19Var.E0.k(i);
            if (p19Var.j1) {
                k--;
            }
            p19Var.getCurrentItemView();
            int childCount = p19Var.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = p19Var.getChildAt(i3);
                if (childAt instanceof lf0) {
                    o19 o19Var = p19Var.E0;
                    int k2 = o19Var.k(o19Var.d.indexOf(childAt));
                    if (p19Var.j1) {
                        k2--;
                    }
                    ImageReceiver imageReceiver = ((lf0) childAt).getImageReceiver();
                    boolean z = imageReceiver.u0;
                    if (k2 >= 0 && k2 < p19Var.X0.size()) {
                        if (k2 == k) {
                            if (!z) {
                                imageReceiver.u0 = true;
                                imageReceiver.w0(false);
                            }
                            ws5 ws5Var2 = (ws5) p19Var.X0.get(k2);
                            if (ws5Var2 != null) {
                                hf4 H = hf4.H(p19Var.M0);
                                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = ws5Var2.f;
                                if (tL_fileLocationToBeDeprecated != null) {
                                    hf4.K.b(new i04(H, tL_fileLocationToBeDeprecated, (byte) 20));
                                }
                            }
                        } else if (z) {
                            fn m = imageReceiver.m();
                            if (m != null && (ws5Var = (ws5) p19Var.X0.get(k2)) != null) {
                                m.y(ws5Var.j, false, true);
                            }
                            imageReceiver.u0 = false;
                            imageReceiver.x0();
                        }
                    }
                }
            }
        }
    }

    @Override // uqc
    public final void c(int i) {
    }
}
