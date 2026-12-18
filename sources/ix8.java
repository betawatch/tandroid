// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ix8 extends an9 {
    public final Context c;
    public final /* synthetic */ kx8 d;

    public ix8(kx8 kx8Var, Context context) {
        this.d = kx8Var;
        this.c = context;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        int i;
        int b = co9Var.b();
        kx8 kx8Var = this.d;
        if (b == kx8Var.m0 || b == kx8Var.y0 || b == kx8Var.z0) {
            return !kx8Var.M;
        }
        if (!kx8Var.M || b < (i = kx8Var.r0) || b >= kx8Var.H + i) {
            if (b != kx8Var.s0 && b != kx8Var.v0 && b != kx8Var.w0 && (kx8Var.R != 0 || b != kx8Var.x0)) {
                return false;
            }
        } else if (b - i < kx8Var.y) {
            return false;
        }
        return true;
    }

    @Override // gn9
    public final int b() {
        return this.d.B0;
    }

    @Override // gn9
    public final int d(int i) {
        kx8 kx8Var = this.d;
        if (i == kx8Var.l0 || i == kx8Var.q0 || i == kx8Var.u0) {
            return 0;
        }
        if (i == kx8Var.p0) {
            return 1;
        }
        if (i == kx8Var.t0 || i == kx8Var.A0 || i == kx8Var.o0) {
            return 2;
        }
        if (i == kx8Var.s0) {
            return 3;
        }
        if (i == kx8Var.m0) {
            return 4;
        }
        if (i == kx8Var.n0) {
            return 7;
        }
        return (i == kx8Var.v0 || i == kx8Var.w0 || i == kx8Var.x0 || i == kx8Var.y0 || i == kx8Var.z0) ? 6 : 5;
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        kx8 kx8Var = this.d;
        byte b = kx8Var.R;
        boolean z = kx8Var.h0;
        int i2 = co9Var.f;
        View view = co9Var.a;
        if (i2 == 0) {
            qq5 qq5Var = (qq5) view;
            if (i == kx8Var.l0) {
                qq5Var.setText(on6.M0(z ? kx8Var.D0 != null ? 2131743594 : 2131743574 : 2131746771, null));
                return;
            }
            if (i != kx8Var.q0) {
                if (i == kx8Var.u0) {
                    qq5Var.setText(on6.M0(2131745093, null));
                    return;
                }
                return;
            } else if (b == 1) {
                qq5Var.setText(on6.M0(2131746053, null));
                return;
            } else {
                qq5Var.setText(on6.M0(z ? 2131743592 : 2131754231, null));
                return;
            }
        }
        if (i2 == 6) {
            f3c f3cVar = (f3c) view;
            f3cVar.setEnabled(!kx8Var.M);
            f3cVar.getCheckBox().setAlpha(!kx8Var.M ? 1.0f : 0.6f);
            if (i == kx8Var.y0) {
                f3cVar.f(on6.M0(2131743613, null), kx8Var.L, true);
                f3cVar.e(null, true);
                return;
            }
            if (i == kx8Var.z0) {
                f3cVar.f(on6.M0(2131743612, null), kx8Var.N, false);
                f3cVar.e(null, true);
                return;
            }
            if (i == kx8Var.v0) {
                f3cVar.f(on6.M0(2131746784, null), kx8Var.K, (kx8Var.w0 == -1 && kx8Var.x0 == -1) ? false : true);
                f3cVar.e(null, true);
                return;
            } else if (i == kx8Var.w0) {
                f3cVar.f(on6.M0(2131746772, null), kx8Var.O, kx8Var.x0 != -1);
                f3cVar.e(null, true);
                return;
            } else {
                if (i == kx8Var.x0) {
                    f3cVar.f(on6.M0(2131746770, null), kx8Var.P, false);
                    f3cVar.e(null, b == 0);
                    return;
                }
                return;
            }
        }
        Context context = this.c;
        if (i2 != 2) {
            if (i2 == 3) {
                b3c b3cVar = (b3c) view;
                b3cVar.g(-1, j6c.k6);
                Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                int i3 = j6c.H6;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                m7c.x(b3cVar, drawable, i3, null, mode);
                m7c.x(b3cVar, drawable2, j6c.e7, null, mode);
                b3cVar.p(on6.M0(z ? 2131743588 : 2131754464, null), new pq2(drawable, drawable2), false);
                return;
            }
            return;
        }
        r3c r3cVar = (r3c) view;
        r3cVar.setFixedSize(0);
        m7c.Z(r3cVar, context, R.drawable.greydivider_bottom, j6c.V6);
        if (i == kx8Var.o0) {
            r3cVar.setText(on6.M0(2131754465, null));
            return;
        }
        if (i == kx8Var.A0) {
            r3cVar.setFixedSize(12);
            r3cVar.setText(null);
            return;
        }
        int i4 = kx8Var.n - kx8Var.H;
        if (i4 <= 0) {
            r3cVar.setText(on6.M0(z ? 2131743628 : 2131754462, null));
        } else if (z) {
            r3cVar.setText(on6.H(',', "TodoNewTaskInfo", i4));
        } else {
            r3cVar.setText(on6.a0("AddAnOptionInfo", null, 2131754463, on6.G(i4, "Option", new Object[0])));
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        View view;
        kx8 kx8Var = this.d;
        boolean z = kx8Var.g0;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                view = new aua(context, (le9) null);
            } else if (i != 2) {
                byte b = 3;
                if (i != 3) {
                    byte b2 = 7;
                    if (i == 4) {
                        fx8 fx8Var = new fx8(this, context, z ? 1 : 0);
                        fx8Var.e();
                        m7c.h(j6c.X5, null, fx8Var);
                        fx8Var.d(new h00(this, fx8Var, b2));
                        view = fx8Var;
                    } else if (i == 6) {
                        View f3cVar = new f3c(context);
                        m7c.h(j6c.X5, null, f3cVar);
                        view = f3cVar;
                    } else if (i != 7) {
                        hx8 hx8Var = new hx8(this, context, z ? 1 : 0, new k67(kx8Var, (byte) 25));
                        m7c.h(j6c.X5, null, hx8Var);
                        hx8Var.d(new h00(this, hx8Var, (byte) 9));
                        hx8Var.setShowNextButton(true);
                        EditTextBoldCursor textView = hx8Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new dg(this, hx8Var, b));
                        textView.setOnKeyListener(new y6(hx8Var, (byte) 5));
                        view = hx8Var;
                    } else {
                        gx8 gx8Var = new gx8(this, context, z ? 1 : 0);
                        gx8Var.e();
                        m7c.h(j6c.X5, null, gx8Var);
                        gx8Var.d(new h00(this, gx8Var, (byte) 8));
                        view = gx8Var;
                    }
                } else {
                    View b3cVar = new b3c(context);
                    m7c.h(j6c.X5, null, b3cVar);
                    view = b3cVar;
                }
            } else {
                view = new r3c(context);
            }
        } else {
            View qq5Var = new qq5(this.c, j6c.F6, 21, 15, false, null);
            m7c.h(j6c.X5, null, qq5Var);
            view = qq5Var;
        }
        return ny6.g(view, view, -1, -2);
    }

    @Override // gn9
    public final void y(co9 co9Var) {
        kx8 kx8Var = this.d;
        boolean z = kx8Var.h0;
        int i = co9Var.f;
        View view = co9Var.a;
        if (i == 4) {
            nx8 nx8Var = (nx8) view;
            nx8Var.setTag(1);
            g00 g00Var = nx8Var.d;
            CharSequence charSequence = kx8Var.I;
            nx8Var.o(charSequence != null ? charSequence : "", on6.M0(z ? 2131743573 : 2131746054, null), false);
            nx8Var.setTag(null);
            nx8Var.setEnabled(!kx8Var.M);
            g00Var.setEnabled(!kx8Var.M);
            m7c.Y(g00Var, m7c.K(kx8Var.M ? 0.6f : 1.0f, j6c.A6), kx8Var.getResourceProvider());
            kx8Var.B0(co9Var.b(), view);
            return;
        }
        if (i != 5) {
            if (i == 7) {
                nx8 nx8Var2 = (nx8) view;
                nx8Var2.setTag(1);
                CharSequence charSequence2 = kx8Var.J;
                nx8Var2.o(charSequence2 != null ? charSequence2 : "", on6.M0(2131754467, null), false);
                nx8Var2.setTag(null);
                kx8Var.B0(co9Var.b(), view);
                return;
            }
            return;
        }
        int b = co9Var.b();
        nx8 nx8Var3 = (nx8) view;
        nx8Var3.setTag(1);
        g00 g00Var2 = nx8Var3.d;
        int i2 = b - kx8Var.r0;
        boolean z2 = !kx8Var.M || i2 >= kx8Var.y;
        g00Var2.setEnabled(z2);
        m7c.Y(g00Var2, m7c.K(z2 ? 1.0f : 0.6f, j6c.A6), kx8Var.getResourceProvider());
        nx8Var3.o(kx8Var.w[i2], on6.M0(z ? 2131743575 : 2131747380, null), true);
        nx8Var3.setTag(null);
        ImageView imageView = nx8Var3.f;
        if (imageView != null) {
            imageView.setVisibility(z2 ? 0 : 8);
        }
        ImageView imageView2 = nx8Var3.h;
        if (imageView2 != null) {
            imageView2.setAlpha(z2 ? 1.0f : 0.45f);
        }
        if (!kx8Var.j0 && kx8Var.k0 == b) {
            EditTextBoldCursor textView = nx8Var3.getTextView();
            textView.requestFocus();
            cm.H3(textView);
            kx8Var.j0 = false;
            kx8Var.k0 = -1;
        }
        kx8Var.B0(b, view);
    }

    @Override // gn9
    public final void z(co9 co9Var) {
        int i = co9Var.f;
        if (i == 4 || i == 5) {
            EditTextBoldCursor textView = ((nx8) co9Var.a).getTextView();
            if (textView.isFocused()) {
                kx8 kx8Var = this.d;
                if (kx8Var.g0) {
                    gxb gxbVar = kx8Var.U;
                    if (gxbVar != null) {
                        gxbVar.f();
                    }
                    kx8Var.t0(true);
                }
                kx8Var.f0 = null;
                textView.clearFocus();
                cm.w1(textView);
            }
        }
    }
}
