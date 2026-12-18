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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class h00 implements TextWatcher {
    public final /* synthetic */ byte a;
    public Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ h00(Object obj, Object obj2, byte b) {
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
                    boolean z = ((long) Integer.parseInt(editable.toString())) >= ((k00) obj).f2.e();
                    viewArr[0].animate().alpha(z ? 1.0f : 0.6f).setDuration(180L).start();
                    viewArr[0].setEnabled(z);
                    viewArr[0].setClickable(z);
                    break;
                } catch (Throwable th) {
                    pj4.g(th, true);
                    return;
                }
            case 1:
                y92 y92Var = (y92) ((w92) obj).e;
                u92 u92Var = (u92) this.b;
                if (u92Var.getTag() == null) {
                    co9 N = y92Var.O.N(y92Var.E0);
                    if (N != null && y92Var.R != null) {
                        for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan);
                        }
                        m14.l(editable, u92Var.getEditField().getPaint().getFontMetricsInt(), false);
                        y92Var.R.setDirection(1);
                        y92Var.R.setDelegate(u92Var);
                        y92Var.R.setTranslationY(N.a.getY());
                        y92Var.R.e();
                    }
                    y92Var.h0 = editable;
                    if (N != null) {
                        y92Var.w0(y92Var.E0, N.a);
                    }
                    y92Var.h0();
                    break;
                }
                break;
            case 2:
                y92 y92Var2 = (y92) ((w92) obj).e;
                a7c a7cVar = y92Var2.O;
                v92 v92Var = (v92) this.b;
                View I = a7cVar.I(v92Var);
                co9 W = I != null ? a7cVar.W(I) : null;
                if (W != null) {
                    View view = W.a;
                    int b2 = W.b();
                    int i = b2 - y92Var2.I0;
                    if (i >= 0 && i < y92Var2.c0.length) {
                        if (y92Var2.R != null) {
                            for (ImageSpan imageSpan2 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                                editable.removeSpan(imageSpan2);
                            }
                            m14.l(editable, v92Var.getEditField().getPaint().getFontMetricsInt(), false);
                            float y = (view.getY() - cm.M(166.0f)) + view.getMeasuredHeight();
                            if (y > 0.0f) {
                                y92Var2.R.setDirection(0);
                                y92Var2.R.setTranslationY(y);
                            } else {
                                y92Var2.R.setDirection(1);
                                y92Var2.R.setTranslationY(view.getY());
                            }
                            y92Var2.R.setDelegate(v92Var);
                            y92Var2.R.e();
                        }
                        y92Var2.c0[i] = editable;
                        y92Var2.w0(b2, v92Var);
                        y92Var2.h0();
                        break;
                    }
                }
                break;
            case 3:
                ((String[]) this.b)[0] = editable.toString();
                ((mp0) obj).run();
                break;
            case 4:
                gq2 gq2Var = (gq2) obj;
                jq2 jq2Var = gq2Var.f;
                if (!gq2Var.e && ((String) this.b) != null && editable != null && !TextUtils.isEmpty(editable) && !Objects.equals(((String) this.b).toString(), editable.toString())) {
                    int b3 = dff.b(Integer.parseInt(editable.toString()), 0, v18.d4);
                    byte b4 = gq2Var.d;
                    int argb = b4 != 1 ? b4 != 2 ? Color.argb(Color.alpha(jq2Var.o1), b3, Color.green(jq2Var.o1), Color.blue(jq2Var.o1)) : Color.argb(Color.alpha(jq2Var.o1), Color.red(jq2Var.o1), Color.green(jq2Var.o1), b3) : Color.argb(Color.alpha(jq2Var.o1), Color.red(jq2Var.o1), b3, Color.blue(jq2Var.o1));
                    int i2 = jq2.s1;
                    jq2Var.y0(argb, 5);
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
                        cm.W3(passcodeActivity.s, false, 0.1f, true, true);
                        break;
                    } else if (!TextUtils.isEmpty(editable) && passcodeActivity.s.getVisibility() != 0) {
                        cm.W3(passcodeActivity.s, true, 0.1f, true, true);
                        break;
                    }
                }
                break;
            case 7:
                kx8 kx8Var = ((ix8) obj).d;
                fx8 fx8Var = (fx8) this.b;
                if (fx8Var.getTag() == null) {
                    co9 N2 = kx8Var.c.N(kx8Var.m0);
                    if (N2 != null && kx8Var.U != null) {
                        for (ImageSpan imageSpan3 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan3);
                        }
                        m14.l(editable, fx8Var.getEditField().getPaint().getFontMetricsInt(), false);
                        kx8Var.U.setDirection(1);
                        kx8Var.U.setDelegate(fx8Var);
                        kx8Var.U.setTranslationY(N2.a.getY());
                        kx8Var.U.e();
                    }
                    kx8Var.I = editable;
                    if (N2 != null) {
                        kx8Var.B0(kx8Var.m0, N2.a);
                    }
                    kx8Var.r0();
                    break;
                }
                break;
            case 8:
                kx8 kx8Var2 = ((ix8) obj).d;
                gx8 gx8Var = (gx8) this.b;
                if (gx8Var.getTag() == null) {
                    co9 N3 = kx8Var2.c.N(kx8Var2.m0);
                    if (N3 != null && kx8Var2.U != null) {
                        for (ImageSpan imageSpan4 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan4);
                        }
                        m14.l(editable, gx8Var.getEditField().getPaint().getFontMetricsInt(), false);
                        kx8Var2.U.setDirection(1);
                        kx8Var2.U.setDelegate(gx8Var);
                        kx8Var2.U.setTranslationY(N3.a.getY());
                        kx8Var2.U.e();
                    }
                    kx8Var2.J = editable;
                    if (N3 != null) {
                        kx8Var2.B0(kx8Var2.n0, N3.a);
                    }
                    kx8Var2.r0();
                    break;
                }
                break;
            case 9:
                kx8 kx8Var3 = ((ix8) obj).d;
                a7c a7cVar2 = kx8Var3.c;
                hx8 hx8Var = (hx8) this.b;
                View I2 = a7cVar2.I(hx8Var);
                co9 W2 = I2 != null ? a7cVar2.W(I2) : null;
                if (W2 != null) {
                    View view2 = W2.a;
                    int b5 = W2.b() - kx8Var3.r0;
                    if (b5 >= 0 && b5 < kx8Var3.w.length) {
                        if (kx8Var3.U != null) {
                            for (ImageSpan imageSpan5 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                                editable.removeSpan(imageSpan5);
                            }
                            m14.l(editable, hx8Var.getEditField().getPaint().getFontMetricsInt(), false);
                            float y2 = (view2.getY() - cm.M(166.0f)) + view2.getMeasuredHeight();
                            if (y2 > 0.0f) {
                                kx8Var3.U.setDirection(0);
                                kx8Var3.U.setTranslationY(y2);
                            } else {
                                kx8Var3.U.setDirection(1);
                                kx8Var3.U.setTranslationY(view2.getY());
                            }
                            kx8Var3.U.setDelegate(hx8Var);
                            kx8Var3.U.e();
                        }
                        kx8Var3.w[b5] = editable;
                        kx8Var3.B0(b5, hx8Var);
                        kx8Var3.r0();
                        break;
                    }
                }
                break;
            case 10:
                Runnable[] runnableArr = (Runnable[]) obj;
                if (((TextView) this.b).getAlpha() > 0.0f) {
                    cm.r(runnableArr[0]);
                    cm.f3(runnableArr[0]);
                    break;
                }
                break;
            case 11:
                ((String[]) this.b)[0] = editable.toString();
                ((x84) obj).k3.O(true);
                break;
            case 12:
                ((String[]) this.b)[0] = editable.toString();
                ((x84) obj).k3.O(true);
                break;
            case 13:
                ((String[]) this.b)[0] = editable.toString();
                ((x84) obj).k3.O(true);
                break;
            default:
                ((hob) this.b).run();
                oqb oqbVar = (oqb) obj;
                nz3 nz3Var = oqbVar.S1;
                if (!oqbVar.W1) {
                    if (!oqbVar.X1 || editable == null) {
                        oqbVar.T0(editable != null ? editable.toString() : null);
                        break;
                    } else {
                        String substring = editable.toString().substring(8);
                        oqbVar.W1 = true;
                        nz3Var.d.setText(substring);
                        mz3 mz3Var = nz3Var.d;
                        mz3Var.setSelection(0, mz3Var.getText().length());
                        oqbVar.W1 = false;
                        oqbVar.X1 = false;
                        oqbVar.T0(substring);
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
                editText.post(new t46(this, editText, (AtomicReference) this.c, (byte) 25));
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
                oqb oqbVar = (oqb) this.c;
                if (!oqbVar.W1) {
                    boolean z = false;
                    if (charSequence != null && i == 8 && charSequence.subSequence(0, i).toString().equals("https://") && charSequence.length() >= (i4 = i3 + i) && charSequence.subSequence(i, i4).toString().startsWith("https://")) {
                        z = true;
                    }
                    oqbVar.X1 = z;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ h00(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public h00(gq2 gq2Var) {
        this.a = (byte) 4;
        this.c = gq2Var;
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
