// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qf2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fg2 b;

    public /* synthetic */ qf2(fg2 fg2Var, byte b) {
        this.a = b;
        this.b = fg2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 1;
        fg2 fg2Var = this.b;
        switch (b) {
            case 0:
                x22 x22Var = fg2Var.N1;
                l22 l22Var = x22Var.H1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = x22Var.p1;
                vn vnVar = fg2Var.P1;
                if (l22Var != chatAttachAlertPhotoLayout) {
                    vnVar.setText(qf6.M0(2131745250, null));
                    x22 x22Var2 = fg2Var.N1;
                    x22Var2.d1(x22Var2.p1);
                    break;
                } else {
                    vnVar.setText(qf6.M0(2131752095, null));
                    x22 x22Var3 = fg2Var.N1;
                    if (x22Var3.x1 == null) {
                        l22[] l22VarArr = x22Var3.F1;
                        Context context = x22Var3.getContext();
                        stb stbVar = x22Var3.a;
                        v32 v32Var = new v32(x22Var3, stbVar, context);
                        v32Var.K = pl.M(80.0f);
                        v32Var.N = (byte) 3;
                        su suVar = new su(v32Var, context, stbVar, (byte) 7);
                        v32Var.J = suVar;
                        kz0 kz0Var = new kz0(v32Var, context);
                        v32Var.M = kz0Var;
                        suVar.setAdapter(kz0Var);
                        suVar.setClipToPadding(false);
                        suVar.setItemAnimator(null);
                        suVar.setLayoutAnimation(null);
                        suVar.setVerticalScrollBarEnabled(false);
                        uub.l(suVar, 21, wtb.A5, stbVar);
                        v32Var.addView(suVar, sye.c(-1.0f, -1));
                        v32Var.a(suVar);
                        suVar.setOnScrollListener(new y(v32Var, (byte) 18));
                        yr0 yr0Var = new yr0(v32Var, v32Var.K, b2);
                        v32Var.L = yr0Var;
                        yr0Var.O = new bs1(v32Var, b2);
                        suVar.setLayoutManager(yr0Var);
                        x22Var3.x1 = v32Var;
                        l22VarArr[13] = v32Var;
                        v32Var.setDelegate(new tw(x22Var3, (byte) 4));
                    }
                    x22Var3.d1(x22Var3.x1);
                    v32 v32Var2 = fg2Var.N1.x1;
                    boolean z = fg2Var.C1;
                    kz0 kz0Var2 = v32Var2.M;
                    ((ArrayList) kz0Var2.e).clear();
                    WallpapersListActivity.A0((ArrayList) kz0Var2.e, z);
                    kz0Var2.f();
                    break;
                }
            case 1:
                if (!fg2Var.E0()) {
                    fg2Var.dismiss();
                    break;
                } else {
                    fg2Var.I0(true);
                    fg2Var.P0(true);
                    break;
                }
            case 2:
                if (fg2Var.I1 == null) {
                    fg2Var.K0(!fg2Var.C1);
                    break;
                }
                break;
            default:
                fg2Var.z0(false);
                break;
        }
    }
}
