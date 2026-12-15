// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
        byte b2 = 1;
        vg2 vg2Var = this.b;
        switch (b) {
            case 0:
                b32 b32Var = vg2Var.N1;
                p22 p22Var = b32Var.H1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var.p1;
                jo joVar = vg2Var.P1;
                if (p22Var != chatAttachAlertPhotoLayout) {
                    joVar.setText(fi6.M0(2131745171, null));
                    b32 b32Var2 = vg2Var.N1;
                    b32Var2.d1(b32Var2.p1);
                    break;
                } else {
                    joVar.setText(fi6.M0(2131752097, null));
                    b32 b32Var3 = vg2Var.N1;
                    if (b32Var3.x1 == null) {
                        p22[] p22VarArr = b32Var3.F1;
                        Context context = b32Var3.getContext();
                        rxb rxbVar = b32Var3.a;
                        z32 z32Var = new z32(b32Var3, rxbVar, context);
                        z32Var.K = bm.M(80.0f);
                        z32Var.N = (byte) 3;
                        cv cvVar = new cv(z32Var, context, rxbVar, (byte) 7);
                        z32Var.J = cvVar;
                        uz0 uz0Var = new uz0(z32Var, context);
                        z32Var.M = uz0Var;
                        cvVar.setAdapter(uz0Var);
                        cvVar.setClipToPadding(false);
                        cvVar.setItemAnimator(null);
                        cvVar.setLayoutAnimation(null);
                        cvVar.setVerticalScrollBarEnabled(false);
                        xyb.l(cvVar, 21, vxb.u5, rxbVar);
                        z32Var.addView(cvVar, x2f.c(-1.0f, -1));
                        z32Var.a(cvVar);
                        cvVar.setOnScrollListener(new y(z32Var, (byte) 18));
                        js0 js0Var = new js0(z32Var, z32Var.K, b2);
                        z32Var.L = js0Var;
                        js0Var.O = new is1(z32Var, b2);
                        cvVar.setLayoutManager(js0Var);
                        b32Var3.x1 = z32Var;
                        p22VarArr[13] = z32Var;
                        z32Var.setDelegate(new dx(b32Var3, (byte) 4));
                    }
                    b32Var3.d1(b32Var3.x1);
                    z32 z32Var2 = vg2Var.N1.x1;
                    boolean z = vg2Var.C1;
                    uz0 uz0Var2 = z32Var2.M;
                    ((ArrayList) uz0Var2.e).clear();
                    WallpapersListActivity.B0((ArrayList) uz0Var2.e, z);
                    uz0Var2.f();
                    break;
                }
            case 1:
                if (!vg2Var.E0()) {
                    vg2Var.dismiss();
                    break;
                } else {
                    vg2Var.I0(true);
                    vg2Var.P0(true);
                    break;
                }
            case 2:
                if (vg2Var.I1 == null) {
                    vg2Var.K0(!vg2Var.C1);
                    break;
                }
                break;
            default:
                vg2Var.z0(false);
                break;
        }
    }
}
