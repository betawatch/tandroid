// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class lu0 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lu0(Object obj, byte b) {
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
                ou0 ou0Var = ((ru0) obj).Z;
                f = z ? 1.0f : 0.0f;
                ou0Var.b(f, f, true);
                break;
            case 1:
                ou0 ou0Var2 = ((zk1) obj).N0;
                f = z ? 1.0f : 0.0f;
                ou0Var2.b(f, f, true);
                break;
            case 2:
                EditTextBoldCursor editTextBoldCursor = ((no2) obj).c;
                if (!z && TextUtils.isEmpty(editTextBoldCursor.getText())) {
                    editTextBoldCursor.setText("0");
                    break;
                }
                break;
            case 3:
                EditTextBoldCursor editTextBoldCursor2 = ((po2) obj).d;
                if (!z && TextUtils.isEmpty(editTextBoldCursor2.getText())) {
                    editTextBoldCursor2.setText("0");
                    break;
                }
                break;
            case 4:
                ja2 ja2Var = (ja2) obj;
                if (!z) {
                    ja2Var.K();
                    break;
                } else {
                    ja2Var.L(true);
                    Runnable runnable = ja2Var.k2;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 5:
                an3 an3Var = (an3) obj;
                if (z) {
                    an3Var.c0.b(true);
                    break;
                }
                break;
            case 6:
                kp6 kp6Var = ((vm6) obj).d0;
                if (z) {
                    kp6Var.c.setEditText((EditText) view);
                    kp6Var.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 7:
                w48 w48Var = (w48) obj;
                f = z ? 1.0f : 0.0f;
                w48Var.b(f, f, true);
                break;
            case 8:
                w48 w48Var2 = ((en6) obj).y;
                f = z ? 1.0f : 0.0f;
                w48Var2.b(f, f, true);
                break;
            case 9:
                w48 w48Var3 = ((mn6) obj).b;
                f = z ? 1.0f : 0.0f;
                w48Var3.b(f, f, true);
                break;
            case 10:
                kp6 kp6Var2 = ((pn6) obj).H;
                if (z) {
                    kp6Var2.c.setEditText((EditText) view);
                    kp6Var2.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 11:
                w48 w48Var4 = ((bo6) obj).a;
                f = z ? 1.0f : 0.0f;
                w48Var4.b(f, f, true);
                break;
            case 12:
                kp6 kp6Var3 = ((po6) obj).y0;
                if (z) {
                    kp6Var3.c.setEditText((EditText) view);
                    kp6Var3.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 13:
                w48 w48Var5 = ((jp6) obj).e;
                f = z ? 1.0f : 0.0f;
                w48Var5.b(f, f, true);
                break;
            case 14:
                ((me7) obj).n1.c(z, !TextUtils.isEmpty(r5.o1.getText()));
                break;
            case 15:
                xu7 xu7Var = (xu7) obj;
                if (z && xu7Var.H != null) {
                    xu7Var.Y1(true);
                    xu7Var.H.setCloseButtonVisible(true);
                    if (!xu7Var.H.r.isFocused()) {
                        xu7Var.H.r.requestFocus();
                    }
                    nm.J3(xu7Var.H.r);
                    break;
                }
                break;
            case 16:
                w48 w48Var6 = ((PasscodeActivity) obj).f;
                f = z ? 1.0f : 0.0f;
                w48Var6.b(f, f, true);
                break;
            case 17:
                ((bw9) obj).o(z);
                break;
            case 18:
                ((eea) obj).k1.c(z, !TextUtils.isEmpty(r5.l1.getText()));
                break;
            case 19:
                fje fjeVar = ((yoe) obj).d;
                if (!z) {
                    fjeVar.setText(nm.X2(fj6.M0(2131743600, null)));
                    break;
                } else {
                    fjeVar.setText(nm.X2(fj6.M0(2131743599, null)));
                    break;
                }
            case 20:
                i6f i6fVar = (i6f) obj;
                if (z) {
                    i6fVar.e0.setEditText((EditText) view);
                    i6fVar.e0.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            default:
                jwf jwfVar = (jwf) obj;
                if (z) {
                    jwfVar.setError(false);
                    jwfVar.e();
                    String lowerCase = jwfVar.a.getText().toString().trim().toLowerCase();
                    if (lowerCase.isEmpty()) {
                        jwfVar.a();
                    } else {
                        jwfVar.f(lowerCase);
                    }
                } else {
                    jwfVar.a();
                    if (!jwfVar.w && !jwfVar.b()) {
                        jwfVar.setError(true);
                    }
                }
                jwfVar.d();
                break;
        }
    }
}
