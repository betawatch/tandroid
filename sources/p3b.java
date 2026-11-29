// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class p3b extends plc {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ q4b e;

    public p3b(q4b q4bVar, boolean z, boolean z2, boolean z3, FrameLayout frameLayout) {
        this.e = q4bVar;
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = frameLayout;
    }

    @Override // plc
    public final View d(int i) {
        q4b q4bVar = this.e;
        if (q4bVar.o0) {
            return q4bVar.j0;
        }
        if (this.a) {
            if (i != 0) {
                i--;
            }
            return this.d;
        }
        if (this.b) {
            if (i == 0) {
                return q4bVar.j0;
            }
            i--;
        }
        if (this.c && i == 0) {
            return q4bVar.k0;
        }
        return this.d;
    }

    @Override // plc
    public final int e() {
        if (this.e.o0) {
            return 1;
        }
        return (this.a ? 1 : 0) + (this.b ? 1 : 0) + (this.c ? 1 : 0);
    }

    @Override // plc
    public final int h(int i) {
        return i;
    }

    @Override // plc
    public final void b(View view, int i, int i2) {
    }
}
