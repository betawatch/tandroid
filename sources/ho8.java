// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ho8 extends sd9 {
    public final Context c;
    public final /* synthetic */ jo8 d;

    public ho8(jo8 jo8Var, Context context) {
        this.d = jo8Var;
        this.c = context;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        int i;
        int b = ue9Var.b();
        jo8 jo8Var = this.d;
        if (b == jo8Var.j0 || b == jo8Var.v0 || b == jo8Var.w0) {
            return !jo8Var.J;
        }
        if (!jo8Var.J || b < (i = jo8Var.o0) || b >= jo8Var.E + i) {
            if (b != jo8Var.p0 && b != jo8Var.s0 && b != jo8Var.t0 && (jo8Var.O != 0 || b != jo8Var.u0)) {
                return false;
            }
        } else if (b - i < jo8Var.y) {
            return false;
        }
        return true;
    }

    @Override // yd9
    public final int b() {
        return this.d.y0;
    }

    @Override // yd9
    public final int d(int i) {
        jo8 jo8Var = this.d;
        if (i == jo8Var.i0 || i == jo8Var.n0 || i == jo8Var.r0) {
            return 0;
        }
        if (i == jo8Var.m0) {
            return 1;
        }
        if (i == jo8Var.q0 || i == jo8Var.x0 || i == jo8Var.l0) {
            return 2;
        }
        if (i == jo8Var.p0) {
            return 3;
        }
        if (i == jo8Var.j0) {
            return 4;
        }
        if (i == jo8Var.k0) {
            return 7;
        }
        return (i == jo8Var.s0 || i == jo8Var.t0 || i == jo8Var.u0 || i == jo8Var.v0 || i == jo8Var.w0) ? 6 : 5;
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        jo8 jo8Var = this.d;
        byte b = jo8Var.O;
        boolean z = jo8Var.e0;
        int i2 = ue9Var.f;
        View view = ue9Var.a;
        if (i2 == 0) {
            pj5 pj5Var = (pj5) view;
            if (i == jo8Var.i0) {
                pj5Var.setText(ag6.M0(z ? jo8Var.A0 != null ? 2131743668 : 2131743648 : 2131746839, null));
                return;
            }
            if (i != jo8Var.n0) {
                if (i == jo8Var.r0) {
                    pj5Var.setText(ag6.M0(2131745167, null));
                    return;
                }
                return;
            } else if (b == 1) {
                pj5Var.setText(ag6.M0(2131746121, null));
                return;
            } else {
                pj5Var.setText(ag6.M0(z ? 2131743666 : 2131754231, null));
                return;
            }
        }
        if (i2 == 6) {
            hsb hsbVar = (hsb) view;
            hsbVar.setEnabled(!jo8Var.J);
            hsbVar.getCheckBox().setAlpha(!jo8Var.J ? 1.0f : 0.6f);
            if (i == jo8Var.v0) {
                hsbVar.f(ag6.M0(2131743687, null), jo8Var.I, true);
                hsbVar.e(null, true);
                return;
            }
            if (i == jo8Var.w0) {
                hsbVar.f(ag6.M0(2131743686, null), jo8Var.K, false);
                hsbVar.e(null, true);
                return;
            }
            if (i == jo8Var.s0) {
                hsbVar.f(ag6.M0(2131746852, null), jo8Var.H, (jo8Var.t0 == -1 && jo8Var.u0 == -1) ? false : true);
                hsbVar.e(null, true);
                return;
            } else if (i == jo8Var.t0) {
                hsbVar.f(ag6.M0(2131746840, null), jo8Var.L, jo8Var.u0 != -1);
                hsbVar.e(null, true);
                return;
            } else {
                if (i == jo8Var.u0) {
                    hsbVar.f(ag6.M0(2131746838, null), jo8Var.M, false);
                    hsbVar.e(null, b == 0);
                    return;
                }
                return;
            }
        }
        Context context = this.c;
        if (i2 != 2) {
            if (i2 == 3) {
                dsb dsbVar = (dsb) view;
                dsbVar.g(-1, lvb.q6);
                Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                int i3 = lvb.N6;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                jwb.x(dsbVar, drawable, i3, null, mode);
                jwb.x(dsbVar, drawable2, lvb.k7, null, mode);
                dsbVar.p(ag6.M0(z ? 2131743662 : 2131754464, null), new qo2(drawable, drawable2), false);
                return;
            }
            return;
        }
        tsb tsbVar = (tsb) view;
        tsbVar.setFixedSize(0);
        jwb.Z(tsbVar, context, R.drawable.greydivider_bottom, lvb.b7);
        if (i == jo8Var.l0) {
            tsbVar.setText(ag6.M0(2131754465, null));
            return;
        }
        if (i == jo8Var.x0) {
            tsbVar.setFixedSize(12);
            tsbVar.setText(null);
            return;
        }
        int i4 = jo8Var.n - jo8Var.E;
        if (i4 <= 0) {
            tsbVar.setText(ag6.M0(z ? 2131743702 : 2131754462, null));
        } else if (z) {
            tsbVar.setText(ag6.H(',', "TodoNewTaskInfo", i4));
        } else {
            tsbVar.setText(ag6.a0("AddAnOptionInfo", null, 2131754463, ag6.G(i4, "Option", new Object[0])));
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        View view;
        jo8 jo8Var = this.d;
        boolean z = jo8Var.d0;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                view = new mja(context, (io9) null);
            } else if (i != 2) {
                byte b = 3;
                if (i != 3) {
                    byte b2 = 7;
                    if (i == 4) {
                        eo8 eo8Var = new eo8(this, context, z ? 1 : 0);
                        eo8Var.e();
                        jwb.h(lvb.d6, null, eo8Var);
                        eo8Var.c(new qz(this, eo8Var, b2));
                        view = eo8Var;
                    } else if (i == 6) {
                        View hsbVar = new hsb(context);
                        jwb.h(lvb.d6, null, hsbVar);
                        view = hsbVar;
                    } else if (i != 7) {
                        go8 go8Var = new go8(this, context, z ? 1 : 0, new is7(jo8Var, (byte) 21));
                        jwb.h(lvb.d6, null, go8Var);
                        go8Var.c(new qz(this, go8Var, (byte) 9));
                        go8Var.setShowNextButton(true);
                        EditTextBoldCursor textView = go8Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new qf(this, go8Var, b));
                        textView.setOnKeyListener(new x6(go8Var, (byte) 5));
                        view = go8Var;
                    } else {
                        fo8 fo8Var = new fo8(this, context, z ? 1 : 0);
                        fo8Var.e();
                        jwb.h(lvb.d6, null, fo8Var);
                        fo8Var.c(new qz(this, fo8Var, (byte) 8));
                        view = fo8Var;
                    }
                } else {
                    View dsbVar = new dsb(context);
                    jwb.h(lvb.d6, null, dsbVar);
                    view = dsbVar;
                }
            } else {
                view = new tsb(context);
            }
        } else {
            View pj5Var = new pj5(this.c, lvb.L6, 21, 15, false, null);
            jwb.h(lvb.d6, null, pj5Var);
            view = pj5Var;
        }
        return wx6.h(view, view, -1, -2);
    }

    @Override // yd9
    public final void y(ue9 ue9Var) {
        jo8 jo8Var = this.d;
        boolean z = jo8Var.e0;
        int i = ue9Var.f;
        View view = ue9Var.a;
        if (i == 4) {
            mo8 mo8Var = (mo8) view;
            mo8Var.setTag(1);
            pz pzVar = mo8Var.d;
            CharSequence charSequence = jo8Var.F;
            mo8Var.o(charSequence != null ? charSequence : "", ag6.M0(z ? 2131743647 : 2131746122, null), false);
            mo8Var.setTag(null);
            mo8Var.setEnabled(!jo8Var.J);
            pzVar.setEnabled(!jo8Var.J);
            jwb.Y(pzVar, jwb.K(jo8Var.J ? 0.6f : 1.0f, lvb.G6), jo8Var.getResourceProvider());
            jo8Var.t0(ue9Var.b(), view);
            return;
        }
        if (i != 5) {
            if (i == 7) {
                mo8 mo8Var2 = (mo8) view;
                mo8Var2.setTag(1);
                CharSequence charSequence2 = jo8Var.G;
                mo8Var2.o(charSequence2 != null ? charSequence2 : "", ag6.M0(2131754467, null), false);
                mo8Var2.setTag(null);
                jo8Var.t0(ue9Var.b(), view);
                return;
            }
            return;
        }
        int b = ue9Var.b();
        mo8 mo8Var3 = (mo8) view;
        mo8Var3.setTag(1);
        pz pzVar2 = mo8Var3.d;
        int i2 = b - jo8Var.o0;
        boolean z2 = !jo8Var.J || i2 >= jo8Var.y;
        pzVar2.setEnabled(z2);
        jwb.Y(pzVar2, jwb.K(z2 ? 1.0f : 0.6f, lvb.G6), jo8Var.getResourceProvider());
        mo8Var3.o(jo8Var.w[i2], ag6.M0(z ? 2131743649 : 2131747448, null), true);
        mo8Var3.setTag(null);
        ImageView imageView = mo8Var3.f;
        if (imageView != null) {
            imageView.setVisibility(z2 ? 0 : 8);
        }
        ImageView imageView2 = mo8Var3.h;
        if (imageView2 != null) {
            imageView2.setAlpha(z2 ? 1.0f : 0.45f);
        }
        if (!jo8Var.g0 && jo8Var.h0 == b) {
            EditTextBoldCursor textView = mo8Var3.getTextView();
            textView.requestFocus();
            pl.G3(textView);
            jo8Var.g0 = false;
            jo8Var.h0 = -1;
        }
        jo8Var.t0(b, view);
    }

    @Override // yd9
    public final void z(ue9 ue9Var) {
        int i = ue9Var.f;
        if (i == 4 || i == 5) {
            EditTextBoldCursor textView = ((mo8) ue9Var.a).getTextView();
            if (textView.isFocused()) {
                jo8 jo8Var = this.d;
                if (jo8Var.d0) {
                    jmb jmbVar = jo8Var.R;
                    if (jmbVar != null) {
                        jmbVar.f();
                    }
                    jo8Var.m0(true);
                }
                jo8Var.c0 = null;
                textView.clearFocus();
                pl.v1(textView);
            }
        }
    }
}
