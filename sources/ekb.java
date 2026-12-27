// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ekb extends xoe {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ elb e;

    public ekb(elb elbVar, boolean z, boolean z2, boolean z3, FrameLayout frameLayout) {
        this.e = elbVar;
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = frameLayout;
    }

    @Override // xoe
    public final View d(int i) {
        elb elbVar = this.e;
        if (elbVar.r0) {
            return elbVar.m0;
        }
        if (this.a) {
            if (i != 0) {
                i--;
            }
            return this.d;
        }
        if (this.b) {
            if (i == 0) {
                return elbVar.m0;
            }
            i--;
        }
        if (this.c && i == 0) {
            return elbVar.n0;
        }
        return this.d;
    }

    @Override // xoe
    public final int e() {
        if (this.e.r0) {
            return 1;
        }
        return (this.a ? 1 : 0) + (this.b ? 1 : 0) + (this.c ? 1 : 0);
    }

    @Override // xoe
    public final int h(int i) {
        return i;
    }

    @Override // xoe
    public final void b(View view, int i, int i2) {
    }
}
