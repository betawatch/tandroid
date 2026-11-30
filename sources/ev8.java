// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ev8 implements ukc {
    public final /* synthetic */ os8 a;

    public ev8(os8 os8Var) {
        this.a = os8Var;
    }

    @Override // ukc
    public final void a(int i) {
        os8 os8Var = this.a;
        int i2 = os8Var.p1;
        boolean z = i >= i2;
        if (i != i2) {
            os8Var.p1 = i;
        }
        ld7 ld7Var = os8Var.T0;
        if (ld7Var != null) {
            jv8 jv8Var = os8Var.E0;
            ld7Var.b(i - (jv8Var != null ? jv8Var.j() : 0), z);
        }
    }

    @Override // ukc
    public final void b(float f, int i, int i2) {
        io5 io5Var;
        os8 os8Var = this.a;
        os8Var.B(f, i);
        if (i2 == 0) {
            int k = os8Var.E0.k(i);
            os8Var.getCurrentItemView();
            int childCount = os8Var.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = os8Var.getChildAt(i3);
                if (childAt instanceof de0) {
                    jv8 jv8Var = os8Var.E0;
                    int k2 = jv8Var.k(jv8Var.d.indexOf(childAt));
                    ImageReceiver imageReceiver = ((de0) childAt).getImageReceiver();
                    boolean z = imageReceiver.u0;
                    if (k2 >= 0 && k2 < os8Var.X0.size()) {
                        if (k2 == k) {
                            if (!z) {
                                imageReceiver.u0 = true;
                                imageReceiver.w0(false);
                            }
                            io5 io5Var2 = (io5) os8Var.X0.get(k2);
                            if (io5Var2 != null) {
                                tc4 H = tc4.H(os8Var.M0);
                                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = io5Var2.f;
                                if (tL_fileLocationToBeDeprecated != null) {
                                    tc4.K.c(new ey3(H, tL_fileLocationToBeDeprecated, (byte) 18));
                                }
                            }
                        } else if (z) {
                            km m = imageReceiver.m();
                            if (m != null && (io5Var = (io5) os8Var.X0.get(k2)) != null) {
                                m.y(io5Var.j, false, true);
                            }
                            imageReceiver.u0 = false;
                            imageReceiver.x0();
                        }
                    }
                }
            }
        }
    }

    @Override // ukc
    public final void c(int i) {
    }
}
