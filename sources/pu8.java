// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class pu8 implements brf {
    public final /* synthetic */ wu8 a;

    public pu8(wu8 wu8Var) {
        this.a = wu8Var;
    }

    @Override // brf
    public final void a(int i) {
        wu8 wu8Var = this.a;
        int i2 = wu8Var.s1;
        boolean z = i >= i2;
        if (i != i2) {
            wu8Var.s1 = i;
        }
        ad7 ad7Var = wu8Var.W0;
        if (ad7Var != null) {
            vu8 vu8Var = wu8Var.H0;
            ad7Var.b(i - (vu8Var != null ? vu8Var.j() : 0), z);
        }
    }

    @Override // brf
    public final void b(float f, int i, int i2) {
        vo5 vo5Var;
        wu8 wu8Var = this.a;
        wu8Var.B(f, i);
        if (i2 == 0) {
            int k = wu8Var.H0.k(i);
            if (wu8Var.m1) {
                k--;
            }
            wu8Var.getCurrentItemView();
            int childCount = wu8Var.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = wu8Var.getChildAt(i3);
                if (childAt instanceof vf0) {
                    vu8 vu8Var = wu8Var.H0;
                    int k2 = vu8Var.k(vu8Var.d.indexOf(childAt));
                    if (wu8Var.m1) {
                        k2--;
                    }
                    ImageReceiver imageReceiver = ((vf0) childAt).getImageReceiver();
                    boolean z = imageReceiver.x0;
                    if (k2 >= 0 && k2 < wu8Var.a1.size()) {
                        if (k2 == k) {
                            if (!z) {
                                imageReceiver.x0 = true;
                                imageReceiver.u0(false);
                            }
                            vo5 vo5Var2 = (vo5) wu8Var.a1.get(k2);
                            if (vo5Var2 != null) {
                                sc4 I = sc4.I(wu8Var.P0);
                                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = vo5Var2.f;
                                if (tL_fileLocationToBeDeprecated != null) {
                                    sc4.N.b(new yw3(I, tL_fileLocationToBeDeprecated, (byte) 22));
                                }
                            }
                        } else if (z) {
                            tn l = imageReceiver.l();
                            if (l != null && (vo5Var = (vo5) wu8Var.a1.get(k2)) != null) {
                                l.y(vo5Var.j, false, true);
                            }
                            imageReceiver.x0 = false;
                            imageReceiver.v0();
                        }
                    }
                }
            }
        }
    }

    @Override // brf
    public final void c(int i) {
    }
}
