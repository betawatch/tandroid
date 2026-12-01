// default package

import android.view.View;
import android.widget.Toast;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bia implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ija b;

    public /* synthetic */ bia(ija ijaVar, byte b) {
        this.a = b;
        this.b = ijaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ija ijaVar = this.b;
        switch (b) {
            case 0:
                ijaVar.K0(true);
                break;
            case 1:
                ijaVar.V1.a(!r6.a.q, true);
                ijaVar.Q0();
                break;
            case 2:
                m8 m8Var = ijaVar.A2;
                if (m8Var != null && m8Var.isShowing()) {
                    ijaVar.A2.d(true);
                }
                ijaVar.K0(false);
                break;
            case 3:
                m8 m8Var2 = ijaVar.A2;
                if (m8Var2 != null && m8Var2.isShowing()) {
                    ijaVar.A2.d(true);
                }
                ijaVar.K0(true);
                break;
            case 4:
                String[] strArr = ijaVar.f2;
                if (ijaVar.L1.m() == 0) {
                    if (ijaVar.e2 || strArr[0] != null) {
                        ijaVar.dismiss();
                        PhotoViewer.r0().A(true, false);
                        if (strArr[0] != null || !ijaVar.c2) {
                            ijaVar.getContext();
                            ijaVar.A0();
                            break;
                        } else {
                            ijaVar.d2 = true;
                            Toast.makeText(ijaVar.getContext(), ve6.M0(2131748525, null), 0).show();
                            break;
                        }
                    }
                }
                break;
            case 5:
                String[] strArr2 = ijaVar.f2;
                if (ijaVar.L1.m() == 0) {
                    if (ijaVar.e2 || strArr2[0] != null) {
                        ijaVar.dismiss();
                        if (strArr2[0] != null || !ijaVar.c2) {
                            ijaVar.getContext();
                            ijaVar.A0();
                            break;
                        } else {
                            ijaVar.d2 = true;
                            Toast.makeText(ijaVar.getContext(), ve6.M0(2131748525, null), 0).show();
                            break;
                        }
                    }
                }
                break;
            default:
                String[] strArr3 = ijaVar.f2;
                if (ijaVar.L1.m() == 0) {
                    if (ijaVar.e2 || strArr3[0] != null) {
                        ijaVar.dismiss();
                        if (strArr3[0] != null || !ijaVar.c2) {
                            ijaVar.getContext();
                            ijaVar.A0();
                            break;
                        } else {
                            ijaVar.d2 = true;
                            Toast.makeText(ijaVar.getContext(), ve6.M0(2131748525, null), 0).show();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
