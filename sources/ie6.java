// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ie6 extends re6 {
    public boolean h0;
    public final /* synthetic */ qe6 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ie6(qe6 qe6Var, Context context, int i, long j, ave aveVar, boolean z, boolean z2) {
        super(context, i, j, false, aveVar, false, z, z2);
        this.i0 = qe6Var;
        this.h0 = true;
    }

    @Override // re6
    public final void J() {
        this.i0.J0(null);
    }

    @Override // re6
    public final void N(ArrayList arrayList) {
        int i;
        qe6 qe6Var = this.i0;
        n57 n57Var = qe6Var.M0;
        if (n57Var != null && n57Var.Q3()) {
            if (arrayList != null) {
                i = 0;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    le6 le6Var = (le6) arrayList.get(i2);
                    if (le6Var != null && !hif.D(le6Var.c)) {
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            if (this.h0 && i == 1) {
                qe6Var.t0 = ((le6) arrayList.get(0)).a;
            }
            this.h0 = false;
            qe6Var.Z.setVisibility(i != 1 ? 8 : 0);
        }
        super.N(arrayList);
    }
}
