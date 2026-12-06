// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class k8b extends kqc {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ l9b e;

    public k8b(l9b l9bVar, boolean z, boolean z2, boolean z3, FrameLayout frameLayout) {
        this.e = l9bVar;
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = frameLayout;
    }

    @Override // kqc
    public final View d(int i) {
        l9b l9bVar = this.e;
        if (l9bVar.o0) {
            return l9bVar.j0;
        }
        if (this.a) {
            if (i != 0) {
                i--;
            }
            return this.d;
        }
        if (this.b) {
            if (i == 0) {
                return l9bVar.j0;
            }
            i--;
        }
        if (this.c && i == 0) {
            return l9bVar.k0;
        }
        return this.d;
    }

    @Override // kqc
    public final int e() {
        if (this.e.o0) {
            return 1;
        }
        return (this.a ? 1 : 0) + (this.b ? 1 : 0) + (this.c ? 1 : 0);
    }

    @Override // kqc
    public final int h(int i) {
        return i;
    }

    @Override // kqc
    public final void b(View view, int i, int i2) {
    }
}
