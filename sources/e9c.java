// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class e9c extends ug9 {
    public int a;
    public int b;
    public final /* synthetic */ z9c c;

    public e9c(z9c z9cVar) {
        this.c = z9cVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0038  */
    @Override // ug9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        boolean z2;
        z9c z9cVar = this.c;
        int K0 = z9cVar.G.K0();
        if (K0 != -1) {
            eh9 M = recyclerView.M(K0);
            int top = M != null ? M.a.getTop() : 0;
            int i3 = this.a;
            if (i3 == K0) {
                int i4 = this.b;
                int i5 = i4 - top;
                z = top < i4;
                if (Math.abs(i5) <= 1) {
                    z2 = false;
                    if (z2) {
                        z9cVar.I0(z || !z9cVar.L, true);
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
