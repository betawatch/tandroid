// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class rab extends vsc {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ sbb e;

    public rab(sbb sbbVar, boolean z, boolean z2, boolean z3, FrameLayout frameLayout) {
        this.e = sbbVar;
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = frameLayout;
    }

    @Override // vsc
    public final View d(int i) {
        sbb sbbVar = this.e;
        if (sbbVar.o0) {
            return sbbVar.j0;
        }
        if (this.a) {
            if (i != 0) {
                i--;
            }
            return this.d;
        }
        if (this.b) {
            if (i == 0) {
                return sbbVar.j0;
            }
            i--;
        }
        if (this.c && i == 0) {
            return sbbVar.k0;
        }
        return this.d;
    }

    @Override // vsc
    public final int e() {
        if (this.e.o0) {
            return 1;
        }
        return (this.a ? 1 : 0) + (this.b ? 1 : 0) + (this.c ? 1 : 0);
    }

    @Override // vsc
    public final int h(int i) {
        return i;
    }

    @Override // vsc
    public final void b(View view, int i, int i2) {
    }
}
