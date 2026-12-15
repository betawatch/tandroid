// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class oab extends nsc {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ pbb e;

    public oab(pbb pbbVar, boolean z, boolean z2, boolean z3, FrameLayout frameLayout) {
        this.e = pbbVar;
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = frameLayout;
    }

    @Override // nsc
    public final View d(int i) {
        pbb pbbVar = this.e;
        if (pbbVar.o0) {
            return pbbVar.j0;
        }
        if (this.a) {
            if (i != 0) {
                i--;
            }
            return this.d;
        }
        if (this.b) {
            if (i == 0) {
                return pbbVar.j0;
            }
            i--;
        }
        if (this.c && i == 0) {
            return pbbVar.k0;
        }
        return this.d;
    }

    @Override // nsc
    public final int e() {
        if (this.e.o0) {
            return 1;
        }
        return (this.a ? 1 : 0) + (this.b ? 1 : 0) + (this.c ? 1 : 0);
    }

    @Override // nsc
    public final int h(int i) {
        return i;
    }

    @Override // nsc
    public final void b(View view, int i, int i2) {
    }
}
