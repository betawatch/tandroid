// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uf2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hg2 b;

    public /* synthetic */ uf2(hg2 hg2Var, byte b) {
        this.a = b;
        this.b = hg2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 0;
        hg2 hg2Var = this.b;
        switch (b) {
            case 0:
                v22 v22Var = hg2Var.Q1;
                j22 j22Var = v22Var.K1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = v22Var.s1;
                vo voVar = hg2Var.S1;
                if (j22Var != chatAttachAlertPhotoLayout) {
                    voVar.setText(ki6.M0(2131745093, null));
                    v22 v22Var2 = hg2Var.Q1;
                    v22Var2.d1(v22Var2.s1);
                    break;
                } else {
                    voVar.setText(ki6.M0(2131752061, null));
                    v22 v22Var3 = hg2Var.Q1;
                    if (v22Var3.A1 == null) {
                        j22[] j22VarArr = v22Var3.I1;
                        Context context = v22Var3.getContext();
                        wie wieVar = v22Var3.a;
                        t32 t32Var = new t32(v22Var3, wieVar, context);
                        t32Var.N = nm.M(80.0f);
                        t32Var.Q = (byte) 3;
                        ov ovVar = new ov(t32Var, context, wieVar, (byte) 7);
                        t32Var.M = ovVar;
                        zq0 zq0Var = new zq0(t32Var, context);
                        t32Var.P = zq0Var;
                        ovVar.setAdapter(zq0Var);
                        ovVar.setClipToPadding(false);
                        ovVar.setItemAnimator(null);
                        ovVar.setLayoutAnimation(null);
                        ovVar.setVerticalScrollBarEnabled(false);
                        cke.l(ovVar, 21, aje.u5, wieVar);
                        t32Var.addView(ovVar, nqh.c(-1.0f, -1));
                        t32Var.a(ovVar);
                        ovVar.setOnScrollListener(new x(t32Var, (byte) 19));
                        r32 r32Var = new r32(t32Var, t32Var.N, b2);
                        t32Var.O = r32Var;
                        r32Var.O = new ts0(t32Var, (byte) 2);
                        ovVar.setLayoutManager(r32Var);
                        v22Var3.A1 = t32Var;
                        j22VarArr[13] = t32Var;
                        t32Var.setDelegate(new px(v22Var3, (byte) 4));
                    }
                    v22Var3.d1(v22Var3.A1);
                    t32 t32Var2 = hg2Var.Q1.A1;
                    boolean z = hg2Var.F1;
                    zq0 zq0Var2 = t32Var2.P;
                    ((ArrayList) zq0Var2.d).clear();
                    WallpapersListActivity.I0((ArrayList) zq0Var2.d, z);
                    zq0Var2.f();
                    break;
                }
            case 1:
                if (!hg2Var.F0()) {
                    hg2Var.dismiss();
                    break;
                } else {
                    hg2Var.J0(true);
                    hg2Var.Q0(true);
                    break;
                }
            case 2:
                if (hg2Var.L1 == null) {
                    hg2Var.L0(!hg2Var.F1);
                    break;
                }
                break;
            default:
                hg2Var.A0(false);
                break;
        }
    }
}
