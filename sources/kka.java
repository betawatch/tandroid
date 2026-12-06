// default package

import android.view.View;
import android.widget.Toast;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class kka implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qla b;

    public /* synthetic */ kka(qla qlaVar, byte b) {
        this.a = b;
        this.b = qlaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        qla qlaVar = this.b;
        switch (b) {
            case 0:
                qlaVar.K0(true);
                break;
            case 1:
                qlaVar.V1.a(!r6.a.q, true);
                qlaVar.Q0();
                break;
            case 2:
                o8 o8Var = qlaVar.A2;
                if (o8Var != null && o8Var.isShowing()) {
                    qlaVar.A2.d(true);
                }
                qlaVar.K0(false);
                break;
            case 3:
                o8 o8Var2 = qlaVar.A2;
                if (o8Var2 != null && o8Var2.isShowing()) {
                    qlaVar.A2.d(true);
                }
                qlaVar.K0(true);
                break;
            case 4:
                String[] strArr = qlaVar.f2;
                if (qlaVar.L1.m() == 0) {
                    if (qlaVar.e2 || strArr[0] != null) {
                        qlaVar.dismiss();
                        PhotoViewer.r0().B(true, false);
                        if (strArr[0] != null || !qlaVar.c2) {
                            qlaVar.getContext();
                            qlaVar.A0();
                            break;
                        } else {
                            qlaVar.d2 = true;
                            Toast.makeText(qlaVar.getContext(), fg6.M0(2131748523, null), 0).show();
                            break;
                        }
                    }
                }
                break;
            case 5:
                String[] strArr2 = qlaVar.f2;
                if (qlaVar.L1.m() == 0) {
                    if (qlaVar.e2 || strArr2[0] != null) {
                        qlaVar.dismiss();
                        if (strArr2[0] != null || !qlaVar.c2) {
                            qlaVar.getContext();
                            qlaVar.A0();
                            break;
                        } else {
                            qlaVar.d2 = true;
                            Toast.makeText(qlaVar.getContext(), fg6.M0(2131748523, null), 0).show();
                            break;
                        }
                    }
                }
                break;
            default:
                String[] strArr3 = qlaVar.f2;
                if (qlaVar.L1.m() == 0) {
                    if (qlaVar.e2 || strArr3[0] != null) {
                        qlaVar.dismiss();
                        if (strArr3[0] != null || !qlaVar.c2) {
                            qlaVar.getContext();
                            qlaVar.A0();
                            break;
                        } else {
                            qlaVar.d2 = true;
                            Toast.makeText(qlaVar.getContext(), fg6.M0(2131748523, null), 0).show();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
