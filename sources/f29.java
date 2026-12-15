// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class f29 implements psc {
    public final /* synthetic */ n29 a;

    public f29(n29 n29Var) {
        this.a = n29Var;
    }

    @Override // psc
    public final void a(int i) {
        n29 n29Var = this.a;
        int i2 = n29Var.p1;
        boolean z = i >= i2;
        if (i != i2) {
            n29Var.p1 = i;
        }
        wi7 wi7Var = n29Var.T0;
        if (wi7Var != null) {
            m29 m29Var = n29Var.E0;
            wi7Var.b(i - (m29Var != null ? m29Var.j() : 0), z);
        }
    }

    @Override // psc
    public final void b(float f, int i, int i2) {
        vt5 vt5Var;
        n29 n29Var = this.a;
        n29Var.B(f, i);
        if (i2 == 0) {
            int k = n29Var.E0.k(i);
            if (n29Var.j1) {
                k--;
            }
            n29Var.getCurrentItemView();
            int childCount = n29Var.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = n29Var.getChildAt(i3);
                if (childAt instanceof mf0) {
                    m29 m29Var = n29Var.E0;
                    int k2 = m29Var.k(m29Var.d.indexOf(childAt));
                    if (n29Var.j1) {
                        k2--;
                    }
                    ImageReceiver imageReceiver = ((mf0) childAt).getImageReceiver();
                    boolean z = imageReceiver.u0;
                    if (k2 >= 0 && k2 < n29Var.X0.size()) {
                        if (k2 == k) {
                            if (!z) {
                                imageReceiver.u0 = true;
                                imageReceiver.w0(false);
                            }
                            vt5 vt5Var2 = (vt5) n29Var.X0.get(k2);
                            if (vt5Var2 != null) {
                                xf4 H = xf4.H(n29Var.M0);
                                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = vt5Var2.f;
                                if (tL_fileLocationToBeDeprecated != null) {
                                    xf4.K.b(new a34(H, tL_fileLocationToBeDeprecated, (byte) 18));
                                }
                            }
                        } else if (z) {
                            fn m = imageReceiver.m();
                            if (m != null && (vt5Var = (vt5) n29Var.X0.get(k2)) != null) {
                                m.y(vt5Var.j, false, true);
                            }
                            imageReceiver.u0 = false;
                            imageReceiver.x0();
                        }
                    }
                }
            }
        }
    }

    @Override // psc
    public final void c(int i) {
    }
}
