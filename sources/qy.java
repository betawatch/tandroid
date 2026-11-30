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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class qy implements TextWatcher {
    public final /* synthetic */ byte a;
    public Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qy(Object obj, Object obj2, byte b) {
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
                    boolean z = ((long) Integer.parseInt(editable.toString())) >= ((ty) obj).g2.e();
                    viewArr[0].animate().alpha(z ? 1.0f : 0.6f).setDuration(180L).start();
                    viewArr[0].setEnabled(z);
                    viewArr[0].setClickable(z);
                    break;
                } catch (Throwable th) {
                    yc4.g(th, true);
                    return;
                }
            case 1:
                g72 g72Var = (g72) ((s20) obj).e;
                d72 d72Var = (d72) this.b;
                if (d72Var.getTag() == null) {
                    na9 L = g72Var.s.L(g72Var.q0);
                    if (L != null && g72Var.y != null) {
                        for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan);
                        }
                        yv3.l(editable, d72Var.getEditField().getPaint().getFontMetricsInt(), false);
                        g72Var.y.setDirection(1);
                        g72Var.y.setDelegate(d72Var);
                        g72Var.y.setTranslationY(L.a.getY());
                        g72Var.y.e();
                    }
                    g72Var.Q = editable;
                    if (L != null) {
                        g72Var.h0(g72Var.q0, L.a);
                    }
                    g72Var.S();
                    break;
                }
                break;
            case 2:
                g72 g72Var2 = (g72) ((s20) obj).e;
                frb frbVar = g72Var2.s;
                e72 e72Var = (e72) this.b;
                View G = frbVar.G(e72Var);
                na9 U = G != null ? frbVar.U(G) : null;
                if (U != null) {
                    View view = U.a;
                    int b2 = U.b();
                    int i = b2 - g72Var2.u0;
                    if (i >= 0 && i < g72Var2.L.length) {
                        if (g72Var2.y != null) {
                            for (ImageSpan imageSpan2 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                                editable.removeSpan(imageSpan2);
                            }
                            yv3.l(editable, e72Var.getEditField().getPaint().getFontMetricsInt(), false);
                            float y = (view.getY() - gl.M(166.0f)) + view.getMeasuredHeight();
                            if (y > 0.0f) {
                                g72Var2.y.setDirection(0);
                                g72Var2.y.setTranslationY(y);
                            } else {
                                g72Var2.y.setDirection(1);
                                g72Var2.y.setTranslationY(view.getY());
                            }
                            g72Var2.y.setDelegate(e72Var);
                            g72Var2.y.e();
                        }
                        g72Var2.L[i] = editable;
                        g72Var2.h0(b2, e72Var);
                        g72Var2.S();
                        break;
                    }
                }
                break;
            case 3:
                ((String[]) this.b)[0] = editable.toString();
                ((nn0) obj).run();
                break;
            case 4:
                zm2 zm2Var = (zm2) obj;
                bn2 bn2Var = zm2Var.f;
                if (!zm2Var.e && ((String) this.b) != null && editable != null && !TextUtils.isEmpty(editable) && !Objects.equals(((String) this.b).toString(), editable.toString())) {
                    int b3 = bwe.b(Integer.parseInt(editable.toString()), 0, ep7.d4);
                    byte b4 = zm2Var.d;
                    int argb = b4 != 1 ? b4 != 2 ? Color.argb(Color.alpha(bn2Var.p1), b3, Color.green(bn2Var.p1), Color.blue(bn2Var.p1)) : Color.argb(Color.alpha(bn2Var.p1), Color.red(bn2Var.p1), Color.green(bn2Var.p1), b3) : Color.argb(Color.alpha(bn2Var.p1), Color.red(bn2Var.p1), b3, Color.blue(bn2Var.p1));
                    int i2 = bn2.t1;
                    bn2Var.F0(argb, 5);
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
                yj8 yj8Var = ((wj8) obj).d;
                tj8 tj8Var = (tj8) this.b;
                if (tj8Var.getTag() == null) {
                    na9 L2 = yj8Var.c.L(yj8Var.j0);
                    if (L2 != null && yj8Var.R != null) {
                        for (ImageSpan imageSpan3 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan3);
                        }
                        yv3.l(editable, tj8Var.getEditField().getPaint().getFontMetricsInt(), false);
                        yj8Var.R.setDirection(1);
                        yj8Var.R.setDelegate(tj8Var);
                        yj8Var.R.setTranslationY(L2.a.getY());
                        yj8Var.R.e();
                    }
                    yj8Var.F = editable;
                    if (L2 != null) {
                        yj8Var.r0(yj8Var.j0, L2.a);
                    }
                    yj8Var.i0();
                    break;
                }
                break;
            case 8:
                yj8 yj8Var2 = ((wj8) obj).d;
                uj8 uj8Var = (uj8) this.b;
                if (uj8Var.getTag() == null) {
                    na9 L3 = yj8Var2.c.L(yj8Var2.j0);
                    if (L3 != null && yj8Var2.R != null) {
                        for (ImageSpan imageSpan4 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan4);
                        }
                        yv3.l(editable, uj8Var.getEditField().getPaint().getFontMetricsInt(), false);
                        yj8Var2.R.setDirection(1);
                        yj8Var2.R.setDelegate(uj8Var);
                        yj8Var2.R.setTranslationY(L3.a.getY());
                        yj8Var2.R.e();
                    }
                    yj8Var2.G = editable;
                    if (L3 != null) {
                        yj8Var2.r0(yj8Var2.k0, L3.a);
                    }
                    yj8Var2.i0();
                    break;
                }
                break;
            case 9:
                yj8 yj8Var3 = ((wj8) obj).d;
                frb frbVar2 = yj8Var3.c;
                vj8 vj8Var = (vj8) this.b;
                View G2 = frbVar2.G(vj8Var);
                na9 U2 = G2 != null ? frbVar2.U(G2) : null;
                if (U2 != null) {
                    View view2 = U2.a;
                    int b5 = U2.b() - yj8Var3.o0;
                    if (b5 >= 0 && b5 < yj8Var3.w.length) {
                        if (yj8Var3.R != null) {
                            for (ImageSpan imageSpan5 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                                editable.removeSpan(imageSpan5);
                            }
                            yv3.l(editable, vj8Var.getEditField().getPaint().getFontMetricsInt(), false);
                            float y2 = (view2.getY() - gl.M(166.0f)) + view2.getMeasuredHeight();
                            if (y2 > 0.0f) {
                                yj8Var3.R.setDirection(0);
                                yj8Var3.R.setTranslationY(y2);
                            } else {
                                yj8Var3.R.setDirection(1);
                                yj8Var3.R.setTranslationY(view2.getY());
                            }
                            yj8Var3.R.setDelegate(vj8Var);
                            yj8Var3.R.e();
                        }
                        yj8Var3.w[b5] = editable;
                        yj8Var3.r0(b5, vj8Var);
                        yj8Var3.i0();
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
                ((m34) obj).g3.O(true);
                break;
            case 12:
                ((String[]) this.b)[0] = editable.toString();
                ((m34) obj).g3.O(true);
                break;
            case 13:
                ((String[]) this.b)[0] = editable.toString();
                ((m34) obj).g3.O(true);
                break;
            case 14:
                ((String[]) this.b)[0] = editable.toString();
                ((m34) obj).g3.O(true);
                break;
            case 15:
                ((String[]) this.b)[0] = editable.toString();
                ((m34) obj).g3.O(true);
                break;
            case 16:
                ((String[]) this.b)[0] = editable.toString();
                ((m34) obj).g3.O(true);
                break;
            case 17:
                ((String[]) this.b)[0] = editable.toString();
                ((m34) obj).g3.O(true);
                break;
            default:
                ((h0b) this.b).run();
                hbb hbbVar = (hbb) obj;
                ju3 ju3Var = hbbVar.T1;
                if (!hbbVar.X1) {
                    if (!hbbVar.Y1 || editable == null) {
                        hbbVar.Z0(editable != null ? editable.toString() : null);
                        break;
                    } else {
                        String substring = editable.toString().substring(8);
                        hbbVar.X1 = true;
                        ju3Var.d.setText(substring);
                        iu3 iu3Var = ju3Var.d;
                        iu3Var.setSelection(0, iu3Var.getText().length());
                        hbbVar.X1 = false;
                        hbbVar.Y1 = false;
                        hbbVar.Z0(substring);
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
                editText.post(new lt5(this, editText, (AtomicReference) this.c, (byte) 23));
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
                hbb hbbVar = (hbb) this.c;
                if (!hbbVar.X1) {
                    boolean z = false;
                    if (charSequence != null && i == 8 && charSequence.subSequence(0, i).toString().equals("https://") && charSequence.length() >= (i4 = i3 + i) && charSequence.subSequence(i, i4).toString().startsWith("https://")) {
                        z = true;
                    }
                    hbbVar.Y1 = z;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ qy(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public qy(zm2 zm2Var) {
        this.a = (byte) 4;
        this.c = zm2Var;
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
