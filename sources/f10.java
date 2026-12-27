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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
                    lk4.g(th, true);
                    return;
                }
            case 1:
                na2 na2Var = (na2) ((la2) obj).e;
                ja2 ja2Var = (ja2) this.b;
                if (ja2Var.getTag() == null) {
                    qo9 N = na2Var.O.N(na2Var.E0);
                    if (N != null && na2Var.R != null) {
                        for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan);
                        }
                        o24.l(editable, ja2Var.getEditField().getPaint().getFontMetricsInt(), false);
                        na2Var.R.setDirection(1);
                        na2Var.R.setDelegate(ja2Var);
                        na2Var.R.setTranslationY(N.a.getY());
                        na2Var.R.e();
                    }
                    na2Var.h0 = editable;
                    if (N != null) {
                        na2Var.x0(na2Var.E0, N.a);
                    }
                    na2Var.i0();
                    break;
                }
                break;
            case 2:
                na2 na2Var2 = (na2) ((la2) obj).e;
                vqd vqdVar = na2Var2.O;
                ka2 ka2Var = (ka2) this.b;
                View I = vqdVar.I(ka2Var);
                qo9 W = I != null ? vqdVar.W(I) : null;
                if (W != null) {
                    View view = W.a;
                    int b2 = W.b();
                    int i = b2 - na2Var2.I0;
                    if (i >= 0 && i < na2Var2.c0.length) {
                        if (na2Var2.R != null) {
                            for (ImageSpan imageSpan2 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                                editable.removeSpan(imageSpan2);
                            }
                            o24.l(editable, ka2Var.getEditField().getPaint().getFontMetricsInt(), false);
                            float y = (view.getY() - an.M(166.0f)) + view.getMeasuredHeight();
                            if (y > 0.0f) {
                                na2Var2.R.setDirection(0);
                                na2Var2.R.setTranslationY(y);
                            } else {
                                na2Var2.R.setDirection(1);
                                na2Var2.R.setTranslationY(view.getY());
                            }
                            na2Var2.R.setDelegate(ka2Var);
                            na2Var2.R.e();
                        }
                        na2Var2.c0[i] = editable;
                        na2Var2.x0(b2, ka2Var);
                        na2Var2.i0();
                        break;
                    }
                }
                break;
            case 3:
                ((String[]) this.b)[0] = editable.toString();
                ((iq0) obj).run();
                break;
            case 4:
                ar2 ar2Var = (ar2) obj;
                dr2 dr2Var = ar2Var.f;
                if (!ar2Var.e && ((String) this.b) != null && editable != null && !TextUtils.isEmpty(editable) && !Objects.equals(((String) this.b).toString(), editable.toString())) {
                    int b3 = lzg.b(Integer.parseInt(editable.toString()), 0, q28.d4);
                    byte b4 = ar2Var.d;
                    int argb = b4 != 1 ? b4 != 2 ? Color.argb(Color.alpha(dr2Var.o1), b3, Color.green(dr2Var.o1), Color.blue(dr2Var.o1)) : Color.argb(Color.alpha(dr2Var.o1), Color.red(dr2Var.o1), Color.green(dr2Var.o1), b3) : Color.argb(Color.alpha(dr2Var.o1), Color.red(dr2Var.o1), b3, Color.blue(dr2Var.o1));
                    int i2 = dr2.s1;
                    dr2Var.A0(argb, 5);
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
                sx8 sx8Var = ((qx8) obj).d;
                nx8 nx8Var = (nx8) this.b;
                if (nx8Var.getTag() == null) {
                    qo9 N2 = sx8Var.c.N(sx8Var.m0);
                    if (N2 != null && sx8Var.U != null) {
                        for (ImageSpan imageSpan3 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan3);
                        }
                        o24.l(editable, nx8Var.getEditField().getPaint().getFontMetricsInt(), false);
                        sx8Var.U.setDirection(1);
                        sx8Var.U.setDelegate(nx8Var);
                        sx8Var.U.setTranslationY(N2.a.getY());
                        sx8Var.U.e();
                    }
                    sx8Var.I = editable;
                    if (N2 != null) {
                        sx8Var.B0(sx8Var.m0, N2.a);
                    }
                    sx8Var.s0();
                    break;
                }
                break;
            case 8:
                sx8 sx8Var2 = ((qx8) obj).d;
                ox8 ox8Var = (ox8) this.b;
                if (ox8Var.getTag() == null) {
                    qo9 N3 = sx8Var2.c.N(sx8Var2.m0);
                    if (N3 != null && sx8Var2.U != null) {
                        for (ImageSpan imageSpan4 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan4);
                        }
                        o24.l(editable, ox8Var.getEditField().getPaint().getFontMetricsInt(), false);
                        sx8Var2.U.setDirection(1);
                        sx8Var2.U.setDelegate(ox8Var);
                        sx8Var2.U.setTranslationY(N3.a.getY());
                        sx8Var2.U.e();
                    }
                    sx8Var2.J = editable;
                    if (N3 != null) {
                        sx8Var2.B0(sx8Var2.n0, N3.a);
                    }
                    sx8Var2.s0();
                    break;
                }
                break;
            case 9:
                sx8 sx8Var3 = ((qx8) obj).d;
                vqd vqdVar2 = sx8Var3.c;
                px8 px8Var = (px8) this.b;
                View I2 = vqdVar2.I(px8Var);
                qo9 W2 = I2 != null ? vqdVar2.W(I2) : null;
                if (W2 != null) {
                    View view2 = W2.a;
                    int b5 = W2.b() - sx8Var3.r0;
                    if (b5 >= 0 && b5 < sx8Var3.w.length) {
                        if (sx8Var3.U != null) {
                            for (ImageSpan imageSpan5 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                                editable.removeSpan(imageSpan5);
                            }
                            o24.l(editable, px8Var.getEditField().getPaint().getFontMetricsInt(), false);
                            float y2 = (view2.getY() - an.M(166.0f)) + view2.getMeasuredHeight();
                            if (y2 > 0.0f) {
                                sx8Var3.U.setDirection(0);
                                sx8Var3.U.setTranslationY(y2);
                            } else {
                                sx8Var3.U.setDirection(1);
                                sx8Var3.U.setTranslationY(view2.getY());
                            }
                            sx8Var3.U.setDelegate(px8Var);
                            sx8Var3.U.e();
                        }
                        sx8Var3.w[b5] = editable;
                        sx8Var3.B0(b5, px8Var);
                        sx8Var3.s0();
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
                ((x94) obj).j3.O(true);
                break;
            case 12:
                ((String[]) this.b)[0] = editable.toString();
                ((x94) obj).j3.O(true);
                break;
            case 13:
                ((String[]) this.b)[0] = editable.toString();
                ((x94) obj).j3.O(true);
                break;
            default:
                ((yob) this.b).run();
                lrb lrbVar = (lrb) obj;
                p04 p04Var = lrbVar.S1;
                if (!lrbVar.W1) {
                    if (!lrbVar.X1 || editable == null) {
                        lrbVar.U0(editable != null ? editable.toString() : null);
                        break;
                    } else {
                        String substring = editable.toString().substring(8);
                        lrbVar.W1 = true;
                        p04Var.d.setText(substring);
                        o04 o04Var = p04Var.d;
                        o04Var.setSelection(0, o04Var.getText().length());
                        lrbVar.W1 = false;
                        lrbVar.X1 = false;
                        lrbVar.U0(substring);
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
                editText.post(new a56(this, editText, (AtomicReference) this.c, (byte) 27));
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
                lrb lrbVar = (lrb) this.c;
                if (!lrbVar.W1) {
                    boolean z = false;
                    if (charSequence != null && i == 8 && charSequence.subSequence(0, i).toString().equals("https://") && charSequence.length() >= (i4 = i3 + i) && charSequence.subSequence(i, i4).toString().startsWith("https://")) {
                        z = true;
                    }
                    lrbVar.X1 = z;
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

    public f10(ar2 ar2Var) {
        this.a = (byte) 4;
        this.c = ar2Var;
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
