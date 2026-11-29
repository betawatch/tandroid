// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ut0 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ut0(Object obj, byte b) {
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
                xt0 xt0Var = ((au0) obj).W;
                f = z ? 1.0f : 0.0f;
                xt0Var.b(f, f, true);
                break;
            case 1:
                xt0 xt0Var2 = ((jk1) obj).K0;
                f = z ? 1.0f : 0.0f;
                xt0Var2.b(f, f, true);
                break;
            case 2:
                EditTextBoldCursor editTextBoldCursor = ((xn2) obj).c;
                if (!z && TextUtils.isEmpty(editTextBoldCursor.getText())) {
                    editTextBoldCursor.setText("0");
                    break;
                }
                break;
            case 3:
                EditTextBoldCursor editTextBoldCursor2 = ((yn2) obj).d;
                if (!z && TextUtils.isEmpty(editTextBoldCursor2.getText())) {
                    editTextBoldCursor2.setText("0");
                    break;
                }
                break;
            case 4:
                t92 t92Var = (t92) obj;
                if (!z) {
                    t92Var.J();
                    break;
                } else {
                    t92Var.K(true);
                    Runnable runnable = t92Var.h2;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 5:
                bl3 bl3Var = (bl3) obj;
                if (z) {
                    bl3Var.Z.b(true);
                    break;
                }
                break;
            case 6:
                rj6 rj6Var = ((dh6) obj).a0;
                if (z) {
                    rj6Var.c.setEditText((EditText) view);
                    rj6Var.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 7:
                qw7 qw7Var = (qw7) obj;
                f = z ? 1.0f : 0.0f;
                qw7Var.b(f, f, true);
                break;
            case 8:
                qw7 qw7Var2 = ((mh6) obj).y;
                f = z ? 1.0f : 0.0f;
                qw7Var2.b(f, f, true);
                break;
            case 9:
                qw7 qw7Var3 = ((th6) obj).b;
                f = z ? 1.0f : 0.0f;
                qw7Var3.b(f, f, true);
                break;
            case 10:
                rj6 rj6Var2 = ((wh6) obj).E;
                if (z) {
                    rj6Var2.c.setEditText((EditText) view);
                    rj6Var2.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 11:
                qw7 qw7Var4 = ((gi6) obj).a;
                f = z ? 1.0f : 0.0f;
                qw7Var4.b(f, f, true);
                break;
            case 12:
                rj6 rj6Var3 = ((vi6) obj).v0;
                if (z) {
                    rj6Var3.c.setEditText((EditText) view);
                    rj6Var3.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 13:
                qw7 qw7Var5 = ((qj6) obj).e;
                f = z ? 1.0f : 0.0f;
                qw7Var5.b(f, f, true);
                break;
            case 14:
                ((d97) obj).o1.c(z, !TextUtils.isEmpty(r5.p1.getText()));
                break;
            case 15:
                qo7 qo7Var = (qo7) obj;
                if (z && qo7Var.y != null) {
                    qo7Var.I0(true);
                    qo7Var.y.setCloseButtonVisible(true);
                    if (!qo7Var.y.r.isFocused()) {
                        qo7Var.y.r.requestFocus();
                    }
                    hm.E3(qo7Var.y.r);
                    break;
                }
                break;
            case 16:
                qw7 qw7Var6 = ((PasscodeActivity) obj).f;
                f = z ? 1.0f : 0.0f;
                qw7Var6.b(f, f, true);
                break;
            case 17:
                ((cp9) obj).o(z);
                break;
            case 18:
                ((z6a) obj).l1.c(z, !TextUtils.isEmpty(r5.m1.getText()));
                break;
            case 19:
                job jobVar = ((aub) obj).d;
                if (!z) {
                    jobVar.setText(hm.S2(nd6.M0(2131743806, null)));
                    break;
                } else {
                    jobVar.setText(hm.S2(nd6.M0(2131743805, null)));
                    break;
                }
            case 20:
                qw7 qw7Var7 = ((TwoStepVerificationActivity) obj).w;
                f = z ? 1.0f : 0.0f;
                qw7Var7.b(f, f, true);
                break;
            default:
                eyc eycVar = (eyc) obj;
                if (z) {
                    eycVar.setError(false);
                    eycVar.e();
                    String lowerCase = eycVar.a.getText().toString().trim().toLowerCase();
                    if (lowerCase.isEmpty()) {
                        eycVar.a();
                    } else {
                        eycVar.f(lowerCase);
                    }
                } else {
                    eycVar.a();
                    if (!eycVar.w && !eycVar.b()) {
                        eycVar.setError(true);
                    }
                }
                eycVar.d();
                break;
        }
    }
}
