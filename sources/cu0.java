// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
                ko6 ko6Var = ((xl6) obj).a0;
                if (z) {
                    ko6Var.c.setEditText((EditText) view);
                    ko6Var.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 7:
                x28 x28Var = (x28) obj;
                f = z ? 1.0f : 0.0f;
                x28Var.b(f, f, true);
                break;
            case 8:
                x28 x28Var2 = ((fm6) obj).y;
                f = z ? 1.0f : 0.0f;
                x28Var2.b(f, f, true);
                break;
            case 9:
                x28 x28Var3 = ((mm6) obj).b;
                f = z ? 1.0f : 0.0f;
                x28Var3.b(f, f, true);
                break;
            case 10:
                ko6 ko6Var2 = ((qm6) obj).E;
                if (z) {
                    ko6Var2.c.setEditText((EditText) view);
                    ko6Var2.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 11:
                x28 x28Var4 = ((an6) obj).a;
                f = z ? 1.0f : 0.0f;
                x28Var4.b(f, f, true);
                break;
            case 12:
                ko6 ko6Var3 = ((on6) obj).v0;
                if (z) {
                    ko6Var3.c.setEditText((EditText) view);
                    ko6Var3.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 13:
                x28 x28Var5 = ((jo6) obj).e;
                f = z ? 1.0f : 0.0f;
                x28Var5.b(f, f, true);
                break;
            case 14:
                ((od7) obj).k1.c(z, !TextUtils.isEmpty(r5.l1.getText()));
                break;
            case 15:
                mt7 mt7Var = (mt7) obj;
                if (z && mt7Var.E != null) {
                    mt7Var.R1(true);
                    mt7Var.E.setCloseButtonVisible(true);
                    if (!mt7Var.E.r.isFocused()) {
                        mt7Var.E.r.requestFocus();
                    }
                    bm.H3(mt7Var.E.r);
                    break;
                }
                break;
            case 16:
                x28 x28Var6 = ((PasscodeActivity) obj).f;
                f = z ? 1.0f : 0.0f;
                x28Var6.b(f, f, true);
                break;
            case 17:
                ((fv9) obj).o(z);
                break;
            case 18:
                ((fda) obj).h1.c(z, !TextUtils.isEmpty(r5.i1.getText()));
                break;
            case 19:
                mvb mvbVar = ((f1c) obj).d;
                if (!z) {
                    mvbVar.setText(bm.V2(hi6.M0(2131743741, null)));
                    break;
                } else {
                    mvbVar.setText(bm.V2(hi6.M0(2131743740, null)));
                    break;
                }
            case 20:
                thc thcVar = (thc) obj;
                if (z) {
                    thcVar.b0.setEditText((EditText) view);
                    thcVar.b0.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            default:
                w5d w5dVar = (w5d) obj;
                if (z) {
                    w5dVar.setError(false);
                    w5dVar.e();
                    String lowerCase = w5dVar.a.getText().toString().trim().toLowerCase();
                    if (lowerCase.isEmpty()) {
                        w5dVar.a();
                    } else {
                        w5dVar.f(lowerCase);
                    }
                } else {
                    w5dVar.a();
                    if (!w5dVar.w && !w5dVar.b()) {
                        w5dVar.setError(true);
                    }
                }
                w5dVar.d();
                break;
        }
    }
}
