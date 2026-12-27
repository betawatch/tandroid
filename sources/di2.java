// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class di2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ti2 b;

    public /* synthetic */ di2(ti2 ti2Var, byte b) {
        this.a = b;
        this.b = ti2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 0;
        ti2 ti2Var = this.b;
        switch (b) {
            case 0:
                t42 t42Var = ti2Var.Q1;
                h42 h42Var = t42Var.K1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = t42Var.s1;
                ip ipVar = ti2Var.S1;
                if (h42Var != chatAttachAlertPhotoLayout) {
                    ipVar.setText(qo6.M0(2131745093, null));
                    t42 t42Var2 = ti2Var.Q1;
                    t42Var2.d1(t42Var2.s1);
                    break;
                } else {
                    ipVar.setText(qo6.M0(2131752061, null));
                    t42 t42Var3 = ti2Var.Q1;
                    if (t42Var3.A1 == null) {
                        h42[] h42VarArr = t42Var3.I1;
                        Context context = t42Var3.getContext();
                        krd krdVar = t42Var3.a;
                        r52 r52Var = new r52(t42Var3, krdVar, context);
                        r52Var.N = an.M(80.0f);
                        r52Var.Q = (byte) 3;
                        cw cwVar = new cw(r52Var, context, krdVar, (byte) 7);
                        r52Var.M = cwVar;
                        c11 c11Var = new c11(r52Var, context);
                        r52Var.P = c11Var;
                        cwVar.setAdapter(c11Var);
                        cwVar.setClipToPadding(false);
                        cwVar.setItemAnimator(null);
                        cwVar.setLayoutAnimation(null);
                        cwVar.setVerticalScrollBarEnabled(false);
                        qsd.l(cwVar, 21, ord.u5, krdVar);
                        r52Var.addView(cwVar, tzg.c(-1.0f, -1));
                        r52Var.a(cwVar);
                        cwVar.setOnScrollListener(new x(r52Var, (byte) 19));
                        p52 p52Var = new p52(r52Var, r52Var.N, b2);
                        r52Var.O = p52Var;
                        p52Var.O = new rt0(r52Var, (byte) 2);
                        cwVar.setLayoutManager(p52Var);
                        t42Var3.A1 = r52Var;
                        h42VarArr[13] = r52Var;
                        r52Var.setDelegate(new ey(t42Var3, (byte) 4));
                    }
                    t42Var3.d1(t42Var3.A1);
                    r52 r52Var2 = ti2Var.Q1.A1;
                    boolean z = ti2Var.F1;
                    c11 c11Var2 = r52Var2.P;
                    ((ArrayList) c11Var2.e).clear();
                    WallpapersListActivity.I0((ArrayList) c11Var2.e, z);
                    c11Var2.f();
                    break;
                }
            case 1:
                if (!ti2Var.F0()) {
                    ti2Var.dismiss();
                    break;
                } else {
                    ti2Var.J0(true);
                    ti2Var.Q0(true);
                    break;
                }
            case 2:
                if (ti2Var.L1 == null) {
                    ti2Var.L0(!ti2Var.F1);
                    break;
                }
                break;
            default:
                ti2Var.A0(false);
                break;
        }
    }
}
