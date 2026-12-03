// default package

import android.view.View;
import android.widget.Toast;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ria implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yja b;

    public /* synthetic */ ria(yja yjaVar, byte b) {
        this.a = b;
        this.b = yjaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        yja yjaVar = this.b;
        switch (b) {
            case 0:
                yjaVar.K0(true);
                break;
            case 1:
                yjaVar.V1.a(!r6.a.q, true);
                yjaVar.Q0();
                break;
            case 2:
                m8 m8Var = yjaVar.A2;
                if (m8Var != null && m8Var.isShowing()) {
                    yjaVar.A2.d(true);
                }
                yjaVar.K0(false);
                break;
            case 3:
                m8 m8Var2 = yjaVar.A2;
                if (m8Var2 != null && m8Var2.isShowing()) {
                    yjaVar.A2.d(true);
                }
                yjaVar.K0(true);
                break;
            case 4:
                String[] strArr = yjaVar.f2;
                if (yjaVar.L1.m() == 0) {
                    if (yjaVar.e2 || strArr[0] != null) {
                        yjaVar.dismiss();
                        PhotoViewer.r0().z(true, false);
                        if (strArr[0] != null || !yjaVar.c2) {
                            yjaVar.getContext();
                            yjaVar.A0();
                            break;
                        } else {
                            yjaVar.d2 = true;
                            Toast.makeText(yjaVar.getContext(), of6.M0(2131748522, null), 0).show();
                            break;
                        }
                    }
                }
                break;
            case 5:
                String[] strArr2 = yjaVar.f2;
                if (yjaVar.L1.m() == 0) {
                    if (yjaVar.e2 || strArr2[0] != null) {
                        yjaVar.dismiss();
                        if (strArr2[0] != null || !yjaVar.c2) {
                            yjaVar.getContext();
                            yjaVar.A0();
                            break;
                        } else {
                            yjaVar.d2 = true;
                            Toast.makeText(yjaVar.getContext(), of6.M0(2131748522, null), 0).show();
                            break;
                        }
                    }
                }
                break;
            default:
                String[] strArr3 = yjaVar.f2;
                if (yjaVar.L1.m() == 0) {
                    if (yjaVar.e2 || strArr3[0] != null) {
                        yjaVar.dismiss();
                        if (strArr3[0] != null || !yjaVar.c2) {
                            yjaVar.getContext();
                            yjaVar.A0();
                            break;
                        } else {
                            yjaVar.d2 = true;
                            Toast.makeText(yjaVar.getContext(), of6.M0(2131748522, null), 0).show();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
