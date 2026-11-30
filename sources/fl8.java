// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class fl8 extends qa9 {
    public final Context c;
    public final /* synthetic */ hl8 d;

    public fl8(hl8 hl8Var, Context context) {
        this.d = hl8Var;
        this.c = context;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        int i;
        int b = ub9Var.b();
        hl8 hl8Var = this.d;
        if (b == hl8Var.j0 || b == hl8Var.v0 || b == hl8Var.w0) {
            return !hl8Var.J;
        }
        if (!hl8Var.J || b < (i = hl8Var.o0) || b >= hl8Var.E + i) {
            if (b != hl8Var.p0 && b != hl8Var.s0 && b != hl8Var.t0 && (hl8Var.O != 0 || b != hl8Var.u0)) {
                return false;
            }
        } else if (b - i < hl8Var.y) {
            return false;
        }
        return true;
    }

    @Override // xa9
    public final int b() {
        return this.d.y0;
    }

    @Override // xa9
    public final int d(int i) {
        hl8 hl8Var = this.d;
        if (i == hl8Var.i0 || i == hl8Var.n0 || i == hl8Var.r0) {
            return 0;
        }
        if (i == hl8Var.m0) {
            return 1;
        }
        if (i == hl8Var.q0 || i == hl8Var.x0 || i == hl8Var.l0) {
            return 2;
        }
        if (i == hl8Var.p0) {
            return 3;
        }
        if (i == hl8Var.j0) {
            return 4;
        }
        if (i == hl8Var.k0) {
            return 7;
        }
        return (i == hl8Var.s0 || i == hl8Var.t0 || i == hl8Var.u0 || i == hl8Var.v0 || i == hl8Var.w0) ? 6 : 5;
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        hl8 hl8Var = this.d;
        byte b = hl8Var.O;
        boolean z = hl8Var.e0;
        int i2 = ub9Var.f;
        View view = ub9Var.a;
        if (i2 == 0) {
            oh5 oh5Var = (oh5) view;
            if (i == hl8Var.i0) {
                oh5Var.setText(xd6.M0(z ? hl8Var.A0 != null ? 2131743719 : 2131743699 : 2131746884, null));
                return;
            }
            if (i != hl8Var.n0) {
                if (i == hl8Var.r0) {
                    oh5Var.setText(xd6.M0(2131745215, null));
                    return;
                }
                return;
            } else if (b == 1) {
                oh5Var.setText(xd6.M0(2131746166, null));
                return;
            } else {
                oh5Var.setText(xd6.M0(z ? 2131743717 : 2131754231, null));
                return;
            }
        }
        if (i2 == 6) {
            tob tobVar = (tob) view;
            tobVar.setEnabled(!hl8Var.J);
            tobVar.getCheckBox().setAlpha(!hl8Var.J ? 1.0f : 0.6f);
            if (i == hl8Var.v0) {
                tobVar.f(xd6.M0(2131743738, null), hl8Var.I, true);
                tobVar.e(null, true);
                return;
            }
            if (i == hl8Var.w0) {
                tobVar.f(xd6.M0(2131743737, null), hl8Var.K, false);
                tobVar.e(null, true);
                return;
            }
            if (i == hl8Var.s0) {
                tobVar.f(xd6.M0(2131746897, null), hl8Var.H, (hl8Var.t0 == -1 && hl8Var.u0 == -1) ? false : true);
                tobVar.e(null, true);
                return;
            } else if (i == hl8Var.t0) {
                tobVar.f(xd6.M0(2131746885, null), hl8Var.L, hl8Var.u0 != -1);
                tobVar.e(null, true);
                return;
            } else {
                if (i == hl8Var.u0) {
                    tobVar.f(xd6.M0(2131746883, null), hl8Var.M, false);
                    tobVar.e(null, b == 0);
                    return;
                }
                return;
            }
        }
        Context context = this.c;
        if (i2 != 2) {
            if (i2 == 3) {
                pob pobVar = (pob) view;
                pobVar.g(-1, xrb.q6);
                Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                int i3 = xrb.N6;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                vsb.x(pobVar, drawable, i3, null, mode);
                vsb.x(pobVar, drawable2, xrb.k7, null, mode);
                pobVar.p(xd6.M0(z ? 2131743713 : 2131754464, null), new jn2(drawable, drawable2), false);
                return;
            }
            return;
        }
        fpb fpbVar = (fpb) view;
        fpbVar.setFixedSize(0);
        vsb.Z(fpbVar, context, R.drawable.greydivider_bottom, xrb.b7);
        if (i == hl8Var.l0) {
            fpbVar.setText(xd6.M0(2131754465, null));
            return;
        }
        if (i == hl8Var.x0) {
            fpbVar.setFixedSize(12);
            fpbVar.setText(null);
            return;
        }
        int i4 = hl8Var.n - hl8Var.E;
        if (i4 <= 0) {
            fpbVar.setText(xd6.M0(z ? 2131743753 : 2131754462, null));
        } else if (z) {
            fpbVar.setText(xd6.H(',', "TodoNewTaskInfo", i4));
        } else {
            fpbVar.setText(xd6.a0("AddAnOptionInfo", null, 2131754463, xd6.G(i4, "Option", new Object[0])));
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        View view;
        hl8 hl8Var = this.d;
        boolean z = hl8Var.d0;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                view = new kga(context, (jl9) null);
            } else if (i != 2) {
                byte b = 3;
                if (i != 3) {
                    byte b2 = 7;
                    if (i == 4) {
                        cl8 cl8Var = new cl8(this, context, z ? 1 : 0);
                        cl8Var.e();
                        vsb.h(xrb.d6, null, cl8Var);
                        cl8Var.c(new qy(this, cl8Var, b2));
                        view = cl8Var;
                    } else if (i == 6) {
                        View tobVar = new tob(context);
                        vsb.h(xrb.d6, null, tobVar);
                        view = tobVar;
                    } else if (i != 7) {
                        el8 el8Var = new el8(this, context, z ? 1 : 0, new tt7(hl8Var, (byte) 20));
                        vsb.h(xrb.d6, null, el8Var);
                        el8Var.c(new qy(this, el8Var, (byte) 9));
                        el8Var.setShowNextButton(true);
                        EditTextBoldCursor textView = el8Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new hf(this, el8Var, b));
                        textView.setOnKeyListener(new w6(el8Var, (byte) 5));
                        view = el8Var;
                    } else {
                        dl8 dl8Var = new dl8(this, context, z ? 1 : 0);
                        dl8Var.e();
                        vsb.h(xrb.d6, null, dl8Var);
                        dl8Var.c(new qy(this, dl8Var, (byte) 8));
                        view = dl8Var;
                    }
                } else {
                    View pobVar = new pob(context);
                    vsb.h(xrb.d6, null, pobVar);
                    view = pobVar;
                }
            } else {
                view = new fpb(context);
            }
        } else {
            View oh5Var = new oh5(this.c, xrb.L6, 21, 15, false, null);
            vsb.h(xrb.d6, null, oh5Var);
            view = oh5Var;
        }
        return uv6.h(view, view, -1, -2);
    }

    @Override // xa9
    public final void y(ub9 ub9Var) {
        hl8 hl8Var = this.d;
        boolean z = hl8Var.e0;
        int i = ub9Var.f;
        View view = ub9Var.a;
        if (i == 4) {
            kl8 kl8Var = (kl8) view;
            kl8Var.setTag(1);
            py pyVar = kl8Var.d;
            CharSequence charSequence = hl8Var.F;
            kl8Var.o(charSequence != null ? charSequence : "", xd6.M0(z ? 2131743698 : 2131746167, null), false);
            kl8Var.setTag(null);
            kl8Var.setEnabled(!hl8Var.J);
            pyVar.setEnabled(!hl8Var.J);
            vsb.Y(pyVar, vsb.K(hl8Var.J ? 0.6f : 1.0f, xrb.G6), hl8Var.getResourceProvider());
            hl8Var.s0(ub9Var.b(), view);
            return;
        }
        if (i != 5) {
            if (i == 7) {
                kl8 kl8Var2 = (kl8) view;
                kl8Var2.setTag(1);
                CharSequence charSequence2 = hl8Var.G;
                kl8Var2.o(charSequence2 != null ? charSequence2 : "", xd6.M0(2131754467, null), false);
                kl8Var2.setTag(null);
                hl8Var.s0(ub9Var.b(), view);
                return;
            }
            return;
        }
        int b = ub9Var.b();
        kl8 kl8Var3 = (kl8) view;
        kl8Var3.setTag(1);
        py pyVar2 = kl8Var3.d;
        int i2 = b - hl8Var.o0;
        boolean z2 = !hl8Var.J || i2 >= hl8Var.y;
        pyVar2.setEnabled(z2);
        vsb.Y(pyVar2, vsb.K(z2 ? 1.0f : 0.6f, xrb.G6), hl8Var.getResourceProvider());
        kl8Var3.o(hl8Var.w[i2], xd6.M0(z ? 2131743700 : 2131747493, null), true);
        kl8Var3.setTag(null);
        ImageView imageView = kl8Var3.f;
        if (imageView != null) {
            imageView.setVisibility(z2 ? 0 : 8);
        }
        ImageView imageView2 = kl8Var3.h;
        if (imageView2 != null) {
            imageView2.setAlpha(z2 ? 1.0f : 0.45f);
        }
        if (!hl8Var.g0 && hl8Var.h0 == b) {
            EditTextBoldCursor textView = kl8Var3.getTextView();
            textView.requestFocus();
            hl.F3(textView);
            hl8Var.g0 = false;
            hl8Var.h0 = -1;
        }
        hl8Var.s0(b, view);
    }

    @Override // xa9
    public final void z(ub9 ub9Var) {
        int i = ub9Var.f;
        if (i == 4 || i == 5) {
            EditTextBoldCursor textView = ((kl8) ub9Var.a).getTextView();
            if (textView.isFocused()) {
                hl8 hl8Var = this.d;
                if (hl8Var.d0) {
                    xib xibVar = hl8Var.R;
                    if (xibVar != null) {
                        xibVar.f();
                    }
                    hl8Var.l0(true);
                }
                hl8Var.c0 = null;
                textView.clearFocus();
                hl.u1(textView);
            }
        }
    }
}
