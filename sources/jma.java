// default package

import android.view.View;
import android.widget.Toast;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jma implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qna b;

    public /* synthetic */ jma(qna qnaVar, byte b) {
        this.a = b;
        this.b = qnaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        qna qnaVar = this.b;
        switch (b) {
            case 0:
                qnaVar.K0(true);
                break;
            case 1:
                qnaVar.V1.a(!r6.a.q, true);
                qnaVar.Q0();
                break;
            case 2:
                o8 o8Var = qnaVar.A2;
                if (o8Var != null && o8Var.isShowing()) {
                    qnaVar.A2.d(true);
                }
                qnaVar.K0(false);
                break;
            case 3:
                o8 o8Var2 = qnaVar.A2;
                if (o8Var2 != null && o8Var2.isShowing()) {
                    qnaVar.A2.d(true);
                }
                qnaVar.K0(true);
                break;
            case 4:
                String[] strArr = qnaVar.f2;
                if (qnaVar.L1.m() == 0) {
                    if (qnaVar.e2 || strArr[0] != null) {
                        qnaVar.dismiss();
                        PhotoViewer.r0().A(true, false);
                        if (strArr[0] != null || !qnaVar.c2) {
                            qnaVar.getContext();
                            qnaVar.A0();
                            break;
                        } else {
                            qnaVar.d2 = true;
                            Toast.makeText(qnaVar.getContext(), fi6.M0(2131748497, null), 0).show();
                            break;
                        }
                    }
                }
                break;
            case 5:
                String[] strArr2 = qnaVar.f2;
                if (qnaVar.L1.m() == 0) {
                    if (qnaVar.e2 || strArr2[0] != null) {
                        qnaVar.dismiss();
                        if (strArr2[0] != null || !qnaVar.c2) {
                            qnaVar.getContext();
                            qnaVar.A0();
                            break;
                        } else {
                            qnaVar.d2 = true;
                            Toast.makeText(qnaVar.getContext(), fi6.M0(2131748497, null), 0).show();
                            break;
                        }
                    }
                }
                break;
            default:
                String[] strArr3 = qnaVar.f2;
                if (qnaVar.L1.m() == 0) {
                    if (qnaVar.e2 || strArr3[0] != null) {
                        qnaVar.dismiss();
                        if (strArr3[0] != null || !qnaVar.c2) {
                            qnaVar.getContext();
                            qnaVar.A0();
                            break;
                        } else {
                            qnaVar.d2 = true;
                            Toast.makeText(qnaVar.getContext(), fi6.M0(2131748497, null), 0).show();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
