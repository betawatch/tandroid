// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class m6b extends noc {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ o7b e;

    public m6b(o7b o7bVar, boolean z, boolean z2, boolean z3, FrameLayout frameLayout) {
        this.e = o7bVar;
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = frameLayout;
    }

    @Override // noc
    public final View d(int i) {
        o7b o7bVar = this.e;
        if (o7bVar.o0) {
            return o7bVar.j0;
        }
        if (this.a) {
            if (i != 0) {
                i--;
            }
            return this.d;
        }
        if (this.b) {
            if (i == 0) {
                return o7bVar.j0;
            }
            i--;
        }
        if (this.c && i == 0) {
            return o7bVar.k0;
        }
        return this.d;
    }

    @Override // noc
    public final int e() {
        if (this.e.o0) {
            return 1;
        }
        return (this.a ? 1 : 0) + (this.b ? 1 : 0) + (this.c ? 1 : 0);
    }

    @Override // noc
    public final int h(int i) {
        return i;
    }

    @Override // noc
    public final void b(View view, int i, int i2) {
    }
}
