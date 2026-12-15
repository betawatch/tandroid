// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
                nm3 nm3Var = (nm3) obj;
                if (z) {
                    nm3Var.Z.b(true);
                    break;
                }
                break;
            case 6:
                io6 io6Var = ((vl6) obj).a0;
                if (z) {
                    io6Var.c.setEditText((EditText) view);
                    io6Var.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 7:
                t28 t28Var = (t28) obj;
                f = z ? 1.0f : 0.0f;
                t28Var.b(f, f, true);
                break;
            case 8:
                t28 t28Var2 = ((dm6) obj).y;
                f = z ? 1.0f : 0.0f;
                t28Var2.b(f, f, true);
                break;
            case 9:
                t28 t28Var3 = ((km6) obj).b;
                f = z ? 1.0f : 0.0f;
                t28Var3.b(f, f, true);
                break;
            case 10:
                io6 io6Var2 = ((om6) obj).E;
                if (z) {
                    io6Var2.c.setEditText((EditText) view);
                    io6Var2.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 11:
                t28 t28Var4 = ((ym6) obj).a;
                f = z ? 1.0f : 0.0f;
                t28Var4.b(f, f, true);
                break;
            case 12:
                io6 io6Var3 = ((mn6) obj).v0;
                if (z) {
                    io6Var3.c.setEditText((EditText) view);
                    io6Var3.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 13:
                t28 t28Var5 = ((ho6) obj).e;
                f = z ? 1.0f : 0.0f;
                t28Var5.b(f, f, true);
                break;
            case 14:
                ((ld7) obj).k1.c(z, !TextUtils.isEmpty(r5.l1.getText()));
                break;
            case 15:
                jt7 jt7Var = (jt7) obj;
                if (z && jt7Var.E != null) {
                    jt7Var.R1(true);
                    jt7Var.E.setCloseButtonVisible(true);
                    if (!jt7Var.E.r.isFocused()) {
                        jt7Var.E.r.requestFocus();
                    }
                    bm.H3(jt7Var.E.r);
                    break;
                }
                break;
            case 16:
                t28 t28Var6 = ((PasscodeActivity) obj).f;
                f = z ? 1.0f : 0.0f;
                t28Var6.b(f, f, true);
                break;
            case 17:
                ((cv9) obj).o(z);
                break;
            case 18:
                ((cda) obj).h1.c(z, !TextUtils.isEmpty(r5.i1.getText()));
                break;
            case 19:
                fvb fvbVar = ((y0c) obj).d;
                if (!z) {
                    fvbVar.setText(bm.V2(fi6.M0(2131743741, null)));
                    break;
                } else {
                    fvbVar.setText(bm.V2(fi6.M0(2131743740, null)));
                    break;
                }
            case 20:
                mhc mhcVar = (mhc) obj;
                if (z) {
                    mhcVar.b0.setEditText((EditText) view);
                    mhcVar.b0.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            default:
                m5d m5dVar = (m5d) obj;
                if (z) {
                    m5dVar.setError(false);
                    m5dVar.e();
                    String lowerCase = m5dVar.a.getText().toString().trim().toLowerCase();
                    if (lowerCase.isEmpty()) {
                        m5dVar.a();
                    } else {
                        m5dVar.f(lowerCase);
                    }
                } else {
                    m5dVar.a();
                    if (!m5dVar.w && !m5dVar.b()) {
                        m5dVar.setError(true);
                    }
                }
                m5dVar.d();
                break;
        }
    }
}
