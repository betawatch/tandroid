// default package

import android.view.View;
import android.widget.Toast;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nua implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tva b;

    public /* synthetic */ nua(tva tvaVar, byte b) {
        this.a = b;
        this.b = tvaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        tva tvaVar = this.b;
        switch (b) {
            case 0:
                tvaVar.K0(true);
                break;
            case 1:
                tvaVar.Y1.a(!r6.a.q, true);
                tvaVar.Q0();
                break;
            case 2:
                o8 o8Var = tvaVar.D2;
                if (o8Var != null && o8Var.isShowing()) {
                    tvaVar.D2.d(true);
                }
                tvaVar.K0(false);
                break;
            case 3:
                o8 o8Var2 = tvaVar.D2;
                if (o8Var2 != null && o8Var2.isShowing()) {
                    tvaVar.D2.d(true);
                }
                tvaVar.K0(true);
                break;
            case 4:
                String[] strArr = tvaVar.i2;
                if (tvaVar.O1.m() == 0) {
                    if (tvaVar.h2 || strArr[0] != null) {
                        tvaVar.dismiss();
                        PhotoViewer.q0().A(true, false);
                        if (strArr[0] != null || !tvaVar.f2) {
                            tvaVar.getContext();
                            tvaVar.A0();
                            break;
                        } else {
                            tvaVar.g2 = true;
                            Toast.makeText(tvaVar.getContext(), on6.M0(2131748461, null), 0).show();
                            break;
                        }
                    }
                }
                break;
            case 5:
                String[] strArr2 = tvaVar.i2;
                if (tvaVar.O1.m() == 0) {
                    if (tvaVar.h2 || strArr2[0] != null) {
                        tvaVar.dismiss();
                        if (strArr2[0] != null || !tvaVar.f2) {
                            tvaVar.getContext();
                            tvaVar.A0();
                            break;
                        } else {
                            tvaVar.g2 = true;
                            Toast.makeText(tvaVar.getContext(), on6.M0(2131748461, null), 0).show();
                            break;
                        }
                    }
                }
                break;
            default:
                String[] strArr3 = tvaVar.i2;
                if (tvaVar.O1.m() == 0) {
                    if (tvaVar.h2 || strArr3[0] != null) {
                        tvaVar.dismiss();
                        if (strArr3[0] != null || !tvaVar.f2) {
                            tvaVar.getContext();
                            tvaVar.A0();
                            break;
                        } else {
                            tvaVar.g2 = true;
                            Toast.makeText(tvaVar.getContext(), on6.M0(2131748461, null), 0).show();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
