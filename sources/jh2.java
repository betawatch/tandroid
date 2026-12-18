// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jh2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yh2 b;

    public /* synthetic */ jh2(yh2 yh2Var, byte b) {
        this.a = b;
        this.b = yh2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 0;
        yh2 yh2Var = this.b;
        switch (b) {
            case 0:
                d42 d42Var = yh2Var.Q1;
                r32 r32Var = d42Var.K1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = d42Var.s1;
                ko koVar = yh2Var.S1;
                if (r32Var != chatAttachAlertPhotoLayout) {
                    koVar.setText(on6.M0(2131745135, null));
                    d42 d42Var2 = yh2Var.Q1;
                    d42Var2.d1(d42Var2.s1);
                    break;
                } else {
                    koVar.setText(on6.M0(2131752097, null));
                    d42 d42Var3 = yh2Var.Q1;
                    if (d42Var3.A1 == null) {
                        r32[] r32VarArr = d42Var3.I1;
                        Context context = d42Var3.getContext();
                        f6c f6cVar = d42Var3.a;
                        b52 b52Var = new b52(d42Var3, f6cVar, context);
                        b52Var.N = cm.M(80.0f);
                        b52Var.Q = (byte) 3;
                        ev evVar = new ev(b52Var, context, f6cVar, (byte) 7);
                        b52Var.M = evVar;
                        i01 i01Var = new i01(b52Var, context);
                        b52Var.P = i01Var;
                        evVar.setAdapter(i01Var);
                        evVar.setClipToPadding(false);
                        evVar.setItemAnimator(null);
                        evVar.setLayoutAnimation(null);
                        evVar.setVerticalScrollBarEnabled(false);
                        m7c.l(evVar, 21, j6c.u5, f6cVar);
                        b52Var.addView(evVar, zdf.c(-1.0f, -1));
                        b52Var.a(evVar);
                        evVar.setOnScrollListener(new x(b52Var, (byte) 18));
                        z42 z42Var = new z42(b52Var, b52Var.N, b2);
                        b52Var.O = z42Var;
                        z42Var.O = new ws0(b52Var, (byte) 2);
                        evVar.setLayoutManager(z42Var);
                        d42Var3.A1 = b52Var;
                        r32VarArr[13] = b52Var;
                        b52Var.setDelegate(new fx(d42Var3, (byte) 4));
                    }
                    d42Var3.d1(d42Var3.A1);
                    b52 b52Var2 = yh2Var.Q1.A1;
                    boolean z = yh2Var.F1;
                    i01 i01Var2 = b52Var2.P;
                    ((ArrayList) i01Var2.e).clear();
                    WallpapersListActivity.I0((ArrayList) i01Var2.e, z);
                    i01Var2.f();
                    break;
                }
            case 1:
                if (!yh2Var.E0()) {
                    yh2Var.dismiss();
                    break;
                } else {
                    yh2Var.I0(true);
                    yh2Var.P0(true);
                    break;
                }
            case 2:
                if (yh2Var.L1 == null) {
                    yh2Var.K0(!yh2Var.F1);
                    break;
                }
                break;
            default:
                yh2Var.y0(false);
                break;
        }
    }
}
