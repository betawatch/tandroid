// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class q6c extends ue9 {
    public int a;
    public int b;
    public final /* synthetic */ l7c c;

    public q6c(l7c l7cVar) {
        this.c = l7cVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0038  */
    @Override // ue9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        boolean z2;
        l7c l7cVar = this.c;
        int K0 = l7cVar.G.K0();
        if (K0 != -1) {
            ef9 L = recyclerView.L(K0);
            int top = L != null ? L.a.getTop() : 0;
            int i3 = this.a;
            if (i3 == K0) {
                int i4 = this.b;
                int i5 = i4 - top;
                z = top < i4;
                if (Math.abs(i5) <= 1) {
                    z2 = false;
                    if (z2) {
                        l7cVar.H0(z || !l7cVar.L, true);
                    }
                    this.a = K0;
                    this.b = top;
                }
            } else {
                z = K0 > i3;
            }
            z2 = true;
            if (z2) {
            }
            this.a = K0;
            this.b = top;
        }
    }
}
