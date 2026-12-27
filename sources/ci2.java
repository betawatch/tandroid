// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ci2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ si2 b;

    public /* synthetic */ ci2(si2 si2Var, byte b) {
        this.a = b;
        this.b = si2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 0;
        si2 si2Var = this.b;
        switch (b) {
            case 0:
                s42 s42Var = si2Var.Q1;
                g42 g42Var = s42Var.K1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s42Var.s1;
                ip ipVar = si2Var.S1;
                if (g42Var != chatAttachAlertPhotoLayout) {
                    ipVar.setText(oo6.M0(2131745093, null));
                    s42 s42Var2 = si2Var.Q1;
                    s42Var2.d1(s42Var2.s1);
                    break;
                } else {
                    ipVar.setText(oo6.M0(2131752061, null));
                    s42 s42Var3 = si2Var.Q1;
                    if (s42Var3.A1 == null) {
                        g42[] g42VarArr = s42Var3.I1;
                        Context context = s42Var3.getContext();
                        bqd bqdVar = s42Var3.a;
                        q52 q52Var = new q52(s42Var3, bqdVar, context);
                        q52Var.N = an.M(80.0f);
                        q52Var.Q = (byte) 3;
                        cw cwVar = new cw(q52Var, context, bqdVar, (byte) 7);
                        q52Var.M = cwVar;
                        c11 c11Var = new c11(q52Var, context);
                        q52Var.P = c11Var;
                        cwVar.setAdapter(c11Var);
                        cwVar.setClipToPadding(false);
                        cwVar.setItemAnimator(null);
                        cwVar.setLayoutAnimation(null);
                        cwVar.setVerticalScrollBarEnabled(false);
                        hrd.l(cwVar, 21, fqd.u5, bqdVar);
                        q52Var.addView(cwVar, hyg.c(-1.0f, -1));
                        q52Var.a(cwVar);
                        cwVar.setOnScrollListener(new x(q52Var, (byte) 19));
                        o52 o52Var = new o52(q52Var, q52Var.N, b2);
                        q52Var.O = o52Var;
                        o52Var.O = new rt0(q52Var, (byte) 2);
                        cwVar.setLayoutManager(o52Var);
                        s42Var3.A1 = q52Var;
                        g42VarArr[13] = q52Var;
                        q52Var.setDelegate(new ey(s42Var3, (byte) 4));
                    }
                    s42Var3.d1(s42Var3.A1);
                    q52 q52Var2 = si2Var.Q1.A1;
                    boolean z = si2Var.F1;
                    c11 c11Var2 = q52Var2.P;
                    ((ArrayList) c11Var2.e).clear();
                    WallpapersListActivity.I0((ArrayList) c11Var2.e, z);
                    c11Var2.f();
                    break;
                }
            case 1:
                if (!si2Var.F0()) {
                    si2Var.dismiss();
                    break;
                } else {
                    si2Var.J0(true);
                    si2Var.Q0(true);
                    break;
                }
            case 2:
                if (si2Var.L1 == null) {
                    si2Var.L0(!si2Var.F1);
                    break;
                }
                break;
            default:
                si2Var.A0(false);
                break;
        }
    }
}
