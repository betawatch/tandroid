// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class qhc extends sn9 {
    public int a;
    public int b;
    public final /* synthetic */ lic c;

    public qhc(lic licVar) {
        this.c = licVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0038  */
    @Override // sn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        boolean z2;
        lic licVar = this.c;
        int K0 = licVar.J.K0();
        if (K0 != -1) {
            co9 N = recyclerView.N(K0);
            int top = N != null ? N.a.getTop() : 0;
            int i3 = this.a;
            if (i3 == K0) {
                int i4 = this.b;
                int i5 = i4 - top;
                z = top < i4;
                if (Math.abs(i5) <= 1) {
                    z2 = false;
                    if (z2) {
                        licVar.P0(z || !licVar.O, true);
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
