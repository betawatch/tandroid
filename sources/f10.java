// default package

import android.graphics.Color;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import j$.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class f10 implements TextWatcher {
    public final /* synthetic */ byte a;
    public Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ f10(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                View[] viewArr = (View[]) this.b;
                try {
                    boolean z = ((long) Integer.parseInt(editable.toString())) >= ((i10) obj).f2.e();
                    viewArr[0].animate().alpha(z ? 1.0f : 0.6f).setDuration(180L).start();
                    viewArr[0].setEnabled(z);
                    viewArr[0].setClickable(z);
                    break;
                } catch (Throwable th) {
                    mk4.g(th, true);
                    return;
                }
            case 1:
                oa2 oa2Var = (oa2) ((ma2) obj).e;
                ka2 ka2Var = (ka2) this.b;
                if (ka2Var.getTag() == null) {
                    pp9 N = oa2Var.O.N(oa2Var.E0);
                    if (N != null && oa2Var.R != null) {
                        for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan);
                        }
                        p24.l(editable, ka2Var.getEditField().getPaint().getFontMetricsInt(), false);
                        oa2Var.R.setDirection(1);
                        oa2Var.R.setDelegate(ka2Var);
                        oa2Var.R.setTranslationY(N.a.getY());
                        oa2Var.R.e();
                    }
                    oa2Var.h0 = editable;
                    if (N != null) {
                        oa2Var.x0(oa2Var.E0, N.a);
                    }
                    oa2Var.i0();
                    break;
                }
                break;
            case 2:
                oa2 oa2Var2 = (oa2) ((ma2) obj).e;
                esd esdVar = oa2Var2.O;
                la2 la2Var = (la2) this.b;
                View I = esdVar.I(la2Var);
                pp9 W = I != null ? esdVar.W(I) : null;
                if (W != null) {
                    View view = W.a;
                    int b2 = W.b();
                    int i = b2 - oa2Var2.I0;
                    if (i >= 0 && i < oa2Var2.c0.length) {
                        if (oa2Var2.R != null) {
                            for (ImageSpan imageSpan2 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                                editable.removeSpan(imageSpan2);
                            }
                            p24.l(editable, la2Var.getEditField().getPaint().getFontMetricsInt(), false);
                            float y = (view.getY() - an.M(166.0f)) + view.getMeasuredHeight();
                            if (y > 0.0f) {
                                oa2Var2.R.setDirection(0);
                                oa2Var2.R.setTranslationY(y);
                            } else {
                                oa2Var2.R.setDirection(1);
                                oa2Var2.R.setTranslationY(view.getY());
                            }
                            oa2Var2.R.setDelegate(la2Var);
                            oa2Var2.R.e();
                        }
                        oa2Var2.c0[i] = editable;
                        oa2Var2.x0(b2, la2Var);
                        oa2Var2.i0();
                        break;
                    }
                }
                break;
            case 3:
                ((String[]) this.b)[0] = editable.toString();
                ((iq0) obj).run();
                break;
            case 4:
                br2 br2Var = (br2) obj;
                er2 er2Var = br2Var.f;
                if (!br2Var.e && ((String) this.b) != null && editable != null && !TextUtils.isEmpty(editable) && !Objects.equals(((String) this.b).toString(), editable.toString())) {
                    int b3 = x0h.b(Integer.parseInt(editable.toString()), 0, e38.d4);
                    byte b4 = br2Var.d;
                    int argb = b4 != 1 ? b4 != 2 ? Color.argb(Color.alpha(er2Var.o1), b3, Color.green(er2Var.o1), Color.blue(er2Var.o1)) : Color.argb(Color.alpha(er2Var.o1), Color.red(er2Var.o1), Color.green(er2Var.o1), b3) : Color.argb(Color.alpha(er2Var.o1), Color.red(er2Var.o1), b3, Color.blue(er2Var.o1));
                    int i2 = er2.s1;
                    er2Var.A0(argb, 5);
                    break;
                }
                break;
            case 5:
                break;
            case 6:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (passcodeActivity.y == 1 && !passcodeActivity.I) {
                    if (TextUtils.isEmpty(editable) && passcodeActivity.s.getVisibility() != 8) {
                        if (((AtomicBoolean) this.b).get()) {
                            passcodeActivity.s.callOnClick();
                        }
                        an.Y3(passcodeActivity.s, false, 0.1f, true, true);
                        break;
                    } else if (!TextUtils.isEmpty(editable) && passcodeActivity.s.getVisibility() != 0) {
                        an.Y3(passcodeActivity.s, true, 0.1f, true, true);
                        break;
                    }
                }
                break;
            case 7:
                sy8 sy8Var = ((qy8) obj).d;
                ny8 ny8Var = (ny8) this.b;
                if (ny8Var.getTag() == null) {
                    pp9 N2 = sy8Var.c.N(sy8Var.m0);
                    if (N2 != null && sy8Var.U != null) {
                        for (ImageSpan imageSpan3 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan3);
                        }
                        p24.l(editable, ny8Var.getEditField().getPaint().getFontMetricsInt(), false);
                        sy8Var.U.setDirection(1);
                        sy8Var.U.setDelegate(ny8Var);
                        sy8Var.U.setTranslationY(N2.a.getY());
                        sy8Var.U.e();
                    }
                    sy8Var.I = editable;
                    if (N2 != null) {
                        sy8Var.B0(sy8Var.m0, N2.a);
                    }
                    sy8Var.s0();
                    break;
                }
                break;
            case 8:
                sy8 sy8Var2 = ((qy8) obj).d;
                oy8 oy8Var = (oy8) this.b;
                if (oy8Var.getTag() == null) {
                    pp9 N3 = sy8Var2.c.N(sy8Var2.m0);
                    if (N3 != null && sy8Var2.U != null) {
                        for (ImageSpan imageSpan4 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan4);
                        }
                        p24.l(editable, oy8Var.getEditField().getPaint().getFontMetricsInt(), false);
                        sy8Var2.U.setDirection(1);
                        sy8Var2.U.setDelegate(oy8Var);
                        sy8Var2.U.setTranslationY(N3.a.getY());
                        sy8Var2.U.e();
                    }
                    sy8Var2.J = editable;
                    if (N3 != null) {
                        sy8Var2.B0(sy8Var2.n0, N3.a);
                    }
                    sy8Var2.s0();
                    break;
                }
                break;
            case 9:
                sy8 sy8Var3 = ((qy8) obj).d;
                esd esdVar2 = sy8Var3.c;
                py8 py8Var = (py8) this.b;
                View I2 = esdVar2.I(py8Var);
                pp9 W2 = I2 != null ? esdVar2.W(I2) : null;
                if (W2 != null) {
                    View view2 = W2.a;
                    int b5 = W2.b() - sy8Var3.r0;
                    if (b5 >= 0 && b5 < sy8Var3.w.length) {
                        if (sy8Var3.U != null) {
                            for (ImageSpan imageSpan5 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                                editable.removeSpan(imageSpan5);
                            }
                            p24.l(editable, py8Var.getEditField().getPaint().getFontMetricsInt(), false);
                            float y2 = (view2.getY() - an.M(166.0f)) + view2.getMeasuredHeight();
                            if (y2 > 0.0f) {
                                sy8Var3.U.setDirection(0);
                                sy8Var3.U.setTranslationY(y2);
                            } else {
                                sy8Var3.U.setDirection(1);
                                sy8Var3.U.setTranslationY(view2.getY());
                            }
                            sy8Var3.U.setDelegate(py8Var);
                            sy8Var3.U.e();
                        }
                        sy8Var3.w[b5] = editable;
                        sy8Var3.B0(b5, py8Var);
                        sy8Var3.s0();
                        break;
                    }
                }
                break;
            case 10:
                Runnable[] runnableArr = (Runnable[]) obj;
                if (((TextView) this.b).getAlpha() > 0.0f) {
                    an.r(runnableArr[0]);
                    an.h3(runnableArr[0]);
                    break;
                }
                break;
            case 11:
                ((String[]) this.b)[0] = editable.toString();
                ((y94) obj).j3.O(true);
                break;
            case 12:
                ((String[]) this.b)[0] = editable.toString();
                ((y94) obj).j3.O(true);
                break;
            case 13:
                ((String[]) this.b)[0] = editable.toString();
                ((y94) obj).j3.O(true);
                break;
            default:
                ((lpb) this.b).run();
                ksb ksbVar = (ksb) obj;
                q04 q04Var = ksbVar.S1;
                if (!ksbVar.W1) {
                    if (!ksbVar.X1 || editable == null) {
                        ksbVar.U0(editable != null ? editable.toString() : null);
                        break;
                    } else {
                        String substring = editable.toString().substring(8);
                        ksbVar.W1 = true;
                        q04Var.d.setText(substring);
                        p04 p04Var = q04Var.d;
                        p04Var.setSelection(0, p04Var.getText().length());
                        ksbVar.W1 = false;
                        ksbVar.X1 = false;
                        ksbVar.U0(substring);
                        break;
                    }
                }
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.a) {
            case 4:
                this.b = charSequence.toString();
                break;
            case 5:
                EditText editText = (EditText) this.b;
                editText.post(new c56(this, editText, (AtomicReference) this.c, (byte) 27));
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        int i4;
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
                break;
            default:
                ksb ksbVar = (ksb) this.c;
                if (!ksbVar.W1) {
                    boolean z = false;
                    if (charSequence != null && i == 8 && charSequence.subSequence(0, i).toString().equals("https://") && charSequence.length() >= (i4 = i3 + i) && charSequence.subSequence(i, i4).toString().startsWith("https://")) {
                        z = true;
                    }
                    ksbVar.X1 = z;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ f10(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public f10(br2 br2Var) {
        this.a = (byte) 4;
        this.c = br2Var;
    }

    private final void a(Editable editable) {
    }

    private final void A(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void B(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void e(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void f(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void g(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void h(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void i(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void j(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void k(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void l(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void m(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void n(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void o(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void p(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void q(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void r(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void s(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void t(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void u(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void v(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void w(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void x(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void y(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void z(int i, int i2, int i3, CharSequence charSequence) {
    }
}
