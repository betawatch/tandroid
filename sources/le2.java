// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class le2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ we2 b;

    public /* synthetic */ le2(we2 we2Var, byte b) {
        this.a = b;
        this.b = we2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 0;
        we2 we2Var = this.b;
        switch (b) {
            case 0:
                s12 s12Var = we2Var.Q1;
                g12 g12Var = s12Var.K1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s12Var.s1;
                xo xoVar = we2Var.S1;
                if (g12Var != chatAttachAlertPhotoLayout) {
                    xoVar.setText(rf6.M0(2131745060, null));
                    s12 s12Var2 = we2Var.Q1;
                    s12Var2.d1(s12Var2.s1);
                    break;
                } else {
                    xoVar.setText(rf6.M0(2131752061, null));
                    s12 s12Var3 = we2Var.Q1;
                    if (s12Var3.A1 == null) {
                        g12[] g12VarArr = s12Var3.I1;
                        Context context = s12Var3.getContext();
                        wue wueVar = s12Var3.a;
                        q22 q22Var = new q22(s12Var3, wueVar, context);
                        q22Var.N = pm.M(80.0f);
                        q22Var.Q = (byte) 3;
                        pv pvVar = new pv(q22Var, context, wueVar, (byte) 7);
                        q22Var.M = pvVar;
                        rq0 rq0Var = new rq0(q22Var, context);
                        q22Var.P = rq0Var;
                        pvVar.setAdapter(rq0Var);
                        pvVar.setClipToPadding(false);
                        pvVar.setItemAnimator(null);
                        pvVar.setLayoutAnimation(null);
                        pvVar.setVerticalScrollBarEnabled(false);
                        bwe.l(pvVar, 21, ave.u5, wueVar);
                        q22Var.addView(pvVar, g2i.c(-1.0f, -1));
                        q22Var.a(pvVar);
                        pvVar.setOnScrollListener(new x(q22Var, (byte) 19));
                        o22 o22Var = new o22(q22Var, q22Var.N, b2);
                        q22Var.O = o22Var;
                        o22Var.O = new rv(q22Var, (byte) 3);
                        pvVar.setLayoutManager(o22Var);
                        s12Var3.A1 = q22Var;
                        g12VarArr[13] = q22Var;
                        q22Var.setDelegate(new lx(s12Var3, (byte) 4));
                    }
                    s12Var3.d1(s12Var3.A1);
                    q22 q22Var2 = we2Var.Q1.A1;
                    boolean z = we2Var.F1;
                    rq0 rq0Var2 = q22Var2.P;
                    ((ArrayList) rq0Var2.d).clear();
                    WallpapersListActivity.I0((ArrayList) rq0Var2.d, z);
                    rq0Var2.f();
                    break;
                }
            case 1:
                if (!we2Var.E0()) {
                    we2Var.dismiss();
                    break;
                } else {
                    we2Var.J0(true);
                    we2Var.Q0(true);
                    break;
                }
            case 2:
                if (we2Var.L1 == null) {
                    we2Var.L0(!we2Var.F1);
                    break;
                }
                break;
            default:
                we2Var.z0(false);
                break;
        }
    }
}
