// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ocb extends gwc {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ pdb e;

    public ocb(pdb pdbVar, boolean z, boolean z2, boolean z3, FrameLayout frameLayout) {
        this.e = pdbVar;
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = frameLayout;
    }

    @Override // gwc
    public final View d(int i) {
        pdb pdbVar = this.e;
        if (pdbVar.o0) {
            return pdbVar.j0;
        }
        if (this.a) {
            if (i != 0) {
                i--;
            }
            return this.d;
        }
        if (this.b) {
            if (i == 0) {
                return pdbVar.j0;
            }
            i--;
        }
        if (this.c && i == 0) {
            return pdbVar.k0;
        }
        return this.d;
    }

    @Override // gwc
    public final int e() {
        if (this.e.o0) {
            return 1;
        }
        return (this.a ? 1 : 0) + (this.b ? 1 : 0) + (this.c ? 1 : 0);
    }

    @Override // gwc
    public final int h(int i) {
        return i;
    }

    @Override // gwc
    public final void b(View view, int i, int i2) {
    }
}
