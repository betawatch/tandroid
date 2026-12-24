// default package

import android.view.View;
import android.widget.Toast;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class noa implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tpa b;

    public /* synthetic */ noa(tpa tpaVar, byte b) {
        this.a = b;
        this.b = tpaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        tpa tpaVar = this.b;
        switch (b) {
            case 0:
                tpaVar.L0(true);
                break;
            case 1:
                tpaVar.V1.a(!r6.a.q, true);
                tpaVar.R0();
                break;
            case 2:
                o8 o8Var = tpaVar.A2;
                if (o8Var != null && o8Var.isShowing()) {
                    tpaVar.A2.d(true);
                }
                tpaVar.L0(false);
                break;
            case 3:
                o8 o8Var2 = tpaVar.A2;
                if (o8Var2 != null && o8Var2.isShowing()) {
                    tpaVar.A2.d(true);
                }
                tpaVar.L0(true);
                break;
            case 4:
                String[] strArr = tpaVar.f2;
                if (tpaVar.L1.m() == 0) {
                    if (tpaVar.e2 || strArr[0] != null) {
                        tpaVar.dismiss();
                        PhotoViewer.s0().C(true, false);
                        if (strArr[0] != null || !tpaVar.c2) {
                            tpaVar.getContext();
                            tpaVar.B0();
                            break;
                        } else {
                            tpaVar.d2 = true;
                            Toast.makeText(tpaVar.getContext(), wi6.M0(2131748448, null), 0).show();
                            break;
                        }
                    }
                }
                break;
            case 5:
                String[] strArr2 = tpaVar.f2;
                if (tpaVar.L1.m() == 0) {
                    if (tpaVar.e2 || strArr2[0] != null) {
                        tpaVar.dismiss();
                        if (strArr2[0] != null || !tpaVar.c2) {
                            tpaVar.getContext();
                            tpaVar.B0();
                            break;
                        } else {
                            tpaVar.d2 = true;
                            Toast.makeText(tpaVar.getContext(), wi6.M0(2131748448, null), 0).show();
                            break;
                        }
                    }
                }
                break;
            default:
                String[] strArr3 = tpaVar.f2;
                if (tpaVar.L1.m() == 0) {
                    if (tpaVar.e2 || strArr3[0] != null) {
                        tpaVar.dismiss();
                        if (strArr3[0] != null || !tpaVar.c2) {
                            tpaVar.getContext();
                            tpaVar.B0();
                            break;
                        } else {
                            tpaVar.d2 = true;
                            Toast.makeText(tpaVar.getContext(), wi6.M0(2131748448, null), 0).show();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
