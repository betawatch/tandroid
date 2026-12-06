// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class a09 implements aqc {
    public final /* synthetic */ hx8 a;

    public a09(hx8 hx8Var) {
        this.a = hx8Var;
    }

    @Override // aqc
    public final void a(int i) {
        hx8 hx8Var = this.a;
        int i2 = hx8Var.p1;
        boolean z = i >= i2;
        if (i != i2) {
            hx8Var.p1 = i;
        }
        zg7 zg7Var = hx8Var.T0;
        if (zg7Var != null) {
            f09 f09Var = hx8Var.E0;
            zg7Var.b(i - (f09Var != null ? f09Var.j() : 0), z);
        }
    }

    @Override // aqc
    public final void b(float f, int i, int i2) {
        sr5 sr5Var;
        hx8 hx8Var = this.a;
        hx8Var.B(f, i);
        if (i2 == 0) {
            int k = hx8Var.E0.k(i);
            hx8Var.getCurrentItemView();
            int childCount = hx8Var.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = hx8Var.getChildAt(i3);
                if (childAt instanceof gf0) {
                    f09 f09Var = hx8Var.E0;
                    int k2 = f09Var.k(f09Var.d.indexOf(childAt));
                    ImageReceiver imageReceiver = ((gf0) childAt).getImageReceiver();
                    boolean z = imageReceiver.u0;
                    if (k2 >= 0 && k2 < hx8Var.X0.size()) {
                        if (k2 == k) {
                            if (!z) {
                                imageReceiver.u0 = true;
                                imageReceiver.w0(false);
                            }
                            sr5 sr5Var2 = (sr5) hx8Var.X0.get(k2);
                            if (sr5Var2 != null) {
                                df4 H = df4.H(hx8Var.M0);
                                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = sr5Var2.f;
                                if (tL_fileLocationToBeDeprecated != null) {
                                    df4.K.b(new h24(H, tL_fileLocationToBeDeprecated, (byte) 19));
                                }
                            }
                        } else if (z) {
                            ym m = imageReceiver.m();
                            if (m != null && (sr5Var = (sr5) hx8Var.X0.get(k2)) != null) {
                                m.y(sr5Var.j, false, true);
                            }
                            imageReceiver.u0 = false;
                            imageReceiver.x0();
                        }
                    }
                }
            }
        }
    }

    @Override // aqc
    public final void c(int i) {
    }
}
