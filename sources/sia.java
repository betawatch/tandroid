// default package

import android.view.View;
import android.widget.Toast;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sia implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zja b;

    public /* synthetic */ sia(zja zjaVar, byte b) {
        this.a = b;
        this.b = zjaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        zja zjaVar = this.b;
        switch (b) {
            case 0:
                zjaVar.K0(true);
                break;
            case 1:
                zjaVar.V1.a(!r6.a.q, true);
                zjaVar.Q0();
                break;
            case 2:
                m8 m8Var = zjaVar.A2;
                if (m8Var != null && m8Var.isShowing()) {
                    zjaVar.A2.d(true);
                }
                zjaVar.K0(false);
                break;
            case 3:
                m8 m8Var2 = zjaVar.A2;
                if (m8Var2 != null && m8Var2.isShowing()) {
                    zjaVar.A2.d(true);
                }
                zjaVar.K0(true);
                break;
            case 4:
                String[] strArr = zjaVar.f2;
                if (zjaVar.L1.m() == 0) {
                    if (zjaVar.e2 || strArr[0] != null) {
                        zjaVar.dismiss();
                        PhotoViewer.r0().z(true, false);
                        if (strArr[0] != null || !zjaVar.c2) {
                            zjaVar.getContext();
                            zjaVar.A0();
                            break;
                        } else {
                            zjaVar.d2 = true;
                            Toast.makeText(zjaVar.getContext(), pf6.M0(2131748522, null), 0).show();
                            break;
                        }
                    }
                }
                break;
            case 5:
                String[] strArr2 = zjaVar.f2;
                if (zjaVar.L1.m() == 0) {
                    if (zjaVar.e2 || strArr2[0] != null) {
                        zjaVar.dismiss();
                        if (strArr2[0] != null || !zjaVar.c2) {
                            zjaVar.getContext();
                            zjaVar.A0();
                            break;
                        } else {
                            zjaVar.d2 = true;
                            Toast.makeText(zjaVar.getContext(), pf6.M0(2131748522, null), 0).show();
                            break;
                        }
                    }
                }
                break;
            default:
                String[] strArr3 = zjaVar.f2;
                if (zjaVar.L1.m() == 0) {
                    if (zjaVar.e2 || strArr3[0] != null) {
                        zjaVar.dismiss();
                        if (strArr3[0] != null || !zjaVar.c2) {
                            zjaVar.getContext();
                            zjaVar.A0();
                            break;
                        } else {
                            zjaVar.d2 = true;
                            Toast.makeText(zjaVar.getContext(), pf6.M0(2131748522, null), 0).show();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
