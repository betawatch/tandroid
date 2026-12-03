// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class jy8 implements eoc {
    public final /* synthetic */ sv8 a;

    public jy8(sv8 sv8Var) {
        this.a = sv8Var;
    }

    @Override // eoc
    public final void a(int i) {
        sv8 sv8Var = this.a;
        int i2 = sv8Var.p1;
        boolean z = i >= i2;
        if (i != i2) {
            sv8Var.p1 = i;
        }
        jg7 jg7Var = sv8Var.T0;
        if (jg7Var != null) {
            oy8 oy8Var = sv8Var.E0;
            jg7Var.b(i - (oy8Var != null ? oy8Var.j() : 0), z);
        }
    }

    @Override // eoc
    public final void b(float f, int i, int i2) {
        er5 er5Var;
        sv8 sv8Var = this.a;
        sv8Var.B(f, i);
        if (i2 == 0) {
            int k = sv8Var.E0.k(i);
            sv8Var.getCurrentItemView();
            int childCount = sv8Var.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = sv8Var.getChildAt(i3);
                if (childAt instanceof bf0) {
                    oy8 oy8Var = sv8Var.E0;
                    int k2 = oy8Var.k(oy8Var.d.indexOf(childAt));
                    ImageReceiver imageReceiver = ((bf0) childAt).getImageReceiver();
                    boolean z = imageReceiver.u0;
                    if (k2 >= 0 && k2 < sv8Var.X0.size()) {
                        if (k2 == k) {
                            if (!z) {
                                imageReceiver.u0 = true;
                                imageReceiver.w0(false);
                            }
                            er5 er5Var2 = (er5) sv8Var.X0.get(k2);
                            if (er5Var2 != null) {
                                qe4 H = qe4.H(sv8Var.M0);
                                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = er5Var2.f;
                                if (tL_fileLocationToBeDeprecated != null) {
                                    qe4.K.b(new d24(H, tL_fileLocationToBeDeprecated, (byte) 17));
                                }
                            }
                        } else if (z) {
                            tm m = imageReceiver.m();
                            if (m != null && (er5Var = (er5) sv8Var.X0.get(k2)) != null) {
                                m.y(er5Var.j, false, true);
                            }
                            imageReceiver.u0 = false;
                            imageReceiver.x0();
                        }
                    }
                }
            }
        }
    }

    @Override // eoc
    public final void c(int i) {
    }
}
