// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
                sl6 sl6Var = ((fj6) obj).a0;
                if (z) {
                    sl6Var.c.setEditText((EditText) view);
                    sl6Var.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 7:
                iz7 iz7Var = (iz7) obj;
                f = z ? 1.0f : 0.0f;
                iz7Var.b(f, f, true);
                break;
            case 8:
                iz7 iz7Var2 = ((nj6) obj).y;
                f = z ? 1.0f : 0.0f;
                iz7Var2.b(f, f, true);
                break;
            case 9:
                iz7 iz7Var3 = ((uj6) obj).b;
                f = z ? 1.0f : 0.0f;
                iz7Var3.b(f, f, true);
                break;
            case 10:
                sl6 sl6Var2 = ((xj6) obj).E;
                if (z) {
                    sl6Var2.c.setEditText((EditText) view);
                    sl6Var2.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 11:
                iz7 iz7Var4 = ((hk6) obj).a;
                f = z ? 1.0f : 0.0f;
                iz7Var4.b(f, f, true);
                break;
            case 12:
                sl6 sl6Var3 = ((vk6) obj).v0;
                if (z) {
                    sl6Var3.c.setEditText((EditText) view);
                    sl6Var3.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 13:
                iz7 iz7Var5 = ((rl6) obj).e;
                f = z ? 1.0f : 0.0f;
                iz7Var5.b(f, f, true);
                break;
            case 14:
                ((db7) obj).k1.c(z, !TextUtils.isEmpty(r5.l1.getText()));
                break;
            case 15:
                xq7 xq7Var = (xq7) obj;
                if (z && xq7Var.E != null) {
                    xq7Var.n1(true);
                    xq7Var.E.setCloseButtonVisible(true);
                    if (!xq7Var.E.r.isFocused()) {
                        xq7Var.E.r.requestFocus();
                    }
                    ol.F3(xq7Var.E.r);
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
                grb grbVar = ((vwb) obj).d;
                if (!z) {
                    grbVar.setText(ol.T2(pf6.M0(2131743824, null)));
                    break;
                } else {
                    grbVar.setText(ol.T2(pf6.M0(2131743823, null)));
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
