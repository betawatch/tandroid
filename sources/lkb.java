// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class lkb extends r5d {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ llb e;

    public lkb(llb llbVar, boolean z, boolean z2, boolean z3, FrameLayout frameLayout) {
        this.e = llbVar;
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = frameLayout;
    }

    @Override // r5d
    public final View d(int i) {
        llb llbVar = this.e;
        if (llbVar.r0) {
            return llbVar.m0;
        }
        if (this.a) {
            if (i != 0) {
                i--;
            }
            return this.d;
        }
        if (this.b) {
            if (i == 0) {
                return llbVar.m0;
            }
            i--;
        }
        if (this.c && i == 0) {
            return llbVar.n0;
        }
        return this.d;
    }

    @Override // r5d
    public final int e() {
        if (this.e.r0) {
            return 1;
        }
        return (this.a ? 1 : 0) + (this.b ? 1 : 0) + (this.c ? 1 : 0);
    }

    @Override // r5d
    public final int h(int i) {
        return i;
    }

    @Override // r5d
    public final void b(View view, int i, int i2) {
    }
}
