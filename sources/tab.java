// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class tab extends ijf {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ sbb e;

    public tab(sbb sbbVar, boolean z, boolean z2, boolean z3, FrameLayout frameLayout) {
        this.e = sbbVar;
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = frameLayout;
    }

    @Override // ijf
    public final View d(int i) {
        sbb sbbVar = this.e;
        if (sbbVar.r0) {
            return sbbVar.m0;
        }
        if (this.a) {
            if (i != 0) {
                i--;
            }
            return this.d;
        }
        if (this.b) {
            if (i == 0) {
                return sbbVar.m0;
            }
            i--;
        }
        if (this.c && i == 0) {
            return sbbVar.n0;
        }
        return this.d;
    }

    @Override // ijf
    public final int e() {
        if (this.e.r0) {
            return 1;
        }
        return (this.a ? 1 : 0) + (this.b ? 1 : 0) + (this.c ? 1 : 0);
    }

    @Override // ijf
    public final int h(int i) {
        return i;
    }

    @Override // ijf
    public final void b(View view, int i, int i2) {
    }
}
