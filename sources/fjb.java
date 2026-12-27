// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class fjb extends ine {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ fkb e;

    public fjb(fkb fkbVar, boolean z, boolean z2, boolean z3, FrameLayout frameLayout) {
        this.e = fkbVar;
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = frameLayout;
    }

    @Override // ine
    public final View d(int i) {
        fkb fkbVar = this.e;
        if (fkbVar.r0) {
            return fkbVar.m0;
        }
        if (this.a) {
            if (i != 0) {
                i--;
            }
            return this.d;
        }
        if (this.b) {
            if (i == 0) {
                return fkbVar.m0;
            }
            i--;
        }
        if (this.c && i == 0) {
            return fkbVar.n0;
        }
        return this.d;
    }

    @Override // ine
    public final int e() {
        if (this.e.r0) {
            return 1;
        }
        return (this.a ? 1 : 0) + (this.b ? 1 : 0) + (this.c ? 1 : 0);
    }

    @Override // ine
    public final int h(int i) {
        return i;
    }

    @Override // ine
    public final void b(View view, int i, int i2) {
    }
}
