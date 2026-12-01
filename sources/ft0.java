// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ft0 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ft0(Object obj, byte b) {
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
                it0 it0Var = ((mt0) obj).W;
                f = z ? 1.0f : 0.0f;
                it0Var.b(f, f, true);
                break;
            case 1:
                it0 it0Var2 = ((wj1) obj).K0;
                f = z ? 1.0f : 0.0f;
                it0Var2.b(f, f, true);
                break;
            case 2:
                EditTextBoldCursor editTextBoldCursor = ((tn2) obj).c;
                if (!z && TextUtils.isEmpty(editTextBoldCursor.getText())) {
                    editTextBoldCursor.setText("0");
                    break;
                }
                break;
            case 3:
                EditTextBoldCursor editTextBoldCursor2 = ((un2) obj).d;
                if (!z && TextUtils.isEmpty(editTextBoldCursor2.getText())) {
                    editTextBoldCursor2.setText("0");
                    break;
                }
                break;
            case 4:
                r92 r92Var = (r92) obj;
                if (!z) {
                    r92Var.J();
                    break;
                } else {
                    r92Var.K(true);
                    Runnable runnable = r92Var.h2;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 5:
                yk3 yk3Var = (yk3) obj;
                if (z) {
                    yk3Var.Z.b(true);
                    break;
                }
                break;
            case 6:
                yk6 yk6Var = ((li6) obj).a0;
                if (z) {
                    yk6Var.c.setEditText((EditText) view);
                    yk6Var.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 7:
                ry7 ry7Var = (ry7) obj;
                f = z ? 1.0f : 0.0f;
                ry7Var.b(f, f, true);
                break;
            case 8:
                ry7 ry7Var2 = ((ti6) obj).y;
                f = z ? 1.0f : 0.0f;
                ry7Var2.b(f, f, true);
                break;
            case 9:
                ry7 ry7Var3 = ((aj6) obj).b;
                f = z ? 1.0f : 0.0f;
                ry7Var3.b(f, f, true);
                break;
            case 10:
                yk6 yk6Var2 = ((dj6) obj).E;
                if (z) {
                    yk6Var2.c.setEditText((EditText) view);
                    yk6Var2.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 11:
                ry7 ry7Var4 = ((nj6) obj).a;
                f = z ? 1.0f : 0.0f;
                ry7Var4.b(f, f, true);
                break;
            case 12:
                yk6 yk6Var3 = ((bk6) obj).v0;
                if (z) {
                    yk6Var3.c.setEditText((EditText) view);
                    yk6Var3.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 13:
                ry7 ry7Var5 = ((xk6) obj).e;
                f = z ? 1.0f : 0.0f;
                ry7Var5.b(f, f, true);
                break;
            case 14:
                ((ka7) obj).k1.c(z, !TextUtils.isEmpty(r5.l1.getText()));
                break;
            case 15:
                gq7 gq7Var = (gq7) obj;
                if (z && gq7Var.y != null) {
                    gq7Var.a1(true);
                    gq7Var.y.setCloseButtonVisible(true);
                    if (!gq7Var.y.r.isFocused()) {
                        gq7Var.y.r.requestFocus();
                    }
                    gl.F3(gq7Var.y.r);
                    break;
                }
                break;
            case 16:
                ry7 ry7Var6 = ((PasscodeActivity) obj).f;
                f = z ? 1.0f : 0.0f;
                ry7Var6.b(f, f, true);
                break;
            case 17:
                ((dr9) obj).o(z);
                break;
            case 18:
                ((c9a) obj).h1.c(z, !TextUtils.isEmpty(r5.i1.getText()));
                break;
            case 19:
                lqb lqbVar = ((awb) obj).d;
                if (!z) {
                    lqbVar.setText(gl.T2(ve6.M0(2131743830, null)));
                    break;
                } else {
                    lqbVar.setText(gl.T2(ve6.M0(2131743829, null)));
                    break;
                }
            case 20:
                ry7 ry7Var7 = ((TwoStepVerificationActivity) obj).w;
                f = z ? 1.0f : 0.0f;
                ry7Var7.b(f, f, true);
                break;
            default:
                p0d p0dVar = (p0d) obj;
                if (z) {
                    p0dVar.setError(false);
                    p0dVar.e();
                    String lowerCase = p0dVar.a.getText().toString().trim().toLowerCase();
                    if (lowerCase.isEmpty()) {
                        p0dVar.a();
                    } else {
                        p0dVar.f(lowerCase);
                    }
                } else {
                    p0dVar.a();
                    if (!p0dVar.w && !p0dVar.b()) {
                        p0dVar.setError(true);
                    }
                }
                p0dVar.d();
                break;
        }
    }
}
