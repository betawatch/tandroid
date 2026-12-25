// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ki2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aj2 b;

    public /* synthetic */ ki2(aj2 aj2Var, byte b) {
        this.a = b;
        this.b = aj2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 0;
        aj2 aj2Var = this.b;
        switch (b) {
            case 0:
                y42 y42Var = aj2Var.Q1;
                m42 m42Var = y42Var.K1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = y42Var.s1;
                kp kpVar = aj2Var.S1;
                if (m42Var != chatAttachAlertPhotoLayout) {
                    kpVar.setText(uo6.M0(2131745093, null));
                    y42 y42Var2 = aj2Var.Q1;
                    y42Var2.d1(y42Var2.s1);
                    break;
                } else {
                    kpVar.setText(uo6.M0(2131752061, null));
                    y42 y42Var3 = aj2Var.Q1;
                    if (y42Var3.A1 == null) {
                        m42[] m42VarArr = y42Var3.I1;
                        Context context = y42Var3.getContext();
                        z6c z6cVar = y42Var3.a;
                        w52 w52Var = new w52(y42Var3, z6cVar, context);
                        w52Var.N = cn.M(80.0f);
                        w52Var.Q = (byte) 3;
                        ew ewVar = new ew(w52Var, context, z6cVar, (byte) 7);
                        w52Var.M = ewVar;
                        h11 h11Var = new h11(w52Var, context);
                        w52Var.P = h11Var;
                        ewVar.setAdapter(h11Var);
                        ewVar.setClipToPadding(false);
                        ewVar.setItemAnimator(null);
                        ewVar.setLayoutAnimation(null);
                        ewVar.setVerticalScrollBarEnabled(false);
                        f8c.l(ewVar, 21, d7c.u5, z6cVar);
                        w52Var.addView(ewVar, eff.c(-1.0f, -1));
                        w52Var.a(ewVar);
                        ewVar.setOnScrollListener(new x(w52Var, (byte) 19));
                        u52 u52Var = new u52(w52Var, w52Var.N, b2);
                        w52Var.O = u52Var;
                        u52Var.O = new vt0(w52Var, (byte) 2);
                        ewVar.setLayoutManager(u52Var);
                        y42Var3.A1 = w52Var;
                        m42VarArr[13] = w52Var;
                        w52Var.setDelegate(new gy(y42Var3, (byte) 4));
                    }
                    y42Var3.d1(y42Var3.A1);
                    w52 w52Var2 = aj2Var.Q1.A1;
                    boolean z = aj2Var.F1;
                    h11 h11Var2 = w52Var2.P;
                    ((ArrayList) h11Var2.e).clear();
                    WallpapersListActivity.I0((ArrayList) h11Var2.e, z);
                    h11Var2.f();
                    break;
                }
            case 1:
                if (!aj2Var.F0()) {
                    aj2Var.dismiss();
                    break;
                } else {
                    aj2Var.J0(true);
                    aj2Var.Q0(true);
                    break;
                }
            case 2:
                if (aj2Var.L1 == null) {
                    aj2Var.L0(!aj2Var.F1);
                    break;
                }
                break;
            default:
                aj2Var.A0(false);
                break;
        }
    }
}
