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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class cz implements TextWatcher {
    public final /* synthetic */ byte a;
    public Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ cz(Object obj, Object obj2, byte b) {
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
                    boolean z = ((long) Integer.parseInt(editable.toString())) >= ((fz) obj).c2.e();
                    viewArr[0].animate().alpha(z ? 1.0f : 0.6f).setDuration(180L).start();
                    viewArr[0].setEnabled(z);
                    viewArr[0].setClickable(z);
                    break;
                } catch (Throwable th) {
                    zd4.g(th, true);
                    return;
                }
            case 1:
                b82 b82Var = (b82) ((c30) obj).e;
                y72 y72Var = (y72) this.b;
                if (y72Var.getTag() == null) {
                    zc9 L = b82Var.L.L(b82Var.B0);
                    if (L != null && b82Var.O != null) {
                        for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan);
                        }
                        yw3.l(editable, y72Var.getEditField().getPaint().getFontMetricsInt(), false);
                        b82Var.O.setDirection(1);
                        b82Var.O.setDelegate(y72Var);
                        b82Var.O.setTranslationY(L.a.getY());
                        b82Var.O.e();
                    }
                    b82Var.e0 = editable;
                    if (L != null) {
                        b82Var.w0(b82Var.B0, L.a);
                    }
                    b82Var.h0();
                    break;
                }
                break;
            case 2:
                b82 b82Var2 = (b82) ((c30) obj).e;
                utb utbVar = b82Var2.L;
                z72 z72Var = (z72) this.b;
                View G = utbVar.G(z72Var);
                zc9 U = G != null ? utbVar.U(G) : null;
                if (U != null) {
                    View view = U.a;
                    int b2 = U.b();
                    int i = b2 - b82Var2.F0;
                    if (i >= 0 && i < b82Var2.W.length) {
                        if (b82Var2.O != null) {
                            for (ImageSpan imageSpan2 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                                editable.removeSpan(imageSpan2);
                            }
                            yw3.l(editable, z72Var.getEditField().getPaint().getFontMetricsInt(), false);
                            float y = (view.getY() - gl.M(166.0f)) + view.getMeasuredHeight();
                            if (y > 0.0f) {
                                b82Var2.O.setDirection(0);
                                b82Var2.O.setTranslationY(y);
                            } else {
                                b82Var2.O.setDirection(1);
                                b82Var2.O.setTranslationY(view.getY());
                            }
                            b82Var2.O.setDelegate(z72Var);
                            b82Var2.O.e();
                        }
                        b82Var2.W[i] = editable;
                        b82Var2.w0(b2, z72Var);
                        b82Var2.h0();
                        break;
                    }
                }
                break;
            case 3:
                ((String[]) this.b)[0] = editable.toString();
                ((yn0) obj).run();
                break;
            case 4:
                tn2 tn2Var = (tn2) obj;
                vn2 vn2Var = tn2Var.f;
                if (!tn2Var.e && ((String) this.b) != null && editable != null && !TextUtils.isEmpty(editable) && !Objects.equals(((String) this.b).toString(), editable.toString())) {
                    int b3 = bze.b(Integer.parseInt(editable.toString()), 0, or7.d4);
                    byte b4 = tn2Var.d;
                    int argb = b4 != 1 ? b4 != 2 ? Color.argb(Color.alpha(vn2Var.l1), b3, Color.green(vn2Var.l1), Color.blue(vn2Var.l1)) : Color.argb(Color.alpha(vn2Var.l1), Color.red(vn2Var.l1), Color.green(vn2Var.l1), b3) : Color.argb(Color.alpha(vn2Var.l1), Color.red(vn2Var.l1), b3, Color.blue(vn2Var.l1));
                    int i2 = vn2.p1;
                    vn2Var.z0(argb, 5);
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
                        gl.U3(passcodeActivity.s, false, 0.1f, true, true);
                        break;
                    } else if (!TextUtils.isEmpty(editable) && passcodeActivity.s.getVisibility() != 0) {
                        gl.U3(passcodeActivity.s, true, 0.1f, true, true);
                        break;
                    }
                }
                break;
            case 7:
                mm8 mm8Var = ((km8) obj).d;
                hm8 hm8Var = (hm8) this.b;
                if (hm8Var.getTag() == null) {
                    zc9 L2 = mm8Var.c.L(mm8Var.j0);
                    if (L2 != null && mm8Var.R != null) {
                        for (ImageSpan imageSpan3 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan3);
                        }
                        yw3.l(editable, hm8Var.getEditField().getPaint().getFontMetricsInt(), false);
                        mm8Var.R.setDirection(1);
                        mm8Var.R.setDelegate(hm8Var);
                        mm8Var.R.setTranslationY(L2.a.getY());
                        mm8Var.R.e();
                    }
                    mm8Var.F = editable;
                    if (L2 != null) {
                        mm8Var.t0(mm8Var.j0, L2.a);
                    }
                    mm8Var.k0();
                    break;
                }
                break;
            case 8:
                mm8 mm8Var2 = ((km8) obj).d;
                im8 im8Var = (im8) this.b;
                if (im8Var.getTag() == null) {
                    zc9 L3 = mm8Var2.c.L(mm8Var2.j0);
                    if (L3 != null && mm8Var2.R != null) {
                        for (ImageSpan imageSpan4 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan4);
                        }
                        yw3.l(editable, im8Var.getEditField().getPaint().getFontMetricsInt(), false);
                        mm8Var2.R.setDirection(1);
                        mm8Var2.R.setDelegate(im8Var);
                        mm8Var2.R.setTranslationY(L3.a.getY());
                        mm8Var2.R.e();
                    }
                    mm8Var2.G = editable;
                    if (L3 != null) {
                        mm8Var2.t0(mm8Var2.k0, L3.a);
                    }
                    mm8Var2.k0();
                    break;
                }
                break;
            case 9:
                mm8 mm8Var3 = ((km8) obj).d;
                utb utbVar2 = mm8Var3.c;
                jm8 jm8Var = (jm8) this.b;
                View G2 = utbVar2.G(jm8Var);
                zc9 U2 = G2 != null ? utbVar2.U(G2) : null;
                if (U2 != null) {
                    View view2 = U2.a;
                    int b5 = U2.b() - mm8Var3.o0;
                    if (b5 >= 0 && b5 < mm8Var3.w.length) {
                        if (mm8Var3.R != null) {
                            for (ImageSpan imageSpan5 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                                editable.removeSpan(imageSpan5);
                            }
                            yw3.l(editable, jm8Var.getEditField().getPaint().getFontMetricsInt(), false);
                            float y2 = (view2.getY() - gl.M(166.0f)) + view2.getMeasuredHeight();
                            if (y2 > 0.0f) {
                                mm8Var3.R.setDirection(0);
                                mm8Var3.R.setTranslationY(y2);
                            } else {
                                mm8Var3.R.setDirection(1);
                                mm8Var3.R.setTranslationY(view2.getY());
                            }
                            mm8Var3.R.setDelegate(jm8Var);
                            mm8Var3.R.e();
                        }
                        mm8Var3.w[b5] = editable;
                        mm8Var3.t0(b5, jm8Var);
                        mm8Var3.k0();
                        break;
                    }
                }
                break;
            case 10:
                Runnable[] runnableArr = (Runnable[]) obj;
                if (((TextView) this.b).getAlpha() > 0.0f) {
                    gl.r(runnableArr[0]);
                    gl.d3(runnableArr[0]);
                    break;
                }
                break;
            case 11:
                ((String[]) this.b)[0] = editable.toString();
                ((l44) obj).g3.O(true);
                break;
            case 12:
                ((String[]) this.b)[0] = editable.toString();
                ((l44) obj).g3.O(true);
                break;
            case 13:
                ((String[]) this.b)[0] = editable.toString();
                ((l44) obj).g3.O(true);
                break;
            case 14:
                ((String[]) this.b)[0] = editable.toString();
                ((l44) obj).g3.O(true);
                break;
            case 15:
                ((String[]) this.b)[0] = editable.toString();
                ((l44) obj).g3.O(true);
                break;
            case 16:
                ((String[]) this.b)[0] = editable.toString();
                ((l44) obj).g3.O(true);
                break;
            case 17:
                ((String[]) this.b)[0] = editable.toString();
                ((l44) obj).g3.O(true);
                break;
            default:
                ((pdb) this.b).run();
                tdb tdbVar = (tdb) obj;
                hv3 hv3Var = tdbVar.P1;
                if (!tdbVar.T1) {
                    if (!tdbVar.U1 || editable == null) {
                        tdbVar.T0(editable != null ? editable.toString() : null);
                        break;
                    } else {
                        String substring = editable.toString().substring(8);
                        tdbVar.T1 = true;
                        hv3Var.d.setText(substring);
                        gv3 gv3Var = hv3Var.d;
                        gv3Var.setSelection(0, gv3Var.getText().length());
                        tdbVar.T1 = false;
                        tdbVar.U1 = false;
                        tdbVar.T0(substring);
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
                editText.post(new uv5(this, editText, (AtomicReference) this.c, (byte) 22));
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
                tdb tdbVar = (tdb) this.c;
                if (!tdbVar.T1) {
                    boolean z = false;
                    if (charSequence != null && i == 8 && charSequence.subSequence(0, i).toString().equals("https://") && charSequence.length() >= (i4 = i3 + i) && charSequence.subSequence(i, i4).toString().startsWith("https://")) {
                        z = true;
                    }
                    tdbVar.U1 = z;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ cz(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public cz(tn2 tn2Var) {
        this.a = (byte) 4;
        this.c = tn2Var;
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
