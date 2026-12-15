// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class g9c extends vg9 {
    public int a;
    public int b;
    public final /* synthetic */ bac c;

    public g9c(bac bacVar) {
        this.c = bacVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0038  */
    @Override // vg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        boolean z2;
        bac bacVar = this.c;
        int K0 = bacVar.G.K0();
        if (K0 != -1) {
            fh9 M = recyclerView.M(K0);
            int top = M != null ? M.a.getTop() : 0;
            int i3 = this.a;
            if (i3 == K0) {
                int i4 = this.b;
                int i5 = i4 - top;
                z = top < i4;
                if (Math.abs(i5) <= 1) {
                    z2 = false;
                    if (z2) {
                        bacVar.I0(z || !bacVar.L, true);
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
