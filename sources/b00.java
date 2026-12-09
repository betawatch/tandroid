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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class b00 implements TextWatcher {
    public final /* synthetic */ byte a;
    public Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ b00(Object obj, Object obj2, byte b) {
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
                    boolean z = ((long) Integer.parseInt(editable.toString())) >= ((e00) obj).c2.e();
                    viewArr[0].animate().alpha(z ? 1.0f : 0.6f).setDuration(180L).start();
                    viewArr[0].setEnabled(z);
                    viewArr[0].setClickable(z);
                    break;
                } catch (Throwable th) {
                    mf4.g(th, true);
                    return;
                }
            case 1:
                x82 x82Var = (x82) ((a40) obj).e;
                u82 u82Var = (u82) this.b;
                if (u82Var.getTag() == null) {
                    ig9 L = x82Var.L.L(x82Var.B0);
                    if (L != null && x82Var.O != null) {
                        for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan);
                        }
                        dy3.l(editable, u82Var.getEditField().getPaint().getFontMetricsInt(), false);
                        x82Var.O.setDirection(1);
                        x82Var.O.setDelegate(u82Var);
                        x82Var.O.setTranslationY(L.a.getY());
                        x82Var.O.e();
                    }
                    x82Var.e0 = editable;
                    if (L != null) {
                        x82Var.w0(x82Var.B0, L.a);
                    }
                    x82Var.h0();
                    break;
                }
                break;
            case 2:
                x82 x82Var2 = (x82) ((a40) obj).e;
                dxb dxbVar = x82Var2.L;
                v82 v82Var = (v82) this.b;
                View G = dxbVar.G(v82Var);
                ig9 U = G != null ? dxbVar.U(G) : null;
                if (U != null) {
                    View view = U.a;
                    int b2 = U.b();
                    int i = b2 - x82Var2.F0;
                    if (i >= 0 && i < x82Var2.W.length) {
                        if (x82Var2.O != null) {
                            for (ImageSpan imageSpan2 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                                editable.removeSpan(imageSpan2);
                            }
                            dy3.l(editable, v82Var.getEditField().getPaint().getFontMetricsInt(), false);
                            float y = (view.getY() - bm.M(166.0f)) + view.getMeasuredHeight();
                            if (y > 0.0f) {
                                x82Var2.O.setDirection(0);
                                x82Var2.O.setTranslationY(y);
                            } else {
                                x82Var2.O.setDirection(1);
                                x82Var2.O.setTranslationY(view.getY());
                            }
                            x82Var2.O.setDelegate(v82Var);
                            x82Var2.O.e();
                        }
                        x82Var2.W[i] = editable;
                        x82Var2.w0(b2, v82Var);
                        x82Var2.h0();
                        break;
                    }
                }
                break;
            case 3:
                ((String[]) this.b)[0] = editable.toString();
                ((vo0) obj).run();
                break;
            case 4:
                qo2 qo2Var = (qo2) obj;
                to2 to2Var = qo2Var.f;
                if (!qo2Var.e && ((String) this.b) != null && editable != null && !TextUtils.isEmpty(editable) && !Objects.equals(((String) this.b).toString(), editable.toString())) {
                    int b3 = r2f.b(Integer.parseInt(editable.toString()), 0, dv7.d4);
                    byte b4 = qo2Var.d;
                    int argb = b4 != 1 ? b4 != 2 ? Color.argb(Color.alpha(to2Var.l1), b3, Color.green(to2Var.l1), Color.blue(to2Var.l1)) : Color.argb(Color.alpha(to2Var.l1), Color.red(to2Var.l1), Color.green(to2Var.l1), b3) : Color.argb(Color.alpha(to2Var.l1), Color.red(to2Var.l1), b3, Color.blue(to2Var.l1));
                    int i2 = to2.p1;
                    to2Var.z0(argb, 5);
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
                        bm.W3(passcodeActivity.s, false, 0.1f, true, true);
                        break;
                    } else if (!TextUtils.isEmpty(editable) && passcodeActivity.s.getVisibility() != 0) {
                        bm.W3(passcodeActivity.s, true, 0.1f, true, true);
                        break;
                    }
                }
                break;
            case 7:
                xp8 xp8Var = ((vp8) obj).d;
                sp8 sp8Var = (sp8) this.b;
                if (sp8Var.getTag() == null) {
                    ig9 L2 = xp8Var.c.L(xp8Var.j0);
                    if (L2 != null && xp8Var.R != null) {
                        for (ImageSpan imageSpan3 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan3);
                        }
                        dy3.l(editable, sp8Var.getEditField().getPaint().getFontMetricsInt(), false);
                        xp8Var.R.setDirection(1);
                        xp8Var.R.setDelegate(sp8Var);
                        xp8Var.R.setTranslationY(L2.a.getY());
                        xp8Var.R.e();
                    }
                    xp8Var.F = editable;
                    if (L2 != null) {
                        xp8Var.t0(xp8Var.j0, L2.a);
                    }
                    xp8Var.k0();
                    break;
                }
                break;
            case 8:
                xp8 xp8Var2 = ((vp8) obj).d;
                tp8 tp8Var = (tp8) this.b;
                if (tp8Var.getTag() == null) {
                    ig9 L3 = xp8Var2.c.L(xp8Var2.j0);
                    if (L3 != null && xp8Var2.R != null) {
                        for (ImageSpan imageSpan4 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan4);
                        }
                        dy3.l(editable, tp8Var.getEditField().getPaint().getFontMetricsInt(), false);
                        xp8Var2.R.setDirection(1);
                        xp8Var2.R.setDelegate(tp8Var);
                        xp8Var2.R.setTranslationY(L3.a.getY());
                        xp8Var2.R.e();
                    }
                    xp8Var2.G = editable;
                    if (L3 != null) {
                        xp8Var2.t0(xp8Var2.k0, L3.a);
                    }
                    xp8Var2.k0();
                    break;
                }
                break;
            case 9:
                xp8 xp8Var3 = ((vp8) obj).d;
                dxb dxbVar2 = xp8Var3.c;
                up8 up8Var = (up8) this.b;
                View G2 = dxbVar2.G(up8Var);
                ig9 U2 = G2 != null ? dxbVar2.U(G2) : null;
                if (U2 != null) {
                    View view2 = U2.a;
                    int b5 = U2.b() - xp8Var3.o0;
                    if (b5 >= 0 && b5 < xp8Var3.w.length) {
                        if (xp8Var3.R != null) {
                            for (ImageSpan imageSpan5 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                                editable.removeSpan(imageSpan5);
                            }
                            dy3.l(editable, up8Var.getEditField().getPaint().getFontMetricsInt(), false);
                            float y2 = (view2.getY() - bm.M(166.0f)) + view2.getMeasuredHeight();
                            if (y2 > 0.0f) {
                                xp8Var3.R.setDirection(0);
                                xp8Var3.R.setTranslationY(y2);
                            } else {
                                xp8Var3.R.setDirection(1);
                                xp8Var3.R.setTranslationY(view2.getY());
                            }
                            xp8Var3.R.setDelegate(up8Var);
                            xp8Var3.R.e();
                        }
                        xp8Var3.w[b5] = editable;
                        xp8Var3.t0(b5, up8Var);
                        xp8Var3.k0();
                        break;
                    }
                }
                break;
            case 10:
                Runnable[] runnableArr = (Runnable[]) obj;
                if (((TextView) this.b).getAlpha() > 0.0f) {
                    bm.r(runnableArr[0]);
                    bm.f3(runnableArr[0]);
                    break;
                }
                break;
            case 11:
                ((String[]) this.b)[0] = editable.toString();
                ((p54) obj).h3.O(true);
                break;
            case 12:
                ((String[]) this.b)[0] = editable.toString();
                ((p54) obj).h3.O(true);
                break;
            case 13:
                ((String[]) this.b)[0] = editable.toString();
                ((p54) obj).h3.O(true);
                break;
            default:
                ((xdb) this.b).run();
                ehb ehbVar = (ehb) obj;
                lw3 lw3Var = ehbVar.P1;
                if (!ehbVar.T1) {
                    if (!ehbVar.U1 || editable == null) {
                        ehbVar.T0(editable != null ? editable.toString() : null);
                        break;
                    } else {
                        String substring = editable.toString().substring(8);
                        ehbVar.T1 = true;
                        lw3Var.d.setText(substring);
                        kw3 kw3Var = lw3Var.d;
                        kw3Var.setSelection(0, kw3Var.getText().length());
                        ehbVar.T1 = false;
                        ehbVar.U1 = false;
                        ehbVar.T0(substring);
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
                editText.post(new ry5(this, editText, (AtomicReference) this.c, (byte) 22));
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
                ehb ehbVar = (ehb) this.c;
                if (!ehbVar.T1) {
                    boolean z = false;
                    if (charSequence != null && i == 8 && charSequence.subSequence(0, i).toString().equals("https://") && charSequence.length() >= (i4 = i3 + i) && charSequence.subSequence(i, i4).toString().startsWith("https://")) {
                        z = true;
                    }
                    ehbVar.U1 = z;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ b00(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public b00(qo2 qo2Var) {
        this.a = (byte) 4;
        this.c = qo2Var;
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
