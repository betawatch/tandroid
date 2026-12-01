// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class qx8 implements jnc {
    public final /* synthetic */ xx8 a;

    public qx8(xx8 xx8Var) {
        this.a = xx8Var;
    }

    @Override // jnc
    public final void a(int i) {
        xx8 xx8Var = this.a;
        int i2 = xx8Var.p1;
        boolean z = i >= i2;
        if (i != i2) {
            xx8Var.p1 = i;
        }
        of7 of7Var = xx8Var.T0;
        if (of7Var != null) {
            wx8 wx8Var = xx8Var.E0;
            of7Var.b(i - (wx8Var != null ? wx8Var.j() : 0), z);
        }
    }

    @Override // jnc
    public final void b(float f, int i, int i2) {
        iq5 iq5Var;
        xx8 xx8Var = this.a;
        xx8Var.B(f, i);
        if (i2 == 0) {
            int k = xx8Var.E0.k(i);
            if (xx8Var.j1) {
                k--;
            }
            xx8Var.getCurrentItemView();
            int childCount = xx8Var.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = xx8Var.getChildAt(i3);
                if (childAt instanceof ne0) {
                    wx8 wx8Var = xx8Var.E0;
                    int k2 = wx8Var.k(wx8Var.d.indexOf(childAt));
                    if (xx8Var.j1) {
                        k2--;
                    }
                    ImageReceiver imageReceiver = ((ne0) childAt).getImageReceiver();
                    boolean z = imageReceiver.u0;
                    if (k2 >= 0 && k2 < xx8Var.X0.size()) {
                        if (k2 == k) {
                            if (!z) {
                                imageReceiver.u0 = true;
                                imageReceiver.w0(false);
                            }
                            iq5 iq5Var2 = (iq5) xx8Var.X0.get(k2);
                            if (iq5Var2 != null) {
                                ud4 H = ud4.H(xx8Var.M0);
                                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = iq5Var2.f;
                                if (tL_fileLocationToBeDeprecated != null) {
                                    ud4.K.c(new h14(H, tL_fileLocationToBeDeprecated, (byte) 17));
                                }
                            }
                        } else if (z) {
                            km m = imageReceiver.m();
                            if (m != null && (iq5Var = (iq5) xx8Var.X0.get(k2)) != null) {
                                m.y(iq5Var.j, false, true);
                            }
                            imageReceiver.u0 = false;
                            imageReceiver.x0();
                        }
                    }
                }
            }
        }
    }

    @Override // jnc
    public final void c(int i) {
    }
}
