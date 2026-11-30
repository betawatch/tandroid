// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class je2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ye2 b;

    public /* synthetic */ je2(ye2 ye2Var, byte b) {
        this.a = b;
        this.b = ye2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 1;
        ye2 ye2Var = this.b;
        switch (b) {
            case 0:
                s12 s12Var = ye2Var.R1;
                k12 k12Var = s12Var.v2;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s12Var.d2;
                in inVar = ye2Var.T1;
                if (k12Var != chatAttachAlertPhotoLayout) {
                    inVar.setText(xd6.M0(2131745257, null));
                    s12 s12Var2 = ye2Var.R1;
                    s12Var2.B1(s12Var2.d2);
                    break;
                } else {
                    inVar.setText(xd6.M0(2131752095, null));
                    s12 s12Var3 = ye2Var.R1;
                    if (s12Var3.l2 == null) {
                        Context context = s12Var3.getContext();
                        trb trbVar = s12Var3.J0;
                        r22 r22Var = new r22(s12Var3, trbVar, context);
                        r22Var.r = hl.M(80.0f);
                        r22Var.x = (byte) 3;
                        fu fuVar = new fu(r22Var, context, trbVar, (byte) 7);
                        r22Var.n = fuVar;
                        my0 my0Var = new my0(r22Var, context);
                        r22Var.w = my0Var;
                        fuVar.setAdapter(my0Var);
                        fuVar.setClipToPadding(false);
                        fuVar.setItemAnimator(null);
                        fuVar.setLayoutAnimation(null);
                        fuVar.setVerticalScrollBarEnabled(false);
                        vsb.l(fuVar, 21, xrb.A5, trbVar);
                        r22Var.addView(fuVar, rwe.c(-1.0f, -1));
                        fuVar.setOnScrollListener(new y(r22Var, (byte) 17));
                        ar0 ar0Var = new ar0(r22Var, r22Var.r, b2);
                        r22Var.s = ar0Var;
                        ar0Var.O = new cr1(r22Var, b2);
                        fuVar.setLayoutManager(ar0Var);
                        s12Var3.l2 = r22Var;
                        r22Var.setDelegate(new gw(s12Var3, (byte) 4));
                    }
                    s12Var3.B1(s12Var3.l2);
                    r22 r22Var2 = ye2Var.R1.l2;
                    boolean z = ye2Var.G1;
                    my0 my0Var2 = r22Var2.w;
                    ((ArrayList) my0Var2.e).clear();
                    WallpapersListActivity.z0((ArrayList) my0Var2.e, z);
                    my0Var2.f();
                    break;
                }
            case 1:
                if (!ye2Var.K0()) {
                    ye2Var.dismiss();
                    break;
                } else {
                    ye2Var.O0(true);
                    ye2Var.V0(true);
                    break;
                }
            case 2:
                if (ye2Var.M1 == null) {
                    ye2Var.Q0(!ye2Var.G1);
                    break;
                }
                break;
            default:
                ye2Var.F0(false);
                break;
        }
    }
}
