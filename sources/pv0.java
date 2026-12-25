// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class pv0 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pv0(Object obj, byte b) {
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
                sv0 sv0Var = ((vv0) obj).Z;
                f = z ? 1.0f : 0.0f;
                sv0Var.b(f, f, true);
                break;
            case 1:
                sv0 sv0Var2 = ((nm1) obj).N0;
                f = z ? 1.0f : 0.0f;
                sv0Var2.b(f, f, true);
                break;
            case 2:
                EditTextBoldCursor editTextBoldCursor = ((hr2) obj).c;
                if (!z && TextUtils.isEmpty(editTextBoldCursor.getText())) {
                    editTextBoldCursor.setText("0");
                    break;
                }
                break;
            case 3:
                EditTextBoldCursor editTextBoldCursor2 = ((jr2) obj).d;
                if (!z && TextUtils.isEmpty(editTextBoldCursor2.getText())) {
                    editTextBoldCursor2.setText("0");
                    break;
                }
                break;
            case 4:
                qc2 qc2Var = (qc2) obj;
                if (!z) {
                    qc2Var.K();
                    break;
                } else {
                    qc2Var.L(true);
                    Runnable runnable = qc2Var.k2;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 5:
                eq3 eq3Var = (eq3) obj;
                if (z) {
                    eq3Var.c0.b(true);
                    break;
                }
                break;
            case 6:
                bv6 bv6Var = ((ns6) obj).d0;
                if (z) {
                    bv6Var.c.setEditText((EditText) view);
                    bv6Var.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 7:
                da8 da8Var = (da8) obj;
                f = z ? 1.0f : 0.0f;
                da8Var.b(f, f, true);
                break;
            case 8:
                da8 da8Var2 = ((vs6) obj).y;
                f = z ? 1.0f : 0.0f;
                da8Var2.b(f, f, true);
                break;
            case 9:
                da8 da8Var3 = ((ct6) obj).b;
                f = z ? 1.0f : 0.0f;
                da8Var3.b(f, f, true);
                break;
            case 10:
                bv6 bv6Var2 = ((ft6) obj).H;
                if (z) {
                    bv6Var2.c.setEditText((EditText) view);
                    bv6Var2.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 11:
                da8 da8Var4 = ((qt6) obj).a;
                f = z ? 1.0f : 0.0f;
                da8Var4.b(f, f, true);
                break;
            case 12:
                bv6 bv6Var3 = ((fu6) obj).y0;
                if (z) {
                    bv6Var3.c.setEditText((EditText) view);
                    bv6Var3.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 13:
                da8 da8Var5 = ((av6) obj).e;
                f = z ? 1.0f : 0.0f;
                da8Var5.b(f, f, true);
                break;
            case 14:
                ((ek7) obj).n1.c(z, !TextUtils.isEmpty(r5.o1.getText()));
                break;
            case 15:
                o08 o08Var = (o08) obj;
                if (z && o08Var.H != null) {
                    o08Var.Y1(true);
                    o08Var.H.setCloseButtonVisible(true);
                    if (!o08Var.H.r.isFocused()) {
                        o08Var.H.r.requestFocus();
                    }
                    cn.I3(o08Var.H.r);
                    break;
                }
                break;
            case 16:
                da8 da8Var6 = ((PasscodeActivity) obj).f;
                f = z ? 1.0f : 0.0f;
                da8Var6.b(f, f, true);
                break;
            case 17:
                ((v2a) obj).o(z);
                break;
            case 18:
                ((ula) obj).k1.c(z, !TextUtils.isEmpty(r5.l1.getText()));
                break;
            case 19:
                m4c m4cVar = ((hac) obj).d;
                if (!z) {
                    m4cVar.setText(cn.W2(uo6.M0(2131743634, null)));
                    break;
                } else {
                    m4cVar.setText(cn.W2(uo6.M0(2131743633, null)));
                    break;
                }
            case 20:
                lrc lrcVar = (lrc) obj;
                if (z) {
                    lrcVar.e0.setEditText((EditText) view);
                    lrcVar.e0.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            default:
                nhd nhdVar = (nhd) obj;
                if (z) {
                    nhdVar.setError(false);
                    nhdVar.e();
                    String lowerCase = nhdVar.a.getText().toString().trim().toLowerCase();
                    if (lowerCase.isEmpty()) {
                        nhdVar.a();
                    } else {
                        nhdVar.f(lowerCase);
                    }
                } else {
                    nhdVar.a();
                    if (!nhdVar.w && !nhdVar.b()) {
                        nhdVar.setError(true);
                    }
                }
                nhdVar.d();
                break;
        }
    }
}
