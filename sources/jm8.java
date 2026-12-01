// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class jm8 extends sb9 {
    public final Context c;
    public final /* synthetic */ lm8 d;

    public jm8(lm8 lm8Var, Context context) {
        this.d = lm8Var;
        this.c = context;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        int i;
        int b = yc9Var.b();
        lm8 lm8Var = this.d;
        if (b == lm8Var.j0 || b == lm8Var.v0 || b == lm8Var.w0) {
            return !lm8Var.J;
        }
        if (!lm8Var.J || b < (i = lm8Var.o0) || b >= lm8Var.E + i) {
            if (b != lm8Var.p0 && b != lm8Var.s0 && b != lm8Var.t0 && (lm8Var.O != 0 || b != lm8Var.u0)) {
                return false;
            }
        } else if (b - i < lm8Var.y) {
            return false;
        }
        return true;
    }

    @Override // bc9
    public final int b() {
        return this.d.y0;
    }

    @Override // bc9
    public final int d(int i) {
        lm8 lm8Var = this.d;
        if (i == lm8Var.i0 || i == lm8Var.n0 || i == lm8Var.r0) {
            return 0;
        }
        if (i == lm8Var.m0) {
            return 1;
        }
        if (i == lm8Var.q0 || i == lm8Var.x0 || i == lm8Var.l0) {
            return 2;
        }
        if (i == lm8Var.p0) {
            return 3;
        }
        if (i == lm8Var.j0) {
            return 4;
        }
        if (i == lm8Var.k0) {
            return 7;
        }
        return (i == lm8Var.s0 || i == lm8Var.t0 || i == lm8Var.u0 || i == lm8Var.v0 || i == lm8Var.w0) ? 6 : 5;
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        lm8 lm8Var = this.d;
        byte b = lm8Var.O;
        boolean z = lm8Var.e0;
        int i2 = yc9Var.f;
        View view = yc9Var.a;
        if (i2 == 0) {
            mi5 mi5Var = (mi5) view;
            if (i == lm8Var.i0) {
                mi5Var.setText(ve6.M0(z ? lm8Var.A0 != null ? 2131743719 : 2131743699 : 2131746884, null));
                return;
            }
            if (i != lm8Var.n0) {
                if (i == lm8Var.r0) {
                    mi5Var.setText(ve6.M0(2131745215, null));
                    return;
                }
                return;
            } else if (b == 1) {
                mi5Var.setText(ve6.M0(2131746166, null));
                return;
            } else {
                mi5Var.setText(ve6.M0(z ? 2131743717 : 2131754231, null));
                return;
            }
        }
        if (i2 == 6) {
            zpb zpbVar = (zpb) view;
            zpbVar.setEnabled(!lm8Var.J);
            zpbVar.getCheckBox().setAlpha(!lm8Var.J ? 1.0f : 0.6f);
            if (i == lm8Var.v0) {
                zpbVar.f(ve6.M0(2131743738, null), lm8Var.I, true);
                zpbVar.e(null, true);
                return;
            }
            if (i == lm8Var.w0) {
                zpbVar.f(ve6.M0(2131743737, null), lm8Var.K, false);
                zpbVar.e(null, true);
                return;
            }
            if (i == lm8Var.s0) {
                zpbVar.f(ve6.M0(2131746897, null), lm8Var.H, (lm8Var.t0 == -1 && lm8Var.u0 == -1) ? false : true);
                zpbVar.e(null, true);
                return;
            } else if (i == lm8Var.t0) {
                zpbVar.f(ve6.M0(2131746885, null), lm8Var.L, lm8Var.u0 != -1);
                zpbVar.e(null, true);
                return;
            } else {
                if (i == lm8Var.u0) {
                    zpbVar.f(ve6.M0(2131746883, null), lm8Var.M, false);
                    zpbVar.e(null, b == 0);
                    return;
                }
                return;
            }
        }
        Context context = this.c;
        if (i2 != 2) {
            if (i2 == 3) {
                vpb vpbVar = (vpb) view;
                vpbVar.g(-1, ctb.q6);
                Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                int i3 = ctb.N6;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                aub.x(vpbVar, drawable, i3, null, mode);
                aub.x(vpbVar, drawable2, ctb.k7, null, mode);
                vpbVar.p(ve6.M0(z ? 2131743713 : 2131754464, null), new co2(drawable, drawable2), false);
                return;
            }
            return;
        }
        lqb lqbVar = (lqb) view;
        lqbVar.setFixedSize(0);
        aub.Z(lqbVar, context, R.drawable.greydivider_bottom, ctb.b7);
        if (i == lm8Var.l0) {
            lqbVar.setText(ve6.M0(2131754465, null));
            return;
        }
        if (i == lm8Var.x0) {
            lqbVar.setFixedSize(12);
            lqbVar.setText(null);
            return;
        }
        int i4 = lm8Var.n - lm8Var.E;
        if (i4 <= 0) {
            lqbVar.setText(ve6.M0(z ? 2131743753 : 2131754462, null));
        } else if (z) {
            lqbVar.setText(ve6.H(',', "TodoNewTaskInfo", i4));
        } else {
            lqbVar.setText(ve6.a0("AddAnOptionInfo", null, 2131754463, ve6.G(i4, "Option", new Object[0])));
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        View view;
        lm8 lm8Var = this.d;
        boolean z = lm8Var.d0;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                view = new oha(context, (mm9) null);
            } else if (i != 2) {
                byte b = 3;
                if (i != 3) {
                    byte b2 = 7;
                    if (i == 4) {
                        gm8 gm8Var = new gm8(this, context, z ? 1 : 0);
                        gm8Var.e();
                        aub.h(ctb.d6, null, gm8Var);
                        gm8Var.c(new cz(this, gm8Var, b2));
                        view = gm8Var;
                    } else if (i == 6) {
                        View zpbVar = new zpb(context);
                        aub.h(ctb.d6, null, zpbVar);
                        view = zpbVar;
                    } else if (i != 7) {
                        im8 im8Var = new im8(this, context, z ? 1 : 0, new xu7(lm8Var, (byte) 20));
                        aub.h(ctb.d6, null, im8Var);
                        im8Var.c(new cz(this, im8Var, (byte) 9));
                        im8Var.setShowNextButton(true);
                        EditTextBoldCursor textView = im8Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new gf(this, im8Var, b));
                        textView.setOnKeyListener(new w6(im8Var, (byte) 5));
                        view = im8Var;
                    } else {
                        hm8 hm8Var = new hm8(this, context, z ? 1 : 0);
                        hm8Var.e();
                        aub.h(ctb.d6, null, hm8Var);
                        hm8Var.c(new cz(this, hm8Var, (byte) 8));
                        view = hm8Var;
                    }
                } else {
                    View vpbVar = new vpb(context);
                    aub.h(ctb.d6, null, vpbVar);
                    view = vpbVar;
                }
            } else {
                view = new lqb(context);
            }
        } else {
            View mi5Var = new mi5(this.c, ctb.L6, 21, 15, false, null);
            aub.h(ctb.d6, null, mi5Var);
            view = mi5Var;
        }
        return sw6.h(view, view, -1, -2);
    }

    @Override // bc9
    public final void y(yc9 yc9Var) {
        lm8 lm8Var = this.d;
        boolean z = lm8Var.e0;
        int i = yc9Var.f;
        View view = yc9Var.a;
        if (i == 4) {
            om8 om8Var = (om8) view;
            om8Var.setTag(1);
            bz bzVar = om8Var.d;
            CharSequence charSequence = lm8Var.F;
            om8Var.o(charSequence != null ? charSequence : "", ve6.M0(z ? 2131743698 : 2131746167, null), false);
            om8Var.setTag(null);
            om8Var.setEnabled(!lm8Var.J);
            bzVar.setEnabled(!lm8Var.J);
            aub.Y(bzVar, aub.K(lm8Var.J ? 0.6f : 1.0f, ctb.G6), lm8Var.getResourceProvider());
            lm8Var.s0(yc9Var.b(), view);
            return;
        }
        if (i != 5) {
            if (i == 7) {
                om8 om8Var2 = (om8) view;
                om8Var2.setTag(1);
                CharSequence charSequence2 = lm8Var.G;
                om8Var2.o(charSequence2 != null ? charSequence2 : "", ve6.M0(2131754467, null), false);
                om8Var2.setTag(null);
                lm8Var.s0(yc9Var.b(), view);
                return;
            }
            return;
        }
        int b = yc9Var.b();
        om8 om8Var3 = (om8) view;
        om8Var3.setTag(1);
        bz bzVar2 = om8Var3.d;
        int i2 = b - lm8Var.o0;
        boolean z2 = !lm8Var.J || i2 >= lm8Var.y;
        bzVar2.setEnabled(z2);
        aub.Y(bzVar2, aub.K(z2 ? 1.0f : 0.6f, ctb.G6), lm8Var.getResourceProvider());
        om8Var3.o(lm8Var.w[i2], ve6.M0(z ? 2131743700 : 2131747493, null), true);
        om8Var3.setTag(null);
        ImageView imageView = om8Var3.f;
        if (imageView != null) {
            imageView.setVisibility(z2 ? 0 : 8);
        }
        ImageView imageView2 = om8Var3.h;
        if (imageView2 != null) {
            imageView2.setAlpha(z2 ? 1.0f : 0.45f);
        }
        if (!lm8Var.g0 && lm8Var.h0 == b) {
            EditTextBoldCursor textView = om8Var3.getTextView();
            textView.requestFocus();
            gl.F3(textView);
            lm8Var.g0 = false;
            lm8Var.h0 = -1;
        }
        lm8Var.s0(b, view);
    }

    @Override // bc9
    public final void z(yc9 yc9Var) {
        int i = yc9Var.f;
        if (i == 4 || i == 5) {
            EditTextBoldCursor textView = ((om8) yc9Var.a).getTextView();
            if (textView.isFocused()) {
                lm8 lm8Var = this.d;
                if (lm8Var.d0) {
                    ckb ckbVar = lm8Var.R;
                    if (ckbVar != null) {
                        ckbVar.f();
                    }
                    lm8Var.l0(true);
                }
                lm8Var.c0 = null;
                textView.clearFocus();
                gl.u1(textView);
            }
        }
    }
}
