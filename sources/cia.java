// default package

import android.view.View;
import android.widget.Toast;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cia implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jja b;

    public /* synthetic */ cia(jja jjaVar, byte b) {
        this.a = b;
        this.b = jjaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        jja jjaVar = this.b;
        switch (b) {
            case 0:
                jjaVar.K0(true);
                break;
            case 1:
                jjaVar.V1.a(!r6.a.q, true);
                jjaVar.Q0();
                break;
            case 2:
                m8 m8Var = jjaVar.A2;
                if (m8Var != null && m8Var.isShowing()) {
                    jjaVar.A2.d(true);
                }
                jjaVar.K0(false);
                break;
            case 3:
                m8 m8Var2 = jjaVar.A2;
                if (m8Var2 != null && m8Var2.isShowing()) {
                    jjaVar.A2.d(true);
                }
                jjaVar.K0(true);
                break;
            case 4:
                String[] strArr = jjaVar.f2;
                if (jjaVar.L1.m() == 0) {
                    if (jjaVar.e2 || strArr[0] != null) {
                        jjaVar.dismiss();
                        PhotoViewer.r0().A(true, false);
                        if (strArr[0] != null || !jjaVar.c2) {
                            jjaVar.getContext();
                            jjaVar.A0();
                            break;
                        } else {
                            jjaVar.d2 = true;
                            Toast.makeText(jjaVar.getContext(), ue6.M0(2131748525, null), 0).show();
                            break;
                        }
                    }
                }
                break;
            case 5:
                String[] strArr2 = jjaVar.f2;
                if (jjaVar.L1.m() == 0) {
                    if (jjaVar.e2 || strArr2[0] != null) {
                        jjaVar.dismiss();
                        if (strArr2[0] != null || !jjaVar.c2) {
                            jjaVar.getContext();
                            jjaVar.A0();
                            break;
                        } else {
                            jjaVar.d2 = true;
                            Toast.makeText(jjaVar.getContext(), ue6.M0(2131748525, null), 0).show();
                            break;
                        }
                    }
                }
                break;
            default:
                String[] strArr3 = jjaVar.f2;
                if (jjaVar.L1.m() == 0) {
                    if (jjaVar.e2 || strArr3[0] != null) {
                        jjaVar.dismiss();
                        if (strArr3[0] != null || !jjaVar.c2) {
                            jjaVar.getContext();
                            jjaVar.A0();
                            break;
                        } else {
                            jjaVar.d2 = true;
                            Toast.makeText(jjaVar.getContext(), ue6.M0(2131748525, null), 0).show();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
