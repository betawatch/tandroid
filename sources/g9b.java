// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class g9b extends erc {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ hab e;

    public g9b(hab habVar, boolean z, boolean z2, boolean z3, FrameLayout frameLayout) {
        this.e = habVar;
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = frameLayout;
    }

    @Override // erc
    public final View d(int i) {
        hab habVar = this.e;
        if (habVar.o0) {
            return habVar.j0;
        }
        if (this.a) {
            if (i != 0) {
                i--;
            }
            return this.d;
        }
        if (this.b) {
            if (i == 0) {
                return habVar.j0;
            }
            i--;
        }
        if (this.c && i == 0) {
            return habVar.k0;
        }
        return this.d;
    }

    @Override // erc
    public final int e() {
        if (this.e.o0) {
            return 1;
        }
        return (this.a ? 1 : 0) + (this.b ? 1 : 0) + (this.c ? 1 : 0);
    }

    @Override // erc
    public final int h(int i) {
        return i;
    }

    @Override // erc
    public final void b(View view, int i, int i2) {
    }
}
