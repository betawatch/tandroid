// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gg2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vg2 b;

    public /* synthetic */ gg2(vg2 vg2Var, byte b) {
        this.a = b;
        this.b = vg2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 0;
        vg2 vg2Var = this.b;
        switch (b) {
            case 0:
                u22 u22Var = vg2Var.N1;
                i22 i22Var = u22Var.H1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = u22Var.p1;
                jo joVar = vg2Var.P1;
                if (i22Var != chatAttachAlertPhotoLayout) {
                    joVar.setText(wi6.M0(2131745121, null));
                    u22 u22Var2 = vg2Var.N1;
                    u22Var2.d1(u22Var2.p1);
                    break;
                } else {
                    joVar.setText(wi6.M0(2131752094, null));
                    u22 u22Var3 = vg2Var.N1;
                    if (u22Var3.x1 == null) {
                        i22[] i22VarArr = u22Var3.F1;
                        Context context = u22Var3.getContext();
                        k0c k0cVar = u22Var3.a;
                        t32 t32Var = new t32(u22Var3, k0cVar, context);
                        t32Var.K = bm.M(80.0f);
                        t32Var.N = (byte) 3;
                        cv cvVar = new cv(t32Var, context, k0cVar, (byte) 7);
                        t32Var.J = cvVar;
                        qz0 qz0Var = new qz0(t32Var, context);
                        t32Var.M = qz0Var;
                        cvVar.setAdapter(qz0Var);
                        cvVar.setClipToPadding(false);
                        cvVar.setItemAnimator(null);
                        cvVar.setLayoutAnimation(null);
                        cvVar.setVerticalScrollBarEnabled(false);
                        r1c.l(cvVar, 21, p0c.u5, k0cVar);
                        t32Var.addView(cvVar, n6f.c(-1.0f, -1));
                        t32Var.a(cvVar);
                        cvVar.setOnScrollListener(new y(t32Var, (byte) 18));
                        r32 r32Var = new r32(t32Var, t32Var.K, b2);
                        t32Var.L = r32Var;
                        r32Var.O = new es0(t32Var, (byte) 2);
                        cvVar.setLayoutManager(r32Var);
                        u22Var3.x1 = t32Var;
                        i22VarArr[13] = t32Var;
                        t32Var.setDelegate(new dx(u22Var3, (byte) 4));
                    }
                    u22Var3.d1(u22Var3.x1);
                    t32 t32Var2 = vg2Var.N1.x1;
                    boolean z = vg2Var.C1;
                    qz0 qz0Var2 = t32Var2.M;
                    ((ArrayList) qz0Var2.e).clear();
                    WallpapersListActivity.B0((ArrayList) qz0Var2.e, z);
                    qz0Var2.f();
                    break;
                }
            case 1:
                if (!vg2Var.F0()) {
                    vg2Var.dismiss();
                    break;
                } else {
                    vg2Var.J0(true);
                    vg2Var.Q0(true);
                    break;
                }
            case 2:
                if (vg2Var.I1 == null) {
                    vg2Var.L0(!vg2Var.C1);
                    break;
                }
                break;
            default:
                vg2Var.A0(false);
                break;
        }
    }
}
