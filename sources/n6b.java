// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class n6b extends ooc {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ p7b e;

    public n6b(p7b p7bVar, boolean z, boolean z2, boolean z3, FrameLayout frameLayout) {
        this.e = p7bVar;
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = frameLayout;
    }

    @Override // ooc
    public final View d(int i) {
        p7b p7bVar = this.e;
        if (p7bVar.o0) {
            return p7bVar.j0;
        }
        if (this.a) {
            if (i != 0) {
                i--;
            }
            return this.d;
        }
        if (this.b) {
            if (i == 0) {
                return p7bVar.j0;
            }
            i--;
        }
        if (this.c && i == 0) {
            return p7bVar.k0;
        }
        return this.d;
    }

    @Override // ooc
    public final int e() {
        if (this.e.o0) {
            return 1;
        }
        return (this.a ? 1 : 0) + (this.b ? 1 : 0) + (this.c ? 1 : 0);
    }

    @Override // ooc
    public final int h(int i) {
        return i;
    }

    @Override // ooc
    public final void b(View view, int i, int i2) {
    }
}
