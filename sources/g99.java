// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class g99 implements yme {
    public final /* synthetic */ p69 a;

    public g99(p69 p69Var) {
        this.a = p69Var;
    }

    @Override // yme
    public final void a(int i) {
        p69 p69Var = this.a;
        int i2 = p69Var.s1;
        boolean z = i >= i2;
        if (i != i2) {
            p69Var.s1 = i;
        }
        fp7 fp7Var = p69Var.W0;
        if (fp7Var != null) {
            l99 l99Var = p69Var.H0;
            fp7Var.b(i - (l99Var != null ? l99Var.j() : 0), z);
        }
    }

    @Override // yme
    public final void b(float f, int i, int i2) {
        mz5 mz5Var;
        p69 p69Var = this.a;
        p69Var.B(f, i);
        if (i2 == 0) {
            int k = p69Var.H0.k(i);
            p69Var.getCurrentItemView();
            int childCount = p69Var.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = p69Var.getChildAt(i3);
                if (childAt instanceof vg0) {
                    l99 l99Var = p69Var.H0;
                    int k2 = l99Var.k(l99Var.d.indexOf(childAt));
                    ImageReceiver imageReceiver = ((vg0) childAt).getImageReceiver();
                    boolean z = imageReceiver.x0;
                    if (k2 >= 0 && k2 < p69Var.a1.size()) {
                        if (k2 == k) {
                            if (!z) {
                                imageReceiver.x0 = true;
                                imageReceiver.v0(false);
                            }
                            mz5 mz5Var2 = (mz5) p69Var.a1.get(k2);
                            if (mz5Var2 != null) {
                                gk4 I = gk4.I(p69Var.P0);
                                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = mz5Var2.f;
                                if (tL_fileLocationToBeDeprecated != null) {
                                    gk4.N.b(new d34(I, tL_fileLocationToBeDeprecated, (byte) 22));
                                }
                            }
                        } else if (z) {
                            fo l = imageReceiver.l();
                            if (l != null && (mz5Var = (mz5) p69Var.a1.get(k2)) != null) {
                                l.y(mz5Var.j, false, true);
                            }
                            imageReceiver.x0 = false;
                            imageReceiver.w0();
                        }
                    }
                }
            }
        }
    }

    @Override // yme
    public final void c(int i) {
    }
}
