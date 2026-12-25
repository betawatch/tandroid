// default package

import android.view.View;
import android.widget.Toast;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class dva implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jwa b;

    public /* synthetic */ dva(jwa jwaVar, byte b) {
        this.a = b;
        this.b = jwaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        jwa jwaVar = this.b;
        switch (b) {
            case 0:
                jwaVar.L0(true);
                break;
            case 1:
                jwaVar.Y1.a(!r6.a.q, true);
                jwaVar.R0();
                break;
            case 2:
                o8 o8Var = jwaVar.D2;
                if (o8Var != null && o8Var.isShowing()) {
                    jwaVar.D2.d(true);
                }
                jwaVar.L0(false);
                break;
            case 3:
                o8 o8Var2 = jwaVar.D2;
                if (o8Var2 != null && o8Var2.isShowing()) {
                    jwaVar.D2.d(true);
                }
                jwaVar.L0(true);
                break;
            case 4:
                String[] strArr = jwaVar.i2;
                if (jwaVar.O1.m() == 0) {
                    if (jwaVar.h2 || strArr[0] != null) {
                        jwaVar.dismiss();
                        PhotoViewer.r0().C(true, false);
                        if (strArr[0] != null || !jwaVar.f2) {
                            jwaVar.getContext();
                            jwaVar.B0();
                            break;
                        } else {
                            jwaVar.g2 = true;
                            Toast.makeText(jwaVar.getContext(), uo6.M0(2131748418, null), 0).show();
                            break;
                        }
                    }
                }
                break;
            case 5:
                String[] strArr2 = jwaVar.i2;
                if (jwaVar.O1.m() == 0) {
                    if (jwaVar.h2 || strArr2[0] != null) {
                        jwaVar.dismiss();
                        if (strArr2[0] != null || !jwaVar.f2) {
                            jwaVar.getContext();
                            jwaVar.B0();
                            break;
                        } else {
                            jwaVar.g2 = true;
                            Toast.makeText(jwaVar.getContext(), uo6.M0(2131748418, null), 0).show();
                            break;
                        }
                    }
                }
                break;
            default:
                String[] strArr3 = jwaVar.i2;
                if (jwaVar.O1.m() == 0) {
                    if (jwaVar.h2 || strArr3[0] != null) {
                        jwaVar.dismiss();
                        if (strArr3[0] != null || !jwaVar.f2) {
                            jwaVar.getContext();
                            jwaVar.B0();
                            break;
                        } else {
                            jwaVar.g2 = true;
                            Toast.makeText(jwaVar.getContext(), uo6.M0(2131748418, null), 0).show();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
