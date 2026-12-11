// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class b9b extends uqc {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ cab e;

    public b9b(cab cabVar, boolean z, boolean z2, boolean z3, FrameLayout frameLayout) {
        this.e = cabVar;
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = frameLayout;
    }

    @Override // uqc
    public final View d(int i) {
        cab cabVar = this.e;
        if (cabVar.o0) {
            return cabVar.j0;
        }
        if (this.a) {
            if (i != 0) {
                i--;
            }
            return this.d;
        }
        if (this.b) {
            if (i == 0) {
                return cabVar.j0;
            }
            i--;
        }
        if (this.c && i == 0) {
            return cabVar.k0;
        }
        return this.d;
    }

    @Override // uqc
    public final int e() {
        if (this.e.o0) {
            return 1;
        }
        return (this.a ? 1 : 0) + (this.b ? 1 : 0) + (this.c ? 1 : 0);
    }

    @Override // uqc
    public final int h(int i) {
        return i;
    }

    @Override // uqc
    public final void b(View view, int i, int i2) {
    }
}
