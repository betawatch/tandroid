// default package

import android.view.View;
import android.widget.Toast;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dwa implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jxa b;

    public /* synthetic */ dwa(jxa jxaVar, byte b) {
        this.a = b;
        this.b = jxaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        jxa jxaVar = this.b;
        switch (b) {
            case 0:
                jxaVar.L0(true);
                break;
            case 1:
                jxaVar.Y1.a(!r6.a.q, true);
                jxaVar.R0();
                break;
            case 2:
                o8 o8Var = jxaVar.D2;
                if (o8Var != null && o8Var.isShowing()) {
                    jxaVar.D2.d(true);
                }
                jxaVar.L0(false);
                break;
            case 3:
                o8 o8Var2 = jxaVar.D2;
                if (o8Var2 != null && o8Var2.isShowing()) {
                    jxaVar.D2.d(true);
                }
                jxaVar.L0(true);
                break;
            case 4:
                String[] strArr = jxaVar.i2;
                if (jxaVar.O1.m() == 0) {
                    if (jxaVar.h2 || strArr[0] != null) {
                        jxaVar.dismiss();
                        PhotoViewer.r0().C(true, false);
                        if (strArr[0] != null || !jxaVar.f2) {
                            jxaVar.getContext();
                            jxaVar.B0();
                            break;
                        } else {
                            jxaVar.g2 = true;
                            Toast.makeText(jxaVar.getContext(), xo6.M0(2131748415, null), 0).show();
                            break;
                        }
                    }
                }
                break;
            case 5:
                String[] strArr2 = jxaVar.i2;
                if (jxaVar.O1.m() == 0) {
                    if (jxaVar.h2 || strArr2[0] != null) {
                        jxaVar.dismiss();
                        if (strArr2[0] != null || !jxaVar.f2) {
                            jxaVar.getContext();
                            jxaVar.B0();
                            break;
                        } else {
                            jxaVar.g2 = true;
                            Toast.makeText(jxaVar.getContext(), xo6.M0(2131748415, null), 0).show();
                            break;
                        }
                    }
                }
                break;
            default:
                String[] strArr3 = jxaVar.i2;
                if (jxaVar.O1.m() == 0) {
                    if (jxaVar.h2 || strArr3[0] != null) {
                        jxaVar.dismiss();
                        if (strArr3[0] != null || !jxaVar.f2) {
                            jxaVar.getContext();
                            jxaVar.B0();
                            break;
                        } else {
                            jxaVar.g2 = true;
                            Toast.makeText(jxaVar.getContext(), xo6.M0(2131748415, null), 0).show();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
