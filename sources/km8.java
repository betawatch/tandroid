// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class km8 extends tb9 {
    public final Context c;
    public final /* synthetic */ mm8 d;

    public km8(mm8 mm8Var, Context context) {
        this.d = mm8Var;
        this.c = context;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        int i;
        int b = zc9Var.b();
        mm8 mm8Var = this.d;
        if (b == mm8Var.j0 || b == mm8Var.v0 || b == mm8Var.w0) {
            return !mm8Var.J;
        }
        if (!mm8Var.J || b < (i = mm8Var.o0) || b >= mm8Var.E + i) {
            if (b != mm8Var.p0 && b != mm8Var.s0 && b != mm8Var.t0 && (mm8Var.O != 0 || b != mm8Var.u0)) {
                return false;
            }
        } else if (b - i < mm8Var.y) {
            return false;
        }
        return true;
    }

    @Override // cc9
    public final int b() {
        return this.d.y0;
    }

    @Override // cc9
    public final int d(int i) {
        mm8 mm8Var = this.d;
        if (i == mm8Var.i0 || i == mm8Var.n0 || i == mm8Var.r0) {
            return 0;
        }
        if (i == mm8Var.m0) {
            return 1;
        }
        if (i == mm8Var.q0 || i == mm8Var.x0 || i == mm8Var.l0) {
            return 2;
        }
        if (i == mm8Var.p0) {
            return 3;
        }
        if (i == mm8Var.j0) {
            return 4;
        }
        if (i == mm8Var.k0) {
            return 7;
        }
        return (i == mm8Var.s0 || i == mm8Var.t0 || i == mm8Var.u0 || i == mm8Var.v0 || i == mm8Var.w0) ? 6 : 5;
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        mm8 mm8Var = this.d;
        byte b = mm8Var.O;
        boolean z = mm8Var.e0;
        int i2 = zc9Var.f;
        View view = zc9Var.a;
        if (i2 == 0) {
            li5 li5Var = (li5) view;
            if (i == mm8Var.i0) {
                li5Var.setText(ue6.M0(z ? mm8Var.A0 != null ? 2131743714 : 2131743694 : 2131746879, null));
                return;
            }
            if (i != mm8Var.n0) {
                if (i == mm8Var.r0) {
                    li5Var.setText(ue6.M0(2131745210, null));
                    return;
                }
                return;
            } else if (b == 1) {
                li5Var.setText(ue6.M0(2131746161, null));
                return;
            } else {
                li5Var.setText(ue6.M0(z ? 2131743712 : 2131754231, null));
                return;
            }
        }
        if (i2 == 6) {
            bqb bqbVar = (bqb) view;
            bqbVar.setEnabled(!mm8Var.J);
            bqbVar.getCheckBox().setAlpha(!mm8Var.J ? 1.0f : 0.6f);
            if (i == mm8Var.v0) {
                bqbVar.f(ue6.M0(2131743733, null), mm8Var.I, true);
                bqbVar.e(null, true);
                return;
            }
            if (i == mm8Var.w0) {
                bqbVar.f(ue6.M0(2131743732, null), mm8Var.K, false);
                bqbVar.e(null, true);
                return;
            }
            if (i == mm8Var.s0) {
                bqbVar.f(ue6.M0(2131746892, null), mm8Var.H, (mm8Var.t0 == -1 && mm8Var.u0 == -1) ? false : true);
                bqbVar.e(null, true);
                return;
            } else if (i == mm8Var.t0) {
                bqbVar.f(ue6.M0(2131746880, null), mm8Var.L, mm8Var.u0 != -1);
                bqbVar.e(null, true);
                return;
            } else {
                if (i == mm8Var.u0) {
                    bqbVar.f(ue6.M0(2131746878, null), mm8Var.M, false);
                    bqbVar.e(null, b == 0);
                    return;
                }
                return;
            }
        }
        Context context = this.c;
        if (i2 != 2) {
            if (i2 == 3) {
                xpb xpbVar = (xpb) view;
                xpbVar.g(-1, etb.q6);
                Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                int i3 = etb.N6;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                cub.x(xpbVar, drawable, i3, null, mode);
                cub.x(xpbVar, drawable2, etb.k7, null, mode);
                xpbVar.p(ue6.M0(z ? 2131743708 : 2131754464, null), new co2(drawable, drawable2), false);
                return;
            }
            return;
        }
        nqb nqbVar = (nqb) view;
        nqbVar.setFixedSize(0);
        cub.Z(nqbVar, context, R.drawable.greydivider_bottom, etb.b7);
        if (i == mm8Var.l0) {
            nqbVar.setText(ue6.M0(2131754465, null));
            return;
        }
        if (i == mm8Var.x0) {
            nqbVar.setFixedSize(12);
            nqbVar.setText(null);
            return;
        }
        int i4 = mm8Var.n - mm8Var.E;
        if (i4 <= 0) {
            nqbVar.setText(ue6.M0(z ? 2131743748 : 2131754462, null));
        } else if (z) {
            nqbVar.setText(ue6.H(',', "TodoNewTaskInfo", i4));
        } else {
            nqbVar.setText(ue6.a0("AddAnOptionInfo", null, 2131754463, ue6.G(i4, "Option", new Object[0])));
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        View view;
        mm8 mm8Var = this.d;
        boolean z = mm8Var.d0;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                view = new pha(context, (nm9) null);
            } else if (i != 2) {
                byte b = 3;
                if (i != 3) {
                    byte b2 = 7;
                    if (i == 4) {
                        hm8 hm8Var = new hm8(this, context, z ? 1 : 0);
                        hm8Var.e();
                        cub.h(etb.d6, null, hm8Var);
                        hm8Var.c(new cz(this, hm8Var, b2));
                        view = hm8Var;
                    } else if (i == 6) {
                        View bqbVar = new bqb(context);
                        cub.h(etb.d6, null, bqbVar);
                        view = bqbVar;
                    } else if (i != 7) {
                        jm8 jm8Var = new jm8(this, context, z ? 1 : 0, new yu7(mm8Var, (byte) 20));
                        cub.h(etb.d6, null, jm8Var);
                        jm8Var.c(new cz(this, jm8Var, (byte) 9));
                        jm8Var.setShowNextButton(true);
                        EditTextBoldCursor textView = jm8Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new gf(this, jm8Var, b));
                        textView.setOnKeyListener(new w6(jm8Var, (byte) 5));
                        view = jm8Var;
                    } else {
                        im8 im8Var = new im8(this, context, z ? 1 : 0);
                        im8Var.e();
                        cub.h(etb.d6, null, im8Var);
                        im8Var.c(new cz(this, im8Var, (byte) 8));
                        view = im8Var;
                    }
                } else {
                    View xpbVar = new xpb(context);
                    cub.h(etb.d6, null, xpbVar);
                    view = xpbVar;
                }
            } else {
                view = new nqb(context);
            }
        } else {
            View li5Var = new li5(this.c, etb.L6, 21, 15, false, null);
            cub.h(etb.d6, null, li5Var);
            view = li5Var;
        }
        return rw6.h(view, view, -1, -2);
    }

    @Override // cc9
    public final void y(zc9 zc9Var) {
        mm8 mm8Var = this.d;
        boolean z = mm8Var.e0;
        int i = zc9Var.f;
        View view = zc9Var.a;
        if (i == 4) {
            pm8 pm8Var = (pm8) view;
            pm8Var.setTag(1);
            bz bzVar = pm8Var.d;
            CharSequence charSequence = mm8Var.F;
            pm8Var.o(charSequence != null ? charSequence : "", ue6.M0(z ? 2131743693 : 2131746162, null), false);
            pm8Var.setTag(null);
            pm8Var.setEnabled(!mm8Var.J);
            bzVar.setEnabled(!mm8Var.J);
            cub.Y(bzVar, cub.K(mm8Var.J ? 0.6f : 1.0f, etb.G6), mm8Var.getResourceProvider());
            mm8Var.t0(zc9Var.b(), view);
            return;
        }
        if (i != 5) {
            if (i == 7) {
                pm8 pm8Var2 = (pm8) view;
                pm8Var2.setTag(1);
                CharSequence charSequence2 = mm8Var.G;
                pm8Var2.o(charSequence2 != null ? charSequence2 : "", ue6.M0(2131754467, null), false);
                pm8Var2.setTag(null);
                mm8Var.t0(zc9Var.b(), view);
                return;
            }
            return;
        }
        int b = zc9Var.b();
        pm8 pm8Var3 = (pm8) view;
        pm8Var3.setTag(1);
        bz bzVar2 = pm8Var3.d;
        int i2 = b - mm8Var.o0;
        boolean z2 = !mm8Var.J || i2 >= mm8Var.y;
        bzVar2.setEnabled(z2);
        cub.Y(bzVar2, cub.K(z2 ? 1.0f : 0.6f, etb.G6), mm8Var.getResourceProvider());
        pm8Var3.o(mm8Var.w[i2], ue6.M0(z ? 2131743695 : 2131747488, null), true);
        pm8Var3.setTag(null);
        ImageView imageView = pm8Var3.f;
        if (imageView != null) {
            imageView.setVisibility(z2 ? 0 : 8);
        }
        ImageView imageView2 = pm8Var3.h;
        if (imageView2 != null) {
            imageView2.setAlpha(z2 ? 1.0f : 0.45f);
        }
        if (!mm8Var.g0 && mm8Var.h0 == b) {
            EditTextBoldCursor textView = pm8Var3.getTextView();
            textView.requestFocus();
            gl.F3(textView);
            mm8Var.g0 = false;
            mm8Var.h0 = -1;
        }
        mm8Var.t0(b, view);
    }

    @Override // cc9
    public final void z(zc9 zc9Var) {
        int i = zc9Var.f;
        if (i == 4 || i == 5) {
            EditTextBoldCursor textView = ((pm8) zc9Var.a).getTextView();
            if (textView.isFocused()) {
                mm8 mm8Var = this.d;
                if (mm8Var.d0) {
                    dkb dkbVar = mm8Var.R;
                    if (dkbVar != null) {
                        dkbVar.f();
                    }
                    mm8Var.m0(true);
                }
                mm8Var.c0 = null;
                textView.clearFocus();
                gl.u1(textView);
            }
        }
    }
}
