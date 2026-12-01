// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class t5b extends pnc {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ v6b e;

    public t5b(v6b v6bVar, boolean z, boolean z2, boolean z3, FrameLayout frameLayout) {
        this.e = v6bVar;
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = frameLayout;
    }

    @Override // pnc
    public final View d(int i) {
        v6b v6bVar = this.e;
        if (v6bVar.o0) {
            return v6bVar.j0;
        }
        if (this.a) {
            if (i != 0) {
                i--;
            }
            return this.d;
        }
        if (this.b) {
            if (i == 0) {
                return v6bVar.j0;
            }
            i--;
        }
        if (this.c && i == 0) {
            return v6bVar.k0;
        }
        return this.d;
    }

    @Override // pnc
    public final int e() {
        if (this.e.o0) {
            return 1;
        }
        return (this.a ? 1 : 0) + (this.b ? 1 : 0) + (this.c ? 1 : 0);
    }

    @Override // pnc
    public final int h(int i) {
        return i;
    }

    @Override // pnc
    public final void b(View view, int i, int i2) {
    }
}
