// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
                un unVar = eg2Var.P1;
                if (k22Var != chatAttachAlertPhotoLayout) {
                    unVar.setText(pf6.M0(2131745252, null));
                    w22 w22Var2 = eg2Var.N1;
                    w22Var2.d1(w22Var2.p1);
                    break;
                } else {
                    unVar.setText(pf6.M0(2131752095, null));
                    w22 w22Var3 = eg2Var.N1;
                    if (w22Var3.x1 == null) {
                        k22[] k22VarArr = w22Var3.F1;
                        Context context = w22Var3.getContext();
                        stb stbVar = w22Var3.a;
                        u32 u32Var = new u32(w22Var3, stbVar, context);
                        u32Var.K = ol.M(80.0f);
                        u32Var.N = (byte) 3;
                        ru ruVar = new ru(u32Var, context, stbVar, (byte) 7);
                        u32Var.J = ruVar;
                        jz0 jz0Var = new jz0(u32Var, context);
                        u32Var.M = jz0Var;
                        ruVar.setAdapter(jz0Var);
                        ruVar.setClipToPadding(false);
                        ruVar.setItemAnimator(null);
                        ruVar.setLayoutAnimation(null);
                        ruVar.setVerticalScrollBarEnabled(false);
                        vub.l(ruVar, 21, xtb.A5, stbVar);
                        u32Var.addView(ruVar, tye.c(-1.0f, -1));
                        u32Var.a(ruVar);
                        ruVar.setOnScrollListener(new y(u32Var, (byte) 18));
                        xr0 xr0Var = new xr0(u32Var, u32Var.K, b2);
                        u32Var.L = xr0Var;
                        xr0Var.O = new as1(u32Var, b2);
                        ruVar.setLayoutManager(xr0Var);
                        w22Var3.x1 = u32Var;
                        k22VarArr[13] = u32Var;
                        u32Var.setDelegate(new sw(w22Var3, (byte) 4));
                    }
                    w22Var3.d1(w22Var3.x1);
                    u32 u32Var2 = eg2Var.N1.x1;
                    boolean z = eg2Var.C1;
                    jz0 jz0Var2 = u32Var2.M;
                    ((ArrayList) jz0Var2.e).clear();
                    WallpapersListActivity.A0((ArrayList) jz0Var2.e, z);
                    jz0Var2.f();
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
