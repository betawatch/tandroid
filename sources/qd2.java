// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class qd2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ be2 b;

    public /* synthetic */ qd2(be2 be2Var, byte b) {
        this.a = b;
        this.b = be2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 0;
        be2 be2Var = this.b;
        switch (b) {
            case 0:
                f12 f12Var = be2Var.Q1;
                t02 t02Var = f12Var.K1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = f12Var.s1;
                xo xoVar = be2Var.S1;
                if (t02Var != chatAttachAlertPhotoLayout) {
                    xoVar.setText(md6.M0(2131745060, null));
                    f12 f12Var2 = be2Var.Q1;
                    f12Var2.d1(f12Var2.s1);
                    break;
                } else {
                    xoVar.setText(md6.M0(2131752061, null));
                    f12 f12Var3 = be2Var.Q1;
                    if (f12Var3.A1 == null) {
                        t02[] t02VarArr = f12Var3.I1;
                        Context context = f12Var3.getContext();
                        ave aveVar = f12Var3.a;
                        d22 d22Var = new d22(f12Var3, aveVar, context);
                        d22Var.N = pm.M(80.0f);
                        d22Var.Q = (byte) 3;
                        pv pvVar = new pv(d22Var, context, aveVar, (byte) 7);
                        d22Var.M = pvVar;
                        oq0 oq0Var = new oq0(d22Var, context);
                        d22Var.P = oq0Var;
                        pvVar.setAdapter(oq0Var);
                        pvVar.setClipToPadding(false);
                        pvVar.setItemAnimator(null);
                        pvVar.setLayoutAnimation(null);
                        pvVar.setVerticalScrollBarEnabled(false);
                        fwe.l(pvVar, 21, eve.u5, aveVar);
                        d22Var.addView(pvVar, f2i.c(-1.0f, -1));
                        d22Var.a(pvVar);
                        pvVar.setOnScrollListener(new x(d22Var, (byte) 19));
                        b22 b22Var = new b22(d22Var, d22Var.N, b2);
                        d22Var.O = b22Var;
                        b22Var.O = new rv(d22Var, (byte) 3);
                        pvVar.setLayoutManager(b22Var);
                        f12Var3.A1 = d22Var;
                        t02VarArr[13] = d22Var;
                        d22Var.setDelegate(new lx(f12Var3, (byte) 4));
                    }
                    f12Var3.d1(f12Var3.A1);
                    d22 d22Var2 = be2Var.Q1.A1;
                    boolean z = be2Var.F1;
                    oq0 oq0Var2 = d22Var2.P;
                    ((ArrayList) oq0Var2.d).clear();
                    WallpapersListActivity.I0((ArrayList) oq0Var2.d, z);
                    oq0Var2.f();
                    break;
                }
            case 1:
                if (!be2Var.F0()) {
                    be2Var.dismiss();
                    break;
                } else {
                    be2Var.J0(true);
                    be2Var.Q0(true);
                    break;
                }
            case 2:
                if (be2Var.L1 == null) {
                    be2Var.L0(!be2Var.F1);
                    break;
                }
                break;
            default:
                be2Var.A0(false);
                break;
        }
    }
}
