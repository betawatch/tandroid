// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mi2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cj2 b;

    public /* synthetic */ mi2(cj2 cj2Var, byte b) {
        this.a = b;
        this.b = cj2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 0;
        cj2 cj2Var = this.b;
        switch (b) {
            case 0:
                a52 a52Var = cj2Var.Q1;
                o42 o42Var = a52Var.K1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = a52Var.s1;
                kp kpVar = cj2Var.S1;
                if (o42Var != chatAttachAlertPhotoLayout) {
                    kpVar.setText(xo6.M0(2131745090, null));
                    a52 a52Var2 = cj2Var.Q1;
                    a52Var2.d1(a52Var2.s1);
                    break;
                } else {
                    kpVar.setText(xo6.M0(2131752061, null));
                    a52 a52Var3 = cj2Var.Q1;
                    if (a52Var3.A1 == null) {
                        o42[] o42VarArr = a52Var3.I1;
                        Context context = a52Var3.getContext();
                        h8c h8cVar = a52Var3.a;
                        y52 y52Var = new y52(a52Var3, h8cVar, context);
                        y52Var.N = cn.M(80.0f);
                        y52Var.Q = (byte) 3;
                        ew ewVar = new ew(y52Var, context, h8cVar, (byte) 7);
                        y52Var.M = ewVar;
                        i11 i11Var = new i11(y52Var, context);
                        y52Var.P = i11Var;
                        ewVar.setAdapter(i11Var);
                        ewVar.setClipToPadding(false);
                        ewVar.setItemAnimator(null);
                        ewVar.setLayoutAnimation(null);
                        ewVar.setVerticalScrollBarEnabled(false);
                        n9c.l(ewVar, 21, l8c.u5, h8cVar);
                        y52Var.addView(ewVar, mgf.c(-1.0f, -1));
                        y52Var.a(ewVar);
                        ewVar.setOnScrollListener(new x(y52Var, (byte) 19));
                        w52 w52Var = new w52(y52Var, y52Var.N, b2);
                        y52Var.O = w52Var;
                        w52Var.O = new wt0(y52Var, (byte) 2);
                        ewVar.setLayoutManager(w52Var);
                        a52Var3.A1 = y52Var;
                        o42VarArr[13] = y52Var;
                        y52Var.setDelegate(new gy(a52Var3, (byte) 4));
                    }
                    a52Var3.d1(a52Var3.A1);
                    y52 y52Var2 = cj2Var.Q1.A1;
                    boolean z = cj2Var.F1;
                    i11 i11Var2 = y52Var2.P;
                    ((ArrayList) i11Var2.e).clear();
                    WallpapersListActivity.I0((ArrayList) i11Var2.e, z);
                    i11Var2.f();
                    break;
                }
            case 1:
                if (!cj2Var.F0()) {
                    cj2Var.dismiss();
                    break;
                } else {
                    cj2Var.J0(true);
                    cj2Var.Q0(true);
                    break;
                }
            case 2:
                if (cj2Var.L1 == null) {
                    cj2Var.L0(!cj2Var.F1);
                    break;
                }
                break;
            default:
                cj2Var.A0(false);
                break;
        }
    }
}
