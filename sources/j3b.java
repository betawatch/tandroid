// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class j3b extends elc {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ k4b e;

    public j3b(k4b k4bVar, boolean z, boolean z2, boolean z3, FrameLayout frameLayout) {
        this.e = k4bVar;
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = frameLayout;
    }

    @Override // elc
    public final View d(int i) {
        k4b k4bVar = this.e;
        if (k4bVar.o0) {
            return k4bVar.j0;
        }
        if (this.a) {
            if (i != 0) {
                i--;
            }
            return this.d;
        }
        if (this.b) {
            if (i == 0) {
                return k4bVar.j0;
            }
            i--;
        }
        if (this.c && i == 0) {
            return k4bVar.k0;
        }
        return this.d;
    }

    @Override // elc
    public final int e() {
        if (this.e.o0) {
            return 1;
        }
        return (this.a ? 1 : 0) + (this.b ? 1 : 0) + (this.c ? 1 : 0);
    }

    @Override // elc
    public final int h(int i) {
        return i;
    }

    @Override // elc
    public final void b(View view, int i, int i2) {
    }
}
