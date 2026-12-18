// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qu0 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qu0(Object obj, byte b) {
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
                tu0 tu0Var = ((xu0) obj).Z;
                f = z ? 1.0f : 0.0f;
                tu0Var.b(f, f, true);
                break;
            case 1:
                tu0 tu0Var2 = ((rl1) obj).N0;
                f = z ? 1.0f : 0.0f;
                tu0Var2.b(f, f, true);
                break;
            case 2:
                EditTextBoldCursor editTextBoldCursor = ((gq2) obj).c;
                if (!z && TextUtils.isEmpty(editTextBoldCursor.getText())) {
                    editTextBoldCursor.setText("0");
                    break;
                }
                break;
            case 3:
                EditTextBoldCursor editTextBoldCursor2 = ((iq2) obj).d;
                if (!z && TextUtils.isEmpty(editTextBoldCursor2.getText())) {
                    editTextBoldCursor2.setText("0");
                    break;
                }
                break;
            case 4:
                rb2 rb2Var = (rb2) obj;
                if (!z) {
                    rb2Var.K();
                    break;
                } else {
                    rb2Var.L(true);
                    Runnable runnable = rb2Var.k2;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 5:
                bp3 bp3Var = (bp3) obj;
                if (z) {
                    bp3Var.c0.b(true);
                    break;
                }
                break;
            case 6:
                ut6 ut6Var = ((fr6) obj).d0;
                if (z) {
                    ut6Var.c.setEditText((EditText) view);
                    ut6Var.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 7:
                l98 l98Var = (l98) obj;
                f = z ? 1.0f : 0.0f;
                l98Var.b(f, f, true);
                break;
            case 8:
                l98 l98Var2 = ((nr6) obj).y;
                f = z ? 1.0f : 0.0f;
                l98Var2.b(f, f, true);
                break;
            case 9:
                l98 l98Var3 = ((ur6) obj).b;
                f = z ? 1.0f : 0.0f;
                l98Var3.b(f, f, true);
                break;
            case 10:
                ut6 ut6Var2 = ((yr6) obj).H;
                if (z) {
                    ut6Var2.c.setEditText((EditText) view);
                    ut6Var2.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 11:
                l98 l98Var4 = ((is6) obj).a;
                f = z ? 1.0f : 0.0f;
                l98Var4.b(f, f, true);
                break;
            case 12:
                ut6 ut6Var3 = ((ys6) obj).y0;
                if (z) {
                    ut6Var3.c.setEditText((EditText) view);
                    ut6Var3.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 13:
                l98 l98Var5 = ((tt6) obj).e;
                f = z ? 1.0f : 0.0f;
                l98Var5.b(f, f, true);
                break;
            case 14:
                ((hj7) obj).n1.c(z, !TextUtils.isEmpty(r5.o1.getText()));
                break;
            case 15:
                pz7 pz7Var = (pz7) obj;
                if (z && pz7Var.H != null) {
                    pz7Var.Y1(true);
                    pz7Var.H.setCloseButtonVisible(true);
                    if (!pz7Var.H.r.isFocused()) {
                        pz7Var.H.r.requestFocus();
                    }
                    cm.H3(pz7Var.H.r);
                    break;
                }
                break;
            case 16:
                l98 l98Var6 = ((PasscodeActivity) obj).f;
                f = z ? 1.0f : 0.0f;
                l98Var6.b(f, f, true);
                break;
            case 17:
                ((g2a) obj).o(z);
                break;
            case 18:
                ((dla) obj).k1.c(z, !TextUtils.isEmpty(r5.l1.getText()));
                break;
            case 19:
                r3c r3cVar = ((o9c) obj).d;
                if (!z) {
                    r3cVar.setText(cm.V2(on6.M0(2131743705, null)));
                    break;
                } else {
                    r3cVar.setText(cm.V2(on6.M0(2131743704, null)));
                    break;
                }
            case 20:
                mqc mqcVar = (mqc) obj;
                if (z) {
                    mqcVar.e0.setEditText((EditText) view);
                    mqcVar.e0.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            default:
                igd igdVar = (igd) obj;
                if (z) {
                    igdVar.setError(false);
                    igdVar.e();
                    String lowerCase = igdVar.a.getText().toString().trim().toLowerCase();
                    if (lowerCase.isEmpty()) {
                        igdVar.a();
                    } else {
                        igdVar.f(lowerCase);
                    }
                } else {
                    igdVar.a();
                    if (!igdVar.w && !igdVar.b()) {
                        igdVar.setError(true);
                    }
                }
                igdVar.d();
                break;
        }
    }
}
