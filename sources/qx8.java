// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class qx8 implements fnc {
    public final /* synthetic */ bv8 a;

    public qx8(bv8 bv8Var) {
        this.a = bv8Var;
    }

    @Override // fnc
    public final void a(int i) {
        bv8 bv8Var = this.a;
        int i2 = bv8Var.p1;
        boolean z = i >= i2;
        if (i != i2) {
            bv8Var.p1 = i;
        }
        of7 of7Var = bv8Var.T0;
        if (of7Var != null) {
            vx8 vx8Var = bv8Var.E0;
            of7Var.b(i - (vx8Var != null ? vx8Var.j() : 0), z);
        }
    }

    @Override // fnc
    public final void b(float f, int i, int i2) {
        jq5 jq5Var;
        bv8 bv8Var = this.a;
        bv8Var.B(f, i);
        if (i2 == 0) {
            int k = bv8Var.E0.k(i);
            bv8Var.getCurrentItemView();
            int childCount = bv8Var.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = bv8Var.getChildAt(i3);
                if (childAt instanceof ne0) {
                    vx8 vx8Var = bv8Var.E0;
                    int k2 = vx8Var.k(vx8Var.d.indexOf(childAt));
                    ImageReceiver imageReceiver = ((ne0) childAt).getImageReceiver();
                    boolean z = imageReceiver.u0;
                    if (k2 >= 0 && k2 < bv8Var.X0.size()) {
                        if (k2 == k) {
                            if (!z) {
                                imageReceiver.u0 = true;
                                imageReceiver.w0(false);
                            }
                            jq5 jq5Var2 = (jq5) bv8Var.X0.get(k2);
                            if (jq5Var2 != null) {
                                vd4 H = vd4.H(bv8Var.M0);
                                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = jq5Var2.f;
                                if (tL_fileLocationToBeDeprecated != null) {
                                    vd4.K.c(new i14(H, tL_fileLocationToBeDeprecated, (byte) 17));
                                }
                            }
                        } else if (z) {
                            km m = imageReceiver.m();
                            if (m != null && (jq5Var = (jq5) bv8Var.X0.get(k2)) != null) {
                                m.y(jq5Var.j, false, true);
                            }
                            imageReceiver.u0 = false;
                            imageReceiver.x0();
                        }
                    }
                }
            }
        }
    }

    @Override // fnc
    public final void c(int i) {
    }
}
