// default package

import android.view.View;
import android.widget.Toast;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class hna implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ noa b;

    public /* synthetic */ hna(noa noaVar, byte b) {
        this.a = b;
        this.b = noaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        noa noaVar = this.b;
        switch (b) {
            case 0:
                noaVar.L0(true);
                break;
            case 1:
                noaVar.Y1.a(!r6.a.q, true);
                noaVar.R0();
                break;
            case 2:
                m8 m8Var = noaVar.D2;
                if (m8Var != null && m8Var.isShowing()) {
                    noaVar.D2.d(true);
                }
                noaVar.L0(false);
                break;
            case 3:
                m8 m8Var2 = noaVar.D2;
                if (m8Var2 != null && m8Var2.isShowing()) {
                    noaVar.D2.d(true);
                }
                noaVar.L0(true);
                break;
            case 4:
                String[] strArr = noaVar.i2;
                if (noaVar.O1.m() == 0) {
                    if (noaVar.h2 || strArr[0] != null) {
                        noaVar.dismiss();
                        PhotoViewer.s0().A(true, false);
                        if (strArr[0] != null || !noaVar.f2) {
                            noaVar.getContext();
                            noaVar.B0();
                            break;
                        } else {
                            noaVar.g2 = true;
                            Toast.makeText(noaVar.getContext(), fj6.M0(2131748415, null), 0).show();
                            break;
                        }
                    }
                }
                break;
            case 5:
                String[] strArr2 = noaVar.i2;
                if (noaVar.O1.m() == 0) {
                    if (noaVar.h2 || strArr2[0] != null) {
                        noaVar.dismiss();
                        if (strArr2[0] != null || !noaVar.f2) {
                            noaVar.getContext();
                            noaVar.B0();
                            break;
                        } else {
                            noaVar.g2 = true;
                            Toast.makeText(noaVar.getContext(), fj6.M0(2131748415, null), 0).show();
                            break;
                        }
                    }
                }
                break;
            default:
                String[] strArr3 = noaVar.i2;
                if (noaVar.O1.m() == 0) {
                    if (noaVar.h2 || strArr3[0] != null) {
                        noaVar.dismiss();
                        if (strArr3[0] != null || !noaVar.f2) {
                            noaVar.getContext();
                            noaVar.B0();
                            break;
                        } else {
                            noaVar.g2 = true;
                            Toast.makeText(noaVar.getContext(), fj6.M0(2131748415, null), 0).show();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
