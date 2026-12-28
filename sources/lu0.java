// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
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
                ou0 ou0Var2 = ((yk1) obj).N0;
                f = z ? 1.0f : 0.0f;
                ou0Var2.b(f, f, true);
                break;
            case 2:
                EditTextBoldCursor editTextBoldCursor = ((mo2) obj).c;
                if (!z && TextUtils.isEmpty(editTextBoldCursor.getText())) {
                    editTextBoldCursor.setText("0");
                    break;
                }
                break;
            case 3:
                EditTextBoldCursor editTextBoldCursor2 = ((oo2) obj).d;
                if (!z && TextUtils.isEmpty(editTextBoldCursor2.getText())) {
                    editTextBoldCursor2.setText("0");
                    break;
                }
                break;
            case 4:
                ia2 ia2Var = (ia2) obj;
                if (!z) {
                    ia2Var.K();
                    break;
                } else {
                    ia2Var.L(true);
                    Runnable runnable = ia2Var.k2;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 5:
                zm3 zm3Var = (zm3) obj;
                if (z) {
                    zm3Var.c0.b(true);
                    break;
                }
                break;
            case 6:
                po6 po6Var = ((bm6) obj).d0;
                if (z) {
                    po6Var.c.setEditText((EditText) view);
                    po6Var.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 7:
                f38 f38Var = (f38) obj;
                f = z ? 1.0f : 0.0f;
                f38Var.b(f, f, true);
                break;
            case 8:
                f38 f38Var2 = ((jm6) obj).y;
                f = z ? 1.0f : 0.0f;
                f38Var2.b(f, f, true);
                break;
            case 9:
                f38 f38Var3 = ((qm6) obj).b;
                f = z ? 1.0f : 0.0f;
                f38Var3.b(f, f, true);
                break;
            case 10:
                po6 po6Var2 = ((tm6) obj).H;
                if (z) {
                    po6Var2.c.setEditText((EditText) view);
                    po6Var2.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 11:
                f38 f38Var4 = ((en6) obj).a;
                f = z ? 1.0f : 0.0f;
                f38Var4.b(f, f, true);
                break;
            case 12:
                po6 po6Var3 = ((un6) obj).y0;
                if (z) {
                    po6Var3.c.setEditText((EditText) view);
                    po6Var3.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 13:
                f38 f38Var5 = ((oo6) obj).e;
                f = z ? 1.0f : 0.0f;
                f38Var5.b(f, f, true);
                break;
            case 14:
                ((gd7) obj).n1.c(z, !TextUtils.isEmpty(r5.o1.getText()));
                break;
            case 15:
                st7 st7Var = (st7) obj;
                if (z && st7Var.H != null) {
                    st7Var.Y1(true);
                    st7Var.H.setCloseButtonVisible(true);
                    if (!st7Var.H.r.isFocused()) {
                        st7Var.H.r.requestFocus();
                    }
                    nm.J3(st7Var.H.r);
                    break;
                }
                break;
            case 16:
                f38 f38Var6 = ((PasscodeActivity) obj).f;
                f = z ? 1.0f : 0.0f;
                f38Var6.b(f, f, true);
                break;
            case 17:
                ((hu9) obj).o(z);
                break;
            case 18:
                ((kca) obj).k1.c(z, !TextUtils.isEmpty(r5.l1.getText()));
                break;
            case 19:
                jge jgeVar = ((zle) obj).d;
                if (!z) {
                    jgeVar.setText(nm.X2(ki6.M0(2131743634, null)));
                    break;
                } else {
                    jgeVar.setText(nm.X2(ki6.M0(2131743633, null)));
                    break;
                }
            case 20:
                q2f q2fVar = (q2f) obj;
                if (z) {
                    q2fVar.e0.setEditText((EditText) view);
                    q2fVar.e0.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            default:
                psf psfVar = (psf) obj;
                if (z) {
                    psfVar.setError(false);
                    psfVar.e();
                    String lowerCase = psfVar.a.getText().toString().trim().toLowerCase();
                    if (lowerCase.isEmpty()) {
                        psfVar.a();
                    } else {
                        psfVar.f(lowerCase);
                    }
                } else {
                    psfVar.a();
                    if (!psfVar.w && !psfVar.b()) {
                        psfVar.setError(true);
                    }
                }
                psfVar.d();
                break;
        }
    }
}
