// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cu0 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cu0(Object obj, byte b) {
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
                fu0 fu0Var = ((ju0) obj).W;
                f = z ? 1.0f : 0.0f;
                fu0Var.b(f, f, true);
                break;
            case 1:
                fu0 fu0Var2 = ((vk1) obj).K0;
                f = z ? 1.0f : 0.0f;
                fu0Var2.b(f, f, true);
                break;
            case 2:
                EditTextBoldCursor editTextBoldCursor = ((cp2) obj).c;
                if (!z && TextUtils.isEmpty(editTextBoldCursor.getText())) {
                    editTextBoldCursor.setText("0");
                    break;
                }
                break;
            case 3:
                EditTextBoldCursor editTextBoldCursor2 = ((ep2) obj).d;
                if (!z && TextUtils.isEmpty(editTextBoldCursor2.getText())) {
                    editTextBoldCursor2.setText("0");
                    break;
                }
                break;
            case 4:
                oa2 oa2Var = (oa2) obj;
                if (!z) {
                    oa2Var.K();
                    break;
                } else {
                    oa2Var.L(true);
                    Runnable runnable = oa2Var.h2;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 5:
                om3 om3Var = (om3) obj;
                if (z) {
                    om3Var.Z.b(true);
                    break;
                }
                break;
            case 6:
                no6 no6Var = ((am6) obj).a0;
                if (z) {
                    no6Var.c.setEditText((EditText) view);
                    no6Var.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 7:
                b38 b38Var = (b38) obj;
                f = z ? 1.0f : 0.0f;
                b38Var.b(f, f, true);
                break;
            case 8:
                b38 b38Var2 = ((im6) obj).y;
                f = z ? 1.0f : 0.0f;
                b38Var2.b(f, f, true);
                break;
            case 9:
                b38 b38Var3 = ((pm6) obj).b;
                f = z ? 1.0f : 0.0f;
                b38Var3.b(f, f, true);
                break;
            case 10:
                no6 no6Var2 = ((tm6) obj).E;
                if (z) {
                    no6Var2.c.setEditText((EditText) view);
                    no6Var2.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 11:
                b38 b38Var4 = ((dn6) obj).a;
                f = z ? 1.0f : 0.0f;
                b38Var4.b(f, f, true);
                break;
            case 12:
                no6 no6Var3 = ((rn6) obj).v0;
                if (z) {
                    no6Var3.c.setEditText((EditText) view);
                    no6Var3.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 13:
                b38 b38Var5 = ((mo6) obj).e;
                f = z ? 1.0f : 0.0f;
                b38Var5.b(f, f, true);
                break;
            case 14:
                ((rd7) obj).k1.c(z, !TextUtils.isEmpty(r5.l1.getText()));
                break;
            case 15:
                pt7 pt7Var = (pt7) obj;
                if (z && pt7Var.E != null) {
                    pt7Var.R1(true);
                    pt7Var.E.setCloseButtonVisible(true);
                    if (!pt7Var.E.r.isFocused()) {
                        pt7Var.E.r.requestFocus();
                    }
                    bm.H3(pt7Var.E.r);
                    break;
                }
                break;
            case 16:
                b38 b38Var6 = ((PasscodeActivity) obj).f;
                f = z ? 1.0f : 0.0f;
                b38Var6.b(f, f, true);
                break;
            case 17:
                ((jv9) obj).o(z);
                break;
            case 18:
                ((ida) obj).h1.c(z, !TextUtils.isEmpty(r5.i1.getText()));
                break;
            case 19:
                qvb qvbVar = ((j1c) obj).d;
                if (!z) {
                    qvbVar.setText(bm.V2(ki6.M0(2131743741, null)));
                    break;
                } else {
                    qvbVar.setText(bm.V2(ki6.M0(2131743740, null)));
                    break;
                }
            case 20:
                xhc xhcVar = (xhc) obj;
                if (z) {
                    xhcVar.b0.setEditText((EditText) view);
                    xhcVar.b0.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            default:
                a6d a6dVar = (a6d) obj;
                if (z) {
                    a6dVar.setError(false);
                    a6dVar.e();
                    String lowerCase = a6dVar.a.getText().toString().trim().toLowerCase();
                    if (lowerCase.isEmpty()) {
                        a6dVar.a();
                    } else {
                        a6dVar.f(lowerCase);
                    }
                } else {
                    a6dVar.a();
                    if (!a6dVar.w && !a6dVar.b()) {
                        a6dVar.setError(true);
                    }
                }
                a6dVar.d();
                break;
        }
    }
}
