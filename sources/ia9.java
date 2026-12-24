// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ia9 implements h5d {
    public final /* synthetic */ pa9 a;

    public ia9(pa9 pa9Var) {
        this.a = pa9Var;
    }

    @Override // h5d
    public final void a(int i) {
        pa9 pa9Var = this.a;
        int i2 = pa9Var.s1;
        boolean z = i >= i2;
        if (i != i2) {
            pa9Var.s1 = i;
        }
        yp7 yp7Var = pa9Var.W0;
        if (yp7Var != null) {
            oa9 oa9Var = pa9Var.H0;
            yp7Var.b(i - (oa9Var != null ? oa9Var.j() : 0), z);
        }
    }

    @Override // h5d
    public final void b(float f, int i, int i2) {
        xz5 xz5Var;
        pa9 pa9Var = this.a;
        pa9Var.B(f, i);
        if (i2 == 0) {
            int k = pa9Var.H0.k(i);
            if (pa9Var.m1) {
                k--;
            }
            pa9Var.getCurrentItemView();
            int childCount = pa9Var.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = pa9Var.getChildAt(i3);
                if (childAt instanceof yg0) {
                    oa9 oa9Var = pa9Var.H0;
                    int k2 = oa9Var.k(oa9Var.d.indexOf(childAt));
                    if (pa9Var.m1) {
                        k2--;
                    }
                    ImageReceiver imageReceiver = ((yg0) childAt).getImageReceiver();
                    boolean z = imageReceiver.x0;
                    if (k2 >= 0 && k2 < pa9Var.a1.size()) {
                        if (k2 == k) {
                            if (!z) {
                                imageReceiver.x0 = true;
                                imageReceiver.v0(false);
                            }
                            xz5 xz5Var2 = (xz5) pa9Var.a1.get(k2);
                            if (xz5Var2 != null) {
                                ok4 I = ok4.I(pa9Var.P0);
                                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = xz5Var2.f;
                                if (tL_fileLocationToBeDeprecated != null) {
                                    ok4.N.b(new j34(I, tL_fileLocationToBeDeprecated, (byte) 22));
                                }
                            }
                        } else if (z) {
                            ho l = imageReceiver.l();
                            if (l != null && (xz5Var = (xz5) pa9Var.a1.get(k2)) != null) {
                                l.y(xz5Var.j, false, true);
                            }
                            imageReceiver.x0 = false;
                            imageReceiver.w0();
                        }
                    }
                }
            }
        }
    }

    @Override // h5d
    public final void c(int i) {
    }
}
