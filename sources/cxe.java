// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class cxe extends sh9 {
    public int a;
    public int b;
    public final /* synthetic */ xxe c;

    public cxe(xxe xxeVar) {
        this.c = xxeVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0038  */
    @Override // sh9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        boolean z2;
        xxe xxeVar = this.c;
        int K0 = xxeVar.J.K0();
        if (K0 != -1) {
            ci9 N = recyclerView.N(K0);
            int top = N != null ? N.a.getTop() : 0;
            int i3 = this.a;
            if (i3 == K0) {
                int i4 = this.b;
                int i5 = i4 - top;
                z = top < i4;
                if (Math.abs(i5) <= 1) {
                    z2 = false;
                    if (z2) {
                        xxeVar.P0(z || !xxeVar.O, true);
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
