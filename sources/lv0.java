// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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
                ov0 ov0Var2 = ((jm1) obj).N0;
                f = z ? 1.0f : 0.0f;
                ov0Var2.b(f, f, true);
                break;
            case 2:
                EditTextBoldCursor editTextBoldCursor = ((br2) obj).c;
                if (!z && TextUtils.isEmpty(editTextBoldCursor.getText())) {
                    editTextBoldCursor.setText("0");
                    break;
                }
                break;
            case 3:
                EditTextBoldCursor editTextBoldCursor2 = ((dr2) obj).d;
                if (!z && TextUtils.isEmpty(editTextBoldCursor2.getText())) {
                    editTextBoldCursor2.setText("0");
                    break;
                }
                break;
            case 4:
                kc2 kc2Var = (kc2) obj;
                if (!z) {
                    kc2Var.K();
                    break;
                } else {
                    kc2Var.L(true);
                    Runnable runnable = kc2Var.k2;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 5:
                zp3 zp3Var = (zp3) obj;
                if (z) {
                    zp3Var.c0.b(true);
                    break;
                }
                break;
            case 6:
                xu6 xu6Var = ((js6) obj).d0;
                if (z) {
                    xu6Var.c.setEditText((EditText) view);
                    xu6Var.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 7:
                wa8 wa8Var = (wa8) obj;
                f = z ? 1.0f : 0.0f;
                wa8Var.b(f, f, true);
                break;
            case 8:
                wa8 wa8Var2 = ((rs6) obj).y;
                f = z ? 1.0f : 0.0f;
                wa8Var2.b(f, f, true);
                break;
            case 9:
                wa8 wa8Var3 = ((ys6) obj).b;
                f = z ? 1.0f : 0.0f;
                wa8Var3.b(f, f, true);
                break;
            case 10:
                xu6 xu6Var2 = ((bt6) obj).H;
                if (z) {
                    xu6Var2.c.setEditText((EditText) view);
                    xu6Var2.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 11:
                wa8 wa8Var4 = ((mt6) obj).a;
                f = z ? 1.0f : 0.0f;
                wa8Var4.b(f, f, true);
                break;
            case 12:
                xu6 xu6Var3 = ((cu6) obj).y0;
                if (z) {
                    xu6Var3.c.setEditText((EditText) view);
                    xu6Var3.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 13:
                wa8 wa8Var5 = ((wu6) obj).e;
                f = z ? 1.0f : 0.0f;
                wa8Var5.b(f, f, true);
                break;
            case 14:
                ((jk7) obj).n1.c(z, !TextUtils.isEmpty(r5.o1.getText()));
                break;
            case 15:
                y08 y08Var = (y08) obj;
                if (z && y08Var.H != null) {
                    y08Var.Y1(true);
                    y08Var.H.setCloseButtonVisible(true);
                    if (!y08Var.H.r.isFocused()) {
                        y08Var.H.r.requestFocus();
                    }
                    an.J3(y08Var.H.r);
                    break;
                }
                break;
            case 16:
                wa8 wa8Var6 = ((PasscodeActivity) obj).f;
                f = z ? 1.0f : 0.0f;
                wa8Var6.b(f, f, true);
                break;
            case 17:
                ((p3a) obj).o(z);
                break;
            case 18:
                ((mma) obj).k1.c(z, !TextUtils.isEmpty(r5.l1.getText()));
                break;
            case 19:
                xod xodVar = ((tud) obj).d;
                if (!z) {
                    xodVar.setText(an.X2(qo6.M0(2131743634, null)));
                    break;
                } else {
                    xodVar.setText(an.X2(qo6.M0(2131743633, null)));
                    break;
                }
            case 20:
                ybe ybeVar = (ybe) obj;
                if (z) {
                    ybeVar.e0.setEditText((EditText) view);
                    ybeVar.e0.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            default:
                e2f e2fVar = (e2f) obj;
                if (z) {
                    e2fVar.setError(false);
                    e2fVar.e();
                    String lowerCase = e2fVar.a.getText().toString().trim().toLowerCase();
                    if (lowerCase.isEmpty()) {
                        e2fVar.a();
                    } else {
                        e2fVar.f(lowerCase);
                    }
                } else {
                    e2fVar.a();
                    if (!e2fVar.w && !e2fVar.b()) {
                        e2fVar.setError(true);
                    }
                }
                e2fVar.d();
                break;
        }
    }
}
