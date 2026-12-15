// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class uab extends zsc {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ vbb e;

    public uab(vbb vbbVar, boolean z, boolean z2, boolean z3, FrameLayout frameLayout) {
        this.e = vbbVar;
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = frameLayout;
    }

    @Override // zsc
    public final View d(int i) {
        vbb vbbVar = this.e;
        if (vbbVar.o0) {
            return vbbVar.j0;
        }
        if (this.a) {
            if (i != 0) {
                i--;
            }
            return this.d;
        }
        if (this.b) {
            if (i == 0) {
                return vbbVar.j0;
            }
            i--;
        }
        if (this.c && i == 0) {
            return vbbVar.k0;
        }
        return this.d;
    }

    @Override // zsc
    public final int e() {
        if (this.e.o0) {
            return 1;
        }
        return (this.a ? 1 : 0) + (this.b ? 1 : 0) + (this.c ? 1 : 0);
    }

    @Override // zsc
    public final int h(int i) {
        return i;
    }

    @Override // zsc
    public final void b(View view, int i, int i2) {
    }
}
