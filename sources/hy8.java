// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class hy8 implements eoc {
    public final /* synthetic */ oy8 a;

    public hy8(oy8 oy8Var) {
        this.a = oy8Var;
    }

    @Override // eoc
    public final void a(int i) {
        oy8 oy8Var = this.a;
        int i2 = oy8Var.p1;
        boolean z = i >= i2;
        if (i != i2) {
            oy8Var.p1 = i;
        }
        ig7 ig7Var = oy8Var.T0;
        if (ig7Var != null) {
            ny8 ny8Var = oy8Var.E0;
            ig7Var.b(i - (ny8Var != null ? ny8Var.j() : 0), z);
        }
    }

    @Override // eoc
    public final void b(float f, int i, int i2) {
        dr5 dr5Var;
        oy8 oy8Var = this.a;
        oy8Var.B(f, i);
        if (i2 == 0) {
            int k = oy8Var.E0.k(i);
            if (oy8Var.j1) {
                k--;
            }
            oy8Var.getCurrentItemView();
            int childCount = oy8Var.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = oy8Var.getChildAt(i3);
                if (childAt instanceof af0) {
                    ny8 ny8Var = oy8Var.E0;
                    int k2 = ny8Var.k(ny8Var.d.indexOf(childAt));
                    if (oy8Var.j1) {
                        k2--;
                    }
                    ImageReceiver imageReceiver = ((af0) childAt).getImageReceiver();
                    boolean z = imageReceiver.u0;
                    if (k2 >= 0 && k2 < oy8Var.X0.size()) {
                        if (k2 == k) {
                            if (!z) {
                                imageReceiver.u0 = true;
                                imageReceiver.w0(false);
                            }
                            dr5 dr5Var2 = (dr5) oy8Var.X0.get(k2);
                            if (dr5Var2 != null) {
                                qe4 H = qe4.H(oy8Var.M0);
                                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = dr5Var2.f;
                                if (tL_fileLocationToBeDeprecated != null) {
                                    qe4.K.c(new c24(H, tL_fileLocationToBeDeprecated, (byte) 17));
                                }
                            }
                        } else if (z) {
                            sm m = imageReceiver.m();
                            if (m != null && (dr5Var = (dr5) oy8Var.X0.get(k2)) != null) {
                                m.y(dr5Var.j, false, true);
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
