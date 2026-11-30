// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ie2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xe2 b;

    public /* synthetic */ ie2(xe2 xe2Var, byte b) {
        this.a = b;
        this.b = xe2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 1;
        xe2 xe2Var = this.b;
        switch (b) {
            case 0:
                s12 s12Var = xe2Var.R1;
                k12 k12Var = s12Var.v2;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s12Var.d2;
                hn hnVar = xe2Var.T1;
                if (k12Var != chatAttachAlertPhotoLayout) {
                    hnVar.setText(sc6.M0(2131745257, null));
                    s12 s12Var2 = xe2Var.R1;
                    s12Var2.B1(s12Var2.d2);
                    break;
                } else {
                    hnVar.setText(sc6.M0(2131752095, null));
                    s12 s12Var3 = xe2Var.R1;
                    if (s12Var3.l2 == null) {
                        Context context = s12Var3.getContext();
                        kqb kqbVar = s12Var3.J0;
                        r22 r22Var = new r22(s12Var3, kqbVar, context);
                        r22Var.r = gl.M(80.0f);
                        r22Var.x = (byte) 3;
                        fu fuVar = new fu(r22Var, context, kqbVar, (byte) 7);
                        r22Var.n = fuVar;
                        my0 my0Var = new my0(r22Var, context);
                        r22Var.w = my0Var;
                        fuVar.setAdapter(my0Var);
                        fuVar.setClipToPadding(false);
                        fuVar.setItemAnimator(null);
                        fuVar.setLayoutAnimation(null);
                        fuVar.setVerticalScrollBarEnabled(false);
                        nrb.l(fuVar, 21, pqb.A5, kqbVar);
                        r22Var.addView(fuVar, que.c(-1.0f, -1));
                        fuVar.setOnScrollListener(new y(r22Var, (byte) 17));
                        ar0 ar0Var = new ar0(r22Var, r22Var.r, b2);
                        r22Var.s = ar0Var;
                        ar0Var.O = new cr1(r22Var, b2);
                        fuVar.setLayoutManager(ar0Var);
                        s12Var3.l2 = r22Var;
                        r22Var.setDelegate(new gw(s12Var3, (byte) 4));
                    }
                    s12Var3.B1(s12Var3.l2);
                    r22 r22Var2 = xe2Var.R1.l2;
                    boolean z = xe2Var.G1;
                    my0 my0Var2 = r22Var2.w;
                    ((ArrayList) my0Var2.e).clear();
                    WallpapersListActivity.z0((ArrayList) my0Var2.e, z);
                    my0Var2.f();
                    break;
                }
            case 1:
                if (!xe2Var.K0()) {
                    xe2Var.dismiss();
                    break;
                } else {
                    xe2Var.O0(true);
                    xe2Var.V0(true);
                    break;
                }
            case 2:
                if (xe2Var.M1 == null) {
                    xe2Var.Q0(!xe2Var.G1);
                    break;
                }
                break;
            default:
                xe2Var.F0(false);
                break;
        }
    }
}
