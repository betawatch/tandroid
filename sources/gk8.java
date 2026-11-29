// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class gk8 extends t99 {
    public final Context c;
    public final /* synthetic */ ik8 d;

    public gk8(ik8 ik8Var, Context context) {
        this.d = ik8Var;
        this.c = context;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        int i;
        int b = xa9Var.b();
        ik8 ik8Var = this.d;
        if (b == ik8Var.j0 || b == ik8Var.v0 || b == ik8Var.w0) {
            return !ik8Var.J;
        }
        if (!ik8Var.J || b < (i = ik8Var.o0) || b >= ik8Var.E + i) {
            if (b != ik8Var.p0 && b != ik8Var.s0 && b != ik8Var.t0 && (ik8Var.O != 0 || b != ik8Var.u0)) {
                return false;
            }
        } else if (b - i < ik8Var.y) {
            return false;
        }
        return true;
    }

    @Override // aa9
    public final int b() {
        return this.d.y0;
    }

    @Override // aa9
    public final int d(int i) {
        ik8 ik8Var = this.d;
        if (i == ik8Var.i0 || i == ik8Var.n0 || i == ik8Var.r0) {
            return 0;
        }
        if (i == ik8Var.m0) {
            return 1;
        }
        if (i == ik8Var.q0 || i == ik8Var.x0 || i == ik8Var.l0) {
            return 2;
        }
        if (i == ik8Var.p0) {
            return 3;
        }
        if (i == ik8Var.j0) {
            return 4;
        }
        if (i == ik8Var.k0) {
            return 7;
        }
        return (i == ik8Var.s0 || i == ik8Var.t0 || i == ik8Var.u0 || i == ik8Var.v0 || i == ik8Var.w0) ? 6 : 5;
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        ik8 ik8Var = this.d;
        byte b = ik8Var.O;
        boolean z = ik8Var.e0;
        int i2 = xa9Var.f;
        View view = xa9Var.a;
        if (i2 == 0) {
            fh5 fh5Var = (fh5) view;
            if (i == ik8Var.i0) {
                fh5Var.setText(nd6.M0(z ? ik8Var.A0 != null ? 2131743695 : 2131743675 : 2131746860, null));
                return;
            }
            if (i != ik8Var.n0) {
                if (i == ik8Var.r0) {
                    fh5Var.setText(nd6.M0(2131745191, null));
                    return;
                }
                return;
            } else if (b == 1) {
                fh5Var.setText(nd6.M0(2131746142, null));
                return;
            } else {
                fh5Var.setText(nd6.M0(z ? 2131743693 : 2131754207, null));
                return;
            }
        }
        if (i2 == 6) {
            xnb xnbVar = (xnb) view;
            xnbVar.setEnabled(!ik8Var.J);
            xnbVar.getCheckBox().setAlpha(!ik8Var.J ? 1.0f : 0.6f);
            if (i == ik8Var.v0) {
                xnbVar.f(nd6.M0(2131743714, null), ik8Var.I, true);
                xnbVar.e(null, true);
                return;
            }
            if (i == ik8Var.w0) {
                xnbVar.f(nd6.M0(2131743713, null), ik8Var.K, false);
                xnbVar.e(null, true);
                return;
            }
            if (i == ik8Var.s0) {
                xnbVar.f(nd6.M0(2131746873, null), ik8Var.H, (ik8Var.t0 == -1 && ik8Var.u0 == -1) ? false : true);
                xnbVar.e(null, true);
                return;
            } else if (i == ik8Var.t0) {
                xnbVar.f(nd6.M0(2131746861, null), ik8Var.L, ik8Var.u0 != -1);
                xnbVar.e(null, true);
                return;
            } else {
                if (i == ik8Var.u0) {
                    xnbVar.f(nd6.M0(2131746859, null), ik8Var.M, false);
                    xnbVar.e(null, b == 0);
                    return;
                }
                return;
            }
        }
        Context context = this.c;
        if (i2 != 2) {
            if (i2 == 3) {
                tnb tnbVar = (tnb) view;
                tnbVar.g(-1, brb.q6);
                Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                int i3 = brb.N6;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                asb.x(tnbVar, drawable, i3, null, mode);
                asb.x(tnbVar, drawable2, brb.k7, null, mode);
                tnbVar.p(nd6.M0(z ? 2131743689 : 2131754464, null), new go2(drawable, drawable2), false);
                return;
            }
            return;
        }
        job jobVar = (job) view;
        jobVar.setFixedSize(0);
        asb.Z(jobVar, context, R.drawable.greydivider_bottom, brb.b7);
        if (i == ik8Var.l0) {
            jobVar.setText(nd6.M0(2131754465, null));
            return;
        }
        if (i == ik8Var.x0) {
            jobVar.setFixedSize(12);
            jobVar.setText(null);
            return;
        }
        int i4 = ik8Var.n - ik8Var.E;
        if (i4 <= 0) {
            jobVar.setText(nd6.M0(z ? 2131743729 : 2131754462, null));
        } else if (z) {
            jobVar.setText(nd6.H(',', "TodoNewTaskInfo", i4));
        } else {
            jobVar.setText(nd6.a0("AddAnOptionInfo", null, 2131754463, nd6.G(i4, "Option", new Object[0])));
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View view;
        ik8 ik8Var = this.d;
        boolean z = ik8Var.d0;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                view = new kfa(context, (mk9) null);
            } else if (i != 2) {
                byte b = 3;
                if (i != 3) {
                    byte b2 = 7;
                    if (i == 4) {
                        dk8 dk8Var = new dk8(this, context, z ? 1 : 0);
                        dk8Var.e();
                        asb.h(brb.d6, null, dk8Var);
                        dk8Var.c(new qz(this, dk8Var, b2));
                        view = dk8Var;
                    } else if (i == 6) {
                        View xnbVar = new xnb(context);
                        asb.h(brb.d6, null, xnbVar);
                        view = xnbVar;
                    } else if (i != 7) {
                        fk8 fk8Var = new fk8(this, context, z ? 1 : 0, new b97(ik8Var, (byte) 22));
                        asb.h(brb.d6, null, fk8Var);
                        fk8Var.c(new qz(this, fk8Var, (byte) 9));
                        fk8Var.setShowNextButton(true);
                        EditTextBoldCursor textView = fk8Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new ig(this, fk8Var, b));
                        textView.setOnKeyListener(new w6(fk8Var, (byte) 5));
                        view = fk8Var;
                    } else {
                        ek8 ek8Var = new ek8(this, context, z ? 1 : 0);
                        ek8Var.e();
                        asb.h(brb.d6, null, ek8Var);
                        ek8Var.c(new qz(this, ek8Var, (byte) 8));
                        view = ek8Var;
                    }
                } else {
                    View tnbVar = new tnb(context);
                    asb.h(brb.d6, null, tnbVar);
                    view = tnbVar;
                }
            } else {
                view = new job(context);
            }
        } else {
            View fh5Var = new fh5(this.c, brb.L6, 21, 15, false, null);
            asb.h(brb.d6, null, fh5Var);
            view = fh5Var;
        }
        return ow6.h(view, view, -1, -2);
    }

    @Override // aa9
    public final void y(xa9 xa9Var) {
        ik8 ik8Var = this.d;
        boolean z = ik8Var.e0;
        int i = xa9Var.f;
        View view = xa9Var.a;
        if (i == 4) {
            lk8 lk8Var = (lk8) view;
            lk8Var.setTag(1);
            pz pzVar = lk8Var.d;
            CharSequence charSequence = ik8Var.F;
            lk8Var.o(charSequence != null ? charSequence : "", nd6.M0(z ? 2131743674 : 2131746143, null), false);
            lk8Var.setTag(null);
            lk8Var.setEnabled(!ik8Var.J);
            pzVar.setEnabled(!ik8Var.J);
            asb.Y(pzVar, asb.K(ik8Var.J ? 0.6f : 1.0f, brb.G6), ik8Var.getResourceProvider());
            ik8Var.t0(xa9Var.b(), view);
            return;
        }
        if (i != 5) {
            if (i == 7) {
                lk8 lk8Var2 = (lk8) view;
                lk8Var2.setTag(1);
                CharSequence charSequence2 = ik8Var.G;
                lk8Var2.o(charSequence2 != null ? charSequence2 : "", nd6.M0(2131754467, null), false);
                lk8Var2.setTag(null);
                ik8Var.t0(xa9Var.b(), view);
                return;
            }
            return;
        }
        int b = xa9Var.b();
        lk8 lk8Var3 = (lk8) view;
        lk8Var3.setTag(1);
        pz pzVar2 = lk8Var3.d;
        int i2 = b - ik8Var.o0;
        boolean z2 = !ik8Var.J || i2 >= ik8Var.y;
        pzVar2.setEnabled(z2);
        asb.Y(pzVar2, asb.K(z2 ? 1.0f : 0.6f, brb.G6), ik8Var.getResourceProvider());
        lk8Var3.o(ik8Var.w[i2], nd6.M0(z ? 2131743676 : 2131747469, null), true);
        lk8Var3.setTag(null);
        ImageView imageView = lk8Var3.f;
        if (imageView != null) {
            imageView.setVisibility(z2 ? 0 : 8);
        }
        ImageView imageView2 = lk8Var3.h;
        if (imageView2 != null) {
            imageView2.setAlpha(z2 ? 1.0f : 0.45f);
        }
        if (!ik8Var.g0 && ik8Var.h0 == b) {
            EditTextBoldCursor textView = lk8Var3.getTextView();
            textView.requestFocus();
            hm.E3(textView);
            ik8Var.g0 = false;
            ik8Var.h0 = -1;
        }
        ik8Var.t0(b, view);
    }

    @Override // aa9
    public final void z(xa9 xa9Var) {
        int i = xa9Var.f;
        if (i == 4 || i == 5) {
            EditTextBoldCursor textView = ((lk8) xa9Var.a).getTextView();
            if (textView.isFocused()) {
                ik8 ik8Var = this.d;
                if (ik8Var.d0) {
                    aib aibVar = ik8Var.R;
                    if (aibVar != null) {
                        aibVar.f();
                    }
                    ik8Var.m0(true);
                }
                ik8Var.c0 = null;
                textView.clearFocus();
                hm.t1(textView);
            }
        }
    }
}
