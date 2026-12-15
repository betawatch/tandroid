// default package

import android.view.View;
import android.widget.Toast;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nma implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ una b;

    public /* synthetic */ nma(una unaVar, byte b) {
        this.a = b;
        this.b = unaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        una unaVar = this.b;
        switch (b) {
            case 0:
                unaVar.K0(true);
                break;
            case 1:
                unaVar.V1.a(!r6.a.q, true);
                unaVar.Q0();
                break;
            case 2:
                o8 o8Var = unaVar.A2;
                if (o8Var != null && o8Var.isShowing()) {
                    unaVar.A2.d(true);
                }
                unaVar.K0(false);
                break;
            case 3:
                o8 o8Var2 = unaVar.A2;
                if (o8Var2 != null && o8Var2.isShowing()) {
                    unaVar.A2.d(true);
                }
                unaVar.K0(true);
                break;
            case 4:
                String[] strArr = unaVar.f2;
                if (unaVar.L1.m() == 0) {
                    if (unaVar.e2 || strArr[0] != null) {
                        unaVar.dismiss();
                        PhotoViewer.r0().A(true, false);
                        if (strArr[0] != null || !unaVar.c2) {
                            unaVar.getContext();
                            unaVar.A0();
                            break;
                        } else {
                            unaVar.d2 = true;
                            Toast.makeText(unaVar.getContext(), ii6.M0(2131748497, null), 0).show();
                            break;
                        }
                    }
                }
                break;
            case 5:
                String[] strArr2 = unaVar.f2;
                if (unaVar.L1.m() == 0) {
                    if (unaVar.e2 || strArr2[0] != null) {
                        unaVar.dismiss();
                        if (strArr2[0] != null || !unaVar.c2) {
                            unaVar.getContext();
                            unaVar.A0();
                            break;
                        } else {
                            unaVar.d2 = true;
                            Toast.makeText(unaVar.getContext(), ii6.M0(2131748497, null), 0).show();
                            break;
                        }
                    }
                }
                break;
            default:
                String[] strArr3 = unaVar.f2;
                if (unaVar.L1.m() == 0) {
                    if (unaVar.e2 || strArr3[0] != null) {
                        unaVar.dismiss();
                        if (strArr3[0] != null || !unaVar.c2) {
                            unaVar.getContext();
                            unaVar.A0();
                            break;
                        } else {
                            unaVar.d2 = true;
                            Toast.makeText(unaVar.getContext(), ii6.M0(2131748497, null), 0).show();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
