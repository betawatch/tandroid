// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class gq8 extends jf9 {
    public final Context c;
    public final /* synthetic */ iq8 d;

    public gq8(iq8 iq8Var, Context context) {
        this.d = iq8Var;
        this.c = context;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        int i;
        int b = kg9Var.b();
        iq8 iq8Var = this.d;
        if (b == iq8Var.m0 || b == iq8Var.y0 || b == iq8Var.z0) {
            return !iq8Var.M;
        }
        if (!iq8Var.M || b < (i = iq8Var.r0) || b >= iq8Var.H + i) {
            if (b != iq8Var.s0 && b != iq8Var.v0 && b != iq8Var.w0 && (iq8Var.R != 0 || b != iq8Var.x0)) {
                return false;
            }
        } else if (b - i < iq8Var.y) {
            return false;
        }
        return true;
    }

    @Override // of9
    public final int b() {
        return this.d.B0;
    }

    @Override // of9
    public final int d(int i) {
        iq8 iq8Var = this.d;
        if (i == iq8Var.l0 || i == iq8Var.q0 || i == iq8Var.u0) {
            return 0;
        }
        if (i == iq8Var.p0) {
            return 1;
        }
        if (i == iq8Var.t0 || i == iq8Var.A0 || i == iq8Var.o0) {
            return 2;
        }
        if (i == iq8Var.s0) {
            return 3;
        }
        if (i == iq8Var.m0) {
            return 4;
        }
        if (i == iq8Var.n0) {
            return 7;
        }
        return (i == iq8Var.v0 || i == iq8Var.w0 || i == iq8Var.x0 || i == iq8Var.y0 || i == iq8Var.z0) ? 6 : 5;
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        iq8 iq8Var = this.d;
        byte b = iq8Var.R;
        boolean z = iq8Var.h0;
        int i2 = kg9Var.f;
        View view = kg9Var.a;
        if (i2 == 0) {
            zl5 zl5Var = (zl5) view;
            if (i == iq8Var.l0) {
                zl5Var.setText(ki6.M0(z ? iq8Var.D0 != null ? 2131743521 : 2131743501 : 2131746729, null));
                return;
            }
            if (i != iq8Var.q0) {
                if (i == iq8Var.u0) {
                    zl5Var.setText(ki6.M0(2131745051, null));
                    return;
                }
                return;
            } else if (b == 1) {
                zl5Var.setText(ki6.M0(2131746011, null));
                return;
            } else {
                zl5Var.setText(ki6.M0(z ? 2131743519 : 2131754199, null));
                return;
            }
        }
        if (i2 == 6) {
            xfe xfeVar = (xfe) view;
            xfeVar.setEnabled(!iq8Var.M);
            xfeVar.getCheckBox().setAlpha(!iq8Var.M ? 1.0f : 0.6f);
            if (i == iq8Var.y0) {
                xfeVar.f(ki6.M0(2131743540, null), iq8Var.L, true);
                xfeVar.e(null, true);
                return;
            }
            if (i == iq8Var.z0) {
                xfeVar.f(ki6.M0(2131743539, null), iq8Var.N, false);
                xfeVar.e(null, true);
                return;
            }
            if (i == iq8Var.v0) {
                xfeVar.f(ki6.M0(2131746742, null), iq8Var.K, (iq8Var.w0 == -1 && iq8Var.x0 == -1) ? false : true);
                xfeVar.e(null, true);
                return;
            } else if (i == iq8Var.w0) {
                xfeVar.f(ki6.M0(2131746730, null), iq8Var.O, iq8Var.x0 != -1);
                xfeVar.e(null, true);
                return;
            } else {
                if (i == iq8Var.x0) {
                    xfeVar.f(ki6.M0(2131746728, null), iq8Var.P, false);
                    xfeVar.e(null, b == 0);
                    return;
                }
                return;
            }
        }
        Context context = this.c;
        if (i2 != 2) {
            if (i2 == 3) {
                tfe tfeVar = (tfe) view;
                tfeVar.g(-1, aje.k6);
                Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                int i3 = aje.H6;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                cke.x(tfeVar, drawable, i3, null, mode);
                cke.x(tfeVar, drawable2, aje.e7, null, mode);
                tfeVar.p(ki6.M0(z ? 2131743515 : 2131754464, null), new vo2(drawable, drawable2), false);
                return;
            }
            return;
        }
        jge jgeVar = (jge) view;
        jgeVar.setFixedSize(0);
        cke.Z(jgeVar, context, R.drawable.greydivider_bottom, aje.V6);
        if (i == iq8Var.o0) {
            jgeVar.setText(ki6.M0(2131754465, null));
            return;
        }
        if (i == iq8Var.A0) {
            jgeVar.setFixedSize(12);
            jgeVar.setText(null);
            return;
        }
        int i4 = iq8Var.n - iq8Var.H;
        if (i4 <= 0) {
            jgeVar.setText(ki6.M0(z ? 2131743555 : 2131754462, null));
        } else if (z) {
            jgeVar.setText(ki6.H(',', "TodoNewTaskInfo", i4));
        } else {
            jgeVar.setText(ki6.a0("AddAnOptionInfo", null, 2131754463, ki6.G(i4, "Option", new Object[0])));
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        View view;
        iq8 iq8Var = this.d;
        boolean z = iq8Var.g0;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                view = new yka(context, (g59) null);
            } else if (i != 2) {
                byte b = 3;
                if (i != 3) {
                    byte b2 = 7;
                    if (i == 4) {
                        dq8 dq8Var = new dq8(this, context, z ? 1 : 0);
                        dq8Var.e();
                        cke.h(aje.X5, null, dq8Var);
                        dq8Var.d(new q00(this, dq8Var, b2));
                        view = dq8Var;
                    } else if (i == 6) {
                        View xfeVar = new xfe(context);
                        cke.h(aje.X5, null, xfeVar);
                        view = xfeVar;
                    } else if (i != 7) {
                        fq8 fq8Var = new fq8(this, context, z ? 1 : 0, new hq6(iq8Var, (byte) 27));
                        cke.h(aje.X5, null, fq8Var);
                        fq8Var.d(new q00(this, fq8Var, (byte) 9));
                        fq8Var.setShowNextButton(true);
                        EditTextBoldCursor textView = fq8Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new zg(this, fq8Var, b));
                        textView.setOnKeyListener(new x6(fq8Var, (byte) 5));
                        view = fq8Var;
                    } else {
                        eq8 eq8Var = new eq8(this, context, z ? 1 : 0);
                        eq8Var.e();
                        cke.h(aje.X5, null, eq8Var);
                        eq8Var.d(new q00(this, eq8Var, (byte) 8));
                        view = eq8Var;
                    }
                } else {
                    View tfeVar = new tfe(context);
                    cke.h(aje.X5, null, tfeVar);
                    view = tfeVar;
                }
            } else {
                view = new jge(context);
            }
        } else {
            View zl5Var = new zl5(this.c, aje.F6, 21, 15, false, null);
            cke.h(aje.X5, null, zl5Var);
            view = zl5Var;
        }
        return ss6.i(view, view, -1, -2);
    }

    @Override // of9
    public final void y(kg9 kg9Var) {
        iq8 iq8Var = this.d;
        boolean z = iq8Var.h0;
        int i = kg9Var.f;
        View view = kg9Var.a;
        if (i == 4) {
            lq8 lq8Var = (lq8) view;
            lq8Var.setTag(1);
            p00 p00Var = lq8Var.d;
            CharSequence charSequence = iq8Var.I;
            lq8Var.o(charSequence != null ? charSequence : "", ki6.M0(z ? 2131743500 : 2131746012, null), false);
            lq8Var.setTag(null);
            lq8Var.setEnabled(!iq8Var.M);
            p00Var.setEnabled(!iq8Var.M);
            cke.Y(p00Var, cke.K(iq8Var.M ? 0.6f : 1.0f, aje.A6), iq8Var.getResourceProvider());
            iq8Var.B0(kg9Var.b(), view);
            return;
        }
        if (i != 5) {
            if (i == 7) {
                lq8 lq8Var2 = (lq8) view;
                lq8Var2.setTag(1);
                CharSequence charSequence2 = iq8Var.J;
                lq8Var2.o(charSequence2 != null ? charSequence2 : "", ki6.M0(2131754467, null), false);
                lq8Var2.setTag(null);
                iq8Var.B0(kg9Var.b(), view);
                return;
            }
            return;
        }
        int b = kg9Var.b();
        lq8 lq8Var3 = (lq8) view;
        lq8Var3.setTag(1);
        p00 p00Var2 = lq8Var3.d;
        int i2 = b - iq8Var.r0;
        boolean z2 = !iq8Var.M || i2 >= iq8Var.y;
        p00Var2.setEnabled(z2);
        cke.Y(p00Var2, cke.K(z2 ? 1.0f : 0.6f, aje.A6), iq8Var.getResourceProvider());
        lq8Var3.o(iq8Var.w[i2], ki6.M0(z ? 2131743502 : 2131747339, null), true);
        lq8Var3.setTag(null);
        ImageView imageView = lq8Var3.f;
        if (imageView != null) {
            imageView.setVisibility(z2 ? 0 : 8);
        }
        ImageView imageView2 = lq8Var3.h;
        if (imageView2 != null) {
            imageView2.setAlpha(z2 ? 1.0f : 0.45f);
        }
        if (!iq8Var.j0 && iq8Var.k0 == b) {
            EditTextBoldCursor textView = lq8Var3.getTextView();
            textView.requestFocus();
            nm.J3(textView);
            iq8Var.j0 = false;
            iq8Var.k0 = -1;
        }
        iq8Var.B0(b, view);
    }

    @Override // of9
    public final void z(kg9 kg9Var) {
        int i = kg9Var.f;
        if (i == 4 || i == 5) {
            EditTextBoldCursor textView = ((lq8) kg9Var.a).getTextView();
            if (textView.isFocused()) {
                iq8 iq8Var = this.d;
                if (iq8Var.g0) {
                    enb enbVar = iq8Var.U;
                    if (enbVar != null) {
                        enbVar.f();
                    }
                    iq8Var.u0(true);
                }
                iq8Var.f0 = null;
                textView.clearFocus();
                nm.x1(textView);
            }
        }
    }
}
