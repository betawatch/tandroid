// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ff2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uf2 b;

    public /* synthetic */ ff2(uf2 uf2Var, byte b) {
        this.a = b;
        this.b = uf2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 1;
        uf2 uf2Var = this.b;
        switch (b) {
            case 0:
                o22 o22Var = uf2Var.R1;
                g22 g22Var = o22Var.v2;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = o22Var.d2;
                jo joVar = uf2Var.T1;
                if (g22Var != chatAttachAlertPhotoLayout) {
                    joVar.setText(nd6.M0(2131745233, null));
                    o22 o22Var2 = uf2Var.R1;
                    o22Var2.B1(o22Var2.d2);
                    break;
                } else {
                    joVar.setText(nd6.M0(2131752071, null));
                    o22 o22Var3 = uf2Var.R1;
                    if (o22Var3.l2 == null) {
                        Context context = o22Var3.getContext();
                        wqb wqbVar = o22Var3.J0;
                        n32 n32Var = new n32(o22Var3, wqbVar, context);
                        n32Var.r = hm.L(80.0f);
                        n32Var.x = (byte) 3;
                        fv fvVar = new fv(n32Var, context, wqbVar, (byte) 7);
                        n32Var.n = fvVar;
                        lz0 lz0Var = new lz0(n32Var, context);
                        n32Var.w = lz0Var;
                        fvVar.setAdapter(lz0Var);
                        fvVar.setClipToPadding(false);
                        fvVar.setItemAnimator(null);
                        fvVar.setLayoutAnimation(null);
                        fvVar.setVerticalScrollBarEnabled(false);
                        asb.l(fvVar, 21, brb.A5, wqbVar);
                        n32Var.addView(fvVar, dve.c(-1.0f, -1));
                        fvVar.setOnScrollListener(new y(n32Var, (byte) 18));
                        as0 as0Var = new as0(n32Var, n32Var.r, b2);
                        n32Var.s = as0Var;
                        as0Var.O = new as1(n32Var, b2);
                        fvVar.setLayoutManager(as0Var);
                        o22Var3.l2 = n32Var;
                        n32Var.setDelegate(new gx(o22Var3, (byte) 4));
                    }
                    o22Var3.B1(o22Var3.l2);
                    n32 n32Var2 = uf2Var.R1.l2;
                    boolean z = uf2Var.G1;
                    lz0 lz0Var2 = n32Var2.w;
                    ((ArrayList) lz0Var2.e).clear();
                    WallpapersListActivity.A0((ArrayList) lz0Var2.e, z);
                    lz0Var2.f();
                    break;
                }
            case 1:
                if (!uf2Var.K0()) {
                    uf2Var.dismiss();
                    break;
                } else {
                    uf2Var.O0(true);
                    uf2Var.V0(true);
                    break;
                }
            case 2:
                if (uf2Var.M1 == null) {
                    uf2Var.Q0(!uf2Var.G1);
                    break;
                }
                break;
            default:
                uf2Var.F0(false);
                break;
        }
    }
}
