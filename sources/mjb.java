// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class mjb extends g4d {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ mkb e;

    public mjb(mkb mkbVar, boolean z, boolean z2, boolean z3, FrameLayout frameLayout) {
        this.e = mkbVar;
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = frameLayout;
    }

    @Override // g4d
    public final View d(int i) {
        mkb mkbVar = this.e;
        if (mkbVar.r0) {
            return mkbVar.m0;
        }
        if (this.a) {
            if (i != 0) {
                i--;
            }
            return this.d;
        }
        if (this.b) {
            if (i == 0) {
                return mkbVar.m0;
            }
            i--;
        }
        if (this.c && i == 0) {
            return mkbVar.n0;
        }
        return this.d;
    }

    @Override // g4d
    public final int e() {
        if (this.e.r0) {
            return 1;
        }
        return (this.a ? 1 : 0) + (this.b ? 1 : 0) + (this.c ? 1 : 0);
    }

    @Override // g4d
    public final int h(int i) {
        return i;
    }

    @Override // g4d
    public final void b(View view, int i, int i2) {
    }
}
