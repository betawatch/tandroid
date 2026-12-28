// default package

import android.view.View;
import android.widget.Toast;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lla implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rma b;

    public /* synthetic */ lla(rma rmaVar, byte b) {
        this.a = b;
        this.b = rmaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        rma rmaVar = this.b;
        switch (b) {
            case 0:
                rmaVar.L0(true);
                break;
            case 1:
                rmaVar.Y1.a(!r6.a.q, true);
                rmaVar.R0();
                break;
            case 2:
                m8 m8Var = rmaVar.D2;
                if (m8Var != null && m8Var.isShowing()) {
                    rmaVar.D2.d(true);
                }
                rmaVar.L0(false);
                break;
            case 3:
                m8 m8Var2 = rmaVar.D2;
                if (m8Var2 != null && m8Var2.isShowing()) {
                    rmaVar.D2.d(true);
                }
                rmaVar.L0(true);
                break;
            case 4:
                String[] strArr = rmaVar.i2;
                if (rmaVar.O1.m() == 0) {
                    if (rmaVar.h2 || strArr[0] != null) {
                        rmaVar.dismiss();
                        PhotoViewer.s0().A(true, false);
                        if (strArr[0] != null || !rmaVar.f2) {
                            rmaVar.getContext();
                            rmaVar.B0();
                            break;
                        } else {
                            rmaVar.g2 = true;
                            Toast.makeText(rmaVar.getContext(), ki6.M0(2131748418, null), 0).show();
                            break;
                        }
                    }
                }
                break;
            case 5:
                String[] strArr2 = rmaVar.i2;
                if (rmaVar.O1.m() == 0) {
                    if (rmaVar.h2 || strArr2[0] != null) {
                        rmaVar.dismiss();
                        if (strArr2[0] != null || !rmaVar.f2) {
                            rmaVar.getContext();
                            rmaVar.B0();
                            break;
                        } else {
                            rmaVar.g2 = true;
                            Toast.makeText(rmaVar.getContext(), ki6.M0(2131748418, null), 0).show();
                            break;
                        }
                    }
                }
                break;
            default:
                String[] strArr3 = rmaVar.i2;
                if (rmaVar.O1.m() == 0) {
                    if (rmaVar.h2 || strArr3[0] != null) {
                        rmaVar.dismiss();
                        if (strArr3[0] != null || !rmaVar.f2) {
                            rmaVar.getContext();
                            rmaVar.B0();
                            break;
                        } else {
                            rmaVar.g2 = true;
                            Toast.makeText(rmaVar.getContext(), ki6.M0(2131748418, null), 0).show();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
