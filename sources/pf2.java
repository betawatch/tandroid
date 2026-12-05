// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pf2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eg2 b;

    public /* synthetic */ pf2(eg2 eg2Var, byte b) {
        this.a = b;
        this.b = eg2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 1;
        eg2 eg2Var = this.b;
        switch (b) {
            case 0:
                w22 w22Var = eg2Var.N1;
                k22 k22Var = w22Var.H1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w22Var.p1;
                vn vnVar = eg2Var.P1;
                if (k22Var != chatAttachAlertPhotoLayout) {
                    vnVar.setText(ag6.M0(2131745209, null));
                    w22 w22Var2 = eg2Var.N1;
                    w22Var2.d1(w22Var2.p1);
                    break;
                } else {
                    vnVar.setText(ag6.M0(2131752095, null));
                    w22 w22Var3 = eg2Var.N1;
                    if (w22Var3.x1 == null) {
                        k22[] k22VarArr = w22Var3.F1;
                        Context context = w22Var3.getContext();
                        hvb hvbVar = w22Var3.a;
                        u32 u32Var = new u32(w22Var3, hvbVar, context);
                        u32Var.K = pl.M(80.0f);
                        u32Var.N = (byte) 3;
                        su suVar = new su(u32Var, context, hvbVar, (byte) 7);
                        u32Var.J = suVar;
                        kz0 kz0Var = new kz0(u32Var, context);
                        u32Var.M = kz0Var;
                        suVar.setAdapter(kz0Var);
                        suVar.setClipToPadding(false);
                        suVar.setItemAnimator(null);
                        suVar.setLayoutAnimation(null);
                        suVar.setVerticalScrollBarEnabled(false);
                        jwb.l(suVar, 21, lvb.A5, hvbVar);
                        u32Var.addView(suVar, j0f.c(-1.0f, -1));
                        u32Var.a(suVar);
                        suVar.setOnScrollListener(new y(u32Var, (byte) 18));
                        yr0 yr0Var = new yr0(u32Var, u32Var.K, b2);
                        u32Var.L = yr0Var;
                        yr0Var.O = new as1(u32Var, b2);
                        suVar.setLayoutManager(yr0Var);
                        w22Var3.x1 = u32Var;
                        k22VarArr[13] = u32Var;
                        u32Var.setDelegate(new tw(w22Var3, (byte) 4));
                    }
                    w22Var3.d1(w22Var3.x1);
                    u32 u32Var2 = eg2Var.N1.x1;
                    boolean z = eg2Var.C1;
                    kz0 kz0Var2 = u32Var2.M;
                    ((ArrayList) kz0Var2.e).clear();
                    WallpapersListActivity.A0((ArrayList) kz0Var2.e, z);
                    kz0Var2.f();
                    break;
                }
            case 1:
                if (!eg2Var.E0()) {
                    eg2Var.dismiss();
                    break;
                } else {
                    eg2Var.I0(true);
                    eg2Var.P0(true);
                    break;
                }
            case 2:
                if (eg2Var.I1 == null) {
                    eg2Var.K0(!eg2Var.C1);
                    break;
                }
                break;
            default:
                eg2Var.z0(false);
                break;
        }
    }
}
