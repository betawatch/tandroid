// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class i9c extends xg9 {
    public int a;
    public int b;
    public final /* synthetic */ dac c;

    public i9c(dac dacVar) {
        this.c = dacVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0038  */
    @Override // xg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        boolean z2;
        dac dacVar = this.c;
        int K0 = dacVar.G.K0();
        if (K0 != -1) {
            hh9 M = recyclerView.M(K0);
            int top = M != null ? M.a.getTop() : 0;
            int i3 = this.a;
            if (i3 == K0) {
                int i4 = this.b;
                int i5 = i4 - top;
                z = top < i4;
                if (Math.abs(i5) <= 1) {
                    z2 = false;
                    if (z2) {
                        dacVar.I0(z || !dacVar.L, true);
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
