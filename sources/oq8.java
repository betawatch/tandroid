// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class oq8 extends cg9 {
    public final Context c;
    public final /* synthetic */ qq8 d;

    public oq8(qq8 qq8Var, Context context) {
        this.d = qq8Var;
        this.c = context;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        int i;
        int b = eh9Var.b();
        qq8 qq8Var = this.d;
        if (b == qq8Var.j0 || b == qq8Var.v0 || b == qq8Var.w0) {
            return !qq8Var.J;
        }
        if (!qq8Var.J || b < (i = qq8Var.o0) || b >= qq8Var.E + i) {
            if (b != qq8Var.p0 && b != qq8Var.s0 && b != qq8Var.t0 && (qq8Var.O != 0 || b != qq8Var.u0)) {
                return false;
            }
        } else if (b - i < qq8Var.y) {
            return false;
        }
        return true;
    }

    @Override // ig9
    public final int b() {
        return this.d.y0;
    }

    @Override // ig9
    public final int d(int i) {
        qq8 qq8Var = this.d;
        if (i == qq8Var.i0 || i == qq8Var.n0 || i == qq8Var.r0) {
            return 0;
        }
        if (i == qq8Var.m0) {
            return 1;
        }
        if (i == qq8Var.q0 || i == qq8Var.x0 || i == qq8Var.l0) {
            return 2;
        }
        if (i == qq8Var.p0) {
            return 3;
        }
        if (i == qq8Var.j0) {
            return 4;
        }
        if (i == qq8Var.k0) {
            return 7;
        }
        return (i == qq8Var.s0 || i == qq8Var.t0 || i == qq8Var.u0 || i == qq8Var.v0 || i == qq8Var.w0) ? 6 : 5;
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        qq8 qq8Var = this.d;
        byte b = qq8Var.O;
        boolean z = qq8Var.e0;
        int i2 = eh9Var.f;
        View view = eh9Var.a;
        if (i2 == 0) {
            vl5 vl5Var = (vl5) view;
            if (i == qq8Var.i0) {
                vl5Var.setText(hi6.M0(z ? qq8Var.A0 != null ? 2131743630 : 2131743610 : 2131746807, null));
                return;
            }
            if (i != qq8Var.n0) {
                if (i == qq8Var.r0) {
                    vl5Var.setText(hi6.M0(2131745129, null));
                    return;
                }
                return;
            } else if (b == 1) {
                vl5Var.setText(hi6.M0(2131746089, null));
                return;
            } else {
                vl5Var.setText(hi6.M0(z ? 2131743628 : 2131754231, null));
                return;
            }
        }
        if (i2 == 6) {
            avb avbVar = (avb) view;
            avbVar.setEnabled(!qq8Var.J);
            avbVar.getCheckBox().setAlpha(!qq8Var.J ? 1.0f : 0.6f);
            if (i == qq8Var.v0) {
                avbVar.f(hi6.M0(2131743649, null), qq8Var.I, true);
                avbVar.e(null, true);
                return;
            }
            if (i == qq8Var.w0) {
                avbVar.f(hi6.M0(2131743648, null), qq8Var.K, false);
                avbVar.e(null, true);
                return;
            }
            if (i == qq8Var.s0) {
                avbVar.f(hi6.M0(2131746820, null), qq8Var.H, (qq8Var.t0 == -1 && qq8Var.u0 == -1) ? false : true);
                avbVar.e(null, true);
                return;
            } else if (i == qq8Var.t0) {
                avbVar.f(hi6.M0(2131746808, null), qq8Var.L, qq8Var.u0 != -1);
                avbVar.e(null, true);
                return;
            } else {
                if (i == qq8Var.u0) {
                    avbVar.f(hi6.M0(2131746806, null), qq8Var.M, false);
                    avbVar.e(null, b == 0);
                    return;
                }
                return;
            }
        }
        Context context = this.c;
        if (i2 != 2) {
            if (i2 == 3) {
                wub wubVar = (wub) view;
                wubVar.g(-1, cyb.k6);
                Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                int i3 = cyb.H6;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                ezb.x(wubVar, drawable, i3, null, mode);
                ezb.x(wubVar, drawable2, cyb.e7, null, mode);
                wubVar.p(hi6.M0(z ? 2131743624 : 2131754464, null), new lp2(drawable, drawable2), false);
                return;
            }
            return;
        }
        mvb mvbVar = (mvb) view;
        mvbVar.setFixedSize(0);
        ezb.Z(mvbVar, context, R.drawable.greydivider_bottom, cyb.V6);
        if (i == qq8Var.l0) {
            mvbVar.setText(hi6.M0(2131754465, null));
            return;
        }
        if (i == qq8Var.x0) {
            mvbVar.setFixedSize(12);
            mvbVar.setText(null);
            return;
        }
        int i4 = qq8Var.n - qq8Var.E;
        if (i4 <= 0) {
            mvbVar.setText(hi6.M0(z ? 2131743664 : 2131754462, null));
        } else if (z) {
            mvbVar.setText(hi6.H(',', "TodoNewTaskInfo", i4));
        } else {
            mvbVar.setText(hi6.a0("AddAnOptionInfo", null, 2131754463, hi6.G(i4, "Option", new Object[0])));
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        View view;
        qq8 qq8Var = this.d;
        boolean z = qq8Var.d0;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                view = new zla(context, (ps9) null);
            } else if (i != 2) {
                byte b = 3;
                if (i != 3) {
                    byte b2 = 7;
                    if (i == 4) {
                        lq8 lq8Var = new lq8(this, context, z ? 1 : 0);
                        lq8Var.e();
                        ezb.h(cyb.X5, null, lq8Var);
                        lq8Var.c(new b00(this, lq8Var, b2));
                        view = lq8Var;
                    } else if (i == 6) {
                        View avbVar = new avb(context);
                        ezb.h(cyb.X5, null, avbVar);
                        view = avbVar;
                    } else if (i != 7) {
                        nq8 nq8Var = new nq8(this, context, z ? 1 : 0, new dc7(qq8Var, (byte) 24));
                        ezb.h(cyb.X5, null, nq8Var);
                        nq8Var.c(new b00(this, nq8Var, (byte) 9));
                        nq8Var.setShowNextButton(true);
                        EditTextBoldCursor textView = nq8Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new cg(this, nq8Var, b));
                        textView.setOnKeyListener(new y6(nq8Var, (byte) 5));
                        view = nq8Var;
                    } else {
                        mq8 mq8Var = new mq8(this, context, z ? 1 : 0);
                        mq8Var.e();
                        ezb.h(cyb.X5, null, mq8Var);
                        mq8Var.c(new b00(this, mq8Var, (byte) 8));
                        view = mq8Var;
                    }
                } else {
                    View wubVar = new wub(context);
                    ezb.h(cyb.X5, null, wubVar);
                    view = wubVar;
                }
            } else {
                view = new mvb(context);
            }
        } else {
            View vl5Var = new vl5(this.c, cyb.F6, 21, 15, false, null);
            ezb.h(cyb.X5, null, vl5Var);
            view = vl5Var;
        }
        return d37.h(view, view, -1, -2);
    }

    @Override // ig9
    public final void y(eh9 eh9Var) {
        qq8 qq8Var = this.d;
        boolean z = qq8Var.e0;
        int i = eh9Var.f;
        View view = eh9Var.a;
        if (i == 4) {
            tq8 tq8Var = (tq8) view;
            tq8Var.setTag(1);
            a00 a00Var = tq8Var.d;
            CharSequence charSequence = qq8Var.F;
            tq8Var.o(charSequence != null ? charSequence : "", hi6.M0(z ? 2131743609 : 2131746090, null), false);
            tq8Var.setTag(null);
            tq8Var.setEnabled(!qq8Var.J);
            a00Var.setEnabled(!qq8Var.J);
            ezb.Y(a00Var, ezb.K(qq8Var.J ? 0.6f : 1.0f, cyb.A6), qq8Var.getResourceProvider());
            qq8Var.u0(eh9Var.b(), view);
            return;
        }
        if (i != 5) {
            if (i == 7) {
                tq8 tq8Var2 = (tq8) view;
                tq8Var2.setTag(1);
                CharSequence charSequence2 = qq8Var.G;
                tq8Var2.o(charSequence2 != null ? charSequence2 : "", hi6.M0(2131754467, null), false);
                tq8Var2.setTag(null);
                qq8Var.u0(eh9Var.b(), view);
                return;
            }
            return;
        }
        int b = eh9Var.b();
        tq8 tq8Var3 = (tq8) view;
        tq8Var3.setTag(1);
        a00 a00Var2 = tq8Var3.d;
        int i2 = b - qq8Var.o0;
        boolean z2 = !qq8Var.J || i2 >= qq8Var.y;
        a00Var2.setEnabled(z2);
        ezb.Y(a00Var2, ezb.K(z2 ? 1.0f : 0.6f, cyb.A6), qq8Var.getResourceProvider());
        tq8Var3.o(qq8Var.w[i2], hi6.M0(z ? 2131743611 : 2131747416, null), true);
        tq8Var3.setTag(null);
        ImageView imageView = tq8Var3.f;
        if (imageView != null) {
            imageView.setVisibility(z2 ? 0 : 8);
        }
        ImageView imageView2 = tq8Var3.h;
        if (imageView2 != null) {
            imageView2.setAlpha(z2 ? 1.0f : 0.45f);
        }
        if (!qq8Var.g0 && qq8Var.h0 == b) {
            EditTextBoldCursor textView = tq8Var3.getTextView();
            textView.requestFocus();
            bm.H3(textView);
            qq8Var.g0 = false;
            qq8Var.h0 = -1;
        }
        qq8Var.u0(b, view);
    }

    @Override // ig9
    public final void z(eh9 eh9Var) {
        int i = eh9Var.f;
        if (i == 4 || i == 5) {
            EditTextBoldCursor textView = ((tq8) eh9Var.a).getTextView();
            if (textView.isFocused()) {
                qq8 qq8Var = this.d;
                if (qq8Var.d0) {
                    bpb bpbVar = qq8Var.R;
                    if (bpbVar != null) {
                        bpbVar.f();
                    }
                    qq8Var.n0(true);
                }
                qq8Var.c0 = null;
                textView.clearFocus();
                bm.w1(textView);
            }
        }
    }
}
