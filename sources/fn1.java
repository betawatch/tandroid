// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class fn1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wu1 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ fn1(wu1 wu1Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = wu1Var;
        this.c = arrayList;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                wu1 wu1Var = this.b;
                if (wu1Var.getParentActivity() != null && wu1Var.getParentActivity() != null) {
                    new l04(wu1Var, wu1Var.getParentActivity(), wu1Var.Na, this.c).show();
                    wu1Var.T5(true);
                    break;
                }
                break;
            default:
                wu1 wu1Var2 = this.b;
                iq1 iq1Var = new iq1(wu1Var2, wu1Var2, wu1Var2.getParentActivity(), wu1Var2.Na, this.c, (byte) 1);
                boolean g8 = wu1Var2.g8();
                iq1Var.j0 = g8;
                iq1Var.h = g8;
                iq1Var.q0 = false;
                wu1Var2.T5(false);
                wu1Var2.showDialog(iq1Var);
                break;
        }
    }
}
