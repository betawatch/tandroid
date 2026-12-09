// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class gi6 extends ri6 {
    public boolean e0;
    public final /* synthetic */ qi6 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gi6(qi6 qi6Var, Context context, int i, long j, iwb iwbVar, boolean z, boolean z2) {
        super(context, i, j, false, iwbVar, false, z, z2);
        this.f0 = qi6Var;
        this.e0 = true;
    }

    @Override // ri6
    public final void J() {
        this.f0.B0(null);
    }

    @Override // ri6
    public final void N(ArrayList arrayList) {
        int i;
        qi6 qi6Var = this.f0;
        pa7 pa7Var = qi6Var.J0;
        if (pa7Var != null && pa7Var.D3()) {
            if (arrayList != null) {
                i = 0;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    li6 li6Var = (li6) arrayList.get(i2);
                    if (li6Var != null && !bkc.D(li6Var.c)) {
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            if (this.e0 && i == 1) {
                qi6Var.q0 = ((li6) arrayList.get(0)).a;
            }
            this.e0 = false;
            qi6Var.W.setVisibility(i != 1 ? 8 : 0);
        }
        super.N(arrayList);
    }
}
