// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class rq8 extends fg9 {
    public final Context c;
    public final /* synthetic */ tq8 d;

    public rq8(tq8 tq8Var, Context context) {
        this.d = tq8Var;
        this.c = context;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        int i;
        int b = hh9Var.b();
        tq8 tq8Var = this.d;
        if (b == tq8Var.j0 || b == tq8Var.v0 || b == tq8Var.w0) {
            return !tq8Var.J;
        }
        if (!tq8Var.J || b < (i = tq8Var.o0) || b >= tq8Var.E + i) {
            if (b != tq8Var.p0 && b != tq8Var.s0 && b != tq8Var.t0 && (tq8Var.O != 0 || b != tq8Var.u0)) {
                return false;
            }
        } else if (b - i < tq8Var.y) {
            return false;
        }
        return true;
    }

    @Override // lg9
    public final int b() {
        return this.d.y0;
    }

    @Override // lg9
    public final int d(int i) {
        tq8 tq8Var = this.d;
        if (i == tq8Var.i0 || i == tq8Var.n0 || i == tq8Var.r0) {
            return 0;
        }
        if (i == tq8Var.m0) {
            return 1;
        }
        if (i == tq8Var.q0 || i == tq8Var.x0 || i == tq8Var.l0) {
            return 2;
        }
        if (i == tq8Var.p0) {
            return 3;
        }
        if (i == tq8Var.j0) {
            return 4;
        }
        if (i == tq8Var.k0) {
            return 7;
        }
        return (i == tq8Var.s0 || i == tq8Var.t0 || i == tq8Var.u0 || i == tq8Var.v0 || i == tq8Var.w0) ? 6 : 5;
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        tq8 tq8Var = this.d;
        byte b = tq8Var.O;
        boolean z = tq8Var.e0;
        int i2 = hh9Var.f;
        View view = hh9Var.a;
        if (i2 == 0) {
            yl5 yl5Var = (yl5) view;
            if (i == tq8Var.i0) {
                yl5Var.setText(ki6.M0(z ? tq8Var.A0 != null ? 2131743630 : 2131743610 : 2131746807, null));
                return;
            }
            if (i != tq8Var.n0) {
                if (i == tq8Var.r0) {
                    yl5Var.setText(ki6.M0(2131745129, null));
                    return;
                }
                return;
            } else if (b == 1) {
                yl5Var.setText(ki6.M0(2131746089, null));
                return;
            } else {
                yl5Var.setText(ki6.M0(z ? 2131743628 : 2131754231, null));
                return;
            }
        }
        if (i2 == 6) {
            evb evbVar = (evb) view;
            evbVar.setEnabled(!tq8Var.J);
            evbVar.getCheckBox().setAlpha(!tq8Var.J ? 1.0f : 0.6f);
            if (i == tq8Var.v0) {
                evbVar.f(ki6.M0(2131743649, null), tq8Var.I, true);
                evbVar.e(null, true);
                return;
            }
            if (i == tq8Var.w0) {
                evbVar.f(ki6.M0(2131743648, null), tq8Var.K, false);
                evbVar.e(null, true);
                return;
            }
            if (i == tq8Var.s0) {
                evbVar.f(ki6.M0(2131746820, null), tq8Var.H, (tq8Var.t0 == -1 && tq8Var.u0 == -1) ? false : true);
                evbVar.e(null, true);
                return;
            } else if (i == tq8Var.t0) {
                evbVar.f(ki6.M0(2131746808, null), tq8Var.L, tq8Var.u0 != -1);
                evbVar.e(null, true);
                return;
            } else {
                if (i == tq8Var.u0) {
                    evbVar.f(ki6.M0(2131746806, null), tq8Var.M, false);
                    evbVar.e(null, b == 0);
                    return;
                }
                return;
            }
        }
        Context context = this.c;
        if (i2 != 2) {
            if (i2 == 3) {
                avb avbVar = (avb) view;
                avbVar.g(-1, gyb.k6);
                Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                int i3 = gyb.H6;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                izb.x(avbVar, drawable, i3, null, mode);
                izb.x(avbVar, drawable2, gyb.e7, null, mode);
                avbVar.p(ki6.M0(z ? 2131743624 : 2131754464, null), new lp2(drawable, drawable2), false);
                return;
            }
            return;
        }
        qvb qvbVar = (qvb) view;
        qvbVar.setFixedSize(0);
        izb.Z(qvbVar, context, R.drawable.greydivider_bottom, gyb.V6);
        if (i == tq8Var.l0) {
            qvbVar.setText(ki6.M0(2131754465, null));
            return;
        }
        if (i == tq8Var.x0) {
            qvbVar.setFixedSize(12);
            qvbVar.setText(null);
            return;
        }
        int i4 = tq8Var.n - tq8Var.E;
        if (i4 <= 0) {
            qvbVar.setText(ki6.M0(z ? 2131743664 : 2131754462, null));
        } else if (z) {
            qvbVar.setText(ki6.H(',', "TodoNewTaskInfo", i4));
        } else {
            qvbVar.setText(ki6.a0("AddAnOptionInfo", null, 2131754463, ki6.G(i4, "Option", new Object[0])));
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        View view;
        tq8 tq8Var = this.d;
        boolean z = tq8Var.d0;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                view = new cma(context, (ss9) null);
            } else if (i != 2) {
                byte b = 3;
                if (i != 3) {
                    byte b2 = 7;
                    if (i == 4) {
                        oq8 oq8Var = new oq8(this, context, z ? 1 : 0);
                        oq8Var.e();
                        izb.h(gyb.X5, null, oq8Var);
                        oq8Var.c(new b00(this, oq8Var, b2));
                        view = oq8Var;
                    } else if (i == 6) {
                        View evbVar = new evb(context);
                        izb.h(gyb.X5, null, evbVar);
                        view = evbVar;
                    } else if (i != 7) {
                        qq8 qq8Var = new qq8(this, context, z ? 1 : 0, new gc7(tq8Var, (byte) 24));
                        izb.h(gyb.X5, null, qq8Var);
                        qq8Var.c(new b00(this, qq8Var, (byte) 9));
                        qq8Var.setShowNextButton(true);
                        EditTextBoldCursor textView = qq8Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new cg(this, qq8Var, b));
                        textView.setOnKeyListener(new y6(qq8Var, (byte) 5));
                        view = qq8Var;
                    } else {
                        pq8 pq8Var = new pq8(this, context, z ? 1 : 0);
                        pq8Var.e();
                        izb.h(gyb.X5, null, pq8Var);
                        pq8Var.c(new b00(this, pq8Var, (byte) 8));
                        view = pq8Var;
                    }
                } else {
                    View avbVar = new avb(context);
                    izb.h(gyb.X5, null, avbVar);
                    view = avbVar;
                }
            } else {
                view = new qvb(context);
            }
        } else {
            View yl5Var = new yl5(this.c, gyb.F6, 21, 15, false, null);
            izb.h(gyb.X5, null, yl5Var);
            view = yl5Var;
        }
        return g37.h(view, view, -1, -2);
    }

    @Override // lg9
    public final void y(hh9 hh9Var) {
        tq8 tq8Var = this.d;
        boolean z = tq8Var.e0;
        int i = hh9Var.f;
        View view = hh9Var.a;
        if (i == 4) {
            wq8 wq8Var = (wq8) view;
            wq8Var.setTag(1);
            a00 a00Var = wq8Var.d;
            CharSequence charSequence = tq8Var.F;
            wq8Var.o(charSequence != null ? charSequence : "", ki6.M0(z ? 2131743609 : 2131746090, null), false);
            wq8Var.setTag(null);
            wq8Var.setEnabled(!tq8Var.J);
            a00Var.setEnabled(!tq8Var.J);
            izb.Y(a00Var, izb.K(tq8Var.J ? 0.6f : 1.0f, gyb.A6), tq8Var.getResourceProvider());
            tq8Var.u0(hh9Var.b(), view);
            return;
        }
        if (i != 5) {
            if (i == 7) {
                wq8 wq8Var2 = (wq8) view;
                wq8Var2.setTag(1);
                CharSequence charSequence2 = tq8Var.G;
                wq8Var2.o(charSequence2 != null ? charSequence2 : "", ki6.M0(2131754467, null), false);
                wq8Var2.setTag(null);
                tq8Var.u0(hh9Var.b(), view);
                return;
            }
            return;
        }
        int b = hh9Var.b();
        wq8 wq8Var3 = (wq8) view;
        wq8Var3.setTag(1);
        a00 a00Var2 = wq8Var3.d;
        int i2 = b - tq8Var.o0;
        boolean z2 = !tq8Var.J || i2 >= tq8Var.y;
        a00Var2.setEnabled(z2);
        izb.Y(a00Var2, izb.K(z2 ? 1.0f : 0.6f, gyb.A6), tq8Var.getResourceProvider());
        wq8Var3.o(tq8Var.w[i2], ki6.M0(z ? 2131743611 : 2131747416, null), true);
        wq8Var3.setTag(null);
        ImageView imageView = wq8Var3.f;
        if (imageView != null) {
            imageView.setVisibility(z2 ? 0 : 8);
        }
        ImageView imageView2 = wq8Var3.h;
        if (imageView2 != null) {
            imageView2.setAlpha(z2 ? 1.0f : 0.45f);
        }
        if (!tq8Var.g0 && tq8Var.h0 == b) {
            EditTextBoldCursor textView = wq8Var3.getTextView();
            textView.requestFocus();
            bm.H3(textView);
            tq8Var.g0 = false;
            tq8Var.h0 = -1;
        }
        tq8Var.u0(b, view);
    }

    @Override // lg9
    public final void z(hh9 hh9Var) {
        int i = hh9Var.f;
        if (i == 4 || i == 5) {
            EditTextBoldCursor textView = ((wq8) hh9Var.a).getTextView();
            if (textView.isFocused()) {
                tq8 tq8Var = this.d;
                if (tq8Var.d0) {
                    hpb hpbVar = tq8Var.R;
                    if (hpbVar != null) {
                        hpbVar.f();
                    }
                    tq8Var.n0(true);
                }
                tq8Var.c0 = null;
                textView.clearFocus();
                bm.w1(textView);
            }
        }
    }
}
