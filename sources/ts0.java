// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
                EditTextBoldCursor editTextBoldCursor = ((an2) obj).c;
                if (!z && TextUtils.isEmpty(editTextBoldCursor.getText())) {
                    editTextBoldCursor.setText("0");
                    break;
                }
                break;
            case 3:
                EditTextBoldCursor editTextBoldCursor2 = ((bn2) obj).d;
                if (!z && TextUtils.isEmpty(editTextBoldCursor2.getText())) {
                    editTextBoldCursor2.setText("0");
                    break;
                }
                break;
            case 4:
                x82 x82Var = (x82) obj;
                if (!z) {
                    x82Var.J();
                    break;
                } else {
                    x82Var.K(true);
                    Runnable runnable = x82Var.h2;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 5:
                gk3 gk3Var = (gk3) obj;
                if (z) {
                    gk3Var.Z.b(true);
                    break;
                }
                break;
            case 6:
                ak6 ak6Var = ((nh6) obj).a0;
                if (z) {
                    ak6Var.c.setEditText((EditText) view);
                    ak6Var.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 7:
                nx7 nx7Var = (nx7) obj;
                f = z ? 1.0f : 0.0f;
                nx7Var.b(f, f, true);
                break;
            case 8:
                nx7 nx7Var2 = ((vh6) obj).y;
                f = z ? 1.0f : 0.0f;
                nx7Var2.b(f, f, true);
                break;
            case 9:
                nx7 nx7Var3 = ((ci6) obj).b;
                f = z ? 1.0f : 0.0f;
                nx7Var3.b(f, f, true);
                break;
            case 10:
                ak6 ak6Var2 = ((fi6) obj).E;
                if (z) {
                    ak6Var2.c.setEditText((EditText) view);
                    ak6Var2.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 11:
                nx7 nx7Var4 = ((pi6) obj).a;
                f = z ? 1.0f : 0.0f;
                nx7Var4.b(f, f, true);
                break;
            case 12:
                ak6 ak6Var3 = ((dj6) obj).v0;
                if (z) {
                    ak6Var3.c.setEditText((EditText) view);
                    ak6Var3.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 13:
                nx7 nx7Var5 = ((zj6) obj).e;
                f = z ? 1.0f : 0.0f;
                nx7Var5.b(f, f, true);
                break;
            case 14:
                ((j97) obj).o1.c(z, !TextUtils.isEmpty(r5.p1.getText()));
                break;
            case 15:
                ep7 ep7Var = (ep7) obj;
                if (z && ep7Var.y != null) {
                    ep7Var.Y0(true);
                    ep7Var.y.setCloseButtonVisible(true);
                    if (!ep7Var.y.r.isFocused()) {
                        ep7Var.y.r.requestFocus();
                    }
                    hl.F3(ep7Var.y.r);
                    break;
                }
                break;
            case 16:
                nx7 nx7Var6 = ((PasscodeActivity) obj).f;
                f = z ? 1.0f : 0.0f;
                nx7Var6.b(f, f, true);
                break;
            case 17:
                ((aq9) obj).o(z);
                break;
            case 18:
                ((z7a) obj).l1.c(z, !TextUtils.isEmpty(r5.m1.getText()));
                break;
            case 19:
                fpb fpbVar = ((vub) obj).d;
                if (!z) {
                    fpbVar.setText(hl.T2(xd6.M0(2131743830, null)));
                    break;
                } else {
                    fpbVar.setText(hl.T2(xd6.M0(2131743829, null)));
                    break;
                }
            case 20:
                nx7 nx7Var7 = ((TwoStepVerificationActivity) obj).w;
                f = z ? 1.0f : 0.0f;
                nx7Var7.b(f, f, true);
                break;
            default:
                mzc mzcVar = (mzc) obj;
                if (z) {
                    mzcVar.setError(false);
                    mzcVar.e();
                    String lowerCase = mzcVar.a.getText().toString().trim().toLowerCase();
                    if (lowerCase.isEmpty()) {
                        mzcVar.a();
                    } else {
                        mzcVar.f(lowerCase);
                    }
                } else {
                    mzcVar.a();
                    if (!mzcVar.w && !mzcVar.b()) {
                        mzcVar.setError(true);
                    }
                }
                mzcVar.d();
                break;
        }
    }
}
