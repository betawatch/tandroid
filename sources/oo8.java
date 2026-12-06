// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class oo8 extends be9 {
    public final Context c;
    public final /* synthetic */ qo8 d;

    public oo8(qo8 qo8Var, Context context) {
        this.d = qo8Var;
        this.c = context;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        int i;
        int b = ef9Var.b();
        qo8 qo8Var = this.d;
        if (b == qo8Var.j0 || b == qo8Var.v0 || b == qo8Var.w0) {
            return !qo8Var.J;
        }
        if (!qo8Var.J || b < (i = qo8Var.o0) || b >= qo8Var.E + i) {
            if (b != qo8Var.p0 && b != qo8Var.s0 && b != qo8Var.t0 && (qo8Var.O != 0 || b != qo8Var.u0)) {
                return false;
            }
        } else if (b - i < qo8Var.y) {
            return false;
        }
        return true;
    }

    @Override // ie9
    public final int b() {
        return this.d.y0;
    }

    @Override // ie9
    public final int d(int i) {
        qo8 qo8Var = this.d;
        if (i == qo8Var.i0 || i == qo8Var.n0 || i == qo8Var.r0) {
            return 0;
        }
        if (i == qo8Var.m0) {
            return 1;
        }
        if (i == qo8Var.q0 || i == qo8Var.x0 || i == qo8Var.l0) {
            return 2;
        }
        if (i == qo8Var.p0) {
            return 3;
        }
        if (i == qo8Var.j0) {
            return 4;
        }
        if (i == qo8Var.k0) {
            return 7;
        }
        return (i == qo8Var.s0 || i == qo8Var.t0 || i == qo8Var.u0 || i == qo8Var.v0 || i == qo8Var.w0) ? 6 : 5;
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        qo8 qo8Var = this.d;
        byte b = qo8Var.O;
        boolean z = qo8Var.e0;
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        if (i2 == 0) {
            vj5 vj5Var = (vj5) view;
            if (i == qo8Var.i0) {
                vj5Var.setText(fg6.M0(z ? qo8Var.A0 != null ? 2131743669 : 2131743649 : 2131746840, null));
                return;
            }
            if (i != qo8Var.n0) {
                if (i == qo8Var.r0) {
                    vj5Var.setText(fg6.M0(2131745168, null));
                    return;
                }
                return;
            } else if (b == 1) {
                vj5Var.setText(fg6.M0(2131746122, null));
                return;
            } else {
                vj5Var.setText(fg6.M0(z ? 2131743667 : 2131754231, null));
                return;
            }
        }
        if (i2 == 6) {
            osb osbVar = (osb) view;
            osbVar.setEnabled(!qo8Var.J);
            osbVar.getCheckBox().setAlpha(!qo8Var.J ? 1.0f : 0.6f);
            if (i == qo8Var.v0) {
                osbVar.f(fg6.M0(2131743688, null), qo8Var.I, true);
                osbVar.e(null, true);
                return;
            }
            if (i == qo8Var.w0) {
                osbVar.f(fg6.M0(2131743687, null), qo8Var.K, false);
                osbVar.e(null, true);
                return;
            }
            if (i == qo8Var.s0) {
                osbVar.f(fg6.M0(2131746853, null), qo8Var.H, (qo8Var.t0 == -1 && qo8Var.u0 == -1) ? false : true);
                osbVar.e(null, true);
                return;
            } else if (i == qo8Var.t0) {
                osbVar.f(fg6.M0(2131746841, null), qo8Var.L, qo8Var.u0 != -1);
                osbVar.e(null, true);
                return;
            } else {
                if (i == qo8Var.u0) {
                    osbVar.f(fg6.M0(2131746839, null), qo8Var.M, false);
                    osbVar.e(null, b == 0);
                    return;
                }
                return;
            }
        }
        Context context = this.c;
        if (i2 != 2) {
            if (i2 == 3) {
                ksb ksbVar = (ksb) view;
                ksbVar.g(-1, svb.q6);
                Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                int i3 = svb.N6;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                qwb.x(ksbVar, drawable, i3, null, mode);
                qwb.x(ksbVar, drawable2, svb.k7, null, mode);
                ksbVar.p(fg6.M0(z ? 2131743663 : 2131754464, null), new uo2(drawable, drawable2), false);
                return;
            }
            return;
        }
        atb atbVar = (atb) view;
        atbVar.setFixedSize(0);
        qwb.Z(atbVar, context, R.drawable.greydivider_bottom, svb.b7);
        if (i == qo8Var.l0) {
            atbVar.setText(fg6.M0(2131754465, null));
            return;
        }
        if (i == qo8Var.x0) {
            atbVar.setFixedSize(12);
            atbVar.setText(null);
            return;
        }
        int i4 = qo8Var.n - qo8Var.E;
        if (i4 <= 0) {
            atbVar.setText(fg6.M0(z ? 2131743703 : 2131754462, null));
        } else if (z) {
            atbVar.setText(fg6.H(',', "TodoNewTaskInfo", i4));
        } else {
            atbVar.setText(fg6.a0("AddAnOptionInfo", null, 2131754463, fg6.G(i4, "Option", new Object[0])));
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        View view;
        qo8 qo8Var = this.d;
        boolean z = qo8Var.d0;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                view = new xja(context, (to9) null);
            } else if (i != 2) {
                byte b = 3;
                if (i != 3) {
                    byte b2 = 7;
                    if (i == 4) {
                        lo8 lo8Var = new lo8(this, context, z ? 1 : 0);
                        lo8Var.e();
                        qwb.h(svb.d6, null, lo8Var);
                        lo8Var.c(new vz(this, lo8Var, b2));
                        view = lo8Var;
                    } else if (i == 6) {
                        View osbVar = new osb(context);
                        qwb.h(svb.d6, null, osbVar);
                        view = osbVar;
                    } else if (i != 7) {
                        no8 no8Var = new no8(this, context, z ? 1 : 0, new os7(qo8Var, (byte) 21));
                        qwb.h(svb.d6, null, no8Var);
                        no8Var.c(new vz(this, no8Var, (byte) 9));
                        no8Var.setShowNextButton(true);
                        EditTextBoldCursor textView = no8Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new wf(this, no8Var, b));
                        textView.setOnKeyListener(new y6(no8Var, (byte) 5));
                        view = no8Var;
                    } else {
                        mo8 mo8Var = new mo8(this, context, z ? 1 : 0);
                        mo8Var.e();
                        qwb.h(svb.d6, null, mo8Var);
                        mo8Var.c(new vz(this, mo8Var, (byte) 8));
                        view = mo8Var;
                    }
                } else {
                    View ksbVar = new ksb(context);
                    qwb.h(svb.d6, null, ksbVar);
                    view = ksbVar;
                }
            } else {
                view = new atb(context);
            }
        } else {
            View vj5Var = new vj5(this.c, svb.L6, 21, 15, false, null);
            qwb.h(svb.d6, null, vj5Var);
            view = vj5Var;
        }
        return ez6.h(view, view, -1, -2);
    }

    @Override // ie9
    public final void y(ef9 ef9Var) {
        qo8 qo8Var = this.d;
        boolean z = qo8Var.e0;
        int i = ef9Var.f;
        View view = ef9Var.a;
        if (i == 4) {
            to8 to8Var = (to8) view;
            to8Var.setTag(1);
            uz uzVar = to8Var.d;
            CharSequence charSequence = qo8Var.F;
            to8Var.o(charSequence != null ? charSequence : "", fg6.M0(z ? 2131743648 : 2131746123, null), false);
            to8Var.setTag(null);
            to8Var.setEnabled(!qo8Var.J);
            uzVar.setEnabled(!qo8Var.J);
            qwb.Y(uzVar, qwb.K(qo8Var.J ? 0.6f : 1.0f, svb.G6), qo8Var.getResourceProvider());
            qo8Var.t0(ef9Var.b(), view);
            return;
        }
        if (i != 5) {
            if (i == 7) {
                to8 to8Var2 = (to8) view;
                to8Var2.setTag(1);
                CharSequence charSequence2 = qo8Var.G;
                to8Var2.o(charSequence2 != null ? charSequence2 : "", fg6.M0(2131754467, null), false);
                to8Var2.setTag(null);
                qo8Var.t0(ef9Var.b(), view);
                return;
            }
            return;
        }
        int b = ef9Var.b();
        to8 to8Var3 = (to8) view;
        to8Var3.setTag(1);
        uz uzVar2 = to8Var3.d;
        int i2 = b - qo8Var.o0;
        boolean z2 = !qo8Var.J || i2 >= qo8Var.y;
        uzVar2.setEnabled(z2);
        qwb.Y(uzVar2, qwb.K(z2 ? 1.0f : 0.6f, svb.G6), qo8Var.getResourceProvider());
        to8Var3.o(qo8Var.w[i2], fg6.M0(z ? 2131743650 : 2131747449, null), true);
        to8Var3.setTag(null);
        ImageView imageView = to8Var3.f;
        if (imageView != null) {
            imageView.setVisibility(z2 ? 0 : 8);
        }
        ImageView imageView2 = to8Var3.h;
        if (imageView2 != null) {
            imageView2.setAlpha(z2 ? 1.0f : 0.45f);
        }
        if (!qo8Var.g0 && qo8Var.h0 == b) {
            EditTextBoldCursor textView = to8Var3.getTextView();
            textView.requestFocus();
            ul.G3(textView);
            qo8Var.g0 = false;
            qo8Var.h0 = -1;
        }
        qo8Var.t0(b, view);
    }

    @Override // ie9
    public final void z(ef9 ef9Var) {
        int i = ef9Var.f;
        if (i == 4 || i == 5) {
            EditTextBoldCursor textView = ((to8) ef9Var.a).getTextView();
            if (textView.isFocused()) {
                qo8 qo8Var = this.d;
                if (qo8Var.d0) {
                    rmb rmbVar = qo8Var.R;
                    if (rmbVar != null) {
                        rmbVar.f();
                    }
                    qo8Var.m0(true);
                }
                qo8Var.c0 = null;
                textView.clearFocus();
                ul.v1(textView);
            }
        }
    }
}
