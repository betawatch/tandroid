// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class lq8 extends zf9 {
    public final Context c;
    public final /* synthetic */ nq8 d;

    public lq8(nq8 nq8Var, Context context) {
        this.d = nq8Var;
        this.c = context;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        int i;
        int b = bh9Var.b();
        nq8 nq8Var = this.d;
        if (b == nq8Var.j0 || b == nq8Var.v0 || b == nq8Var.w0) {
            return !nq8Var.J;
        }
        if (!nq8Var.J || b < (i = nq8Var.o0) || b >= nq8Var.E + i) {
            if (b != nq8Var.p0 && b != nq8Var.s0 && b != nq8Var.t0 && (nq8Var.O != 0 || b != nq8Var.u0)) {
                return false;
            }
        } else if (b - i < nq8Var.y) {
            return false;
        }
        return true;
    }

    @Override // fg9
    public final int b() {
        return this.d.y0;
    }

    @Override // fg9
    public final int d(int i) {
        nq8 nq8Var = this.d;
        if (i == nq8Var.i0 || i == nq8Var.n0 || i == nq8Var.r0) {
            return 0;
        }
        if (i == nq8Var.m0) {
            return 1;
        }
        if (i == nq8Var.q0 || i == nq8Var.x0 || i == nq8Var.l0) {
            return 2;
        }
        if (i == nq8Var.p0) {
            return 3;
        }
        if (i == nq8Var.j0) {
            return 4;
        }
        if (i == nq8Var.k0) {
            return 7;
        }
        return (i == nq8Var.s0 || i == nq8Var.t0 || i == nq8Var.u0 || i == nq8Var.v0 || i == nq8Var.w0) ? 6 : 5;
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        nq8 nq8Var = this.d;
        byte b = nq8Var.O;
        boolean z = nq8Var.e0;
        int i2 = bh9Var.f;
        View view = bh9Var.a;
        if (i2 == 0) {
            tl5 tl5Var = (tl5) view;
            if (i == nq8Var.i0) {
                tl5Var.setText(fi6.M0(z ? nq8Var.A0 != null ? 2131743630 : 2131743610 : 2131746807, null));
                return;
            }
            if (i != nq8Var.n0) {
                if (i == nq8Var.r0) {
                    tl5Var.setText(fi6.M0(2131745129, null));
                    return;
                }
                return;
            } else if (b == 1) {
                tl5Var.setText(fi6.M0(2131746089, null));
                return;
            } else {
                tl5Var.setText(fi6.M0(z ? 2131743628 : 2131754231, null));
                return;
            }
        }
        if (i2 == 6) {
            tub tubVar = (tub) view;
            tubVar.setEnabled(!nq8Var.J);
            tubVar.getCheckBox().setAlpha(!nq8Var.J ? 1.0f : 0.6f);
            if (i == nq8Var.v0) {
                tubVar.f(fi6.M0(2131743649, null), nq8Var.I, true);
                tubVar.e(null, true);
                return;
            }
            if (i == nq8Var.w0) {
                tubVar.f(fi6.M0(2131743648, null), nq8Var.K, false);
                tubVar.e(null, true);
                return;
            }
            if (i == nq8Var.s0) {
                tubVar.f(fi6.M0(2131746820, null), nq8Var.H, (nq8Var.t0 == -1 && nq8Var.u0 == -1) ? false : true);
                tubVar.e(null, true);
                return;
            } else if (i == nq8Var.t0) {
                tubVar.f(fi6.M0(2131746808, null), nq8Var.L, nq8Var.u0 != -1);
                tubVar.e(null, true);
                return;
            } else {
                if (i == nq8Var.u0) {
                    tubVar.f(fi6.M0(2131746806, null), nq8Var.M, false);
                    tubVar.e(null, b == 0);
                    return;
                }
                return;
            }
        }
        Context context = this.c;
        if (i2 != 2) {
            if (i2 == 3) {
                pub pubVar = (pub) view;
                pubVar.g(-1, vxb.k6);
                Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                int i3 = vxb.H6;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                xyb.x(pubVar, drawable, i3, null, mode);
                xyb.x(pubVar, drawable2, vxb.e7, null, mode);
                pubVar.p(fi6.M0(z ? 2131743624 : 2131754464, null), new lp2(drawable, drawable2), false);
                return;
            }
            return;
        }
        fvb fvbVar = (fvb) view;
        fvbVar.setFixedSize(0);
        xyb.Z(fvbVar, context, R.drawable.greydivider_bottom, vxb.V6);
        if (i == nq8Var.l0) {
            fvbVar.setText(fi6.M0(2131754465, null));
            return;
        }
        if (i == nq8Var.x0) {
            fvbVar.setFixedSize(12);
            fvbVar.setText(null);
            return;
        }
        int i4 = nq8Var.n - nq8Var.E;
        if (i4 <= 0) {
            fvbVar.setText(fi6.M0(z ? 2131743664 : 2131754462, null));
        } else if (z) {
            fvbVar.setText(fi6.H(',', "TodoNewTaskInfo", i4));
        } else {
            fvbVar.setText(fi6.a0("AddAnOptionInfo", null, 2131754463, fi6.G(i4, "Option", new Object[0])));
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        View view;
        nq8 nq8Var = this.d;
        boolean z = nq8Var.d0;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                view = new wla(context, (ms9) null);
            } else if (i != 2) {
                byte b = 3;
                if (i != 3) {
                    byte b2 = 7;
                    if (i == 4) {
                        iq8 iq8Var = new iq8(this, context, z ? 1 : 0);
                        iq8Var.e();
                        xyb.h(vxb.X5, null, iq8Var);
                        iq8Var.c(new b00(this, iq8Var, b2));
                        view = iq8Var;
                    } else if (i == 6) {
                        View tubVar = new tub(context);
                        xyb.h(vxb.X5, null, tubVar);
                        view = tubVar;
                    } else if (i != 7) {
                        kq8 kq8Var = new kq8(this, context, z ? 1 : 0, new zb7(nq8Var, (byte) 24));
                        xyb.h(vxb.X5, null, kq8Var);
                        kq8Var.c(new b00(this, kq8Var, (byte) 9));
                        kq8Var.setShowNextButton(true);
                        EditTextBoldCursor textView = kq8Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new cg(this, kq8Var, b));
                        textView.setOnKeyListener(new y6(kq8Var, (byte) 5));
                        view = kq8Var;
                    } else {
                        jq8 jq8Var = new jq8(this, context, z ? 1 : 0);
                        jq8Var.e();
                        xyb.h(vxb.X5, null, jq8Var);
                        jq8Var.c(new b00(this, jq8Var, (byte) 8));
                        view = jq8Var;
                    }
                } else {
                    View pubVar = new pub(context);
                    xyb.h(vxb.X5, null, pubVar);
                    view = pubVar;
                }
            } else {
                view = new fvb(context);
            }
        } else {
            View tl5Var = new tl5(this.c, vxb.F6, 21, 15, false, null);
            xyb.h(vxb.X5, null, tl5Var);
            view = tl5Var;
        }
        return a37.h(view, view, -1, -2);
    }

    @Override // fg9
    public final void y(bh9 bh9Var) {
        nq8 nq8Var = this.d;
        boolean z = nq8Var.e0;
        int i = bh9Var.f;
        View view = bh9Var.a;
        if (i == 4) {
            qq8 qq8Var = (qq8) view;
            qq8Var.setTag(1);
            a00 a00Var = qq8Var.d;
            CharSequence charSequence = nq8Var.F;
            qq8Var.o(charSequence != null ? charSequence : "", fi6.M0(z ? 2131743609 : 2131746090, null), false);
            qq8Var.setTag(null);
            qq8Var.setEnabled(!nq8Var.J);
            a00Var.setEnabled(!nq8Var.J);
            xyb.Y(a00Var, xyb.K(nq8Var.J ? 0.6f : 1.0f, vxb.A6), nq8Var.getResourceProvider());
            nq8Var.u0(bh9Var.b(), view);
            return;
        }
        if (i != 5) {
            if (i == 7) {
                qq8 qq8Var2 = (qq8) view;
                qq8Var2.setTag(1);
                CharSequence charSequence2 = nq8Var.G;
                qq8Var2.o(charSequence2 != null ? charSequence2 : "", fi6.M0(2131754467, null), false);
                qq8Var2.setTag(null);
                nq8Var.u0(bh9Var.b(), view);
                return;
            }
            return;
        }
        int b = bh9Var.b();
        qq8 qq8Var3 = (qq8) view;
        qq8Var3.setTag(1);
        a00 a00Var2 = qq8Var3.d;
        int i2 = b - nq8Var.o0;
        boolean z2 = !nq8Var.J || i2 >= nq8Var.y;
        a00Var2.setEnabled(z2);
        xyb.Y(a00Var2, xyb.K(z2 ? 1.0f : 0.6f, vxb.A6), nq8Var.getResourceProvider());
        qq8Var3.o(nq8Var.w[i2], fi6.M0(z ? 2131743611 : 2131747416, null), true);
        qq8Var3.setTag(null);
        ImageView imageView = qq8Var3.f;
        if (imageView != null) {
            imageView.setVisibility(z2 ? 0 : 8);
        }
        ImageView imageView2 = qq8Var3.h;
        if (imageView2 != null) {
            imageView2.setAlpha(z2 ? 1.0f : 0.45f);
        }
        if (!nq8Var.g0 && nq8Var.h0 == b) {
            EditTextBoldCursor textView = qq8Var3.getTextView();
            textView.requestFocus();
            bm.H3(textView);
            nq8Var.g0 = false;
            nq8Var.h0 = -1;
        }
        nq8Var.u0(b, view);
    }

    @Override // fg9
    public final void z(bh9 bh9Var) {
        int i = bh9Var.f;
        if (i == 4 || i == 5) {
            EditTextBoldCursor textView = ((qq8) bh9Var.a).getTextView();
            if (textView.isFocused()) {
                nq8 nq8Var = this.d;
                if (nq8Var.d0) {
                    uob uobVar = nq8Var.R;
                    if (uobVar != null) {
                        uobVar.f();
                    }
                    nq8Var.n0(true);
                }
                nq8Var.c0 = null;
                textView.clearFocus();
                bm.w1(textView);
            }
        }
    }
}
