// default package

import android.view.View;
import android.widget.Toast;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mma implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tna b;

    public /* synthetic */ mma(tna tnaVar, byte b) {
        this.a = b;
        this.b = tnaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        tna tnaVar = this.b;
        switch (b) {
            case 0:
                tnaVar.K0(true);
                break;
            case 1:
                tnaVar.V1.a(!r6.a.q, true);
                tnaVar.Q0();
                break;
            case 2:
                o8 o8Var = tnaVar.A2;
                if (o8Var != null && o8Var.isShowing()) {
                    tnaVar.A2.d(true);
                }
                tnaVar.K0(false);
                break;
            case 3:
                o8 o8Var2 = tnaVar.A2;
                if (o8Var2 != null && o8Var2.isShowing()) {
                    tnaVar.A2.d(true);
                }
                tnaVar.K0(true);
                break;
            case 4:
                String[] strArr = tnaVar.f2;
                if (tnaVar.L1.m() == 0) {
                    if (tnaVar.e2 || strArr[0] != null) {
                        tnaVar.dismiss();
                        PhotoViewer.r0().A(true, false);
                        if (strArr[0] != null || !tnaVar.c2) {
                            tnaVar.getContext();
                            tnaVar.A0();
                            break;
                        } else {
                            tnaVar.d2 = true;
                            Toast.makeText(tnaVar.getContext(), hi6.M0(2131748497, null), 0).show();
                            break;
                        }
                    }
                }
                break;
            case 5:
                String[] strArr2 = tnaVar.f2;
                if (tnaVar.L1.m() == 0) {
                    if (tnaVar.e2 || strArr2[0] != null) {
                        tnaVar.dismiss();
                        if (strArr2[0] != null || !tnaVar.c2) {
                            tnaVar.getContext();
                            tnaVar.A0();
                            break;
                        } else {
                            tnaVar.d2 = true;
                            Toast.makeText(tnaVar.getContext(), hi6.M0(2131748497, null), 0).show();
                            break;
                        }
                    }
                }
                break;
            default:
                String[] strArr3 = tnaVar.f2;
                if (tnaVar.L1.m() == 0) {
                    if (tnaVar.e2 || strArr3[0] != null) {
                        tnaVar.dismiss();
                        if (strArr3[0] != null || !tnaVar.c2) {
                            tnaVar.getContext();
                            tnaVar.A0();
                            break;
                        } else {
                            tnaVar.d2 = true;
                            Toast.makeText(tnaVar.getContext(), hi6.M0(2131748497, null), 0).show();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
