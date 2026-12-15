// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class pq8 extends dg9 {
    public final Context c;
    public final /* synthetic */ rq8 d;

    public pq8(rq8 rq8Var, Context context) {
        this.d = rq8Var;
        this.c = context;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        int i;
        int b = fh9Var.b();
        rq8 rq8Var = this.d;
        if (b == rq8Var.j0 || b == rq8Var.v0 || b == rq8Var.w0) {
            return !rq8Var.J;
        }
        if (!rq8Var.J || b < (i = rq8Var.o0) || b >= rq8Var.E + i) {
            if (b != rq8Var.p0 && b != rq8Var.s0 && b != rq8Var.t0 && (rq8Var.O != 0 || b != rq8Var.u0)) {
                return false;
            }
        } else if (b - i < rq8Var.y) {
            return false;
        }
        return true;
    }

    @Override // jg9
    public final int b() {
        return this.d.y0;
    }

    @Override // jg9
    public final int d(int i) {
        rq8 rq8Var = this.d;
        if (i == rq8Var.i0 || i == rq8Var.n0 || i == rq8Var.r0) {
            return 0;
        }
        if (i == rq8Var.m0) {
            return 1;
        }
        if (i == rq8Var.q0 || i == rq8Var.x0 || i == rq8Var.l0) {
            return 2;
        }
        if (i == rq8Var.p0) {
            return 3;
        }
        if (i == rq8Var.j0) {
            return 4;
        }
        if (i == rq8Var.k0) {
            return 7;
        }
        return (i == rq8Var.s0 || i == rq8Var.t0 || i == rq8Var.u0 || i == rq8Var.v0 || i == rq8Var.w0) ? 6 : 5;
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        rq8 rq8Var = this.d;
        byte b = rq8Var.O;
        boolean z = rq8Var.e0;
        int i2 = fh9Var.f;
        View view = fh9Var.a;
        if (i2 == 0) {
            wl5 wl5Var = (wl5) view;
            if (i == rq8Var.i0) {
                wl5Var.setText(ii6.M0(z ? rq8Var.A0 != null ? 2131743630 : 2131743610 : 2131746807, null));
                return;
            }
            if (i != rq8Var.n0) {
                if (i == rq8Var.r0) {
                    wl5Var.setText(ii6.M0(2131745129, null));
                    return;
                }
                return;
            } else if (b == 1) {
                wl5Var.setText(ii6.M0(2131746089, null));
                return;
            } else {
                wl5Var.setText(ii6.M0(z ? 2131743628 : 2131754231, null));
                return;
            }
        }
        if (i2 == 6) {
            cvb cvbVar = (cvb) view;
            cvbVar.setEnabled(!rq8Var.J);
            cvbVar.getCheckBox().setAlpha(!rq8Var.J ? 1.0f : 0.6f);
            if (i == rq8Var.v0) {
                cvbVar.f(ii6.M0(2131743649, null), rq8Var.I, true);
                cvbVar.e(null, true);
                return;
            }
            if (i == rq8Var.w0) {
                cvbVar.f(ii6.M0(2131743648, null), rq8Var.K, false);
                cvbVar.e(null, true);
                return;
            }
            if (i == rq8Var.s0) {
                cvbVar.f(ii6.M0(2131746820, null), rq8Var.H, (rq8Var.t0 == -1 && rq8Var.u0 == -1) ? false : true);
                cvbVar.e(null, true);
                return;
            } else if (i == rq8Var.t0) {
                cvbVar.f(ii6.M0(2131746808, null), rq8Var.L, rq8Var.u0 != -1);
                cvbVar.e(null, true);
                return;
            } else {
                if (i == rq8Var.u0) {
                    cvbVar.f(ii6.M0(2131746806, null), rq8Var.M, false);
                    cvbVar.e(null, b == 0);
                    return;
                }
                return;
            }
        }
        Context context = this.c;
        if (i2 != 2) {
            if (i2 == 3) {
                yub yubVar = (yub) view;
                yubVar.g(-1, eyb.k6);
                Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                int i3 = eyb.H6;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                gzb.x(yubVar, drawable, i3, null, mode);
                gzb.x(yubVar, drawable2, eyb.e7, null, mode);
                yubVar.p(ii6.M0(z ? 2131743624 : 2131754464, null), new lp2(drawable, drawable2), false);
                return;
            }
            return;
        }
        ovb ovbVar = (ovb) view;
        ovbVar.setFixedSize(0);
        gzb.Z(ovbVar, context, R.drawable.greydivider_bottom, eyb.V6);
        if (i == rq8Var.l0) {
            ovbVar.setText(ii6.M0(2131754465, null));
            return;
        }
        if (i == rq8Var.x0) {
            ovbVar.setFixedSize(12);
            ovbVar.setText(null);
            return;
        }
        int i4 = rq8Var.n - rq8Var.E;
        if (i4 <= 0) {
            ovbVar.setText(ii6.M0(z ? 2131743664 : 2131754462, null));
        } else if (z) {
            ovbVar.setText(ii6.H(',', "TodoNewTaskInfo", i4));
        } else {
            ovbVar.setText(ii6.a0("AddAnOptionInfo", null, 2131754463, ii6.G(i4, "Option", new Object[0])));
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        View view;
        rq8 rq8Var = this.d;
        boolean z = rq8Var.d0;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                view = new ama(context, (qs9) null);
            } else if (i != 2) {
                byte b = 3;
                if (i != 3) {
                    byte b2 = 7;
                    if (i == 4) {
                        mq8 mq8Var = new mq8(this, context, z ? 1 : 0);
                        mq8Var.e();
                        gzb.h(eyb.X5, null, mq8Var);
                        mq8Var.c(new b00(this, mq8Var, b2));
                        view = mq8Var;
                    } else if (i == 6) {
                        View cvbVar = new cvb(context);
                        gzb.h(eyb.X5, null, cvbVar);
                        view = cvbVar;
                    } else if (i != 7) {
                        oq8 oq8Var = new oq8(this, context, z ? 1 : 0, new ec7(rq8Var, (byte) 24));
                        gzb.h(eyb.X5, null, oq8Var);
                        oq8Var.c(new b00(this, oq8Var, (byte) 9));
                        oq8Var.setShowNextButton(true);
                        EditTextBoldCursor textView = oq8Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new cg(this, oq8Var, b));
                        textView.setOnKeyListener(new y6(oq8Var, (byte) 5));
                        view = oq8Var;
                    } else {
                        nq8 nq8Var = new nq8(this, context, z ? 1 : 0);
                        nq8Var.e();
                        gzb.h(eyb.X5, null, nq8Var);
                        nq8Var.c(new b00(this, nq8Var, (byte) 8));
                        view = nq8Var;
                    }
                } else {
                    View yubVar = new yub(context);
                    gzb.h(eyb.X5, null, yubVar);
                    view = yubVar;
                }
            } else {
                view = new ovb(context);
            }
        } else {
            View wl5Var = new wl5(this.c, eyb.F6, 21, 15, false, null);
            gzb.h(eyb.X5, null, wl5Var);
            view = wl5Var;
        }
        return e37.h(view, view, -1, -2);
    }

    @Override // jg9
    public final void y(fh9 fh9Var) {
        rq8 rq8Var = this.d;
        boolean z = rq8Var.e0;
        int i = fh9Var.f;
        View view = fh9Var.a;
        if (i == 4) {
            uq8 uq8Var = (uq8) view;
            uq8Var.setTag(1);
            a00 a00Var = uq8Var.d;
            CharSequence charSequence = rq8Var.F;
            uq8Var.o(charSequence != null ? charSequence : "", ii6.M0(z ? 2131743609 : 2131746090, null), false);
            uq8Var.setTag(null);
            uq8Var.setEnabled(!rq8Var.J);
            a00Var.setEnabled(!rq8Var.J);
            gzb.Y(a00Var, gzb.K(rq8Var.J ? 0.6f : 1.0f, eyb.A6), rq8Var.getResourceProvider());
            rq8Var.u0(fh9Var.b(), view);
            return;
        }
        if (i != 5) {
            if (i == 7) {
                uq8 uq8Var2 = (uq8) view;
                uq8Var2.setTag(1);
                CharSequence charSequence2 = rq8Var.G;
                uq8Var2.o(charSequence2 != null ? charSequence2 : "", ii6.M0(2131754467, null), false);
                uq8Var2.setTag(null);
                rq8Var.u0(fh9Var.b(), view);
                return;
            }
            return;
        }
        int b = fh9Var.b();
        uq8 uq8Var3 = (uq8) view;
        uq8Var3.setTag(1);
        a00 a00Var2 = uq8Var3.d;
        int i2 = b - rq8Var.o0;
        boolean z2 = !rq8Var.J || i2 >= rq8Var.y;
        a00Var2.setEnabled(z2);
        gzb.Y(a00Var2, gzb.K(z2 ? 1.0f : 0.6f, eyb.A6), rq8Var.getResourceProvider());
        uq8Var3.o(rq8Var.w[i2], ii6.M0(z ? 2131743611 : 2131747416, null), true);
        uq8Var3.setTag(null);
        ImageView imageView = uq8Var3.f;
        if (imageView != null) {
            imageView.setVisibility(z2 ? 0 : 8);
        }
        ImageView imageView2 = uq8Var3.h;
        if (imageView2 != null) {
            imageView2.setAlpha(z2 ? 1.0f : 0.45f);
        }
        if (!rq8Var.g0 && rq8Var.h0 == b) {
            EditTextBoldCursor textView = uq8Var3.getTextView();
            textView.requestFocus();
            bm.H3(textView);
            rq8Var.g0 = false;
            rq8Var.h0 = -1;
        }
        rq8Var.u0(b, view);
    }

    @Override // jg9
    public final void z(fh9 fh9Var) {
        int i = fh9Var.f;
        if (i == 4 || i == 5) {
            EditTextBoldCursor textView = ((uq8) fh9Var.a).getTextView();
            if (textView.isFocused()) {
                rq8 rq8Var = this.d;
                if (rq8Var.d0) {
                    fpb fpbVar = rq8Var.R;
                    if (fpbVar != null) {
                        fpbVar.f();
                    }
                    rq8Var.n0(true);
                }
                rq8Var.c0 = null;
                textView.clearFocus();
                bm.w1(textView);
            }
        }
    }
}
