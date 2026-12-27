// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lv0 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lv0(Object obj, byte b) {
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
                ov0 ov0Var = ((rv0) obj).Z;
                f = z ? 1.0f : 0.0f;
                ov0Var.b(f, f, true);
                break;
            case 1:
                ov0 ov0Var2 = ((im1) obj).N0;
                f = z ? 1.0f : 0.0f;
                ov0Var2.b(f, f, true);
                break;
            case 2:
                EditTextBoldCursor editTextBoldCursor = ((ar2) obj).c;
                if (!z && TextUtils.isEmpty(editTextBoldCursor.getText())) {
                    editTextBoldCursor.setText("0");
                    break;
                }
                break;
            case 3:
                EditTextBoldCursor editTextBoldCursor2 = ((cr2) obj).d;
                if (!z && TextUtils.isEmpty(editTextBoldCursor2.getText())) {
                    editTextBoldCursor2.setText("0");
                    break;
                }
                break;
            case 4:
                jc2 jc2Var = (jc2) obj;
                if (!z) {
                    jc2Var.K();
                    break;
                } else {
                    jc2Var.L(true);
                    Runnable runnable = jc2Var.k2;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 5:
                yp3 yp3Var = (yp3) obj;
                if (z) {
                    yp3Var.c0.b(true);
                    break;
                }
                break;
            case 6:
                vu6 vu6Var = ((hs6) obj).d0;
                if (z) {
                    vu6Var.c.setEditText((EditText) view);
                    vu6Var.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 7:
                y98 y98Var = (y98) obj;
                f = z ? 1.0f : 0.0f;
                y98Var.b(f, f, true);
                break;
            case 8:
                y98 y98Var2 = ((ps6) obj).y;
                f = z ? 1.0f : 0.0f;
                y98Var2.b(f, f, true);
                break;
            case 9:
                y98 y98Var3 = ((ws6) obj).b;
                f = z ? 1.0f : 0.0f;
                y98Var3.b(f, f, true);
                break;
            case 10:
                vu6 vu6Var2 = ((zs6) obj).H;
                if (z) {
                    vu6Var2.c.setEditText((EditText) view);
                    vu6Var2.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 11:
                y98 y98Var4 = ((kt6) obj).a;
                f = z ? 1.0f : 0.0f;
                y98Var4.b(f, f, true);
                break;
            case 12:
                vu6 vu6Var3 = ((au6) obj).y0;
                if (z) {
                    vu6Var3.c.setEditText((EditText) view);
                    vu6Var3.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 13:
                y98 y98Var5 = ((uu6) obj).e;
                f = z ? 1.0f : 0.0f;
                y98Var5.b(f, f, true);
                break;
            case 14:
                ((vj7) obj).n1.c(z, !TextUtils.isEmpty(r5.o1.getText()));
                break;
            case 15:
                k08 k08Var = (k08) obj;
                if (z && k08Var.H != null) {
                    k08Var.Y1(true);
                    k08Var.H.setCloseButtonVisible(true);
                    if (!k08Var.H.r.isFocused()) {
                        k08Var.H.r.requestFocus();
                    }
                    an.J3(k08Var.H.r);
                    break;
                }
                break;
            case 16:
                y98 y98Var6 = ((PasscodeActivity) obj).f;
                f = z ? 1.0f : 0.0f;
                y98Var6.b(f, f, true);
                break;
            case 17:
                ((q2a) obj).o(z);
                break;
            case 18:
                ((mla) obj).k1.c(z, !TextUtils.isEmpty(r5.l1.getText()));
                break;
            case 19:
                ond ondVar = ((jtd) obj).d;
                if (!z) {
                    ondVar.setText(an.X2(oo6.M0(2131743634, null)));
                    break;
                } else {
                    ondVar.setText(an.X2(oo6.M0(2131743633, null)));
                    break;
                }
            case 20:
                mae maeVar = (mae) obj;
                if (z) {
                    maeVar.e0.setEditText((EditText) view);
                    maeVar.e0.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            default:
                p0f p0fVar = (p0f) obj;
                if (z) {
                    p0fVar.setError(false);
                    p0fVar.e();
                    String lowerCase = p0fVar.a.getText().toString().trim().toLowerCase();
                    if (lowerCase.isEmpty()) {
                        p0fVar.a();
                    } else {
                        p0fVar.f(lowerCase);
                    }
                } else {
                    p0fVar.a();
                    if (!p0fVar.w && !p0fVar.b()) {
                        p0fVar.setError(true);
                    }
                }
                p0fVar.d();
                break;
        }
    }
}
