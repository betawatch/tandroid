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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class qz implements TextWatcher {
    public final /* synthetic */ byte a;
    public Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qz(Object obj, Object obj2, byte b) {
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
                    boolean z = ((long) Integer.parseInt(editable.toString())) >= ((tz) obj).g2.e();
                    viewArr[0].animate().alpha(z ? 1.0f : 0.6f).setDuration(180L).start();
                    viewArr[0].setEnabled(z);
                    viewArr[0].setClickable(z);
                    break;
                } catch (Throwable th) {
                    fd4.g(th, true);
                    return;
                }
            case 1:
                d82 d82Var = (d82) ((s30) obj).e;
                a82 a82Var = (a82) this.b;
                if (a82Var.getTag() == null) {
                    xa9 L = d82Var.s.L(d82Var.q0);
                    if (L != null && d82Var.y != null) {
                        for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan);
                        }
                        uw3.l(editable, a82Var.getEditField().getPaint().getFontMetricsInt(), false);
                        d82Var.y.setDirection(1);
                        d82Var.y.setDelegate(a82Var);
                        d82Var.y.setTranslationY(L.a.getY());
                        d82Var.y.e();
                    }
                    d82Var.Q = editable;
                    if (L != null) {
                        d82Var.i0(d82Var.q0, L.a);
                    }
                    d82Var.S();
                    break;
                }
                break;
            case 2:
                d82 d82Var2 = (d82) ((s30) obj).e;
                srb srbVar = d82Var2.s;
                b82 b82Var = (b82) this.b;
                View G = srbVar.G(b82Var);
                xa9 U = G != null ? srbVar.U(G) : null;
                if (U != null) {
                    View view = U.a;
                    int b2 = U.b();
                    int i = b2 - d82Var2.u0;
                    if (i >= 0 && i < d82Var2.L.length) {
                        if (d82Var2.y != null) {
                            for (ImageSpan imageSpan2 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                                editable.removeSpan(imageSpan2);
                            }
                            uw3.l(editable, b82Var.getEditField().getPaint().getFontMetricsInt(), false);
                            float y = (view.getY() - hm.L(166.0f)) + view.getMeasuredHeight();
                            if (y > 0.0f) {
                                d82Var2.y.setDirection(0);
                                d82Var2.y.setTranslationY(y);
                            } else {
                                d82Var2.y.setDirection(1);
                                d82Var2.y.setTranslationY(view.getY());
                            }
                            d82Var2.y.setDelegate(b82Var);
                            d82Var2.y.e();
                        }
                        d82Var2.L[i] = editable;
                        d82Var2.i0(b2, b82Var);
                        d82Var2.S();
                        break;
                    }
                }
                break;
            case 3:
                ((String[]) this.b)[0] = editable.toString();
                ((no0) obj).run();
                break;
            case 4:
                xn2 xn2Var = (xn2) obj;
                zn2 zn2Var = xn2Var.f;
                if (!xn2Var.e && ((String) this.b) != null && editable != null && !TextUtils.isEmpty(editable) && !Objects.equals(((String) this.b).toString(), editable.toString())) {
                    int b3 = owe.b(Integer.parseInt(editable.toString()), 0, op7.d4);
                    byte b4 = xn2Var.d;
                    int argb = b4 != 1 ? b4 != 2 ? Color.argb(Color.alpha(zn2Var.p1), b3, Color.green(zn2Var.p1), Color.blue(zn2Var.p1)) : Color.argb(Color.alpha(zn2Var.p1), Color.red(zn2Var.p1), Color.green(zn2Var.p1), b3) : Color.argb(Color.alpha(zn2Var.p1), Color.red(zn2Var.p1), b3, Color.blue(zn2Var.p1));
                    int i2 = zn2.t1;
                    zn2Var.F0(argb, 5);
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
                        hm.T3(passcodeActivity.s, false, 0.1f, true, true);
                        break;
                    } else if (!TextUtils.isEmpty(editable) && passcodeActivity.s.getVisibility() != 0) {
                        hm.T3(passcodeActivity.s, true, 0.1f, true, true);
                        break;
                    }
                }
                break;
            case 7:
                ik8 ik8Var = ((gk8) obj).d;
                dk8 dk8Var = (dk8) this.b;
                if (dk8Var.getTag() == null) {
                    xa9 L2 = ik8Var.c.L(ik8Var.j0);
                    if (L2 != null && ik8Var.R != null) {
                        for (ImageSpan imageSpan3 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan3);
                        }
                        uw3.l(editable, dk8Var.getEditField().getPaint().getFontMetricsInt(), false);
                        ik8Var.R.setDirection(1);
                        ik8Var.R.setDelegate(dk8Var);
                        ik8Var.R.setTranslationY(L2.a.getY());
                        ik8Var.R.e();
                    }
                    ik8Var.F = editable;
                    if (L2 != null) {
                        ik8Var.t0(ik8Var.j0, L2.a);
                    }
                    ik8Var.k0();
                    break;
                }
                break;
            case 8:
                ik8 ik8Var2 = ((gk8) obj).d;
                ek8 ek8Var = (ek8) this.b;
                if (ek8Var.getTag() == null) {
                    xa9 L3 = ik8Var2.c.L(ik8Var2.j0);
                    if (L3 != null && ik8Var2.R != null) {
                        for (ImageSpan imageSpan4 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan4);
                        }
                        uw3.l(editable, ek8Var.getEditField().getPaint().getFontMetricsInt(), false);
                        ik8Var2.R.setDirection(1);
                        ik8Var2.R.setDelegate(ek8Var);
                        ik8Var2.R.setTranslationY(L3.a.getY());
                        ik8Var2.R.e();
                    }
                    ik8Var2.G = editable;
                    if (L3 != null) {
                        ik8Var2.t0(ik8Var2.k0, L3.a);
                    }
                    ik8Var2.k0();
                    break;
                }
                break;
            case 9:
                ik8 ik8Var3 = ((gk8) obj).d;
                srb srbVar2 = ik8Var3.c;
                fk8 fk8Var = (fk8) this.b;
                View G2 = srbVar2.G(fk8Var);
                xa9 U2 = G2 != null ? srbVar2.U(G2) : null;
                if (U2 != null) {
                    View view2 = U2.a;
                    int b5 = U2.b() - ik8Var3.o0;
                    if (b5 >= 0 && b5 < ik8Var3.w.length) {
                        if (ik8Var3.R != null) {
                            for (ImageSpan imageSpan5 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                                editable.removeSpan(imageSpan5);
                            }
                            uw3.l(editable, fk8Var.getEditField().getPaint().getFontMetricsInt(), false);
                            float y2 = (view2.getY() - hm.L(166.0f)) + view2.getMeasuredHeight();
                            if (y2 > 0.0f) {
                                ik8Var3.R.setDirection(0);
                                ik8Var3.R.setTranslationY(y2);
                            } else {
                                ik8Var3.R.setDirection(1);
                                ik8Var3.R.setTranslationY(view2.getY());
                            }
                            ik8Var3.R.setDelegate(fk8Var);
                            ik8Var3.R.e();
                        }
                        ik8Var3.w[b5] = editable;
                        ik8Var3.t0(b5, fk8Var);
                        ik8Var3.k0();
                        break;
                    }
                }
                break;
            case 10:
                Runnable[] runnableArr = (Runnable[]) obj;
                if (((TextView) this.b).getAlpha() > 0.0f) {
                    hm.r(runnableArr[0]);
                    hm.c3(runnableArr[0]);
                    break;
                }
                break;
            case 11:
                ((String[]) this.b)[0] = editable.toString();
                ((i44) obj).g3.O(true);
                break;
            case 12:
                ((String[]) this.b)[0] = editable.toString();
                ((i44) obj).g3.O(true);
                break;
            case 13:
                ((String[]) this.b)[0] = editable.toString();
                ((i44) obj).g3.O(true);
                break;
            case 14:
                ((String[]) this.b)[0] = editable.toString();
                ((i44) obj).g3.O(true);
                break;
            case 15:
                ((String[]) this.b)[0] = editable.toString();
                ((i44) obj).g3.O(true);
                break;
            case 16:
                ((String[]) this.b)[0] = editable.toString();
                ((i44) obj).g3.O(true);
                break;
            case 17:
                ((String[]) this.b)[0] = editable.toString();
                ((i44) obj).g3.O(true);
                break;
            default:
                ((e5b) this.b).run();
                pbb pbbVar = (pbb) obj;
                iv3 iv3Var = pbbVar.T1;
                if (!pbbVar.X1) {
                    if (!pbbVar.Y1 || editable == null) {
                        pbbVar.Z0(editable != null ? editable.toString() : null);
                        break;
                    } else {
                        String substring = editable.toString().substring(8);
                        pbbVar.X1 = true;
                        iv3Var.d.setText(substring);
                        hv3 hv3Var = iv3Var.d;
                        hv3Var.setSelection(0, hv3Var.getText().length());
                        pbbVar.X1 = false;
                        pbbVar.Y1 = false;
                        pbbVar.Z0(substring);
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
                editText.post(new gu5(this, editText, (AtomicReference) this.c, (byte) 23));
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
                pbb pbbVar = (pbb) this.c;
                if (!pbbVar.X1) {
                    boolean z = false;
                    if (charSequence != null && i == 8 && charSequence.subSequence(0, i).toString().equals("https://") && charSequence.length() >= (i4 = i3 + i) && charSequence.subSequence(i, i4).toString().startsWith("https://")) {
                        z = true;
                    }
                    pbbVar.Y1 = z;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ qz(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public qz(xn2 xn2Var) {
        this.a = (byte) 4;
        this.c = xn2Var;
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
