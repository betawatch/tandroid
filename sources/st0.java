// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class st0 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ st0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        float f;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                vt0 vt0Var = ((zt0) obj).W;
                f = z ? 1.0f : 0.0f;
                vt0Var.b(f, f, true);
                break;
            case 1:
                vt0 vt0Var2 = ((kk1) obj).K0;
                f = z ? 1.0f : 0.0f;
                vt0Var2.b(f, f, true);
                break;
            case 2:
                EditTextBoldCursor editTextBoldCursor = ((io2) obj).c;
                if (!z && TextUtils.isEmpty(editTextBoldCursor.getText())) {
                    editTextBoldCursor.setText("0");
                    break;
                }
                break;
            case 3:
                EditTextBoldCursor editTextBoldCursor2 = ((jo2) obj).d;
                if (!z && TextUtils.isEmpty(editTextBoldCursor2.getText())) {
                    editTextBoldCursor2.setText("0");
                    break;
                }
                break;
            case 4:
                fa2 fa2Var = (fa2) obj;
                if (!z) {
                    fa2Var.K();
                    break;
                } else {
                    fa2Var.L(true);
                    Runnable runnable = fa2Var.h2;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 5:
                sl3 sl3Var = (sl3) obj;
                if (z) {
                    sl3Var.Z.b(true);
                    break;
                }
                break;
            case 6:
                tl6 tl6Var = ((gj6) obj).a0;
                if (z) {
                    tl6Var.c.setEditText((EditText) view);
                    tl6Var.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 7:
                iz7 iz7Var = (iz7) obj;
                f = z ? 1.0f : 0.0f;
                iz7Var.b(f, f, true);
                break;
            case 8:
                iz7 iz7Var2 = ((oj6) obj).y;
                f = z ? 1.0f : 0.0f;
                iz7Var2.b(f, f, true);
                break;
            case 9:
                iz7 iz7Var3 = ((vj6) obj).b;
                f = z ? 1.0f : 0.0f;
                iz7Var3.b(f, f, true);
                break;
            case 10:
                tl6 tl6Var2 = ((yj6) obj).E;
                if (z) {
                    tl6Var2.c.setEditText((EditText) view);
                    tl6Var2.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 11:
                iz7 iz7Var4 = ((ik6) obj).a;
                f = z ? 1.0f : 0.0f;
                iz7Var4.b(f, f, true);
                break;
            case 12:
                tl6 tl6Var3 = ((wk6) obj).v0;
                if (z) {
                    tl6Var3.c.setEditText((EditText) view);
                    tl6Var3.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 13:
                iz7 iz7Var5 = ((sl6) obj).e;
                f = z ? 1.0f : 0.0f;
                iz7Var5.b(f, f, true);
                break;
            case 14:
                ((eb7) obj).k1.c(z, !TextUtils.isEmpty(r5.l1.getText()));
                break;
            case 15:
                xq7 xq7Var = (xq7) obj;
                if (z && xq7Var.E != null) {
                    xq7Var.n1(true);
                    xq7Var.E.setCloseButtonVisible(true);
                    if (!xq7Var.E.r.isFocused()) {
                        xq7Var.E.r.requestFocus();
                    }
                    pl.G3(xq7Var.E.r);
                    break;
                }
                break;
            case 16:
                iz7 iz7Var6 = ((PasscodeActivity) obj).f;
                f = z ? 1.0f : 0.0f;
                iz7Var6.b(f, f, true);
                break;
            case 17:
                ((ur9) obj).o(z);
                break;
            case 18:
                ((s9a) obj).h1.c(z, !TextUtils.isEmpty(r5.i1.getText()));
                break;
            case 19:
                grb grbVar = ((uwb) obj).d;
                if (!z) {
                    grbVar.setText(pl.U2(qf6.M0(2131743821, null)));
                    break;
                } else {
                    grbVar.setText(pl.U2(qf6.M0(2131743820, null)));
                    break;
                }
            case 20:
                iz7 iz7Var7 = ((TwoStepVerificationActivity) obj).w;
                f = z ? 1.0f : 0.0f;
                iz7Var7.b(f, f, true);
                break;
            default:
                l1d l1dVar = (l1d) obj;
                if (z) {
                    l1dVar.setError(false);
                    l1dVar.e();
                    String lowerCase = l1dVar.a.getText().toString().trim().toLowerCase();
                    if (lowerCase.isEmpty()) {
                        l1dVar.a();
                    } else {
                        l1dVar.f(lowerCase);
                    }
                } else {
                    l1dVar.a();
                    if (!l1dVar.w && !l1dVar.b()) {
                        l1dVar.setError(true);
                    }
                }
                l1dVar.d();
                break;
        }
    }
}
