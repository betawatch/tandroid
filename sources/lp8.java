// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class lp8 extends xe9 {
    public final Context c;
    public final /* synthetic */ np8 d;

    public lp8(np8 np8Var, Context context) {
        this.d = np8Var;
        this.c = context;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        int i;
        int b = zf9Var.b();
        np8 np8Var = this.d;
        if (b == np8Var.j0 || b == np8Var.v0 || b == np8Var.w0) {
            return !np8Var.J;
        }
        if (!np8Var.J || b < (i = np8Var.o0) || b >= np8Var.E + i) {
            if (b != np8Var.p0 && b != np8Var.s0 && b != np8Var.t0 && (np8Var.O != 0 || b != np8Var.u0)) {
                return false;
            }
        } else if (b - i < np8Var.y) {
            return false;
        }
        return true;
    }

    @Override // df9
    public final int b() {
        return this.d.y0;
    }

    @Override // df9
    public final int d(int i) {
        np8 np8Var = this.d;
        if (i == np8Var.i0 || i == np8Var.n0 || i == np8Var.r0) {
            return 0;
        }
        if (i == np8Var.m0) {
            return 1;
        }
        if (i == np8Var.q0 || i == np8Var.x0 || i == np8Var.l0) {
            return 2;
        }
        if (i == np8Var.p0) {
            return 3;
        }
        if (i == np8Var.j0) {
            return 4;
        }
        if (i == np8Var.k0) {
            return 7;
        }
        return (i == np8Var.s0 || i == np8Var.t0 || i == np8Var.u0 || i == np8Var.v0 || i == np8Var.w0) ? 6 : 5;
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        np8 np8Var = this.d;
        byte b = np8Var.O;
        boolean z = np8Var.e0;
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        if (i2 == 0) {
            yk5 yk5Var = (yk5) view;
            if (i == np8Var.i0) {
                yk5Var.setText(jh6.M0(z ? np8Var.A0 != null ? 2131743646 : 2131743626 : 2131746823, null));
                return;
            }
            if (i != np8Var.n0) {
                if (i == np8Var.r0) {
                    yk5Var.setText(jh6.M0(2131745145, null));
                    return;
                }
                return;
            } else if (b == 1) {
                yk5Var.setText(jh6.M0(2131746105, null));
                return;
            } else {
                yk5Var.setText(jh6.M0(z ? 2131743644 : 2131754231, null));
                return;
            }
        }
        if (i2 == 6) {
            ftb ftbVar = (ftb) view;
            ftbVar.setEnabled(!np8Var.J);
            ftbVar.getCheckBox().setAlpha(!np8Var.J ? 1.0f : 0.6f);
            if (i == np8Var.v0) {
                ftbVar.f(jh6.M0(2131743665, null), np8Var.I, true);
                ftbVar.e(null, true);
                return;
            }
            if (i == np8Var.w0) {
                ftbVar.f(jh6.M0(2131743664, null), np8Var.K, false);
                ftbVar.e(null, true);
                return;
            }
            if (i == np8Var.s0) {
                ftbVar.f(jh6.M0(2131746836, null), np8Var.H, (np8Var.t0 == -1 && np8Var.u0 == -1) ? false : true);
                ftbVar.e(null, true);
                return;
            } else if (i == np8Var.t0) {
                ftbVar.f(jh6.M0(2131746824, null), np8Var.L, np8Var.u0 != -1);
                ftbVar.e(null, true);
                return;
            } else {
                if (i == np8Var.u0) {
                    ftbVar.f(jh6.M0(2131746822, null), np8Var.M, false);
                    ftbVar.e(null, b == 0);
                    return;
                }
                return;
            }
        }
        Context context = this.c;
        if (i2 != 2) {
            if (i2 == 3) {
                btb btbVar = (btb) view;
                btbVar.g(-1, jwb.q6);
                Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                int i3 = jwb.N6;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                hxb.x(btbVar, drawable, i3, null, mode);
                hxb.x(btbVar, drawable2, jwb.k7, null, mode);
                btbVar.p(jh6.M0(z ? 2131743640 : 2131754464, null), new zo2(drawable, drawable2), false);
                return;
            }
            return;
        }
        rtb rtbVar = (rtb) view;
        rtbVar.setFixedSize(0);
        hxb.Z(rtbVar, context, R.drawable.greydivider_bottom, jwb.b7);
        if (i == np8Var.l0) {
            rtbVar.setText(jh6.M0(2131754465, null));
            return;
        }
        if (i == np8Var.x0) {
            rtbVar.setFixedSize(12);
            rtbVar.setText(null);
            return;
        }
        int i4 = np8Var.n - np8Var.E;
        if (i4 <= 0) {
            rtbVar.setText(jh6.M0(z ? 2131743680 : 2131754462, null));
        } else if (z) {
            rtbVar.setText(jh6.H(',', "TodoNewTaskInfo", i4));
        } else {
            rtbVar.setText(jh6.a0("AddAnOptionInfo", null, 2131754463, jh6.G(i4, "Option", new Object[0])));
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        View view;
        np8 np8Var = this.d;
        boolean z = np8Var.d0;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                view = new mka(context, (gp9) null);
            } else if (i != 2) {
                byte b = 3;
                if (i != 3) {
                    byte b2 = 7;
                    if (i == 4) {
                        ip8 ip8Var = new ip8(this, context, z ? 1 : 0);
                        ip8Var.e();
                        hxb.h(jwb.d6, null, ip8Var);
                        ip8Var.c(new a00(this, ip8Var, b2));
                        view = ip8Var;
                    } else if (i == 6) {
                        View ftbVar = new ftb(context);
                        hxb.h(jwb.d6, null, ftbVar);
                        view = ftbVar;
                    } else if (i != 7) {
                        kp8 kp8Var = new kp8(this, context, z ? 1 : 0, new fb7(np8Var, (byte) 24));
                        hxb.h(jwb.d6, null, kp8Var);
                        kp8Var.c(new a00(this, kp8Var, (byte) 9));
                        kp8Var.setShowNextButton(true);
                        EditTextBoldCursor textView = kp8Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new bg(this, kp8Var, b));
                        textView.setOnKeyListener(new y6(kp8Var, (byte) 5));
                        view = kp8Var;
                    } else {
                        jp8 jp8Var = new jp8(this, context, z ? 1 : 0);
                        jp8Var.e();
                        hxb.h(jwb.d6, null, jp8Var);
                        jp8Var.c(new a00(this, jp8Var, (byte) 8));
                        view = jp8Var;
                    }
                } else {
                    View btbVar = new btb(context);
                    hxb.h(jwb.d6, null, btbVar);
                    view = btbVar;
                }
            } else {
                view = new rtb(context);
            }
        } else {
            View yk5Var = new yk5(this.c, jwb.L6, 21, 15, false, null);
            hxb.h(jwb.d6, null, yk5Var);
            view = yk5Var;
        }
        return xz6.h(view, view, -1, -2);
    }

    @Override // df9
    public final void y(zf9 zf9Var) {
        np8 np8Var = this.d;
        boolean z = np8Var.e0;
        int i = zf9Var.f;
        View view = zf9Var.a;
        if (i == 4) {
            qp8 qp8Var = (qp8) view;
            qp8Var.setTag(1);
            zz zzVar = qp8Var.d;
            CharSequence charSequence = np8Var.F;
            qp8Var.o(charSequence != null ? charSequence : "", jh6.M0(z ? 2131743625 : 2131746106, null), false);
            qp8Var.setTag(null);
            qp8Var.setEnabled(!np8Var.J);
            zzVar.setEnabled(!np8Var.J);
            hxb.Y(zzVar, hxb.K(np8Var.J ? 0.6f : 1.0f, jwb.G6), np8Var.getResourceProvider());
            np8Var.u0(zf9Var.b(), view);
            return;
        }
        if (i != 5) {
            if (i == 7) {
                qp8 qp8Var2 = (qp8) view;
                qp8Var2.setTag(1);
                CharSequence charSequence2 = np8Var.G;
                qp8Var2.o(charSequence2 != null ? charSequence2 : "", jh6.M0(2131754467, null), false);
                qp8Var2.setTag(null);
                np8Var.u0(zf9Var.b(), view);
                return;
            }
            return;
        }
        int b = zf9Var.b();
        qp8 qp8Var3 = (qp8) view;
        qp8Var3.setTag(1);
        zz zzVar2 = qp8Var3.d;
        int i2 = b - np8Var.o0;
        boolean z2 = !np8Var.J || i2 >= np8Var.y;
        zzVar2.setEnabled(z2);
        hxb.Y(zzVar2, hxb.K(z2 ? 1.0f : 0.6f, jwb.G6), np8Var.getResourceProvider());
        qp8Var3.o(np8Var.w[i2], jh6.M0(z ? 2131743627 : 2131747432, null), true);
        qp8Var3.setTag(null);
        ImageView imageView = qp8Var3.f;
        if (imageView != null) {
            imageView.setVisibility(z2 ? 0 : 8);
        }
        ImageView imageView2 = qp8Var3.h;
        if (imageView2 != null) {
            imageView2.setAlpha(z2 ? 1.0f : 0.45f);
        }
        if (!np8Var.g0 && np8Var.h0 == b) {
            EditTextBoldCursor textView = qp8Var3.getTextView();
            textView.requestFocus();
            am.H3(textView);
            np8Var.g0 = false;
            np8Var.h0 = -1;
        }
        np8Var.u0(b, view);
    }

    @Override // df9
    public final void z(zf9 zf9Var) {
        int i = zf9Var.f;
        if (i == 4 || i == 5) {
            EditTextBoldCursor textView = ((qp8) zf9Var.a).getTextView();
            if (textView.isFocused()) {
                np8 np8Var = this.d;
                if (np8Var.d0) {
                    jnb jnbVar = np8Var.R;
                    if (jnbVar != null) {
                        jnbVar.f();
                    }
                    np8Var.n0(true);
                }
                np8Var.c0 = null;
                textView.clearFocus();
                am.w1(textView);
            }
        }
    }
}
