// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class u5b extends tnc {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ w6b e;

    public u5b(w6b w6bVar, boolean z, boolean z2, boolean z3, FrameLayout frameLayout) {
        this.e = w6bVar;
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = frameLayout;
    }

    @Override // tnc
    public final View d(int i) {
        w6b w6bVar = this.e;
        if (w6bVar.o0) {
            return w6bVar.j0;
        }
        if (this.a) {
            if (i != 0) {
                i--;
            }
            return this.d;
        }
        if (this.b) {
            if (i == 0) {
                return w6bVar.j0;
            }
            i--;
        }
        if (this.c && i == 0) {
            return w6bVar.k0;
        }
        return this.d;
    }

    @Override // tnc
    public final int e() {
        if (this.e.o0) {
            return 1;
        }
        return (this.a ? 1 : 0) + (this.b ? 1 : 0) + (this.c ? 1 : 0);
    }

    @Override // tnc
    public final int h(int i) {
        return i;
    }

    @Override // tnc
    public final void b(View view, int i, int i2) {
    }
}
