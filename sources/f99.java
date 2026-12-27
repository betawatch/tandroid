// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class f99 implements yme {
    public final /* synthetic */ m99 a;

    public f99(m99 m99Var) {
        this.a = m99Var;
    }

    @Override // yme
    public final void a(int i) {
        m99 m99Var = this.a;
        int i2 = m99Var.s1;
        boolean z = i >= i2;
        if (i != i2) {
            m99Var.s1 = i;
        }
        fp7 fp7Var = m99Var.W0;
        if (fp7Var != null) {
            l99 l99Var = m99Var.H0;
            fp7Var.b(i - (l99Var != null ? l99Var.j() : 0), z);
        }
    }

    @Override // yme
    public final void b(float f, int i, int i2) {
        mz5 mz5Var;
        m99 m99Var = this.a;
        m99Var.B(f, i);
        if (i2 == 0) {
            int k = m99Var.H0.k(i);
            if (m99Var.m1) {
                k--;
            }
            m99Var.getCurrentItemView();
            int childCount = m99Var.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = m99Var.getChildAt(i3);
                if (childAt instanceof vg0) {
                    l99 l99Var = m99Var.H0;
                    int k2 = l99Var.k(l99Var.d.indexOf(childAt));
                    if (m99Var.m1) {
                        k2--;
                    }
                    ImageReceiver imageReceiver = ((vg0) childAt).getImageReceiver();
                    boolean z = imageReceiver.x0;
                    if (k2 >= 0 && k2 < m99Var.a1.size()) {
                        if (k2 == k) {
                            if (!z) {
                                imageReceiver.x0 = true;
                                imageReceiver.v0(false);
                            }
                            mz5 mz5Var2 = (mz5) m99Var.a1.get(k2);
                            if (mz5Var2 != null) {
                                gk4 I = gk4.I(m99Var.P0);
                                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = mz5Var2.f;
                                if (tL_fileLocationToBeDeprecated != null) {
                                    gk4.N.b(new d34(I, tL_fileLocationToBeDeprecated, (byte) 22));
                                }
                            }
                        } else if (z) {
                            fo l = imageReceiver.l();
                            if (l != null && (mz5Var = (mz5) m99Var.a1.get(k2)) != null) {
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
