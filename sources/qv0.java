// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qv0 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qv0(Object obj, byte b) {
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
                tv0 tv0Var = ((wv0) obj).Z;
                f = z ? 1.0f : 0.0f;
                tv0Var.b(f, f, true);
                break;
            case 1:
                tv0 tv0Var2 = ((pm1) obj).N0;
                f = z ? 1.0f : 0.0f;
                tv0Var2.b(f, f, true);
                break;
            case 2:
                EditTextBoldCursor editTextBoldCursor = ((jr2) obj).c;
                if (!z && TextUtils.isEmpty(editTextBoldCursor.getText())) {
                    editTextBoldCursor.setText("0");
                    break;
                }
                break;
            case 3:
                EditTextBoldCursor editTextBoldCursor2 = ((lr2) obj).d;
                if (!z && TextUtils.isEmpty(editTextBoldCursor2.getText())) {
                    editTextBoldCursor2.setText("0");
                    break;
                }
                break;
            case 4:
                sc2 sc2Var = (sc2) obj;
                if (!z) {
                    sc2Var.K();
                    break;
                } else {
                    sc2Var.L(true);
                    Runnable runnable = sc2Var.k2;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 5:
                gq3 gq3Var = (gq3) obj;
                if (z) {
                    gq3Var.c0.b(true);
                    break;
                }
                break;
            case 6:
                ev6 ev6Var = ((ps6) obj).d0;
                if (z) {
                    ev6Var.c.setEditText((EditText) view);
                    ev6Var.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 7:
                ab8 ab8Var = (ab8) obj;
                f = z ? 1.0f : 0.0f;
                ab8Var.b(f, f, true);
                break;
            case 8:
                ab8 ab8Var2 = ((ys6) obj).y;
                f = z ? 1.0f : 0.0f;
                ab8Var2.b(f, f, true);
                break;
            case 9:
                ab8 ab8Var3 = ((ft6) obj).b;
                f = z ? 1.0f : 0.0f;
                ab8Var3.b(f, f, true);
                break;
            case 10:
                ev6 ev6Var2 = ((it6) obj).H;
                if (z) {
                    ev6Var2.c.setEditText((EditText) view);
                    ev6Var2.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 11:
                ab8 ab8Var4 = ((tt6) obj).a;
                f = z ? 1.0f : 0.0f;
                ab8Var4.b(f, f, true);
                break;
            case 12:
                ev6 ev6Var3 = ((iu6) obj).y0;
                if (z) {
                    ev6Var3.c.setEditText((EditText) view);
                    ev6Var3.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 13:
                ab8 ab8Var5 = ((dv6) obj).e;
                f = z ? 1.0f : 0.0f;
                ab8Var5.b(f, f, true);
                break;
            case 14:
                ((tk7) obj).n1.c(z, !TextUtils.isEmpty(r5.o1.getText()));
                break;
            case 15:
                c18 c18Var = (c18) obj;
                if (z && c18Var.H != null) {
                    c18Var.Y1(true);
                    c18Var.H.setCloseButtonVisible(true);
                    if (!c18Var.H.r.isFocused()) {
                        c18Var.H.r.requestFocus();
                    }
                    cn.I3(c18Var.H.r);
                    break;
                }
                break;
            case 16:
                ab8 ab8Var6 = ((PasscodeActivity) obj).f;
                f = z ? 1.0f : 0.0f;
                ab8Var6.b(f, f, true);
                break;
            case 17:
                ((w3a) obj).o(z);
                break;
            case 18:
                ((uma) obj).k1.c(z, !TextUtils.isEmpty(r5.l1.getText()));
                break;
            case 19:
                s5c s5cVar = ((qbc) obj).d;
                if (!z) {
                    s5cVar.setText(cn.W2(xo6.M0(2131743631, null)));
                    break;
                } else {
                    s5cVar.setText(cn.W2(xo6.M0(2131743630, null)));
                    break;
                }
            case 20:
                usc uscVar = (usc) obj;
                if (z) {
                    uscVar.e0.setEditText((EditText) view);
                    uscVar.e0.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            default:
                wid widVar = (wid) obj;
                if (z) {
                    widVar.setError(false);
                    widVar.e();
                    String lowerCase = widVar.a.getText().toString().trim().toLowerCase();
                    if (lowerCase.isEmpty()) {
                        widVar.a();
                    } else {
                        widVar.f(lowerCase);
                    }
                } else {
                    widVar.a();
                    if (!widVar.w && !widVar.b()) {
                        widVar.setError(true);
                    }
                }
                widVar.d();
                break;
        }
    }
}
