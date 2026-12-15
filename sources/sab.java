// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class sab extends xsc {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ tbb e;

    public sab(tbb tbbVar, boolean z, boolean z2, boolean z3, FrameLayout frameLayout) {
        this.e = tbbVar;
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = frameLayout;
    }

    @Override // xsc
    public final View d(int i) {
        tbb tbbVar = this.e;
        if (tbbVar.o0) {
            return tbbVar.j0;
        }
        if (this.a) {
            if (i != 0) {
                i--;
            }
            return this.d;
        }
        if (this.b) {
            if (i == 0) {
                return tbbVar.j0;
            }
            i--;
        }
        if (this.c && i == 0) {
            return tbbVar.k0;
        }
        return this.d;
    }

    @Override // xsc
    public final int e() {
        if (this.e.o0) {
            return 1;
        }
        return (this.a ? 1 : 0) + (this.b ? 1 : 0) + (this.c ? 1 : 0);
    }

    @Override // xsc
    public final int h(int i) {
        return i;
    }

    @Override // xsc
    public final void b(View view, int i, int i2) {
    }
}
