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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class pz implements TextWatcher {
    public final /* synthetic */ byte a;
    public Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pz(Object obj, Object obj2, byte b) {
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
                    boolean z = ((long) Integer.parseInt(editable.toString())) >= ((sz) obj).c2.e();
                    viewArr[0].animate().alpha(z ? 1.0f : 0.6f).setDuration(180L).start();
                    viewArr[0].setEnabled(z);
                    viewArr[0].setClickable(z);
                    break;
                } catch (Throwable th) {
                    ve4.g(th, true);
                    return;
                }
            case 1:
                o82 o82Var = (o82) ((p30) obj).e;
                l82 l82Var = (l82) this.b;
                if (l82Var.getTag() == null) {
                    pd9 L = o82Var.L.L(o82Var.B0);
                    if (L != null && o82Var.O != null) {
                        for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan);
                        }
                        sx3.l(editable, l82Var.getEditField().getPaint().getFontMetricsInt(), false);
                        o82Var.O.setDirection(1);
                        o82Var.O.setDelegate(l82Var);
                        o82Var.O.setTranslationY(L.a.getY());
                        o82Var.O.e();
                    }
                    o82Var.e0 = editable;
                    if (L != null) {
                        o82Var.w0(o82Var.B0, L.a);
                    }
                    o82Var.h0();
                    break;
                }
                break;
            case 2:
                o82 o82Var2 = (o82) ((p30) obj).e;
                nub nubVar = o82Var2.L;
                m82 m82Var = (m82) this.b;
                View G = nubVar.G(m82Var);
                pd9 U = G != null ? nubVar.U(G) : null;
                if (U != null) {
                    View view = U.a;
                    int b2 = U.b();
                    int i = b2 - o82Var2.F0;
                    if (i >= 0 && i < o82Var2.W.length) {
                        if (o82Var2.O != null) {
                            for (ImageSpan imageSpan2 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                                editable.removeSpan(imageSpan2);
                            }
                            sx3.l(editable, m82Var.getEditField().getPaint().getFontMetricsInt(), false);
                            float y = (view.getY() - ol.M(166.0f)) + view.getMeasuredHeight();
                            if (y > 0.0f) {
                                o82Var2.O.setDirection(0);
                                o82Var2.O.setTranslationY(y);
                            } else {
                                o82Var2.O.setDirection(1);
                                o82Var2.O.setTranslationY(view.getY());
                            }
                            o82Var2.O.setDelegate(m82Var);
                            o82Var2.O.e();
                        }
                        o82Var2.W[i] = editable;
                        o82Var2.w0(b2, m82Var);
                        o82Var2.h0();
                        break;
                    }
                }
                break;
            case 3:
                ((String[]) this.b)[0] = editable.toString();
                ((ko0) obj).run();
                break;
            case 4:
                ho2 ho2Var = (ho2) obj;
                jo2 jo2Var = ho2Var.f;
                if (!ho2Var.e && ((String) this.b) != null && editable != null && !TextUtils.isEmpty(editable) && !Objects.equals(((String) this.b).toString(), editable.toString())) {
                    int b3 = zze.b(Integer.parseInt(editable.toString()), 0, es7.d4);
                    byte b4 = ho2Var.d;
                    int argb = b4 != 1 ? b4 != 2 ? Color.argb(Color.alpha(jo2Var.l1), b3, Color.green(jo2Var.l1), Color.blue(jo2Var.l1)) : Color.argb(Color.alpha(jo2Var.l1), Color.red(jo2Var.l1), Color.green(jo2Var.l1), b3) : Color.argb(Color.alpha(jo2Var.l1), Color.red(jo2Var.l1), b3, Color.blue(jo2Var.l1));
                    int i2 = jo2.p1;
                    jo2Var.z0(argb, 5);
                    break;
                }
                break;
            case 5:
                break;
            case 6:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (passcodeActivity.y == 1 && !passcodeActivity.F) {
                    if (TextUtils.isEmpty(editable) && passcodeActivity.s.getVisibility() != 8) {
                        if (((AtomicBoolean) this.b).get()) {
                            passcodeActivity.s.callOnClick();
                        }
                        ol.U3(passcodeActivity.s, false, 0.1f, true, true);
                        break;
                    } else if (!TextUtils.isEmpty(editable) && passcodeActivity.s.getVisibility() != 0) {
                        ol.U3(passcodeActivity.s, true, 0.1f, true, true);
                        break;
                    }
                }
                break;
            case 7:
                cn8 cn8Var = ((an8) obj).d;
                xm8 xm8Var = (xm8) this.b;
                if (xm8Var.getTag() == null) {
                    pd9 L2 = cn8Var.c.L(cn8Var.j0);
                    if (L2 != null && cn8Var.R != null) {
                        for (ImageSpan imageSpan3 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan3);
                        }
                        sx3.l(editable, xm8Var.getEditField().getPaint().getFontMetricsInt(), false);
                        cn8Var.R.setDirection(1);
                        cn8Var.R.setDelegate(xm8Var);
                        cn8Var.R.setTranslationY(L2.a.getY());
                        cn8Var.R.e();
                    }
                    cn8Var.F = editable;
                    if (L2 != null) {
                        cn8Var.t0(cn8Var.j0, L2.a);
                    }
                    cn8Var.k0();
                    break;
                }
                break;
            case 8:
                cn8 cn8Var2 = ((an8) obj).d;
                ym8 ym8Var = (ym8) this.b;
                if (ym8Var.getTag() == null) {
                    pd9 L3 = cn8Var2.c.L(cn8Var2.j0);
                    if (L3 != null && cn8Var2.R != null) {
                        for (ImageSpan imageSpan4 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan4);
                        }
                        sx3.l(editable, ym8Var.getEditField().getPaint().getFontMetricsInt(), false);
                        cn8Var2.R.setDirection(1);
                        cn8Var2.R.setDelegate(ym8Var);
                        cn8Var2.R.setTranslationY(L3.a.getY());
                        cn8Var2.R.e();
                    }
                    cn8Var2.G = editable;
                    if (L3 != null) {
                        cn8Var2.t0(cn8Var2.k0, L3.a);
                    }
                    cn8Var2.k0();
                    break;
                }
                break;
            case 9:
                cn8 cn8Var3 = ((an8) obj).d;
                nub nubVar2 = cn8Var3.c;
                zm8 zm8Var = (zm8) this.b;
                View G2 = nubVar2.G(zm8Var);
                pd9 U2 = G2 != null ? nubVar2.U(G2) : null;
                if (U2 != null) {
                    View view2 = U2.a;
                    int b5 = U2.b() - cn8Var3.o0;
                    if (b5 >= 0 && b5 < cn8Var3.w.length) {
                        if (cn8Var3.R != null) {
                            for (ImageSpan imageSpan5 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                                editable.removeSpan(imageSpan5);
                            }
                            sx3.l(editable, zm8Var.getEditField().getPaint().getFontMetricsInt(), false);
                            float y2 = (view2.getY() - ol.M(166.0f)) + view2.getMeasuredHeight();
                            if (y2 > 0.0f) {
                                cn8Var3.R.setDirection(0);
                                cn8Var3.R.setTranslationY(y2);
                            } else {
                                cn8Var3.R.setDirection(1);
                                cn8Var3.R.setTranslationY(view2.getY());
                            }
                            cn8Var3.R.setDelegate(zm8Var);
                            cn8Var3.R.e();
                        }
                        cn8Var3.w[b5] = editable;
                        cn8Var3.t0(b5, zm8Var);
                        cn8Var3.k0();
                        break;
                    }
                }
                break;
            case 10:
                Runnable[] runnableArr = (Runnable[]) obj;
                if (((TextView) this.b).getAlpha() > 0.0f) {
                    ol.r(runnableArr[0]);
                    ol.d3(runnableArr[0]);
                    break;
                }
                break;
            case 11:
                ((String[]) this.b)[0] = editable.toString();
                ((g54) obj).g3.O(true);
                break;
            case 12:
                ((String[]) this.b)[0] = editable.toString();
                ((g54) obj).g3.O(true);
                break;
            case 13:
                ((String[]) this.b)[0] = editable.toString();
                ((g54) obj).g3.O(true);
                break;
            case 14:
                ((String[]) this.b)[0] = editable.toString();
                ((g54) obj).g3.O(true);
                break;
            case 15:
                ((String[]) this.b)[0] = editable.toString();
                ((g54) obj).g3.O(true);
                break;
            case 16:
                ((String[]) this.b)[0] = editable.toString();
                ((g54) obj).g3.O(true);
                break;
            case 17:
                ((String[]) this.b)[0] = editable.toString();
                ((g54) obj).g3.O(true);
                break;
            default:
                ((ieb) this.b).run();
                meb mebVar = (meb) obj;
                bw3 bw3Var = mebVar.P1;
                if (!mebVar.T1) {
                    if (!mebVar.U1 || editable == null) {
                        mebVar.T0(editable != null ? editable.toString() : null);
                        break;
                    } else {
                        String substring = editable.toString().substring(8);
                        mebVar.T1 = true;
                        bw3Var.d.setText(substring);
                        aw3 aw3Var = bw3Var.d;
                        aw3Var.setSelection(0, aw3Var.getText().length());
                        mebVar.T1 = false;
                        mebVar.U1 = false;
                        mebVar.T0(substring);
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
                editText.post(new pw5(this, editText, (AtomicReference) this.c, (byte) 22));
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
            case 14:
            case 15:
            case 16:
            case 17:
                break;
            default:
                meb mebVar = (meb) this.c;
                if (!mebVar.T1) {
                    boolean z = false;
                    if (charSequence != null && i == 8 && charSequence.subSequence(0, i).toString().equals("https://") && charSequence.length() >= (i4 = i3 + i) && charSequence.subSequence(i, i4).toString().startsWith("https://")) {
                        z = true;
                    }
                    mebVar.U1 = z;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ pz(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public pz(ho2 ho2Var) {
        this.a = (byte) 4;
        this.c = ho2Var;
    }

    private final void a(Editable editable) {
    }

    private final void A(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void B(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void C(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void D(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void E(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void F(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void G(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void H(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void I(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void J(int i, int i2, int i3, CharSequence charSequence) {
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
