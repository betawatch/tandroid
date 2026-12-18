// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class nib extends h3d {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ njb e;

    public nib(njb njbVar, boolean z, boolean z2, boolean z3, FrameLayout frameLayout) {
        this.e = njbVar;
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = frameLayout;
    }

    @Override // h3d
    public final View d(int i) {
        njb njbVar = this.e;
        if (njbVar.r0) {
            return njbVar.m0;
        }
        if (this.a) {
            if (i != 0) {
                i--;
            }
            return this.d;
        }
        if (this.b) {
            if (i == 0) {
                return njbVar.m0;
            }
            i--;
        }
        if (this.c && i == 0) {
            return njbVar.n0;
        }
        return this.d;
    }

    @Override // h3d
    public final int e() {
        if (this.e.r0) {
            return 1;
        }
        return (this.a ? 1 : 0) + (this.b ? 1 : 0) + (this.c ? 1 : 0);
    }

    @Override // h3d
    public final int h(int i) {
        return i;
    }

    @Override // h3d
    public final void b(View view, int i, int i2) {
    }
}
