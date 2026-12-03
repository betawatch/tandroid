// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class an8 extends lc9 {
    public final Context c;
    public final /* synthetic */ cn8 d;

    public an8(cn8 cn8Var, Context context) {
        this.d = cn8Var;
        this.c = context;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        int i;
        int b = pd9Var.b();
        cn8 cn8Var = this.d;
        if (b == cn8Var.j0 || b == cn8Var.v0 || b == cn8Var.w0) {
            return !cn8Var.J;
        }
        if (!cn8Var.J || b < (i = cn8Var.o0) || b >= cn8Var.E + i) {
            if (b != cn8Var.p0 && b != cn8Var.s0 && b != cn8Var.t0 && (cn8Var.O != 0 || b != cn8Var.u0)) {
                return false;
            }
        } else if (b - i < cn8Var.y) {
            return false;
        }
        return true;
    }

    @Override // sc9
    public final int b() {
        return this.d.y0;
    }

    @Override // sc9
    public final int d(int i) {
        cn8 cn8Var = this.d;
        if (i == cn8Var.i0 || i == cn8Var.n0 || i == cn8Var.r0) {
            return 0;
        }
        if (i == cn8Var.m0) {
            return 1;
        }
        if (i == cn8Var.q0 || i == cn8Var.x0 || i == cn8Var.l0) {
            return 2;
        }
        if (i == cn8Var.p0) {
            return 3;
        }
        if (i == cn8Var.j0) {
            return 4;
        }
        if (i == cn8Var.k0) {
            return 7;
        }
        return (i == cn8Var.s0 || i == cn8Var.t0 || i == cn8Var.u0 || i == cn8Var.v0 || i == cn8Var.w0) ? 6 : 5;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        cn8 cn8Var = this.d;
        byte b = cn8Var.O;
        boolean z = cn8Var.e0;
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        if (i2 == 0) {
            hj5 hj5Var = (hj5) view;
            if (i == cn8Var.i0) {
                hj5Var.setText(qf6.M0(z ? cn8Var.A0 != null ? 2131743711 : 2131743691 : 2131746879, null));
                return;
            }
            if (i != cn8Var.n0) {
                if (i == cn8Var.r0) {
                    hj5Var.setText(qf6.M0(2131745208, null));
                    return;
                }
                return;
            } else if (b == 1) {
                hj5Var.setText(qf6.M0(2131746161, null));
                return;
            } else {
                hj5Var.setText(qf6.M0(z ? 2131743709 : 2131754231, null));
                return;
            }
        }
        if (i2 == 6) {
            uqb uqbVar = (uqb) view;
            uqbVar.setEnabled(!cn8Var.J);
            uqbVar.getCheckBox().setAlpha(!cn8Var.J ? 1.0f : 0.6f);
            if (i == cn8Var.v0) {
                uqbVar.f(qf6.M0(2131743730, null), cn8Var.I, true);
                uqbVar.e(null, true);
                return;
            }
            if (i == cn8Var.w0) {
                uqbVar.f(qf6.M0(2131743729, null), cn8Var.K, false);
                uqbVar.e(null, true);
                return;
            }
            if (i == cn8Var.s0) {
                uqbVar.f(qf6.M0(2131746892, null), cn8Var.H, (cn8Var.t0 == -1 && cn8Var.u0 == -1) ? false : true);
                uqbVar.e(null, true);
                return;
            } else if (i == cn8Var.t0) {
                uqbVar.f(qf6.M0(2131746880, null), cn8Var.L, cn8Var.u0 != -1);
                uqbVar.e(null, true);
                return;
            } else {
                if (i == cn8Var.u0) {
                    uqbVar.f(qf6.M0(2131746878, null), cn8Var.M, false);
                    uqbVar.e(null, b == 0);
                    return;
                }
                return;
            }
        }
        Context context = this.c;
        if (i2 != 2) {
            if (i2 == 3) {
                qqb qqbVar = (qqb) view;
                qqbVar.g(-1, wtb.q6);
                Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                int i3 = wtb.N6;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                uub.x(qqbVar, drawable, i3, null, mode);
                uub.x(qqbVar, drawable2, wtb.k7, null, mode);
                qqbVar.p(qf6.M0(z ? 2131743705 : 2131754464, null), new qo2(drawable, drawable2), false);
                return;
            }
            return;
        }
        grb grbVar = (grb) view;
        grbVar.setFixedSize(0);
        uub.Z(grbVar, context, R.drawable.greydivider_bottom, wtb.b7);
        if (i == cn8Var.l0) {
            grbVar.setText(qf6.M0(2131754465, null));
            return;
        }
        if (i == cn8Var.x0) {
            grbVar.setFixedSize(12);
            grbVar.setText(null);
            return;
        }
        int i4 = cn8Var.n - cn8Var.E;
        if (i4 <= 0) {
            grbVar.setText(qf6.M0(z ? 2131743745 : 2131754462, null));
        } else if (z) {
            grbVar.setText(qf6.H(',', "TodoNewTaskInfo", i4));
        } else {
            grbVar.setText(qf6.a0("AddAnOptionInfo", null, 2131754463, qf6.G(i4, "Option", new Object[0])));
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View view;
        cn8 cn8Var = this.d;
        boolean z = cn8Var.d0;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                view = new fia(context, (ep9) null);
            } else if (i != 2) {
                byte b = 3;
                if (i != 3) {
                    byte b2 = 7;
                    if (i == 4) {
                        xm8 xm8Var = new xm8(this, context, z ? 1 : 0);
                        xm8Var.e();
                        uub.h(wtb.d6, null, xm8Var);
                        xm8Var.c(new qz(this, xm8Var, b2));
                        view = xm8Var;
                    } else if (i == 6) {
                        View uqbVar = new uqb(context);
                        uub.h(wtb.d6, null, uqbVar);
                        view = uqbVar;
                    } else if (i != 7) {
                        zm8 zm8Var = new zm8(this, context, z ? 1 : 0, new ov7(cn8Var, (byte) 20));
                        uub.h(wtb.d6, null, zm8Var);
                        zm8Var.c(new qz(this, zm8Var, (byte) 9));
                        zm8Var.setShowNextButton(true);
                        EditTextBoldCursor textView = zm8Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new qf(this, zm8Var, b));
                        textView.setOnKeyListener(new w6(zm8Var, (byte) 5));
                        view = zm8Var;
                    } else {
                        ym8 ym8Var = new ym8(this, context, z ? 1 : 0);
                        ym8Var.e();
                        uub.h(wtb.d6, null, ym8Var);
                        ym8Var.c(new qz(this, ym8Var, (byte) 8));
                        view = ym8Var;
                    }
                } else {
                    View qqbVar = new qqb(context);
                    uub.h(wtb.d6, null, qqbVar);
                    view = qqbVar;
                }
            } else {
                view = new grb(context);
            }
        } else {
            View hj5Var = new hj5(this.c, wtb.L6, 21, 15, false, null);
            uub.h(wtb.d6, null, hj5Var);
            view = hj5Var;
        }
        return x07.h(view, view, -1, -2);
    }

    @Override // sc9
    public final void y(pd9 pd9Var) {
        cn8 cn8Var = this.d;
        boolean z = cn8Var.e0;
        int i = pd9Var.f;
        View view = pd9Var.a;
        if (i == 4) {
            fn8 fn8Var = (fn8) view;
            fn8Var.setTag(1);
            pz pzVar = fn8Var.d;
            CharSequence charSequence = cn8Var.F;
            fn8Var.o(charSequence != null ? charSequence : "", qf6.M0(z ? 2131743690 : 2131746162, null), false);
            fn8Var.setTag(null);
            fn8Var.setEnabled(!cn8Var.J);
            pzVar.setEnabled(!cn8Var.J);
            uub.Y(pzVar, uub.K(cn8Var.J ? 0.6f : 1.0f, wtb.G6), cn8Var.getResourceProvider());
            cn8Var.t0(pd9Var.b(), view);
            return;
        }
        if (i != 5) {
            if (i == 7) {
                fn8 fn8Var2 = (fn8) view;
                fn8Var2.setTag(1);
                CharSequence charSequence2 = cn8Var.G;
                fn8Var2.o(charSequence2 != null ? charSequence2 : "", qf6.M0(2131754467, null), false);
                fn8Var2.setTag(null);
                cn8Var.t0(pd9Var.b(), view);
                return;
            }
            return;
        }
        int b = pd9Var.b();
        fn8 fn8Var3 = (fn8) view;
        fn8Var3.setTag(1);
        pz pzVar2 = fn8Var3.d;
        int i2 = b - cn8Var.o0;
        boolean z2 = !cn8Var.J || i2 >= cn8Var.y;
        pzVar2.setEnabled(z2);
        uub.Y(pzVar2, uub.K(z2 ? 1.0f : 0.6f, wtb.G6), cn8Var.getResourceProvider());
        fn8Var3.o(cn8Var.w[i2], qf6.M0(z ? 2131743692 : 2131747488, null), true);
        fn8Var3.setTag(null);
        ImageView imageView = fn8Var3.f;
        if (imageView != null) {
            imageView.setVisibility(z2 ? 0 : 8);
        }
        ImageView imageView2 = fn8Var3.h;
        if (imageView2 != null) {
            imageView2.setAlpha(z2 ? 1.0f : 0.45f);
        }
        if (!cn8Var.g0 && cn8Var.h0 == b) {
            EditTextBoldCursor textView = fn8Var3.getTextView();
            textView.requestFocus();
            pl.G3(textView);
            cn8Var.g0 = false;
            cn8Var.h0 = -1;
        }
        cn8Var.t0(b, view);
    }

    @Override // sc9
    public final void z(pd9 pd9Var) {
        int i = pd9Var.f;
        if (i == 4 || i == 5) {
            EditTextBoldCursor textView = ((fn8) pd9Var.a).getTextView();
            if (textView.isFocused()) {
                cn8 cn8Var = this.d;
                if (cn8Var.d0) {
                    wkb wkbVar = cn8Var.R;
                    if (wkbVar != null) {
                        wkbVar.f();
                    }
                    cn8Var.m0(true);
                }
                cn8Var.c0 = null;
                textView.clearFocus();
                pl.v1(textView);
            }
        }
    }
}
