// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class b8b extends dqc {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ c9b e;

    public b8b(c9b c9bVar, boolean z, boolean z2, boolean z3, FrameLayout frameLayout) {
        this.e = c9bVar;
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = frameLayout;
    }

    @Override // dqc
    public final View d(int i) {
        c9b c9bVar = this.e;
        if (c9bVar.o0) {
            return c9bVar.j0;
        }
        if (this.a) {
            if (i != 0) {
                i--;
            }
            return this.d;
        }
        if (this.b) {
            if (i == 0) {
                return c9bVar.j0;
            }
            i--;
        }
        if (this.c && i == 0) {
            return c9bVar.k0;
        }
        return this.d;
    }

    @Override // dqc
    public final int e() {
        if (this.e.o0) {
            return 1;
        }
        return (this.a ? 1 : 0) + (this.b ? 1 : 0) + (this.c ? 1 : 0);
    }

    @Override // dqc
    public final int h(int i) {
        return i;
    }

    @Override // dqc
    public final void b(View view, int i, int i2) {
    }
}
