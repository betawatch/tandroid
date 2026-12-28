// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class a9b extends lff {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ z9b e;

    public a9b(z9b z9bVar, boolean z, boolean z2, boolean z3, FrameLayout frameLayout) {
        this.e = z9bVar;
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = frameLayout;
    }

    @Override // lff
    public final View d(int i) {
        z9b z9bVar = this.e;
        if (z9bVar.r0) {
            return z9bVar.m0;
        }
        if (this.a) {
            if (i != 0) {
                i--;
            }
            return this.d;
        }
        if (this.b) {
            if (i == 0) {
                return z9bVar.m0;
            }
            i--;
        }
        if (this.c && i == 0) {
            return z9bVar.n0;
        }
        return this.d;
    }

    @Override // lff
    public final int e() {
        if (this.e.r0) {
            return 1;
        }
        return (this.a ? 1 : 0) + (this.b ? 1 : 0) + (this.c ? 1 : 0);
    }

    @Override // lff
    public final int h(int i) {
        return i;
    }

    @Override // lff
    public final void b(View view, int i, int i2) {
    }
}
