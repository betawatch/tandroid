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
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Components.NumberTextView;
import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class l00 implements TextWatcher {
    public final /* synthetic */ byte a;
    public Object b;
    public final /* synthetic */ Object c;

    public l00(m1a m1aVar) {
        this.a = (byte) 15;
        this.c = m1aVar;
        this.b = new j1a(this, (byte) 1);
    }

    public final void I() {
        boolean z;
        boolean z2;
        ilb ilbVar = new ilb();
        m1a m1aVar = (m1a) this.c;
        String obj = m1aVar.W1.getText().toString();
        ilbVar.q = obj;
        l1a l1aVar = m1aVar.a2;
        dlb dlbVar = l1aVar.c;
        if (dlbVar instanceof ilb) {
            z = !TextUtils.equals(dlbVar.q, obj);
            z2 = false;
        } else {
            z = true;
            z2 = true;
        }
        l1aVar.c = ilbVar;
        if (z) {
            if (z2) {
                l1aVar.r = false;
                if (l1aVar.n >= 0) {
                    ConnectionsManager.getInstance(l1aVar.a).cancelRequest(l1aVar.n, true);
                    l1aVar.n = -1;
                }
                l1aVar.f = false;
                l1aVar.d.clear();
                l1aVar.h = false;
            } else {
                l1aVar.r = true;
                l1aVar.h = false;
            }
            l1aVar.b();
        }
        jgf jgfVar = m1aVar.c2;
        if (jgfVar != null) {
            jgfVar.O(true);
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                View[] viewArr = (View[]) this.b;
                try {
                    boolean z = ((long) Integer.parseInt(editable.toString())) >= ((o00) obj).f2.e();
                    viewArr[0].animate().alpha(z ? 1.0f : 0.6f).setDuration(180L).start();
                    viewArr[0].setEnabled(z);
                    viewArr[0].setClickable(z);
                    break;
                } catch (Throwable th) {
                    xc4.g(th, true);
                    return;
                }
            case 1:
                s62 s62Var = (s62) ((st) obj).e;
                q62 q62Var = (q62) this.b;
                if (q62Var.getTag() == null) {
                    z89 N = s62Var.O.N(s62Var.E0);
                    if (N != null && s62Var.R != null) {
                        for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan);
                        }
                        lw3.l(editable, q62Var.getEditField().getPaint().getFontMetricsInt(), false);
                        s62Var.R.setDirection(1);
                        s62Var.R.setDelegate(q62Var);
                        s62Var.R.setTranslationY(N.a.getY());
                        s62Var.R.e();
                    }
                    s62Var.h0 = editable;
                    if (N != null) {
                        s62Var.x0(s62Var.E0, N.a);
                    }
                    s62Var.i0();
                    break;
                }
                break;
            case 2:
                s62 s62Var2 = (s62) ((st) obj).e;
                tve tveVar = s62Var2.O;
                q62 q62Var2 = (q62) this.b;
                View I = tveVar.I(q62Var2);
                z89 W = I != null ? tveVar.W(I) : null;
                if (W != null) {
                    View view = W.a;
                    int b2 = W.b();
                    int i = b2 - s62Var2.I0;
                    if (i >= 0 && i < s62Var2.c0.length) {
                        if (s62Var2.R != null) {
                            for (ImageSpan imageSpan2 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                                editable.removeSpan(imageSpan2);
                            }
                            lw3.l(editable, q62Var2.getEditField().getPaint().getFontMetricsInt(), false);
                            float y = (view.getY() - pm.M(166.0f)) + view.getMeasuredHeight();
                            if (y > 0.0f) {
                                s62Var2.R.setDirection(0);
                                s62Var2.R.setTranslationY(y);
                            } else {
                                s62Var2.R.setDirection(1);
                                s62Var2.R.setTranslationY(view.getY());
                            }
                            s62Var2.R.setDelegate(q62Var2);
                            s62Var2.R.e();
                        }
                        s62Var2.c0[i] = editable;
                        s62Var2.x0(b2, q62Var2);
                        s62Var2.i0();
                        break;
                    }
                }
                break;
            case 3:
                ((String[]) this.b)[0] = editable.toString();
                ((bp0) obj).run();
                break;
            case 4:
                dm2 dm2Var = (dm2) obj;
                gm2 gm2Var = dm2Var.f;
                if (!dm2Var.e && ((String) this.b) != null && editable != null && !TextUtils.isEmpty(editable) && !Objects.equals(((String) this.b).toString(), editable.toString())) {
                    int b3 = s3i.b(Integer.parseInt(editable.toString()), 0, jq7.d4);
                    byte b4 = dm2Var.d;
                    int argb = b4 != 1 ? b4 != 2 ? Color.argb(Color.alpha(gm2Var.o1), b3, Color.green(gm2Var.o1), Color.blue(gm2Var.o1)) : Color.argb(Color.alpha(gm2Var.o1), Color.red(gm2Var.o1), Color.green(gm2Var.o1), b3) : Color.argb(Color.alpha(gm2Var.o1), Color.red(gm2Var.o1), b3, Color.blue(gm2Var.o1));
                    int i2 = gm2.s1;
                    gm2Var.A0(argb, 5);
                    break;
                }
                break;
            case 5:
                ((mu2) this.b).run();
                ((xz2) obj).run();
                break;
            case 6:
                break;
            case 7:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (passcodeActivity.y == 1 && !passcodeActivity.I) {
                    if (TextUtils.isEmpty(editable) && passcodeActivity.s.getVisibility() != 8) {
                        if (((AtomicBoolean) this.b).get()) {
                            passcodeActivity.s.callOnClick();
                        }
                        pm.Y3(passcodeActivity.s, false, 0.1f, true, true);
                        break;
                    } else if (!TextUtils.isEmpty(editable) && passcodeActivity.s.getVisibility() != 0) {
                        pm.Y3(passcodeActivity.s, true, 0.1f, true, true);
                        break;
                    }
                }
                break;
            case 8:
                gk8 gk8Var = (gk8) ((st) obj).e;
                ek8 ek8Var = (ek8) this.b;
                if (ek8Var.getTag() == null) {
                    z89 N2 = gk8Var.c.N(gk8Var.m0);
                    if (N2 != null && gk8Var.U != null) {
                        for (ImageSpan imageSpan3 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan3);
                        }
                        lw3.l(editable, ek8Var.getEditField().getPaint().getFontMetricsInt(), false);
                        gk8Var.U.setDirection(1);
                        gk8Var.U.setDelegate(ek8Var);
                        gk8Var.U.setTranslationY(N2.a.getY());
                        gk8Var.U.e();
                    }
                    gk8Var.I = editable;
                    if (N2 != null) {
                        gk8Var.B0(gk8Var.m0, N2.a);
                    }
                    gk8Var.s0();
                    break;
                }
                break;
            case 9:
                gk8 gk8Var2 = (gk8) ((st) obj).e;
                ek8 ek8Var2 = (ek8) this.b;
                if (ek8Var2.getTag() == null) {
                    z89 N3 = gk8Var2.c.N(gk8Var2.m0);
                    if (N3 != null && gk8Var2.U != null) {
                        for (ImageSpan imageSpan4 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan4);
                        }
                        lw3.l(editable, ek8Var2.getEditField().getPaint().getFontMetricsInt(), false);
                        gk8Var2.U.setDirection(1);
                        gk8Var2.U.setDelegate(ek8Var2);
                        gk8Var2.U.setTranslationY(N3.a.getY());
                        gk8Var2.U.e();
                    }
                    gk8Var2.J = editable;
                    if (N3 != null) {
                        gk8Var2.B0(gk8Var2.n0, N3.a);
                    }
                    gk8Var2.s0();
                    break;
                }
                break;
            case 10:
                gk8 gk8Var3 = (gk8) ((st) obj).e;
                tve tveVar2 = gk8Var3.c;
                ek8 ek8Var3 = (ek8) this.b;
                View I2 = tveVar2.I(ek8Var3);
                z89 W2 = I2 != null ? tveVar2.W(I2) : null;
                if (W2 != null) {
                    View view2 = W2.a;
                    int b5 = W2.b() - gk8Var3.r0;
                    if (b5 >= 0 && b5 < gk8Var3.w.length) {
                        if (gk8Var3.U != null) {
                            for (ImageSpan imageSpan5 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                                editable.removeSpan(imageSpan5);
                            }
                            lw3.l(editable, ek8Var3.getEditField().getPaint().getFontMetricsInt(), false);
                            float y2 = (view2.getY() - pm.M(166.0f)) + view2.getMeasuredHeight();
                            if (y2 > 0.0f) {
                                gk8Var3.U.setDirection(0);
                                gk8Var3.U.setTranslationY(y2);
                            } else {
                                gk8Var3.U.setDirection(1);
                                gk8Var3.U.setTranslationY(view2.getY());
                            }
                            gk8Var3.U.setDelegate(ek8Var3);
                            gk8Var3.U.e();
                        }
                        gk8Var3.w[b5] = editable;
                        gk8Var3.B0(b5, ek8Var3);
                        gk8Var3.s0();
                        break;
                    }
                }
                break;
            case 11:
                Runnable[] runnableArr = (Runnable[]) obj;
                if (((TextView) this.b).getAlpha() > 0.0f) {
                    pm.r(runnableArr[0]);
                    pm.h3(runnableArr[0]);
                    break;
                }
                break;
            case 12:
                ((String[]) this.b)[0] = editable.toString();
                ((t24) obj).j3.O(true);
                break;
            case 13:
                ((String[]) this.b)[0] = editable.toString();
                ((t24) obj).j3.O(true);
                break;
            case 14:
                ((String[]) this.b)[0] = editable.toString();
                ((t24) obj).j3.O(true);
                break;
            case 15:
                int length = editable.length();
                j1a j1aVar = (j1a) this.b;
                if (length <= 0) {
                    pm.r(j1aVar);
                    I();
                    break;
                } else {
                    pm.r(j1aVar);
                    pm.i3(j1aVar, 300L);
                    break;
                }
            case 16:
                ((NumberTextView) this.b).a(50 - Character.codePointCount(editable, 0, editable.length()), true);
                ((yc) obj).setErrorText(null);
                break;
            default:
                ((l3b) this.b).run();
                h6b h6bVar = (h6b) obj;
                qu3 qu3Var = h6bVar.S1;
                if (!h6bVar.W1) {
                    if (!h6bVar.X1 || editable == null) {
                        h6bVar.U0(editable != null ? editable.toString() : null);
                        break;
                    } else {
                        String substring = editable.toString().substring(8);
                        h6bVar.W1 = true;
                        qu3Var.d.setText(substring);
                        pu3 pu3Var = qu3Var.d;
                        pu3Var.setSelection(0, pu3Var.getText().length());
                        h6bVar.W1 = false;
                        h6bVar.X1 = false;
                        h6bVar.U0(substring);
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
            case 6:
                EditText editText = (EditText) this.b;
                editText.post(new vt5(this, editText, (AtomicReference) this.c, (byte) 28));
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
                break;
            default:
                h6b h6bVar = (h6b) this.c;
                if (!h6bVar.W1) {
                    boolean z = false;
                    if (charSequence != null && i == 8 && charSequence.subSequence(0, i).toString().equals("https://") && charSequence.length() >= (i4 = i3 + i) && charSequence.subSequence(i, i4).toString().startsWith("https://")) {
                        z = true;
                    }
                    h6bVar.X1 = z;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ l00(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ l00(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public l00(dm2 dm2Var) {
        this.a = (byte) 4;
        this.c = dm2Var;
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
