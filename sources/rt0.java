// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rt0 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rt0(Object obj, byte b) {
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
                ut0 ut0Var = ((yt0) obj).W;
                f = z ? 1.0f : 0.0f;
                ut0Var.b(f, f, true);
                break;
            case 1:
                ut0 ut0Var2 = ((jk1) obj).K0;
                f = z ? 1.0f : 0.0f;
                ut0Var2.b(f, f, true);
                break;
            case 2:
                EditTextBoldCursor editTextBoldCursor = ((ho2) obj).c;
                if (!z && TextUtils.isEmpty(editTextBoldCursor.getText())) {
                    editTextBoldCursor.setText("0");
                    break;
                }
                break;
            case 3:
                EditTextBoldCursor editTextBoldCursor2 = ((io2) obj).d;
                if (!z && TextUtils.isEmpty(editTextBoldCursor2.getText())) {
                    editTextBoldCursor2.setText("0");
                    break;
                }
                break;
            case 4:
                ea2 ea2Var = (ea2) obj;
                if (!z) {
                    ea2Var.K();
                    break;
                } else {
                    ea2Var.L(true);
                    Runnable runnable = ea2Var.h2;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 5:
                rl3 rl3Var = (rl3) obj;
                if (z) {
                    rl3Var.Z.b(true);
                    break;
                }
                break;
            case 6:
                rl6 rl6Var = ((ej6) obj).a0;
                if (z) {
                    rl6Var.c.setEditText((EditText) view);
                    rl6Var.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 7:
                hz7 hz7Var = (hz7) obj;
                f = z ? 1.0f : 0.0f;
                hz7Var.b(f, f, true);
                break;
            case 8:
                hz7 hz7Var2 = ((mj6) obj).y;
                f = z ? 1.0f : 0.0f;
                hz7Var2.b(f, f, true);
                break;
            case 9:
                hz7 hz7Var3 = ((tj6) obj).b;
                f = z ? 1.0f : 0.0f;
                hz7Var3.b(f, f, true);
                break;
            case 10:
                rl6 rl6Var2 = ((wj6) obj).E;
                if (z) {
                    rl6Var2.c.setEditText((EditText) view);
                    rl6Var2.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 11:
                hz7 hz7Var4 = ((gk6) obj).a;
                f = z ? 1.0f : 0.0f;
                hz7Var4.b(f, f, true);
                break;
            case 12:
                rl6 rl6Var3 = ((uk6) obj).v0;
                if (z) {
                    rl6Var3.c.setEditText((EditText) view);
                    rl6Var3.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 13:
                hz7 hz7Var5 = ((ql6) obj).e;
                f = z ? 1.0f : 0.0f;
                hz7Var5.b(f, f, true);
                break;
            case 14:
                ((cb7) obj).k1.c(z, !TextUtils.isEmpty(r5.l1.getText()));
                break;
            case 15:
                wq7 wq7Var = (wq7) obj;
                if (z && wq7Var.E != null) {
                    wq7Var.n1(true);
                    wq7Var.E.setCloseButtonVisible(true);
                    if (!wq7Var.E.r.isFocused()) {
                        wq7Var.E.r.requestFocus();
                    }
                    ol.F3(wq7Var.E.r);
                    break;
                }
                break;
            case 16:
                hz7 hz7Var6 = ((PasscodeActivity) obj).f;
                f = z ? 1.0f : 0.0f;
                hz7Var6.b(f, f, true);
                break;
            case 17:
                ((tr9) obj).o(z);
                break;
            case 18:
                ((r9a) obj).h1.c(z, !TextUtils.isEmpty(r5.i1.getText()));
                break;
            case 19:
                frb frbVar = ((uwb) obj).d;
                if (!z) {
                    frbVar.setText(ol.T2(of6.M0(2131743824, null)));
                    break;
                } else {
                    frbVar.setText(ol.T2(of6.M0(2131743823, null)));
                    break;
                }
            case 20:
                hz7 hz7Var7 = ((TwoStepVerificationActivity) obj).w;
                f = z ? 1.0f : 0.0f;
                hz7Var7.b(f, f, true);
                break;
            default:
                k1d k1dVar = (k1d) obj;
                if (z) {
                    k1dVar.setError(false);
                    k1dVar.e();
                    String lowerCase = k1dVar.a.getText().toString().trim().toLowerCase();
                    if (lowerCase.isEmpty()) {
                        k1dVar.a();
                    } else {
                        k1dVar.f(lowerCase);
                    }
                } else {
                    k1dVar.a();
                    if (!k1dVar.w && !k1dVar.b()) {
                        k1dVar.setError(true);
                    }
                }
                k1dVar.d();
                break;
        }
    }
}
