// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class hs8 extends ai9 {
    public final Context c;
    public final /* synthetic */ js8 d;

    public hs8(js8 js8Var, Context context) {
        this.d = js8Var;
        this.c = context;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        int i;
        int b = cj9Var.b();
        js8 js8Var = this.d;
        if (b == js8Var.j0 || b == js8Var.v0 || b == js8Var.w0) {
            return !js8Var.J;
        }
        if (!js8Var.J || b < (i = js8Var.o0) || b >= js8Var.E + i) {
            if (b != js8Var.p0 && b != js8Var.s0 && b != js8Var.t0 && (js8Var.O != 0 || b != js8Var.u0)) {
                return false;
            }
        } else if (b - i < js8Var.y) {
            return false;
        }
        return true;
    }

    @Override // gi9
    public final int b() {
        return this.d.y0;
    }

    @Override // gi9
    public final int d(int i) {
        js8 js8Var = this.d;
        if (i == js8Var.i0 || i == js8Var.n0 || i == js8Var.r0) {
            return 0;
        }
        if (i == js8Var.m0) {
            return 1;
        }
        if (i == js8Var.q0 || i == js8Var.x0 || i == js8Var.l0) {
            return 2;
        }
        if (i == js8Var.p0) {
            return 3;
        }
        if (i == js8Var.j0) {
            return 4;
        }
        if (i == js8Var.k0) {
            return 7;
        }
        return (i == js8Var.s0 || i == js8Var.t0 || i == js8Var.u0 || i == js8Var.v0 || i == js8Var.w0) ? 6 : 5;
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        js8 js8Var = this.d;
        byte b = js8Var.O;
        boolean z = js8Var.e0;
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        if (i2 == 0) {
            jm5 jm5Var = (jm5) view;
            if (i == js8Var.i0) {
                jm5Var.setText(wi6.M0(z ? js8Var.A0 != null ? 2131743549 : 2131743529 : 2131746757, null));
                return;
            }
            if (i != js8Var.n0) {
                if (i == js8Var.r0) {
                    jm5Var.setText(wi6.M0(2131745079, null));
                    return;
                }
                return;
            } else if (b == 1) {
                jm5Var.setText(wi6.M0(2131746039, null));
                return;
            } else {
                jm5Var.setText(wi6.M0(z ? 2131743547 : 2131754231, null));
                return;
            }
        }
        if (i2 == 6) {
            kxb kxbVar = (kxb) view;
            kxbVar.setEnabled(!js8Var.J);
            kxbVar.getCheckBox().setAlpha(!js8Var.J ? 1.0f : 0.6f);
            if (i == js8Var.v0) {
                kxbVar.f(wi6.M0(2131743568, null), js8Var.I, true);
                kxbVar.e(null, true);
                return;
            }
            if (i == js8Var.w0) {
                kxbVar.f(wi6.M0(2131743567, null), js8Var.K, false);
                kxbVar.e(null, true);
                return;
            }
            if (i == js8Var.s0) {
                kxbVar.f(wi6.M0(2131746770, null), js8Var.H, (js8Var.t0 == -1 && js8Var.u0 == -1) ? false : true);
                kxbVar.e(null, true);
                return;
            } else if (i == js8Var.t0) {
                kxbVar.f(wi6.M0(2131746758, null), js8Var.L, js8Var.u0 != -1);
                kxbVar.e(null, true);
                return;
            } else {
                if (i == js8Var.u0) {
                    kxbVar.f(wi6.M0(2131746756, null), js8Var.M, false);
                    kxbVar.e(null, b == 0);
                    return;
                }
                return;
            }
        }
        Context context = this.c;
        if (i2 != 2) {
            if (i2 == 3) {
                gxb gxbVar = (gxb) view;
                gxbVar.g(-1, p0c.k6);
                Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                int i3 = p0c.H6;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                r1c.x(gxbVar, drawable, i3, null, mode);
                r1c.x(gxbVar, drawable2, p0c.e7, null, mode);
                gxbVar.p(wi6.M0(z ? 2131743543 : 2131754464, null), new jp2(drawable, drawable2), false);
                return;
            }
            return;
        }
        wxb wxbVar = (wxb) view;
        wxbVar.setFixedSize(0);
        r1c.Z(wxbVar, context, R.drawable.greydivider_bottom, p0c.V6);
        if (i == js8Var.l0) {
            wxbVar.setText(wi6.M0(2131754465, null));
            return;
        }
        if (i == js8Var.x0) {
            wxbVar.setFixedSize(12);
            wxbVar.setText(null);
            return;
        }
        int i4 = js8Var.n - js8Var.E;
        if (i4 <= 0) {
            wxbVar.setText(wi6.M0(z ? 2131743583 : 2131754462, null));
        } else if (z) {
            wxbVar.setText(wi6.H(',', "TodoNewTaskInfo", i4));
        } else {
            wxbVar.setText(wi6.a0("AddAnOptionInfo", null, 2131754463, wi6.G(i4, "Option", new Object[0])));
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View view;
        js8 js8Var = this.d;
        boolean z = js8Var.d0;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                view = new aoa(context, (nu9) null);
            } else if (i != 2) {
                byte b = 3;
                if (i != 3) {
                    byte b2 = 7;
                    if (i == 4) {
                        es8 es8Var = new es8(this, context, z ? 1 : 0);
                        es8Var.e();
                        r1c.h(p0c.X5, null, es8Var);
                        es8Var.c(new c00(this, es8Var, b2));
                        view = es8Var;
                    } else if (i == 6) {
                        View kxbVar = new kxb(context);
                        r1c.h(p0c.X5, null, kxbVar);
                        view = kxbVar;
                    } else if (i != 7) {
                        gs8 gs8Var = new gs8(this, context, z ? 1 : 0, new v17(js8Var, (byte) 25));
                        r1c.h(p0c.X5, null, gs8Var);
                        gs8Var.c(new c00(this, gs8Var, (byte) 9));
                        gs8Var.setShowNextButton(true);
                        EditTextBoldCursor textView = gs8Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new cg(this, gs8Var, b));
                        textView.setOnKeyListener(new y6(gs8Var, (byte) 5));
                        view = gs8Var;
                    } else {
                        fs8 fs8Var = new fs8(this, context, z ? 1 : 0);
                        fs8Var.e();
                        r1c.h(p0c.X5, null, fs8Var);
                        fs8Var.c(new c00(this, fs8Var, (byte) 8));
                        view = fs8Var;
                    }
                } else {
                    View gxbVar = new gxb(context);
                    r1c.h(p0c.X5, null, gxbVar);
                    view = gxbVar;
                }
            } else {
                view = new wxb(context);
            }
        } else {
            View jm5Var = new jm5(this.c, p0c.F6, 21, 15, false, null);
            r1c.h(p0c.X5, null, jm5Var);
            view = jm5Var;
        }
        return j47.h(view, view, -1, -2);
    }

    @Override // gi9
    public final void y(cj9 cj9Var) {
        js8 js8Var = this.d;
        boolean z = js8Var.e0;
        int i = cj9Var.f;
        View view = cj9Var.a;
        if (i == 4) {
            ms8 ms8Var = (ms8) view;
            ms8Var.setTag(1);
            b00 b00Var = ms8Var.d;
            CharSequence charSequence = js8Var.F;
            ms8Var.o(charSequence != null ? charSequence : "", wi6.M0(z ? 2131743528 : 2131746040, null), false);
            ms8Var.setTag(null);
            ms8Var.setEnabled(!js8Var.J);
            b00Var.setEnabled(!js8Var.J);
            r1c.Y(b00Var, r1c.K(js8Var.J ? 0.6f : 1.0f, p0c.A6), js8Var.getResourceProvider());
            js8Var.u0(cj9Var.b(), view);
            return;
        }
        if (i != 5) {
            if (i == 7) {
                ms8 ms8Var2 = (ms8) view;
                ms8Var2.setTag(1);
                CharSequence charSequence2 = js8Var.G;
                ms8Var2.o(charSequence2 != null ? charSequence2 : "", wi6.M0(2131754467, null), false);
                ms8Var2.setTag(null);
                js8Var.u0(cj9Var.b(), view);
                return;
            }
            return;
        }
        int b = cj9Var.b();
        ms8 ms8Var3 = (ms8) view;
        ms8Var3.setTag(1);
        b00 b00Var2 = ms8Var3.d;
        int i2 = b - js8Var.o0;
        boolean z2 = !js8Var.J || i2 >= js8Var.y;
        b00Var2.setEnabled(z2);
        r1c.Y(b00Var2, r1c.K(z2 ? 1.0f : 0.6f, p0c.A6), js8Var.getResourceProvider());
        ms8Var3.o(js8Var.w[i2], wi6.M0(z ? 2131743530 : 2131747367, null), true);
        ms8Var3.setTag(null);
        ImageView imageView = ms8Var3.f;
        if (imageView != null) {
            imageView.setVisibility(z2 ? 0 : 8);
        }
        ImageView imageView2 = ms8Var3.h;
        if (imageView2 != null) {
            imageView2.setAlpha(z2 ? 1.0f : 0.45f);
        }
        if (!js8Var.g0 && js8Var.h0 == b) {
            EditTextBoldCursor textView = ms8Var3.getTextView();
            textView.requestFocus();
            bm.I3(textView);
            js8Var.g0 = false;
            js8Var.h0 = -1;
        }
        js8Var.u0(b, view);
    }

    @Override // gi9
    public final void z(cj9 cj9Var) {
        int i = cj9Var.f;
        if (i == 4 || i == 5) {
            EditTextBoldCursor textView = ((ms8) cj9Var.a).getTextView();
            if (textView.isFocused()) {
                js8 js8Var = this.d;
                if (js8Var.d0) {
                    nrb nrbVar = js8Var.R;
                    if (nrbVar != null) {
                        nrbVar.f();
                    }
                    js8Var.m0(true);
                }
                js8Var.c0 = null;
                textView.clearFocus();
                bm.x1(textView);
            }
        }
    }
}
