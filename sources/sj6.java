// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class sj6 extends dk6 {
    public boolean e0;
    public final /* synthetic */ ck6 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sj6(ck6 ck6Var, Context context, int i, long j, k0c k0cVar, boolean z, boolean z2) {
        super(context, i, j, false, k0cVar, false, z, z2);
        this.f0 = ck6Var;
        this.e0 = true;
    }

    @Override // dk6
    public final void J() {
        this.f0.C0(null);
    }

    @Override // dk6
    public final void N(ArrayList arrayList) {
        int i;
        ck6 ck6Var = this.f0;
        fc7 fc7Var = ck6Var.J0;
        if (fc7Var != null && fc7Var.M3()) {
            if (arrayList != null) {
                i = 0;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    xj6 xj6Var = (xj6) arrayList.get(i2);
                    if (xj6Var != null && !moc.D(xj6Var.c)) {
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            if (this.e0 && i == 1) {
                ck6Var.q0 = ((xj6) arrayList.get(0)).a;
            }
            this.e0 = false;
            ck6Var.W.setVisibility(i != 1 ? 8 : 0);
        }
        super.N(arrayList);
    }
}
