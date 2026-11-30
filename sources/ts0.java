// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ts0 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ts0(Object obj, byte b) {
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
                ws0 ws0Var = ((at0) obj).W;
                f = z ? 1.0f : 0.0f;
                ws0Var.b(f, f, true);
                break;
            case 1:
                ws0 ws0Var2 = ((kj1) obj).K0;
                f = z ? 1.0f : 0.0f;
                ws0Var2.b(f, f, true);
                break;
            case 2:
                EditTextBoldCursor editTextBoldCursor = ((zm2) obj).c;
                if (!z && TextUtils.isEmpty(editTextBoldCursor.getText())) {
                    editTextBoldCursor.setText("0");
                    break;
                }
                break;
            case 3:
                EditTextBoldCursor editTextBoldCursor2 = ((an2) obj).d;
                if (!z && TextUtils.isEmpty(editTextBoldCursor2.getText())) {
                    editTextBoldCursor2.setText("0");
                    break;
                }
                break;
            case 4:
                w82 w82Var = (w82) obj;
                if (!z) {
                    w82Var.J();
                    break;
                } else {
                    w82Var.K(true);
                    Runnable runnable = w82Var.h2;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 5:
                dk3 dk3Var = (dk3) obj;
                if (z) {
                    dk3Var.Z.b(true);
                    break;
                }
                break;
            case 6:
                vi6 vi6Var = ((ig6) obj).a0;
                if (z) {
                    vi6Var.c.setEditText((EditText) view);
                    vi6Var.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 7:
                hw7 hw7Var = (hw7) obj;
                f = z ? 1.0f : 0.0f;
                hw7Var.b(f, f, true);
                break;
            case 8:
                hw7 hw7Var2 = ((qg6) obj).y;
                f = z ? 1.0f : 0.0f;
                hw7Var2.b(f, f, true);
                break;
            case 9:
                hw7 hw7Var3 = ((xg6) obj).b;
                f = z ? 1.0f : 0.0f;
                hw7Var3.b(f, f, true);
                break;
            case 10:
                vi6 vi6Var2 = ((ah6) obj).E;
                if (z) {
                    vi6Var2.c.setEditText((EditText) view);
                    vi6Var2.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 11:
                hw7 hw7Var4 = ((kh6) obj).a;
                f = z ? 1.0f : 0.0f;
                hw7Var4.b(f, f, true);
                break;
            case 12:
                vi6 vi6Var3 = ((yh6) obj).v0;
                if (z) {
                    vi6Var3.c.setEditText((EditText) view);
                    vi6Var3.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 13:
                hw7 hw7Var5 = ((ui6) obj).e;
                f = z ? 1.0f : 0.0f;
                hw7Var5.b(f, f, true);
                break;
            case 14:
                ((h87) obj).o1.c(z, !TextUtils.isEmpty(r5.p1.getText()));
                break;
            case 15:
                zn7 zn7Var = (zn7) obj;
                if (z && zn7Var.y != null) {
                    zn7Var.O0(true);
                    zn7Var.y.setCloseButtonVisible(true);
                    if (!zn7Var.y.r.isFocused()) {
                        zn7Var.y.r.requestFocus();
                    }
                    gl.F3(zn7Var.y.r);
                    break;
                }
                break;
            case 16:
                hw7 hw7Var6 = ((PasscodeActivity) obj).f;
                f = z ? 1.0f : 0.0f;
                hw7Var6.b(f, f, true);
                break;
            case 17:
                ((so9) obj).o(z);
                break;
            case 18:
                ((s6a) obj).l1.c(z, !TextUtils.isEmpty(r5.m1.getText()));
                break;
            case 19:
                xnb xnbVar = ((ntb) obj).d;
                if (!z) {
                    xnbVar.setText(gl.T2(sc6.M0(2131743830, null)));
                    break;
                } else {
                    xnbVar.setText(gl.T2(sc6.M0(2131743829, null)));
                    break;
                }
            case 20:
                hw7 hw7Var7 = ((TwoStepVerificationActivity) obj).w;
                f = z ? 1.0f : 0.0f;
                hw7Var7.b(f, f, true);
                break;
            default:
                uxc uxcVar = (uxc) obj;
                if (z) {
                    uxcVar.setError(false);
                    uxcVar.e();
                    String lowerCase = uxcVar.a.getText().toString().trim().toLowerCase();
                    if (lowerCase.isEmpty()) {
                        uxcVar.a();
                    } else {
                        uxcVar.f(lowerCase);
                    }
                } else {
                    uxcVar.a();
                    if (!uxcVar.w && !uxcVar.b()) {
                        uxcVar.setError(true);
                    }
                }
                uxcVar.d();
                break;
        }
    }
}
