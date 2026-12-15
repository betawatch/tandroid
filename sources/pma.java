// default package

import android.view.View;
import android.widget.Toast;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pma implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wna b;

    public /* synthetic */ pma(wna wnaVar, byte b) {
        this.a = b;
        this.b = wnaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        wna wnaVar = this.b;
        switch (b) {
            case 0:
                wnaVar.K0(true);
                break;
            case 1:
                wnaVar.V1.a(!r6.a.q, true);
                wnaVar.Q0();
                break;
            case 2:
                o8 o8Var = wnaVar.A2;
                if (o8Var != null && o8Var.isShowing()) {
                    wnaVar.A2.d(true);
                }
                wnaVar.K0(false);
                break;
            case 3:
                o8 o8Var2 = wnaVar.A2;
                if (o8Var2 != null && o8Var2.isShowing()) {
                    wnaVar.A2.d(true);
                }
                wnaVar.K0(true);
                break;
            case 4:
                String[] strArr = wnaVar.f2;
                if (wnaVar.L1.m() == 0) {
                    if (wnaVar.e2 || strArr[0] != null) {
                        wnaVar.dismiss();
                        PhotoViewer.r0().A(true, false);
                        if (strArr[0] != null || !wnaVar.c2) {
                            wnaVar.getContext();
                            wnaVar.A0();
                            break;
                        } else {
                            wnaVar.d2 = true;
                            Toast.makeText(wnaVar.getContext(), ki6.M0(2131748497, null), 0).show();
                            break;
                        }
                    }
                }
                break;
            case 5:
                String[] strArr2 = wnaVar.f2;
                if (wnaVar.L1.m() == 0) {
                    if (wnaVar.e2 || strArr2[0] != null) {
                        wnaVar.dismiss();
                        if (strArr2[0] != null || !wnaVar.c2) {
                            wnaVar.getContext();
                            wnaVar.A0();
                            break;
                        } else {
                            wnaVar.d2 = true;
                            Toast.makeText(wnaVar.getContext(), ki6.M0(2131748497, null), 0).show();
                            break;
                        }
                    }
                }
                break;
            default:
                String[] strArr3 = wnaVar.f2;
                if (wnaVar.L1.m() == 0) {
                    if (wnaVar.e2 || strArr3[0] != null) {
                        wnaVar.dismiss();
                        if (strArr3[0] != null || !wnaVar.c2) {
                            wnaVar.getContext();
                            wnaVar.A0();
                            break;
                        } else {
                            wnaVar.d2 = true;
                            Toast.makeText(wnaVar.getContext(), ki6.M0(2131748497, null), 0).show();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
