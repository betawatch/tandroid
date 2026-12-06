// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class bh6 extends mh6 {
    public boolean e0;
    public final /* synthetic */ lh6 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bh6(lh6 lh6Var, Context context, int i, long j, nvb nvbVar, boolean z, boolean z2) {
        super(context, i, j, false, nvbVar, false, z, z2);
        this.f0 = lh6Var;
        this.e0 = true;
    }

    @Override // mh6
    public final void J() {
        this.f0.B0(null);
    }

    @Override // mh6
    public final void N(ArrayList arrayList) {
        int i;
        lh6 lh6Var = this.f0;
        k97 k97Var = lh6Var.J0;
        if (k97Var != null && k97Var.D3()) {
            if (arrayList != null) {
                i = 0;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    gh6 gh6Var = (gh6) arrayList.get(i2);
                    if (gh6Var != null && !ijc.D(gh6Var.c)) {
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            if (this.e0 && i == 1) {
                lh6Var.q0 = ((gh6) arrayList.get(0)).a;
            }
            this.e0 = false;
            lh6Var.W.setVisibility(i != 1 ? 8 : 0);
        }
        super.N(arrayList);
    }
}
