// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class lic extends lo9 {
    public int a;
    public int b;
    public final /* synthetic */ gjc c;

    public lic(gjc gjcVar) {
        this.c = gjcVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0038  */
    @Override // lo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        boolean z2;
        gjc gjcVar = this.c;
        int K0 = gjcVar.J.K0();
        if (K0 != -1) {
            vo9 N = recyclerView.N(K0);
            int top = N != null ? N.a.getTop() : 0;
            int i3 = this.a;
            if (i3 == K0) {
                int i4 = this.b;
                int i5 = i4 - top;
                z = top < i4;
                if (Math.abs(i5) <= 1) {
                    z2 = false;
                    if (z2) {
                        gjcVar.P0(z || !gjcVar.O, true);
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
