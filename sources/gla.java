// default package

import android.view.View;
import android.widget.Toast;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gla implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nma b;

    public /* synthetic */ gla(nma nmaVar, byte b) {
        this.a = b;
        this.b = nmaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        nma nmaVar = this.b;
        switch (b) {
            case 0:
                nmaVar.K0(true);
                break;
            case 1:
                nmaVar.V1.a(!r6.a.q, true);
                nmaVar.Q0();
                break;
            case 2:
                o8 o8Var = nmaVar.A2;
                if (o8Var != null && o8Var.isShowing()) {
                    nmaVar.A2.d(true);
                }
                nmaVar.K0(false);
                break;
            case 3:
                o8 o8Var2 = nmaVar.A2;
                if (o8Var2 != null && o8Var2.isShowing()) {
                    nmaVar.A2.d(true);
                }
                nmaVar.K0(true);
                break;
            case 4:
                String[] strArr = nmaVar.f2;
                if (nmaVar.L1.m() == 0) {
                    if (nmaVar.e2 || strArr[0] != null) {
                        nmaVar.dismiss();
                        PhotoViewer.r0().B(true, false);
                        if (strArr[0] != null || !nmaVar.c2) {
                            nmaVar.getContext();
                            nmaVar.A0();
                            break;
                        } else {
                            nmaVar.d2 = true;
                            Toast.makeText(nmaVar.getContext(), kh6.M0(2131748514, null), 0).show();
                            break;
                        }
                    }
                }
                break;
            case 5:
                String[] strArr2 = nmaVar.f2;
                if (nmaVar.L1.m() == 0) {
                    if (nmaVar.e2 || strArr2[0] != null) {
                        nmaVar.dismiss();
                        if (strArr2[0] != null || !nmaVar.c2) {
                            nmaVar.getContext();
                            nmaVar.A0();
                            break;
                        } else {
                            nmaVar.d2 = true;
                            Toast.makeText(nmaVar.getContext(), kh6.M0(2131748514, null), 0).show();
                            break;
                        }
                    }
                }
                break;
            default:
                String[] strArr3 = nmaVar.f2;
                if (nmaVar.L1.m() == 0) {
                    if (nmaVar.e2 || strArr3[0] != null) {
                        nmaVar.dismiss();
                        if (strArr3[0] != null || !nmaVar.c2) {
                            nmaVar.getContext();
                            nmaVar.A0();
                            break;
                        } else {
                            nmaVar.d2 = true;
                            Toast.makeText(nmaVar.getContext(), kh6.M0(2131748514, null), 0).show();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
