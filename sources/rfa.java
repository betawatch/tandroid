// default package

import android.view.View;
import android.widget.Toast;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rfa implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xga b;

    public /* synthetic */ rfa(xga xgaVar, byte b) {
        this.a = b;
        this.b = xgaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        xga xgaVar = this.b;
        switch (b) {
            case 0:
                xgaVar.Q0(true);
                break;
            case 1:
                xgaVar.Z1.a(!r6.a.q, true);
                xgaVar.W0();
                break;
            case 2:
                m8 m8Var = xgaVar.E2;
                if (m8Var != null && m8Var.isShowing()) {
                    xgaVar.E2.d(true);
                }
                xgaVar.Q0(false);
                break;
            case 3:
                m8 m8Var2 = xgaVar.E2;
                if (m8Var2 != null && m8Var2.isShowing()) {
                    xgaVar.E2.d(true);
                }
                xgaVar.Q0(true);
                break;
            case 4:
                String[] strArr = xgaVar.j2;
                if (xgaVar.P1.m() == 0) {
                    if (xgaVar.i2 || strArr[0] != null) {
                        xgaVar.dismiss();
                        PhotoViewer.q0().A(true, false);
                        if (strArr[0] != null || !xgaVar.g2) {
                            xgaVar.getContext();
                            xgaVar.G0();
                            break;
                        } else {
                            xgaVar.h2 = true;
                            Toast.makeText(xgaVar.getContext(), sc6.M0(2131748525, null), 0).show();
                            break;
                        }
                    }
                }
                break;
            case 5:
                String[] strArr2 = xgaVar.j2;
                if (xgaVar.P1.m() == 0) {
                    if (xgaVar.i2 || strArr2[0] != null) {
                        xgaVar.dismiss();
                        if (strArr2[0] != null || !xgaVar.g2) {
                            xgaVar.getContext();
                            xgaVar.G0();
                            break;
                        } else {
                            xgaVar.h2 = true;
                            Toast.makeText(xgaVar.getContext(), sc6.M0(2131748525, null), 0).show();
                            break;
                        }
                    }
                }
                break;
            default:
                String[] strArr3 = xgaVar.j2;
                if (xgaVar.P1.m() == 0) {
                    if (xgaVar.i2 || strArr3[0] != null) {
                        xgaVar.dismiss();
                        if (strArr3[0] != null || !xgaVar.g2) {
                            xgaVar.getContext();
                            xgaVar.G0();
                            break;
                        } else {
                            xgaVar.h2 = true;
                            Toast.makeText(xgaVar.getContext(), sc6.M0(2131748525, null), 0).show();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
