// default package

import android.view.View;
import android.widget.Toast;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ica implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lda b;

    public /* synthetic */ ica(lda ldaVar, byte b) {
        this.a = b;
        this.b = ldaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        lda ldaVar = this.b;
        switch (b) {
            case 0:
                ldaVar.L0(true);
                break;
            case 1:
                ldaVar.Y1.a(!r6.a.q, true);
                ldaVar.R0();
                break;
            case 2:
                o8 o8Var = ldaVar.D2;
                if (o8Var != null && o8Var.isShowing()) {
                    ldaVar.D2.d(true);
                }
                ldaVar.L0(false);
                break;
            case 3:
                o8 o8Var2 = ldaVar.D2;
                if (o8Var2 != null && o8Var2.isShowing()) {
                    ldaVar.D2.d(true);
                }
                ldaVar.L0(true);
                break;
            case 4:
                String[] strArr = ldaVar.i2;
                if (ldaVar.O1.m() == 0) {
                    if (ldaVar.h2 || strArr[0] != null) {
                        ldaVar.dismiss();
                        PhotoViewer.s0().A(true, false);
                        if (strArr[0] != null || !ldaVar.f2) {
                            ldaVar.getContext();
                            ldaVar.B0();
                            break;
                        } else {
                            ldaVar.g2 = true;
                            Toast.makeText(ldaVar.getContext(), md6.M0(2131748415, null), 0).show();
                            break;
                        }
                    }
                }
                break;
            case 5:
                String[] strArr2 = ldaVar.i2;
                if (ldaVar.O1.m() == 0) {
                    if (ldaVar.h2 || strArr2[0] != null) {
                        ldaVar.dismiss();
                        if (strArr2[0] != null || !ldaVar.f2) {
                            ldaVar.getContext();
                            ldaVar.B0();
                            break;
                        } else {
                            ldaVar.g2 = true;
                            Toast.makeText(ldaVar.getContext(), md6.M0(2131748415, null), 0).show();
                            break;
                        }
                    }
                }
                break;
            default:
                String[] strArr3 = ldaVar.i2;
                if (ldaVar.O1.m() == 0) {
                    if (ldaVar.h2 || strArr3[0] != null) {
                        ldaVar.dismiss();
                        if (strArr3[0] != null || !ldaVar.f2) {
                            ldaVar.getContext();
                            ldaVar.B0();
                            break;
                        } else {
                            ldaVar.g2 = true;
                            Toast.makeText(ldaVar.getContext(), md6.M0(2131748415, null), 0).show();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
