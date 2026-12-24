// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mp1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yx1 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ mp1(yx1 yx1Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = yx1Var;
        this.c = arrayList;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                yx1 yx1Var = this.b;
                if (yx1Var.getParentActivity() != null && yx1Var.getParentActivity() != null) {
                    new o54(yx1Var, yx1Var.getParentActivity(), yx1Var.Ma, this.c).show();
                    yx1Var.S5(true);
                    break;
                }
                break;
            default:
                yx1 yx1Var2 = this.b;
                ws1 ws1Var = new ws1(yx1Var2, yx1Var2, yx1Var2.getParentActivity(), yx1Var2.Ma, this.c);
                boolean c8 = yx1Var2.c8();
                ws1Var.j0 = c8;
                ws1Var.h = c8;
                ws1Var.q0 = false;
                yx1Var2.S5(false);
                yx1Var2.showDialog(ws1Var);
                break;
        }
    }
}
